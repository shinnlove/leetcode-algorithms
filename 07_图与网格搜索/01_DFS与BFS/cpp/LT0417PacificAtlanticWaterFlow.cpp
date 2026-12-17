// LeetCode 417 · 太平洋大西洋水流问题 / Pacific Atlantic Water Flow · Medium
// 配套笔记  ../LT_0417_图与网格搜索_太平洋大西洋水流问题.md
// 从两片海岸反向走向不低的格子，取两次可达集合的交集。
// 手算样例 2（参数列表 → 参考结果）  [[[1]]] → [[0,0]]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #240
// https://leetcode.cn/problems/pacific-atlantic-water-flow/
// BFS、深度优先搜索、枚举所有候选 (回溯) (Time Limit Exceeded)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0417.Pacific%20Atlantic%20Water%20Flow/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 从每个格子沿下降路径流向海洋，同一格子会被反复搜索。 $m,n≤ 200$，正向搜索重复过多。 水往低处流的逆过程，是从海洋向「高度不低于当前」的格子爬。从太平洋、大西洋的边界分别 BFS，两份访问集合的交即为答案。 逆流时邻格高度需 $≥$ 当前高度；从边界出发保证到达的格子一定能流回对应海洋。 我们可以从太平洋和大西洋的边界出发，分别进行广度优先搜索（BFS），找到所有能够流向太平洋和大西洋的单元格。最后，我们取两个结果的交集，即为既能流向太平洋又能流向大西洋的单元格。 具体地，我们定义一个队列 $q_1$ 来存储所有与太平洋相邻的单元格，并定义一个布尔矩阵 $vis_1$ 来记录哪些单元格能够流向太平洋。类似地，我们定义队列 $q_2$ 和布尔矩阵 $vis_2$ 来处理大西洋。初始时，我们将所有与太平洋相邻的单元格加入队列 $q_1$，并将它们在 $vis_1$ 中标记为已访问。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0417.Pacific%20Atlantic%20Water%20Flow/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> pacificAtlantic(vector<vector<int>>& heights) {
        int m = heights.size(), n = heights[0].size();
        vector<vector<bool>> vis1(m, vector<bool>(n, false)), vis2(m, vector<bool>(n, false));
        queue<pair<int, int>> q1, q2;
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> dirs = {-1, 0, 1, 0, -1};

        for (int i = 0; i < m; ++i) {
            q1.emplace(i, 0);
            vis1[i][0] = true;
            q2.emplace(i, n - 1);
            vis2[i][n - 1] = true;
        }
        for (int j = 0; j < n; ++j) {
            q1.emplace(0, j);
            vis1[0][j] = true;
            q2.emplace(m - 1, j);
            vis2[m - 1][j] = true;
        }

        auto bfs = [&](queue<pair<int, int>>& q, vector<vector<bool>>& vis) {
            while (!q.empty()) {
                auto [x, y] = q.front();
                q.pop();
                for (int k = 0; k < 4; ++k) {
                    int nx = x + dirs[k], ny = y + dirs[k + 1];
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n
                        && !vis[nx][ny]
                        && heights[nx][ny] >= heights[x][y]) {
                        // 2. 记录已访问的位置 nx, ny。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[nx][ny] = true;
                        q.emplace(nx, ny);
                    }
                }
            }
        };

        bfs(q1, vis1);
        bfs(q2, vis2);

        vector<vector<int>> ans;
        for (int i = 0; i < m; ++i)
            for (int j = 0; j < n; ++j)
                if (vis1[i][j] && vis2[i][j])
                    ans.push_back({i, j});
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索
// 以 dfs(0, c, pac, heights) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Instead of starting DFS from every cell (slow), we reverse the thinking: A cell can reach an ocean if water can flow from that cell to the ocean (downhill/flat). Reverse it: start from the ocean borders and move uphill/flat (to neighbors with height >= current). If you can climb from the ocean to a cell, then that cell can flow down to that ocean. So we do 2 DFS runs: - From all Pacific border cells (top row + left column) …
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
namespace method2 {
class Solution {
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    vector<pair<int, int>> directions = {{1, 0}, {-1, 0},
                                         {0, 1}, {0, -1}};
public:
    vector<vector<int>> pacificAtlantic(vector<vector<int>>& heights) {
        int ROWS = heights.size(), COLS = heights[0].size();
        vector<vector<bool>> pac(ROWS, vector<bool>(COLS, false));
        vector<vector<bool>> atl(ROWS, vector<bool>(COLS, false));

        for (int c = 0; c < COLS; ++c) {
            dfs(0, c, pac, heights);
            dfs(ROWS - 1, c, atl, heights);
        }
        for (int r = 0; r < ROWS; ++r) {
            dfs(r, 0, pac, heights);
            dfs(r, COLS - 1, atl, heights);
        }

        vector<vector<int>> res;
        for (int r = 0; r < ROWS; ++r) {
            for (int c = 0; c < COLS; ++c) {
                if (pac[r][c] && atl[r][c]) {
                    res.push_back({r, c});
                }
            }
        }
        return res;
    }

private:
    void dfs(int r, int c, vector<vector<bool>>& ocean, vector<vector<int>>& heights) {
        ocean[r][c] = true;
        for (auto [dr, dc] : directions) {
            int nr = r + dr, nc = c + dc;
            if (nr >= 0 && nr < heights.size() &&
                nc >= 0 && nc < heights[0].size() &&
                !ocean[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                dfs(nr, nc, ocean, heights);
            }
        }
    }
};
}

// 解法 3 · 枚举所有候选 (回溯) (Time Limit Exceeded)
// 以 dfs(heights, r, c, INT_MAX) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// For each cell, we try to see where water can flow if it starts there. Rule: water can flow from a cell to a neighbor only if the neighbor’s height is <= current height (downhill or flat). So for every (r, c): - Run DFS exploring all paths that keep going to same or lower heights. - If during DFS we ever step out of the grid: - Out of top/left boundary ⇒ it can reach the Pacific. - Out of bottom/right boundary ⇒ it can reach…
// 时间: O(m * n * 4 ^ {m * n}) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
namespace method3 {
class Solution {
public:
    int ROWS, COLS;
    bool pacific, atlantic;
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    vector<vector<int>> directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    vector<vector<int>> pacificAtlantic(vector<vector<int>>& heights) {
        ROWS = heights.size();
        COLS = heights[0].size();
        vector<vector<int>> res;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                pacific = false;
                atlantic = false;
                dfs(heights, r, c, INT_MAX);
                if (pacific && atlantic) {
                    res.push_back({r, c});
                }
            }
        }

        return res;
    }

    void dfs(vector<vector<int>>& heights, int r, int c, int prevVal) {
        if (r < 0 || c < 0) {
            pacific = true;
            return;
        }
        if (r >= ROWS || c >= COLS) {
            atlantic = true;
            return;
        }
        if (heights[r][c] > prevVal) {
            return;
        }

        int tmp = heights[r][c];
        heights[r][c] = INT_MAX;
        for (auto& dir : directions) {
            dfs(heights, r + dir[0], c + dir[1], tmp);
            if (pacific && atlantic) {
                break;
            }
        }
        heights[r][c] = tmp;
    }
};
}

using Solution = method1::Solution;
