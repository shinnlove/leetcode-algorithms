// LeetCode 1559 · 二维网格图中探测环 / Detect Cycles in 2D Grid · Medium
// 配套笔记  ../LT_1559_图与网格搜索_二维网格图中探测环.md
// 手算样例 1（参数列表 → 参考结果）  [[["a","a","a","a"],["a","b","b","a"],["a","b","b","a"],["a","a","a","a"]]] → true
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #884
// https://leetcode.cn/problems/detect-cycles-in-2d-grid/
// BFS、DFS、并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1559.Detect%20Cycles%20in%202D%20Grid/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/detect-cycles-in-2d-grid.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 判断网格中是否存在长度至少为 $4$、字符相同的环。 $m,n$ 不大，一次图搜索即可，但必须排除立刻走回父格造成的假环。 对每个未访问格做广度优先：只走向同字符邻居，并记下父坐标。若邻居已被访问且不是父格，则找到环。同一连通块只搜一次。 我们可以遍历二维网格中的每一个格子，对于每一个格子，如果格子 $grid[i][j]$ 未被访问过，我们就从该格子开始进行广度优先搜索，搜索过程中，我们需要记录每一个格子的父节点，以及上一个格子的坐标，如果下一个格子的值与当前格子的值相同，且不是上一个格子，并且已经被访问过，那么就说明存在环，返回 $true$。遍历完所有格子后，如果没有找到环，返回 $false$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1559.Detect%20Cycles%20in%202D%20Grid/README.md
namespace method1 {
class Solution {
public:
    bool containsCycle(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<bool>> vis(m, vector<bool>(n));
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        const vector<int> dirs = {-1, 0, 1, 0, -1};

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (!vis[i][j]) {
                    queue<array<int, 4>> q;
                    q.push({i, j, -1, -1});
                    // 2. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i][j] = true;

                    while (!q.empty()) {
                        auto p = q.front();
                        q.pop();
                        int x = p[0], y = p[1], px = p[2], py = p[3];

                        for (int k = 0; k < 4; ++k) {
                            int nx = x + dirs[k], ny = y + dirs[k + 1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                                if (grid[nx][ny] != grid[x][y] || (nx == px && ny == py)) {
                                    continue;
                                }
                                if (vis[nx][ny]) {
                                    return true;
                                }
                                q.push({nx, ny, x, y});
                                // 3. 记录已访问的位置 nx, ny。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[nx][ny] = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
};
}

// 解法 2 · DFS
// 广度优先需要显式队列，深度优先用递归栈表达同一父指针判定，代码更短。访问标记与「非父且已访问则为环」的规则不变，只是遍历次序不同。 我们可以遍历二维网格中的每一个格子，对于每一个格子，如果格子 $grid[i][j]$ 未被访问过，我们就从该格子开始进行深度优先搜索，搜索过程中，我们需要记录每一个格子的父节点，以及上一个格子的坐标，如果下一个格子的值与当前格子的值相同，且不是上一个格子，并且已经被访问过，那么就说明存在环，返回 $true$。遍历完所有格子后，如果没有找到环，返回 $false$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1559.Detect%20Cycles%20in%202D%20Grid/README.md
namespace method2 {
class Solution {
public:
    bool containsCycle(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<bool>> vis(m, vector<bool>(n));
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        const vector<int> dirs = {-1, 0, 1, 0, -1};
        auto dfs = [&](this auto&& dfs, int x, int y, int px, int py) -> bool {
            // 2. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
            vis[x][y] = true;
            for (int k = 0; k < 4; ++k) {
                int nx = x + dirs[k], ny = y + dirs[k + 1];
                if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                    if (grid[nx][ny] != grid[x][y] || (nx == px && ny == py)) {
                        continue;
                    }
                    if (vis[nx][ny] || dfs(nx, ny, x, y)) {
                        return true;
                    }
                }
            }
            return false;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (!vis[i][j] && dfs(i, j, -1, -1)) {
                    return true;
                }
            }
        }
        return false;
    }
};
}

// 解法 3 · 并查集
// 时间 O(m * n * α(n)) ~= O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/detect-cycles-in-2d-grid.cpp
namespace method3 {
// Time:  O(m * n * α(n)) ~= O(m * n)
// Space: O(m * n)

class Solution {
public:
    bool containsCycle(vector<vector<char>>& grid) {
        UnionFind union_find(grid.size() * grid[0].size());
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (i && j &&
                    grid[i][j] == grid[i - 1][j] &&
                    grid[i][j] == grid[i][j - 1] &&
                    union_find.find_set(index(grid[0].size(), i - 1, j)) ==
                    union_find.find_set(index(grid[0].size(), i, j - 1))) {
                    return true;
                }
                if (i && grid[i][j] == grid[i - 1][j]) {
                    union_find.union_set(index(grid[0].size(), i - 1, j),
                                         index(grid[0].size(), i, j));
                }
                if (j && grid[i][j] == grid[i][j - 1]) {
                    union_find.union_set(index(grid[0].size(), i, j - 1),
                                         index(grid[0].size(), i, j));
                }
            }
        }
        return false;
    }

private:
    class UnionFind {
        public:
            UnionFind(const int n) : set_(n), count_(n) {
                iota(set_.begin(), set_.end(), 0);
            }

            int find_set(const int x) {
               if (set_[x] != x) {
                   set_[x] = find_set(set_[x]);  // Path compression.
               }
               return set_[x];
            }

            void union_set(const int x, const int y) {
                int x_root = find_set(x), y_root = find_set(y);
                if (x_root != y_root) {
                    set_[min(x_root, y_root)] = max(x_root, y_root);
                    --count_;
                }
            }

            int size() const {
                return count_;
            }

        private:
            vector<int> set_;
            int count_;
    };
    
    int index(int n, int i, int j) {
        return i * n + j;
    }
};
}

using Solution = method1::Solution;
