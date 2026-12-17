// LeetCode 1289 · 下降路径最小和 II / Minimum Falling Path Sum II · Hard
// 11_动态规划 / 05_网格与路径 · 全局 #1664
// https://leetcode.cn/problems/minimum-falling-path-sum-ii/
// 动态规划（滚动数组）、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1289.Minimum%20Falling%20Path%20Sum%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划（滚动数组）
// 下降路径相邻行不能同列。 $n ≤ 200$，朴素 $O(n^3)$ 可过。第 $i$ 行选列 $j$ 的最优值是上一行除 $j$ 外的最小路径和加上 $grid[i][j]$。 只保留上一行的 $n$ 个值，当前行现场加上「除本列外的最小前缀」。滚动数组去掉行维。
// 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为矩阵的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1289.Minimum%20Falling%20Path%20Sum%20II/README.md
namespace method1 {
class Solution {
public:
    int minFallingPathSum(vector<vector<int>>& grid) {
        int n = grid.size();
        vector<int> f(n);
        const int inf = 1e9;
        for (const auto& row : grid) {
            vector<int> g = row;
            for (int i = 0; i < n; ++i) {
                int t = inf;
                for (int j = 0; j < n; ++j) {
                    if (j != i) {
                        t = min(t, f[j]);
                    }
                }
                g[i] += (t == inf ? 0 : t);
            }
            f = move(g);
        }
        return ranges::min(f);
    }
};
}

// 解法 2 · 递归
// Unlike the standard falling path problem where we can move to adjacent columns, here we must pick a different column in each row. For each cell in a row, we recursively try all columns in the next row except the current one. This constraint increases complexity since we need to consider more transitions. The brute force approach explores all valid paths.
// 时间: O(n ^ n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
namespace method2 {
class Solution {
    int helper(vector<vector<int>>& grid, int r, int c) {
        int N = grid.size();
        if (r == N - 1) {
            return grid[r][c];
        }
        int res = INT_MAX;
        for (int nextCol = 0; nextCol < N; nextCol++) {
            if (c != nextCol) {
                res = min(res, grid[r][c] + helper(grid, r + 1, nextCol));
            }
        }
        return res;
    }

public:
    int minFallingPathSum(vector<vector<int>>& grid) {
        int N = grid.size();
        int res = INT_MAX;
        for (int c = 0; c < N; c++) {
            res = min(res, helper(grid, 0, c));
        }
        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// The recursive solution recomputes the same `(r, c)` states multiple times. By storing computed results in a memoization table, we ensure each state is solved only once. This reduces time complexity from exponential to O(n^3), since for each of the n^2 cells, we may consider up to n transitions.
// 时间: O(n ^ 3) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
namespace method3 {
class Solution {
    vector<vector<int>> memo;

    int helper(vector<vector<int>>& grid, int r, int c) {
        int N = grid.size();
        if (r == N - 1) {
            return grid[r][c];
        }
        if (memo[r][c] != INT_MIN) {
            return memo[r][c];
        }
        int res = INT_MAX;
        for (int nextCol = 0; nextCol < N; nextCol++) {
            if (c != nextCol) {
                res = min(res, grid[r][c] + helper(grid, r + 1, nextCol));
            }
        }
        memo[r][c] = res;
        return res;
    }

public:
    int minFallingPathSum(vector<vector<int>>& grid) {
        int N = grid.size();
        memo.assign(N, vector<int>(N, INT_MIN));
        int res = INT_MAX;
        for (int c = 0; c < N; c++) {
            res = min(res, helper(grid, 0, c));
        }
        return res;
    }
};
}

using Solution = method1::Solution;
