// LeetCode 1219 · 黄金矿工 / Path with Maximum Gold · Medium
// 配套笔记  ../LT_1219_回溯_黄金矿工.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,6,0],[5,8,7],[0,9,0]]] → 24
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1384
// https://leetcode.cn/problems/path-with-maximum-gold/
// DFS、回溯 (BFS)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1219.Path%20with%20Maximum%20Gold/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-gold.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(i - 1, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 网格至多 $15× 15$，含金格子不超过 $25$，穷举所有不重复路径可行。路径不能回头，且须从任意含金格出发取最大和。 DFS 进入格子时把金币置零表示占用，向四邻递归并累加，回溯时恢复。从每个格子启动一次，取全局最大。现场修改兼作访问标记，避免额外集合。
// 时间复杂度 O(mn 3^k)，空间复杂度 O(mn)。其中 k 是每条路径的最大长度。由于每个格子最多只能被访问一次，因此时间复杂度不会超过 O(mn 3^k)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1219.Path%20with%20Maximum%20Gold/README.md
namespace method1 {
class Solution {
public:
    int getMaximumGold(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        function<int(int, int)> dfs = [&](int i, int j) {
            if (i < 0 || i >= m || j < 0 || j >= n || !grid[i][j]) {
                return 0;
            }
            int v = grid[i][j];
            grid[i][j] = 0;
            int ans = v + max({dfs(i - 1, j), dfs(i + 1, j), dfs(i, j - 1), dfs(i, j + 1)});
            grid[i][j] = v;
            return ans;
        };
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                ans = max(ans, dfs(i, j));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 回溯 (BFS)
// We can also solve this problem using BFS with bitmask state tracking. Each cell containing gold is assigned a unique index, and we use a bitmask to track which cells have been visited along the current path. This allows us to explore all possible paths level by level while ensuring we do not revisit any cell within the same path.
// 时间: O(N * 3 ^ N) 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-gold.md
namespace method2 {
class Solution {
public:
    int getMaximumGold(vector<vector<int>>& grid) {
        int ROWS = grid.size(), COLS = grid[0].size();
        vector<vector<int>> index(ROWS, vector<int>(COLS, 0));
        int idx = 0;
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int directions[] = {1, 0, -1, 0, 1};

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] != 0) {
                    index[r][c] = idx++;
                }
            }
        }

        int res = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] > 0) {
                    queue<tuple<int, int, int, int>> q;
                    q.push({r, c, grid[r][c], 1 << index[r][c]});

                    while (!q.empty()) {
                        // 2. 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                        auto [row, col, gold, mask] = q.front();q.pop();
                        res = max(res, gold);
                        for (int i = 0; i < 4; i++) {
                            int nr = row + directions[i], nc = col + directions[i + 1];
                            if (nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS && grid[nr][nc] > 0) {
                                int newIdx = index[nr][nc];
                                if ((mask & (1 << newIdx)) == 0) {
                                    q.push({nr, nc, gold + grid[nr][nc], mask | (1 << newIdx)});
                                }
                            }
                        }
                    }
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 回溯
// 时间 O(m^2 * n^2)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/path-with-maximum-gold.cpp
namespace method3 {
// Time:  O(m^2 * n^2)
// Space: O(m * n)

class Solution {
public:
    int getMaximumGold(vector<vector<int>>& grid) {
        int result = 0;
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (grid[i][j]) {
                    // 1. result 是滚动维护的历史最大值。新候选 backtracking(&grid, i, j) 不能改进时保留原值。
                    result = max(result, backtracking(&grid, i, j));
                }
            }
        }
        return result;
    }

private:
    int backtracking(vector<vector<int>> *grid, int i, int j) {
        static const vector<pair<int, int>> directions{{0, 1}, {1, 0},
                                                       {0, -1}, {-1, 0}};
        int result = 0;
        (*grid)[i][j] *= -1;
        for (const auto& [dx, dy] : directions) {
            int ni = i + dx;
            int nj = j + dy;
            if (!(0 <= ni && ni < grid->size() &&
                  0 <= nj && nj < (*grid)[0].size() &&
                  (*grid)[ni][nj] > 0)) {
                continue;
            }
            // 2. result 是滚动维护的历史最大值。新候选 backtracking(grid, ni, nj) 不能改进时保留原值。
            result = max(result, backtracking(grid, ni, nj));
        }
        (*grid)[i][j] *= -1;
        return (*grid)[i][j] + result;
    }
};
}

using Solution = method1::Solution;
