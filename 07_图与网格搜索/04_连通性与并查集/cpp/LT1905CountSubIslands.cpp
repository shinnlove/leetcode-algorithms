// LeetCode 1905 · 统计子岛屿 / Count Sub Islands · Medium
// 配套笔记  ../LT_1905_图与网格搜索_统计子岛屿.md
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1562
// https://leetcode.cn/problems/count-sub-islands/
// DFS、显式栈、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-sub-islands.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(x, y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 对 $grid2$ 的每一座岛，需判断其全部陆地是否也落在 $grid1$ 的陆地上。若对每个格子单独比对而不连通，无法以岛为单位计数。 一次 DFS（或 BFS）即可遍历一座岛，并在遍历中把 $grid2$ 置零以免重复访问；同时用 $grid1$ 对应格是否为陆地把该岛标记为合法或非法。 对整张图扫描，每遇到 $grid2$ 中仍为 $1$ 的格子便启动一次搜索，返回值累加即为子岛屿个数。时间与格数成线性。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 grid1 和 grid2 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
namespace method1 {
class Solution {
public:
    int countSubIslands(vector<vector<int>>& grid1, vector<vector<int>>& grid2) {
        int m = grid1.size(), n = grid1[0].size();
        int ans = 0;
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        function<int(int, int)> dfs = [&](int i, int j) {
            int ok = grid1[i][j];
            grid2[i][j] = 0;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y]) {
                    ok &= dfs(x, y);
                }
            }
            return ok;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid2[i][j]) {
                    ans += dfs(i, j);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 显式栈
// $grid2$ 的一座岛是子岛屿，当且仅当其中每个陆地格在 $grid1$ 里也是陆地。格子若不按连通块归并，就无法按岛计数。 从一块陆地递归走向下一个邻居时，一条 $1000$ 格的蛇形岛就会超出递归上限，而 $m,n≤ 500$ 容得下这条蛇。 判定只要求走完整座岛，把 $grid2$ 置零，并把 $grid1$ 对应格按位与起来。这不依赖递归返回。 因此遇到仍为 $1$ 的格子就压入显式栈。弹出后与上 $grid1$ 的值，再把四个方向上的陆地标零并入栈。每次搜索的结果累加，就是子岛屿个数。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 grid1 和 grid2 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
namespace method2 {
class Solution {
public:
    int countSubIslands(vector<vector<int>>& grid1, vector<vector<int>>& grid2) {
        int m = grid1.size(), n = grid1[0].size();
        int ans = 0;
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (!grid2[i][j]) {
                    continue;
                }
                int ok = 1;
                vector<pair<int, int>> stk{{i, j}};
                grid2[i][j] = 0;
                while (!stk.empty()) {
                    auto [a, b] = stk.back();
                    stk.pop_back();
                    ok &= grid1[a][b];
                    for (int k = 0; k < 4; ++k) {
                        int x = a + dirs[k], y = b + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y]) {
                            grid2[x][y] = 0;
                            stk.emplace_back(x, y);
                        }
                    }
                }
                // 2. 本轮对 ans 的贡献是 ok。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += ok;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 广度优先搜索
// Similar to DFS, we can use BFS to explore islands in `grid2`. Starting from any unvisited land cell, we use a queue to visit all connected land cells level by level. During the traversal, we check if each cell also exists as land in `grid1`. If any cell fails this check, the island is not a sub-island, but we continue exploring to mark all cells as visited.
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-sub-islands.md
namespace method3 {
class Solution {
    vector<vector<bool>> visit;
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    vector<int> directions = {1, 0, -1, 0, 1};

public:
    int countSubIslands(vector<vector<int>>& grid1, vector<vector<int>>& grid2) {
        int ROWS = grid1.size(), COLS = grid1[0].size();
        visit.assign(ROWS, vector<bool>(COLS, false));
        int count = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid2[r][c] == 1 && !visit[r][c]) {
                    if (bfs(r, c, grid1, grid2)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

private:
    bool bfs(int r, int c, vector<vector<int>>& grid1, vector<vector<int>>& grid2) {
        queue<pair<int, int>> q;
        q.push({r, c});
        visit[r][c] = true;
        bool res = true;

        while (!q.empty()) {
            auto [cr, cc] = q.front(); q.pop();

            if (grid1[cr][cc] == 0) res = false;

            for (int i = 0; i < 4; i++) {
                int nr = cr + directions[i], nc = cc + directions[i + 1];
                if (nr >= 0 && nr < grid1.size() && nc >= 0 && nc < grid1[0].size() &&
                    grid2[nr][nc] == 1 && !visit[nr][nc]) {
                    visit[nr][nc] = true;
                    q.push({nr, nc});
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
