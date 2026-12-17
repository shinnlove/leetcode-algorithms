// LeetCode 2035 · 将数组分成两个数组并最小化数组和的差 / Partition Array Into Two Arrays to Minimize Sum Difference · Hard
// 配套笔记  ../LT_2035_动态规划_将数组分成两个数组并最小化数组和的差.md
// 手算样例 1（参数列表 → 参考结果）  [[3,9,7,3]] → 2
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #536
// https://leetcode.cn/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
// 题解实现、DFS、二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2035.Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2035.%20Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 折半枚举与分组二分
// $2n ≤ 30$，分成两个等长子集使和差最小。全集枚举 $C(30,15)$ 偏紧；折半后每半 $n ≤ 15$，可枚举选法。 对左右两半，按所选个数 $cnt$ 记录「选中减未选」的和集合。左边选 $i$ 个则右边须选 $n-i$ 个，目标和接近相反数。 将两边集合排序后二分配对，取 $|a+b|$ 最小。 $2^{15}$ 级枚举可接受。
// 设原数组长 2n。各半枚举 2ⁿ 个子集，分组排序、二分合并，总时间 O(n·2ⁿ)，辅助 O(2ⁿ)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2035.Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference/README.md
namespace method1 {
class Solution {
public:
    int minimumDifference(vector<int>& nums) {
        int n = nums.size() >> 1;
        vector<vector<int>> f(n + 1), g(n + 1);
        for (int i = 0; i < (1 << n); ++i) {
            int s = 0, cnt = 0;
            int s1 = 0, cnt1 = 0;
            for (int j = 0; j < n; ++j) {
                // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                if (i & (1 << j)) {
                    s += nums[j];
                    ++cnt;
                    s1 += nums[n + j];
                    ++cnt1;
                } else {
                    s -= nums[j];
                    s1 -= nums[n + j];
                }
            }
            f[cnt].push_back(s);
            g[cnt1].push_back(s1);
        }
        for (int i = 0; i <= n; ++i) {
            sort(f[i].begin(), f[i].end());
            sort(g[i].begin(), g[i].end());
        }
        // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;
        for (int i = 0; i <= n; ++i) {
            for (int a : f[i]) {
                int left = 0, right = g[n - i].size() - 1;
                int b = -a;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (g[n - i][mid] >= b)
                        right = mid;
                    else
                        left = mid + 1;
                }
                // 3. ans 是滚动维护的历史最小值。新候选 abs(a + g[n - i][left]) 不能改进时保留原值。
                ans = min(ans, abs(a + g[n - i][left]));
                if (left > 0) ans = min(ans, abs(a + g[n - i][left - 1]));
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS、二分查找、排序
// 时间 O(n · 2^{n/2})，空间 O(2^{n/2})
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2035.%20Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference
namespace method2 {
class Solution {
 public:
  int minimumDifference(vector<int>& nums) {
    const int n = nums.size() / 2;
    const int sum = accumulate(nums.begin(), nums.end(), 0);
    const int goal = sum / 2;
    const vector<int> lNums(nums.begin(), nums.begin() + n);
    const vector<int> rNums(nums.begin() + n, nums.end());
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MAX;
    vector<vector<int>> lSums(n + 1);
    vector<vector<int>> rSums(n + 1);

    dfs(lNums, 0, 0, 0, lSums);
    dfs(rNums, 0, 0, 0, rSums);

    for (int lCount = 0; lCount <= n; ++lCount) {
      auto& l = lSums[lCount];
      auto& r = rSums[n - lCount];
      // 2. 先使 r 有序，后面的二分才能根据中点判断整侧元素。
      ranges::sort(r);
      for (const int lSum : l) {
        const int i = firstGreaterEqual(r, goal - lSum);
        if (i < r.size()) {
          const int sumPartOne = sum - lSum - r[i];
          const int sumPartTwo = sum - sumPartOne;
          // 3. ans 是滚动维护的历史最小值。新候选 abs(sumPartOne - sumPartTwo) 不能改进时保留原值。
          ans = min(ans, abs(sumPartOne - sumPartTwo));
        }
        if (i > 0) {
          const int sumPartOne = sum - lSum - r[i - 1];
          const int sumPartTwo = sum - sumPartOne;
          ans = min(ans, abs(sumPartOne - sumPartTwo));
        }
      }
    }

    return ans;
  }

 private:
  void dfs(const vector<int>& arr, int i, int count, int path,
           vector<vector<int>>& sums) {
    if (i == arr.size()) {
      sums[count].push_back(path);
      return;
    }
    dfs(arr, i + 1, count + 1, path + arr[i], sums);
    dfs(arr, i + 1, count, path, sums);
  }

  int firstGreaterEqual(const vector<int>& arr, int target) {
    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    return ranges::lower_bound(arr, target) - arr.begin();
  }
};
}

// 解法 3 · 二分查找、排序、回溯
// 时间 O(n * 2^n)，空间 O(2^n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/partition-array-into-two-arrays-to-minimize-sum-difference.cpp
namespace method3 {
// Time:  O(n * 2^n)
// Space: O(2^n)

class Solution {
public:
    int minimumDifference(vector<int>& nums) {
        vector<int> left, right; 
        for (int i = 0; i < size(nums); ++i) {
            if (i < size(nums) / 2) {
                left.emplace_back(nums[i]); 
            } else {
                right.emplace_back(nums[i]); 
            }
        }
        const auto& total1 = accumulate(cbegin(left), cend(left), 0);
        const auto& total2 = accumulate(cbegin(right), cend(right), 0);
        const int bound = (1 << size(left));
        unordered_map<int, vector<int>> sums;
        for (int mask = 0; mask < bound; ++mask) {
            int total = 0, bit = 1;
            for (const auto& x : left) {
                if (mask & bit) {
                    // 1. 本轮对 total 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    total += x; 
                }
                bit <<= 1;
            }
            sums[__builtin_popcount(mask)].emplace_back(2 * total - total1); 
        }
        for (auto& [_, v] : sums) {
            sort(begin(v), end(v));
        }
        int result = numeric_limits<int>::max();
        for (int mask = 0; mask < bound; ++mask) {
            int total = 0, bit = 1;
            for (const auto& x : right) {
                if (mask & bit) {
                    total += x; 
                }
                bit <<= 1;
            }
            const int k = size(right) - __builtin_popcount(mask);
            const int diff = 2 * total - total2; 
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            const auto cit = lower_bound(cbegin(sums[k]), cend(sums[k]), -diff); 
            if (cit != cend(sums[k])) {
                // 2. result 是滚动维护的历史最小值。新候选 abs(*cit + diff) 不能改进时保留原值。
                result = min(result, abs(*cit + diff)); 
            }
            if (cit != cbegin(sums[k])) {
                // 3. result 是滚动维护的历史最小值。新候选 abs(*prev(cit) + diff) 不能改进时保留原值。
                result = min(result, abs(*prev(cit) + diff));    
            }
        }
        return result; 
    }
};
}

using Solution = method1::Solution;
