// LeetCode 2926 · 平衡子序列的最大和 / Maximum Balanced Subsequence Sum · Hard
// 配套笔记  ../LT_2926_高级查询数据结构_平衡子序列的最大和.md
// 手算样例 1（参数列表 → 参考结果）  [[3,3,5,6]] → 14
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1906
// https://leetcode.cn/problems/maximum-balanced-subsequence-sum/
// 动态规划 + 树状数组、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2926.Maximum%20Balanced%20Subsequence%20Sum/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2926.%20Maximum%20Balanced%20Subsequence%20Sum
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划 + 树状数组
// 平衡条件 $nums[i]-nums[j] ≥ i-j$ 可改写为 $nums[i]-i ≥ nums[j]-j$。于是在序列 $arr[t]=nums[t]-t$ 上选取非降下标，使对应 $nums$ 之和最大。朴素 $f[i]=nums[i]+max_{j<i, arr[j]≤ arr[i]} f[j]$（或只取 $nums[i]$）是 $O(n^2)$，而 $n ≤ 10^5$。 对 $arr$ 离散化后，树状数组维护「 $arr$ 值不超过某阈值时的最大 $f$」。按原下标扫描，查询后再插入，全局再取一次前缀最大即得答案。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2926.Maximum%20Balanced%20Subsequence%20Sum/README.md
namespace method1 {
class BinaryIndexedTree {
private:
    int n;
    vector<long long> c;
    const long long inf = 1e18;

public:
    BinaryIndexedTree(int n) {
        this->n = n;
        c.resize(n + 1, -inf);
    }

    void update(int x, long long v) {
        while (x <= n) {
            c[x] = max(c[x], v);
            // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            x += x & -x;
        }
    }

    long long query(int x) {
        // 2. 给 mx 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long mx = -inf;
        while (x > 0) {
            // 3. mx 是滚动维护的历史最大值。新候选 c[x] 不能改进时保留原值。
            mx = max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
};

class Solution {
public:
    long long maxBalancedSubsequenceSum(vector<int>& nums) {
        int n = nums.size();
        vector<int> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = nums[i] - i;
        }
        sort(arr.begin(), arr.end());
        arr.erase(unique(arr.begin(), arr.end()), arr.end());
        int m = arr.size();
        BinaryIndexedTree tree(m);
        for (int i = 0; i < n; ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(arr.begin(), arr.end(), nums[i] - i) - arr.begin() + 1;
            long long v = max(tree.query(j), 0LL) + nums[i];
            tree.update(j, v);
        }
        return tree.query(m);
    }
};
}

// 解法 2 · 排序
// 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2926.%20Maximum%20Balanced%20Subsequence%20Sum
namespace method2 {
class FenwickTree {
 public:
  FenwickTree(int n) : vals(n + 1) {}

  // Updates the maximum sum of subsequence ending in (i - 1) with `val`.
  void maximize(int i, long val) {
    while (i < vals.size()) {
      vals[i] = max(vals[i], val);
      i += lowbit(i);
    }
  }

  // Returns the maximum sum of subsequence ending in (i - 1).
  long get(int i) const {
    long res = 0;
    while (i > 0) {
      // 1. res 是滚动维护的历史最大值。新候选 vals[i] 不能改进时保留原值。
      res = max(res, vals[i]);
      i -= lowbit(i);
    }
    return res;
  }

 private:
  vector<long> vals;

  static int lowbit(int i) {
    // 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
    return i & -i;
  }
};

class Solution {
 public:
  long long maxBalancedSubsequenceSum(vector<int>& nums) {
    // Let's define maxSum[i] := subsequence with the maximum sum ending in i
    // By observation:
    //     nums[i] - nums[j] >= i - j
    //  => nums[i] - i >= nums[j] - j
    //  So, if nums[i] - i >= nums[j] - j, where i > j,
    //  maxSum[i] = max(maxSum[i], maxSum[j] + nums[i])
    long ans = LONG_MIN;
    FenwickTree tree(nums.size());

    for (const auto& [_, i] : getPairs(nums)) {
      const long subseqSum = tree.get(i) + nums[i];
      tree.maximize(i + 1, subseqSum);
      // 3. ans 是滚动维护的历史最大值。新候选 subseqSum 不能改进时保留原值。
      ans = max(ans, subseqSum);
    }

    return ans;
  }

 private:
  vector<pair<int, int>> getPairs(const vector<int>& nums) {
    vector<pair<int, int>> pairs;
    for (int i = 0; i < nums.size(); ++i)
      pairs.emplace_back(nums[i] - i, i);
    ranges::sort(pairs);
    return pairs;
  }
};
}

// 解法 3 · bst, 二分查找, 单调栈
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-balanced-subsequence-sum.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// bst, binary search, mono stack
class Solution {
public:
    long long maxBalancedSubsequenceSum(vector<int>& nums) {
        static const auto NEG_INF = numeric_limits<int64_t>::min();

        const auto& query = [](const auto& bst, const auto& k) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            const auto it = bst.lower_bound(pair(k, 0));
            return it != begin(bst) ? prev(it)->second : NEG_INF;
        };

        const auto& update = [](auto& bst, const auto& k, const auto& v) {
            // 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            const auto it = bst.lower_bound(pair(k, 0));
            if (it != end(bst) && it->first == k) {
                if (!(it->second < v)) {
                    return;
                }
                bst.erase(it);
            } else if (!(it == begin(bst) || prev(it)->second < v)) {
                return;
            }
            const auto [jt, _] = bst.emplace(k, v);
            while (next(jt) != end(bst) && next(jt)->second <= jt->second) {
                bst.erase(next(jt));
            }
        };

        set<pair<int, int64_t>> bst;
        for (int i = 0; i < size(nums); ++i) {
            const auto val = max(query(bst, (nums[i] - i) + 1), static_cast<int64_t>(0)) + nums[i];
            update(bst, nums[i] - i, val);
        }
        return rbegin(bst)->second;
    }
};
}

using Solution = method1::Solution;
