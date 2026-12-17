// LeetCode 329 · 矩阵中的最长递增路径 / Longest Increasing Path in a Matrix · Hard
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #286
// https://leetcode.cn/problems/longest-increasing-path-in-a-matrix/
// 记忆化搜索、动态规划 (自顶向下)、Topological Sort (Kahn's Algorithm)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0329.Longest%20Increasing%20Path%20in%20a%20Matrix/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 四向严格递增路径的最长长度。朴素 DFS 会在同一格子重复出发。路径无环（值严格增大），子问题无后效。 $dfs(i,j)$ 取四邻中更大格子的最长路径再加一。记忆化后每个格子只算一次，答案为所有起点的最大值。 我们设计一个函数 $dfs(i, j)$，它表示从矩阵中的坐标 $(i, j)$ 出发，可以得到的最长递增路径的长度。那么答案就是 $max_{i, j} dfs(i, j)$。 函数 $dfs(i, j)$ 的执行逻辑如下： - 如果 $(i, j)$ 已经被访问过，直接返回 $f(i, j)$； - 否则对 $(i, j)$ 进行搜索，搜索四个方向的坐标 $(x, y)$，如果满足 $0 ≤ x < m, 0 ≤ y < n$ 以及 $matrix[x][y] \gt matrix[i][j]$，那么对 $(x, y)$ 进行搜索。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0329.Longest%20Increasing%20Path%20in%20a%20Matrix/README.md
namespace method1 {
class Solution {
public:
    int longestIncreasingPath(vector<vector<int>>& matrix) {
        int m = matrix.size(), n = matrix[0].size();
        int f[m][n];
        memset(f, 0, sizeof(f));
        int ans = 0;
        int dirs[5] = {-1, 0, 1, 0, -1};

        function<int(int, int)> dfs = [&](int i, int j) -> int {
            if (f[i][j]) {
                return f[i][j];
            }
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && matrix[x][y] > matrix[i][j]) {
                    f[i][j] = max(f[i][j], dfs(x, y));
                }
            }
            return ++f[i][j];
        };

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans = max(ans, dfs(i, j));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// We want the length of the longest path in a grid where every move goes to a strictly larger value, and we can move in 4 directions (up, down, left, right). A plain `dfs` tries many paths repeatedly. The key improvement is to notice this: If we start from the same cell `(r, c)`, the best (longest) increasing path from that cell is always the same. So instead of recomputing it again and again, we store it in a cache (`dp`). T…
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> directions = {{-1, 0}, {1, 0},
                                      {0, -1}, {0, 1}};
    vector<vector<int>> dp;

    int dfs(vector<vector<int>>& matrix, int r, int c, int prevVal) {
        int ROWS = matrix.size(), COLS = matrix[0].size();
        if (r < 0 || r >= ROWS || c < 0 ||
            c >= COLS || matrix[r][c] <= prevVal) {
            return 0;
        }
        if (dp[r][c] != -1) return dp[r][c];

        int res = 1;
        for (vector<int> d : directions) {
            res = max(res, 1 + dfs(matrix, r + d[0],
                               c + d[1], matrix[r][c]));
        }
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[r][c] = res;
        return res;
    }

    int longestIncreasingPath(vector<vector<int>>& matrix) {
        int ROWS = matrix.size(), COLS = matrix[0].size();
        dp = vector<vector<int>>(ROWS, vector<int>(COLS, -1));
        int LIP = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                LIP = max(LIP, dfs(matrix, r, c, INT_MIN));
            }
        }
        return LIP;
    }
};
}

// 解法 3 · Topological Sort (Kahn's Algorithm)
// We can think of the matrix as a directed graph: - each cell is a node - we draw a directed edge from a smaller value to a larger value (only for 4-direction neighbors) Because edges always go from smaller to larger, the graph has no cycles (values must strictly increase), so it is a DAG. In a DAG, the longest path length can be found using topological order. Kahn’s algorithm (BFS with indegrees) processes nodes level by level:
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
namespace method3 {
class Solution {
public:
    int longestIncreasingPath(vector<vector<int>>& matrix) {
        int ROWS = matrix.size(), COLS = matrix[0].size();
        vector<vector<int>> indegree(ROWS, vector<int>(COLS, 0));
        vector<vector<int>> directions = {{-1, 0}, {1, 0},
                                          {0, -1}, {0, 1}};

        for (int r = 0; r < ROWS; ++r) {
            for (int c = 0; c < COLS; ++c) {
                for (auto& d : directions) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < ROWS && nc >= 0 &&
                        nc < COLS && matrix[nr][nc] < matrix[r][c]) {
                        indegree[r][c]++;
                    }
                }
            }
        }

        queue<pair<int, int>> q;
        for (int r = 0; r < ROWS; ++r) {
            for (int c = 0; c < COLS; ++c) {
                if (indegree[r][c] == 0) {
                    q.push({r, c});
                }
            }
        }

        int LIS = 0;
        while (!q.empty()) {
            int size = q.size();
            for (int i = 0; i < size; ++i) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                auto [r, c] = q.front();
                q.pop();
                for (auto& d : directions) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < ROWS && nc >= 0 &&
                        nc < COLS && matrix[nr][nc] > matrix[r][c]) {
                        if (--indegree[nr][nc] == 0) {
                            q.push({nr, nc});
                        }
                    }
                }
            }
            LIS++;
        }
        return LIS;
    }
};
}

using Solution = method1::Solution;
