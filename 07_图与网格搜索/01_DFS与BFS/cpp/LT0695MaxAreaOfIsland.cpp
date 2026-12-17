// LeetCode 695 · 岛屿的最大面积 / Max Area of Island · Medium
// 配套笔记  ../LT_0695_图与网格搜索_岛屿的最大面积.md
// 每个连通块还要累计面积。
// 手算样例 2（参数列表 → 参考结果）  [[[0,0,0,0,0,0,0,0]]] → 0
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #235
// https://leetcode.cn/problems/max-area-of-island/
// DFS、广度优先搜索、并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0695.Max%20Area%20of%20Island/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 岛屿面积是四连通陆地格数，求最大。每个格子至多访问一次。 遇到陆地就 DFS，把格子改成 $0$ 并累加四向递归结果。对所有起点取最大。 我们可以遍历每一个格子 $(i, j)$，从每个格子开始进行深度优先搜索，如果搜索到的格子是陆地，就将当前格子标记为已访问，并且继续搜索上、下、左、右四个方向的格子。搜索结束后，计算标记的陆地的数量，即为岛屿的面积。我们找出最大的岛屿面积即为答案。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0695.Max%20Area%20of%20Island/README.md
namespace method1 {
class Solution {
public:
    int maxAreaOfIsland(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        int ans = 0;
        function<int(int, int)> dfs = [&](int i, int j) {
            if (grid[i][j] == 0) {
                return 0;
            }
            int ans = 1;
            grid[i][j] = 0;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    ans += dfs(x, y);
                }
            }
            return ans;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 2. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                ans = max(ans, dfs(i, j));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 广度优先搜索
// An island is a group of connected `1`s. To find the maximum area, we explore each island completely and count how many cells it has. Using Breadth First Search (`bfs`): - Start from a land cell (`1`) - Visit all connected land cells level by level - Count each visited cell as part of the island - Mark cells as `0` to avoid revisiting - Track the largest island size found
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
namespace method2 {
class Solution {
    // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    int directions[4][2] = {{1, 0}, {-1, 0},
                            {0, 1}, {0, -1}};
public:
    int maxAreaOfIsland(vector<vector<int>>& grid) {
        int ROWS = grid.size(), COLS = grid[0].size();
        int area = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 1) {
                    // 2. area 是滚动维护的历史最大值。新候选 bfs(grid, r, c) 不能改进时保留原值。
                    area = max(area, bfs(grid, r, c));
                }
            }
        }

        return area;
    }

    int bfs(vector<vector<int>>& grid, int r, int c) {
        queue<pair<int, int>> q;
        grid[r][c] = 0;
        q.push({r, c});
        int res = 1;

        while (!q.empty()) {
            auto node = q.front();q.pop();
            int row = node.first, col = node.second;
            for (int i = 0; i < 4; i++) {
                int nr = row + directions[i][0];
                int nc = col + directions[i][1];
                if (nr >= 0 && nc >= 0 && nr < grid.size() &&
                    nc < grid[0].size() && grid[nr][nc] == 1) {
                    q.push({nr, nc});
                    grid[nr][nc] = 0;
                    res++;
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 并查集
// Think of each land cell (`1`) as a node in a graph. If two land cells are adjacent (up, down, left, right), they belong to the same island. Using Disjoint Set Union (Union-Find): - Each land cell starts as its own component - When two neighboring land cells are found, we union them - The size of a connected component represents the area of that island - Track the maximum component size This approach is useful when you want …
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
namespace method3 {
class DSU {
    vector<int> Parent, Size;
public:
    DSU(int n) {
        Parent.resize(n + 1);
        Size.resize(n + 1);
        for (int i = 0; i <= n; i++) {
            Parent[i] = i;
            Size[i] = 1;
        }
    }

    int find(int node) {
        if (node != Parent[node]) {
            Parent[node] = find(Parent[node]);
        }
        return Parent[node];
    }

    bool unionBySize(int u, int v) {
        int pu = find(u);
        int pv = find(v);
        if (pu == pv) return false;
        if (Size[pu] >= Size[pv]) {
            Size[pu] += Size[pv];
            Parent[pv] = pu;
        } else {
            Size[pv] += Size[pu];
            Parent[pu] = pv;
        }
        return true;
    }

    int getSize(int node) {
        return Size[find(node)];
    }
};

class Solution {
public:
    int maxAreaOfIsland(vector<vector<int>>& grid) {
        int ROWS = grid.size();
        int COLS = grid[0].size();
        DSU dsu(ROWS * COLS);

        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int directions[4][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int area = 0;

        auto index = [&](int r, int c) {
            return r * COLS + c;
        };

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 1) {
                    for (auto& d : directions) {
                        int nr = r + d[0];
                        int nc = c + d[1];
                        if (nr >= 0 && nc >= 0 && nr < ROWS &&
                            nc < COLS && grid[nr][nc] == 1) {
                            dsu.unionBySize(index(r, c), index(nr, nc));
                        }
                    }
                    // 2. area 是滚动维护的历史最大值。新候选 dsu.getSize(index(r, c)) 不能改进时保留原值。
                    area = max(area, dsu.getSize(index(r, c)));
                }
            }
        }

        return area;
    }
};
}

using Solution = method1::Solution;
