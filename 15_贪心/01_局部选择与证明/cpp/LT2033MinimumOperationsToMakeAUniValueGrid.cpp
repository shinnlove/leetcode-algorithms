// LeetCode 2033 · 获取单值网格的最小操作数 / Minimum Operations to Make a Uni-Value Grid · Medium
// 配套笔记  ../LT_2033_贪心_获取单值网格的最小操作数.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,4],[6,8]],2] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1703
// https://leetcode.cn/problems/minimum-operations-to-make-a-uni-value-grid/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2033.Minimum%20Operations%20to%20Make%20a%20Uni-Value%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 每次只能加减 $x$，故所有格子模 $x$ 必须相同，否则无解。格子数 $≤ 10^5$，要把它们改成同一值 $t$，操作次数为 $\sum |a_i-t|/x$。 该和在中位数处最小。摊平后排序取中位，再累加绝对差除以 $x$。
// 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2033.Minimum%20Operations%20to%20Make%20a%20Uni-Value%20Grid/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<vector<int>>& grid, int x) {
        int m = grid.size(), n = grid[0].size();
        int mod = grid[0][0] % x;
        int nums[m * n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] % x != mod) {
                    return -1;
                }
                nums[i * n + j] = grid[i][j];
            }
        }
        // 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(nums, nums + m * n);
        int mid = nums[(m * n) >> 1];
        int ans = 0;
        for (int v : nums) {
            ans += abs(v - mid) / x;
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(mn) (C++), O(mnlog mn) (Java/Python)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2033.%20Minimum%20Operations%20to%20Make%20a%20Uni-Value%20Grid
namespace method2 {
class Solution {
 public:
  int minOperations(vector<vector<int>>& grid, int x) {
    vector<int> arr;
    for (const vector<int>& row : grid)
      arr.insert(arr.end(), row.begin(), row.end());
    if (ranges::any_of(arr, [&](int a) { return (a - arr[0]) % x; }))
      return -1;

    int ans = 0;

    nth_element(arr.begin(), arr.begin() + arr.size() / 2, arr.end());

    for (const int a : arr)
      ans += abs(a - arr[arr.size() / 2]) / x;

    return ans;
  }
};
}

// 解法 3 · 哈希集合
// 时间 O(m * n) on average，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-make-a-uni-value-grid.cpp
namespace method3 {
// Time:  O(m * n) on average
// Space: O(m * n)

class Solution {
public:
    int minOperations(vector<vector<int>>& grid, int x) {
        vector<int> nums;
        for (const auto& row : grid) {
            nums.insert(end(nums), cbegin(row), cend(row));
        }
        int mod_group = -1;
        for (const auto& num : nums) {
            if (mod_group == -1) {
                mod_group = num % x;
            } else if (mod_group != num % x) {
                return -1;
            }
        }
        nth_element(begin(nums), begin(nums) + size(nums) / 2, end(nums));
        const auto& median = nums[size(nums) / 2];
        return accumulate(cbegin(nums), cend(nums), 0,
                          [&median, &x](const auto& total, const auto& a) {
                              return total + abs(a - median) / x;
                          });
    }
};
}

using Solution = method1::Solution;
