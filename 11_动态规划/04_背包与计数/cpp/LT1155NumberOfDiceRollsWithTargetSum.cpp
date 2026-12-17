// LeetCode 1155 · 掷骰子等于目标和的方法数 / Number of Dice Rolls With Target Sum · Medium
// 配套笔记  ../LT_1155_动态规划_掷骰子等于目标和的方法数.md
// 手算样例 1（参数列表 → 参考结果）  [1,6,3] → 1
// 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
// 11_动态规划 / 04_背包与计数 · 全局 #679
// https://leetcode.cn/problems/number-of-dice-rolls-with-target-sum/
// 动态规划、动态规划（滚动数组）、动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1155.Number%20of%20Dice%20Rolls%20With%20Target%20Sum/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-dice-rolls-with-target-sum.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// $n$ 个 $k$ 面骰子组成 $target$，枚举每个骰子朝向为 $k^n$。令 $f[i][j]$ 为 $i$ 个骰子组成 $j$ 的方案数，第 $i$ 个骰子点数 $h$ 时由 $f[i-1][j-h]$ 转移。空骰子组成 $0$ 为 $1$ 种，取模防止溢出。 我们定义 $f[i][j]$ 表示使用 $i$ 个骰子，和为 $j$ 的方案数。那么我们可以得到状态转移方程： $$ f[i][j] = \sum_{h=1}^{min(j, k)} f[i-1][j-h] $$ 其中 $h$ 表示第 $i$ 个骰子的点数。 初始时 $f[0][0] = 1$，最终的答案即为 $f[n][target]$。
// 时间复杂度 O(nk target)，空间复杂度 O(n target)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1155.Number%20of%20Dice%20Rolls%20With%20Target%20Sum/README.md
namespace method1 {
class Solution {
public:
    int numRollsToTarget(int n, int k, int target) {
        const int mod = 1e9 + 7;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1][target + 1];
        memset(f, 0, sizeof f);
        f[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= min(target, i * k); ++j) {
                for (int h = 1; h <= min(j, k); ++h) {
                    f[i][j] = (f[i][j] + f[i - 1][j - h]) % mod;
                }
            }
        }
        // 2. 需要交出的状态是 f[n][target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][target];
    }
};
}

// 解法 2 · 动态规划（滚动数组）
// 方法一的 $f[i]$ 只依赖 $f[i-1]$。用两个一维数组滚动，空间从 $O(n target)$ 降为 $O(target)$，转移不变。
// f[i][j] 只与上一行有关，用两个一维数组 f、 g 滚动即可，空间复杂度降为 O(target)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1155.Number%20of%20Dice%20Rolls%20With%20Target%20Sum/README.md
namespace method2 {
class Solution {
public:
    int numRollsToTarget(int n, int k, int target) {
        const int mod = 1e9 + 7;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(target + 1);
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            vector<int> g(target + 1);
            for (int j = 1; j <= min(target, i * k); ++j) {
                for (int h = 1; h <= min(j, k); ++h) {
                    g[j] = (g[j] + f[j - h]) % mod;
                }
            }
            f = move(g);
        }
        // 2. 需要交出的状态是 f[target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[target];
    }
};
}

// 解法 3 · 动态规划 (自底向上)
// 推演 dp[i][t] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// Instead of recursion with memoization, we can build the solution iteratively from the ground up. We use a 2D DP table where `dp[i][t]` represents the number of ways to achieve sum `t` using exactly `i` dice. We fill this table by considering each die one at a time and each possible face value.
// 时间: O(n * t * k) 空间: O(n * t)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-dice-rolls-with-target-sum.md
namespace method3 {
class Solution {
public:
    int numRollsToTarget(int n, int k, int target) {
        const int MOD = 1e9 + 7;
        vector<vector<int>> dp(n + 1, vector<int>(target + 1, 0));
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int val = 1; val <= k; val++) {
                for (int t = val; t <= target; t++) {
                    dp[i][t] = (dp[i][t] + dp[i - 1][t - val]) % MOD;
                }
            }
        }

        // 需要交出的状态是 dp[n][target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[n][target];
    }
};
}

using Solution = method1::Solution;
