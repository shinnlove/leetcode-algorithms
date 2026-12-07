// LeetCode 200 · 岛屿数量 / Number of Islands · Medium
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #2
// https://leetcode.cn/problems/number-of-islands/
// BFS、DFS、并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0200.Number%20of%20Islands/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 方法一用递归按连通分量抹掉陆地。细长岛屿的调用深度等于陆地格数。同一四连通定义下，也可以用队列按层扩展邻接陆地，同样一次抹掉一座岛。 扫描顺序与方法一相同，空间仍由队列规模决定。 我们也可以使用广度优先搜索（BFS）来遍历每个岛屿。遍历网格中的每个单元格 $(i, j)$，如果该单元格的值为 '1'，则说明我们找到了一个新的岛屿。我们可以从该单元格开始进行 BFS，将与之相连的所有陆地单元格的值都标记为 '0'，以避免重复计数。每次找到一个新的岛屿时，我们将岛屿数量加 1。 BFS 的具体过程如下： 1. 将起始单元格 $(i, j)$ 入队，并将其值标记为 '0'。 2. 当队列不为空时，执行以下操作： - 出队一个单元格 $p$。 - 遍历 $p$ 的四个相邻单元格 $(x, y)$，如果 $(x, y)$ 在网格范围内且值为 '1'，则将其入队并将其值标记为 '0'。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0200.Number%20of%20Islands/README.md
namespace method1 {
class Solution {
public:
    int numIslands(vector<vector<char>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        int ans = 0;
        int dirs[5] = {-1, 0, 1, 0, -1};
        auto bfs = [&](int i, int j) -> void {
            grid[i][j] = '0';
            queue<pair<int, int>> q;
            q.push({i, j});
            while (!q.empty()) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                auto [a, b] = q.front();
                q.pop();
                for (int k = 0; k < 4; ++k) {
                    int x = a + dirs[k];
                    int y = b + dirs[k + 1];
                    if (x >= 0 && x < grid.size() && y >= 0 && y < grid[0].size() && grid[x][y] == '1') {
                        q.push({x, y});
                        grid[x][y] = '0';
                    }
                }
            }
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == '1') {
                    bfs(i, j);
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 若将网格中每个值为 $1$ 的格子单独计为一座岛，则四连通的陆地会被重复计数。 $m,n ≤ 300$，整图遍历可行，但须在同一次搜索中把同一连通块全部消掉。 注意到上下左右相邻的陆地构成一个连通分量，从任一尚未访问的陆地出发即可覆盖整座岛。为此扫描每个格子，遇到 $1$ 便启动 DFS，沿途把陆地改写为 $0$，每启动一次搜索将答案加一。 我们可以使用深度优先搜索（DFS）来遍历每个岛屿。遍历网格中的每个单元格 $(i, j)$，如果该单元格的值为 '1'，则说明我们找到了一个新的岛屿。我们可以从该单元格开始进行 DFS，将与之相连的所有陆地单元格的值都标记为 '0'，以避免重复计数。每次找到一个新的岛屿时，我们将岛屿数量加 1。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0200.Number%20of%20Islands/README.md
namespace method2 {
class Solution {
public:
    int numIslands(vector<vector<char>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        int ans = 0;
        int dirs[5] = {-1, 0, 1, 0, -1};
        auto dfs = [&](this auto&& dfs, int i, int j) -> void {
            grid[i][j] = '0';
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < grid.size() && y >= 0 && y < grid[0].size() && grid[x][y] == '1') {
                    dfs(x, y);
                }
            }
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == '1') {
                    dfs(i, j);
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · 并查集
// 若希望把“相邻即同一座岛”显式建成集合，则可将每块陆地视作并查集结点，与四邻中的陆地合并。 扫描结束后，岛屿数等于连通分量个数。合并与查询均可在近似线性时间内完成，空间仍为网格规模。 我们可以使用并查集（Union-Find）来解决这个问题。遍历网格中的每个单元格 $(i, j)$，如果该单元格的值为 '1'，则将其与相邻的陆地单元格进行合并。最后，我们统计并查集中不同根节点的数量，即为岛屿的数量。
// 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0200.Number%20of%20Islands/README.md
namespace method3 {
class Solution {
public:
    int numIslands(vector<vector<char>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        vector<int> p(m * n);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find = [&](int x) -> int {
            if (p[x] != x) {
                p[x] = find(p[x]);
            }
            return p[x];
        };
        int dirs[3] = {1, 0, 1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == '1') {
                    for (int k = 0; k < 2; ++k) {
                        int x = i + dirs[k];
                        int y = j + dirs[k + 1];
                        if (x < m && y < n && grid[x][y] == '1') {
                            p[find(x * n + y)] = find(i * n + j);
                        }
                    }
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans += grid[i][j] == '1' && i * n + j == find(i * n + j);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
