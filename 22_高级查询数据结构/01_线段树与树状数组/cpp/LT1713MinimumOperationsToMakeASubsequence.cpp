// LeetCode 1713 · 得到子序列的最少操作次数 / Minimum Operations to Make a Subsequence · Hard
// 配套笔记  ../LT_1713_高级查询数据结构_得到子序列的最少操作次数.md
// 手算样例 1（参数列表 → 参考结果）  [[5,1,3],[9,4,2,3,4]] → 2
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1357
// https://leetcode.cn/problems/minimum-operations-to-make-a-subsequence/
// 最长递增子序列 + 树状数组、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1713.Minimum%20Operations%20to%20Make%20a%20Subsequence/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1713.%20Minimum%20Operations%20to%20Make%20a%20Subsequence
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 最长递增子序列 + 树状数组
// 最少插入次数等于 $|target|$ 减去最长公共子序列长度。标准 LCS 为 $O(mn)$，两边长度均达 $10^5$，不可行。 $target$ 元素互异，因此 $arr$ 中出现在 $target$ 里的值可映射为 $target$ 下标。LCS 退化为该下标序列的最长递增子序列。 用树状数组维护「小于当前下标的最大 LIS」，每次查询 $x-1$ 再更新 $x$。答案为 $m$ 减去 LIS 长度。
// 但是，求最长公共子序列的时间复杂度为 O(mn)，无法通过本题，需要转变思路。 时间复杂度 O(n log m)，空间复杂度 O(m)。其中 m 和 n 分别为 target 和 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1713.Minimum%20Operations%20to%20Make%20a%20Subsequence/README.md
namespace method1 {
class BinaryIndexedTree {
private:
    int n;
    vector<int> c;

public:
    BinaryIndexedTree(int n)
        : n(n)
        , c(n + 1) {}

    void update(int x, int v) {
        // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
        for (; x <= n; x += x & -x) {
            c[x] = max(c[x], v);
        }
    }

    int query(int x) {
        int ans = 0;
        for (; x > 0; x -= x & -x) {
            // 2. ans 是滚动维护的历史最大值。新候选 c[x] 不能改进时保留原值。
            ans = max(ans, c[x]);
        }
        return ans;
    }
};

class Solution {
public:
    int minOperations(vector<int>& target, vector<int>& arr) {
        int m = target.size();
        unordered_map<int, int> d;
        for (int i = 0; i < m; ++i) {
            d[target[i]] = i + 1;
        }
        vector<int> nums;
        for (int x : arr) {
            if (d.contains(x)) {
                nums.push_back(d[x]);
            }
        }
        BinaryIndexedTree tree(m);
        int ans = 0;
        for (int x : nums) {
            int v = tree.query(x - 1) + 1;
            // 3. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
            ans = max(ans, v);
            tree.update(x, v);
        }
        return m - ans;
    }
};
}

// 解法 2 · 二分查找
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1713.%20Minimum%20Operations%20to%20Make%20a%20Subsequence
namespace method2 {
class Solution {
 public:
  int minOperations(vector<int>& target, vector<int>& arr) {
    vector<int> indices;
    unordered_map<int, int> numToIndex;

    for (int i = 0; i < target.size(); ++i)
      numToIndex[target[i]] = i;

    for (const int a : arr)
      if (const auto it = numToIndex.find(a); it != numToIndex.end())
        indices.push_back(it->second);

    return target.size() - lengthOfLIS(indices);
  }

 private:
  // Same as 300. Longest Increasing Subsequence
  int lengthOfLIS(vector<int>& nums) {
    // tails[i] := the minimum tail of all the increasing subsequences having
    // length i + 1
    vector<int> tails;
    for (const int num : nums)
      if (tails.empty() || num > tails.back())
        tails.push_back(num);
      else
        tails[firstGreaterEqual(tails, num)] = num;
    return tails.size();
  }

 private:
  int firstGreaterEqual(const vector<int>& arr, int target) {
    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    return ranges::lower_bound(arr, target) - arr.begin();
  }
};
}

// 解法 3 · 线段树 solution
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-make-a-subsequence.cpp
namespace method3 {
class Solution {
public:
    int minOperations(vector<int>& target, vector<int>& arr) {
        unordered_map<int, int> lookup;
        for (int i = 0; i < size(target); ++i) {
            lookup[target[i]] = i;
        }
        SegmentTree st(size(lookup));
        for (const auto& x : arr) {
            if (!lookup.count(x)) {
                continue;
            }
            st.update(lookup[x], lookup[x], (lookup[x] >= 1) ? st.query(0, lookup[x] - 1) + 1 : 1);
        }
        return size(target) - ((size(lookup) >= 1) ? st.query(0, size(lookup) - 1) : 0);
    }

private:
    class SegmentTree {
    public:
        SegmentTree(int N)
            : N_(N),
              tree_(2 * N),
              lazy_(N)
        {
            H_ = 1;
            while ((1 << H_) < N) {
                ++H_;
            }
        }

        void update(int L, int R, int h) {
            L += N_; R += N_;
            int L0 = L, R0 = R;
            while (L <= R) {
                if ((L & 1) == 1) {
                    apply(L++, h);
                }
                if ((R & 1) == 0) {
                    apply(R--, h);
                }
                L >>= 1; R >>= 1;
            }
            pull(L0); pull(R0);
        }

        int query(int L, int R) {
            L += N_; R += N_;
            auto result = 0;
            push(L); push(R);
            while (L <= R) {
                if ((L & 1) == 1) {
                    // 1. result 是滚动维护的历史最大值。新候选 tree_[L++] 不能改进时保留原值。
                    result = max(result, tree_[L++]);
                }
                if ((R & 1) == 0) {
                    // 2. result 是滚动维护的历史最大值。新候选 tree_[R--] 不能改进时保留原值。
                    result = max(result, tree_[R--]);
                }
                L >>= 1; R >>= 1;
            }
            return result;
        }

    private:
        int N_, H_;
        vector<int> tree_, lazy_;

        void apply(int x, int val) {
            tree_[x] = max(tree_[x], val);
            if (x < N_) {
                lazy_[x] = max(lazy_[x], val);
            }
        }

        void pull(int x) {
            while (x > 1) {
                x >>= 1;
                tree_[x] = max(tree_[x * 2], tree_[x * 2 + 1]);
                tree_[x] = max(tree_[x], lazy_[x]);
            }
        }

        void push(int x) {
            for (int h = H_; h > 0; --h) {
                int y = x >> h;
                if (lazy_[y] > 0) {
                    apply(y * 2, lazy_[y]);
                    apply(y * 2 + 1, lazy_[y]);
                    lazy_[y] = 0;
                }
            }
        }
    };
};
}

using Solution = method1::Solution;
