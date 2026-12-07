// LeetCode 120 · 三角形最小路径和 / Triangle · Medium
// 11_动态规划 / 05_网格与路径 · 全局 #186
// https://leetcode.cn/problems/triangle/
// 动态规划、动态规划（空间优化）、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0120.Triangle/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/triangle.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 自顶向下每步只能走到下一行相邻位置，枚举路径的数量随行数指数增长。行数不大，但重叠子问题很多：从某格出发的最小路径只依赖它下方两个格子。 自底向上定义 $f[i][j]$ 为从该格走到最后一行的最小和，每个格子取下方左右的较小值再加自身，顶点 $f[0][0]$ 即答案。 我们定义 $f[i][j]$ 表示从三角形底部走到位置 $(i, j)$ 的最小路径和。这里的位置 $(i, j)$ 指的是三角形中第 $i$ 行第 $j$ 列（均从 $0$ 开始编号）的位置。那么我们有如下的状态转移方程： $$ f[i][j] = min(f[i + 1][j], f[i + 1][j + 1]) + triangle[i][j] $$ 答案即为 $f[0][0]$。
// 我们注意到，状态 f[i][j] 仅与状态 f[i + 1][j] 和状态 f[i + 1][j + 1] 有关，因此我们可以使用一维数组代替二维数组，将空间复杂度从 O(n^2) 降低至 O(n)。 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是三角形的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0120.Triangle/README.md
namespace method1 {
class Solution {
public:
    int minimumTotal(vector<vector<int>>& triangle) {
        int n = triangle.size();
        vector<vector<int>> f(n + 1, vector<int>(n + 1, 0));
        for (int i = n - 1; i >= 0; --i) {
            for (int j = 0; j <= i; ++j) {
                f[i][j] = min(f[i + 1][j], f[i + 1][j + 1]) + triangle[i][j];
            }
        }
        return f[0][0];
    }
};
}

// 解法 2 · 动态规划（空间优化）
// 方法一的 $f[i][j]$ 只依赖下一行。用一维数组从下往上覆盖，空间从 $O(n^2)$ 降到 $O(n)$，符合进阶要求。
// 我们注意到，状态 f[i][j] 仅与状态 f[i + 1][j] 和状态 f[i + 1][j + 1] 有关，因此我们可以使用一维数组代替二维数组，将空间复杂度从 O(n^2) 降低至 O(n)。 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是三角形的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0120.Triangle/README.md
namespace method2 {
class Solution {
public:
    int minimumTotal(vector<vector<int>>& triangle) {
        int n = triangle.size();
        vector<int> f(n + 1, 0);
        for (int i = n - 1; i >= 0; --i) {
            for (int j = 0; j <= i; ++j) {
                f[j] = min(f[j], f[j + 1]) + triangle[i][j];
            }
        }
        return f[0];
    }
};
}

// 解法 3 · 递归
// Starting from the top of the triangle, at each position we can move either directly down or diagonally down-right. We want to find the path from top to bottom with the minimum sum. This naturally leads to a recursive approach: from position `(row, col)`, we add the current value and recurse to both possible next positions, taking the minimum result. The base case is reaching past the bottom row, where we return `0`.
// 时间: O(2 ^ n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/triangle.md
namespace method3 {
class Solution {
public:
    int minimumTotal(vector<vector<int>>& triangle) {
        return dfs(0, 0, triangle);
    }

private:
    int dfs(int row, int col, vector<vector<int>>& triangle) {
        if (row >= triangle.size()) {
            return 0;
        }
        return triangle[row][col] + min(dfs(row + 1, col, triangle), dfs(row + 1, col + 1, triangle));
    }
};
}

using Solution = method1::Solution;
