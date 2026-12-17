// LeetCode 1981 · 最小化目标值与所选元素的差 / Minimize the Difference Between Target and Chosen Elements · Medium
// 配套笔记  ../LT_1981_动态规划_最小化目标值与所选元素的差.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],13] → 0
// 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
// 11_动态规划 / 04_背包与计数 · 全局 #1547
// https://leetcode.cn/problems/minimize-the-difference-between-target-and-chosen-elements/
// 动态规划（分组背包）、记忆化、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1981.Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1981.%20Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划（分组背包）
// 每行选一个数，使总和与 $target$ 的绝对差最小。指数枚举不可行；每行元素 $≤ 70$，行数 $≤ 70$，可达和可用集合滚动。 $f$ 为已选行之和的集合，新行对每个旧和加上该行每个值。最后在集合中取与 $target$ 最近者。 去重后状态远小于朴素乘积。
// 时间复杂度 O(m^2n × C)，空间复杂度 O(m × C)。其中 m 和 n 分别为矩阵的行数和列数；而 C 为矩阵元素的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1981.Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements/README.md
namespace method1 {
class Solution {
public:
    int minimizeTheDifference(vector<vector<int>>& mat, int target) {
        vector<int> f = {1};
        for (auto& row : mat) {
            int mx = *max_element(row.begin(), row.end());
            vector<int> g(f.size() + mx);
            for (int x : row) {
                for (int j = x; j < f.size() + x; ++j) {
                    g[j] |= f[j - x];
                }
            }
            f = move(g);
        }
        int ans = 1 << 30;
        for (int j = 0; j < f.size(); ++j) {
            if (f[j]) {
                // ans 是滚动维护的历史最小值。新候选 abs(j - target) 不能改进时保留原值。
                ans = min(ans, abs(j - target));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 记忆化、动态规划
// 时间 O(m · 70^2)，空间 O(m · 70^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1981.%20Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements
namespace method2 {
class Solution {
 public:
  int minimizeTheDifference(vector<vector<int>>& mat, int target) {
    const int minSum = getMinSum(mat);
    if (minSum >= target)  // No need to consider any larger combination.
      return minSum - target;

    const int maxSum = getMaxSum(mat);
    vector<vector<int>> mem(mat.size(), vector<int>(maxSum + 1, -1));
    return minimizeTheDifference(mat, 0, 0, target, mem);
  }

 private:
  int minimizeTheDifference(const vector<vector<int>>& mat, int i, int sum,
                            int target, vector<vector<int>>& mem) {
    if (i == mat.size())
      return abs(sum - target);
    if (mem[i][sum] != -1)
      // 需要交出的状态是 mem[i][sum]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return mem[i][sum];
    int res = INT_MAX;
    for (const int num : mat[i])
      res = min(res, minimizeTheDifference(mat, i + 1, sum + num, target, mem));
    return mem[i][sum] = res;
  }

  int getMinSum(const vector<vector<int>>& mat) {
    return accumulate(
        mat.begin(), mat.end(), 0,
        [](int acc, const vector<int>& row) { return acc + ranges::min(row); });
  }

  int getMaxSum(const vector<vector<int>>& mat) {
    return accumulate(
        mat.begin(), mat.end(), 0,
        [](int acc, const vector<int>& row) { return acc + ranges::max(row); });
  }
};
}

// 解法 3 · 动态规划
// 时间 O(max_t * m * n), max_t is max_target，空间 O(max_t)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-the-difference-between-target-and-chosen-elements.cpp
namespace method3 {
// Time:  O(max_t * m * n), max_t is max_target
// Space: O(max_t)

// optimized from solution2 (using bitset), runtime: 32 ms
class Solution {
public:
    int minimizeTheDifference(vector<vector<int>>& mat, int target) {
        static const int MAX_TARGET = 800;

        int chosen_min = 0;
        for (const auto& row : mat) {
            chosen_min += *min_element(cbegin(row), cend(row));
        }
        if (chosen_min >= target) {
            return chosen_min - target;
        }
        bitset<(2 * MAX_TARGET - 2) + 1> bs(1); // total < 2*target - 1
        for (const auto& row : mat) {
            bitset<(2 * MAX_TARGET - 2) + 1> new_bs;
            for (const auto& x : row) {
                new_bs |= bs << x;
            }
            bs = move(new_bs);
        }
        int result = size(bs);
        for (int total = chosen_min; total < size(bs); ++total) {
            if (!bs[total]) {
                continue;
            }
            // result 是滚动维护的历史最小值。新候选 abs(target - total) 不能改进时保留原值。
            result = min(result, abs(target - total));
            if (total > target) {
                break;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
