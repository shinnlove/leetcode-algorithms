// LeetCode 1254 · 统计封闭岛屿的数目 / Number of Closed Islands · Medium
// 配套笔记  ../LT_1254_图与网格搜索_统计封闭岛屿的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,1,1,1,1,1,0],[1,0,0,0,0,1,1,0],[1,0,1,0,1,1,1,0],[1,0,0,0,0,1,0,1],[1,1,1,1,1,1,1,0]]] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #794
// https://leetcode.cn/problems/number-of-closed-islands/
// DFS、并查集、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1254.Number%20of%20Closed%20Islands/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-closed-islands.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(x, y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 封闭岛是不碰边界的陆地连通块。 $m,n ≤ 100$，洪水填充即可。从每块未访陆地 DFS，途中把格子改成水以免重复；若整块都在内部则计数加一。 返回值用与运算汇合「当前格不在边界」与所有邻居的结果。现场修改兼作访问标记。 遍历矩阵，对于每个陆地，我们进行深度优先搜索，找到与其相连的所有陆地，然后判断是否存在边界上的陆地，如果存在，则不是封闭岛屿，否则是封闭岛屿，答案加一。 最后返回答案即可。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1254.Number%20of%20Closed%20Islands/README.md
namespace method1 {
class Solution {
public:
    int closedIsland(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int ans = 0;
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            int res = i > 0 && i < m - 1 && j > 0 && j < n - 1 ? 1 : 0;
            grid[i][j] = 1;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 0) {
                    res &= dfs(x, y);
                }
            }
            return res;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans += grid[i][j] == 0 && dfs(i, j);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 并查集
// DFS 依赖递归栈与现场改图。并查集把相邻陆地连成块，边界格子再与虚拟节点相连；统计根等于自身且未连到虚拟点的陆地即可。迭代合并避免递归，语义仍是「不与边界连通的陆地块」。 我们可以用并查集维护每一块连通的陆地。 遍历矩阵，如果当前位置是在边界上，我们将其与虚拟节点 $m × n$ 连接。如果当前位置是陆地，我们将其与下方和右方的陆地连接。 接着，我们再次遍历矩阵，对于每一块陆地，如果其根节点就是本身，那么答案加一。 最后返回答案即可。
// 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1254.Number%20of%20Closed%20Islands/README.md
namespace method2 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    void unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            if (size[pa] > size[pb]) {
                p[pb] = pa;
                size[pa] += size[pb];
            } else {
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }

    int find(int x) {
        if (p[x] != x) {
            // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int closedIsland(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        UnionFind uf(m * n + 1);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                    uf.unite(i * n + j, m * n);
                }
                if (grid[i][j] == 0) {
                    if (i + 1 < m && grid[i + 1][j] == 0) {
                        uf.unite(i * n + j, (i + 1) * n + j);
                    }
                    if (j + 1 < n && grid[i][j + 1] == 0) {
                        uf.unite(i * n + j, i * n + j + 1);
                    }
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans += grid[i][j] == 0 && uf.find(i * n + j) == i * n + j;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 广度优先搜索
// BFS provides an iterative alternative to `dfs` for exploring islands. Starting from a land cell, we use a queue to visit all connected land cells level by level. While exploring, if any neighbor would take us out of bounds, we know the island is not closed. We track this with a flag and only count the island if it never touched the boundary.
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-closed-islands.md
namespace method3 {
class Solution {
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    int directions[4][2] = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    int ROWS, COLS;
    vector<vector<bool>> visit;

public:
    int closedIsland(vector<vector<int>>& grid) {
        ROWS = grid.size();
        COLS = grid[0].size();
        visit.assign(ROWS, vector<bool>(COLS, false));
        int res = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 0 && !visit[r][c]) {
                    if (bfs(grid, r, c)) res++;
                }
            }
        }
        return res;
    }

private:
    bool bfs(vector<vector<int>>& grid, int r, int c) {
        queue<pair<int, int>> q;
        q.push({r, c});
        visit[r][c] = true;
        bool isClosed = true;

        while (!q.empty()) {
            auto [x, y] = q.front();q.pop();
            for (auto& d : directions) {
                int nx = x + d[0], ny = y + d[1];
                if (nx < 0 || ny < 0 || nx >= ROWS || ny >= COLS) {
                    isClosed = false;
                    continue;
                }
                if (grid[nx][ny] == 1 || visit[nx][ny]) continue;
                visit[nx][ny] = true;
                q.push({nx, ny});
            }
        }
        return isClosed;
    }
};
}

using Solution = method1::Solution;
