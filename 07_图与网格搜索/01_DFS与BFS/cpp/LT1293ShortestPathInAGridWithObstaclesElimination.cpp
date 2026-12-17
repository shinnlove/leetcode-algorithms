// LeetCode 1293 · 网格中的最短路径 / Shortest Path in a Grid with Obstacles Elimination · Hard
// 配套笔记  ../LT_1293_图与网格搜索_网格中的最短路径.md
// 状态还要记录剩余消障碍额度，单纯坐标去重不够。
// 手算样例 1（参数列表 → 参考结果）  [[[0,0,0],[1,1,0],[0,0,0],[0,1,1],[0,0,0]],1] → 6
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #352
// https://leetcode.cn/problems/shortest-path-in-a-grid-with-obstacles-elimination/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1293.Shortest%20Path%20in%20a%20Grid%20with%20Obstacles%20Elimination/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 携带剩余额度的网格 BFS
// 网格最短路但可消除至多 $k$ 个障碍。 $m,n ≤ 40$，状态需带剩余消除次数。普通 BFS 的层数即步数；若 $k$ 已足够走曼哈顿捷径则直接返回。 队列存 $(i,j,\text{剩余}k)$，空格沿用 $k$，障碍则 $k-1$。同一格子不同剩余次数视为不同状态。BFS 保证首次到达终点为最短。
// m×n 网格和 k 次消除额度最多产生 mn(k+1) 个状态。时间与辅助空间均可用 O(mn(k+1)) 作上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1293.Shortest%20Path%20in%20a%20Grid%20with%20Obstacles%20Elimination/README.md
namespace method1 {
class Solution {
public:
    int shortestPath(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        if (k >= m + n - 3) return m + n - 2;
        queue<vector<int>> q;
        q.push({0, 0, k});
        vector<vector<vector<bool>>> vis(m, vector<vector<bool>>(n, vector<bool>(k + 1)));
        // 1. 记录已访问的位置 0, 0, k。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0][0][k] = true;
        int ans = 0;
        // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> dirs = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            ++ans;
            // 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int i = q.size(); i > 0; --i) {
                auto p = q.front();
                k = p[2];
                q.pop();
                for (int j = 0; j < 4; ++j) {
                    int x = p[0] + dirs[j], y = p[1] + dirs[j + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        if (x == m - 1 && y == n - 1) return ans;
                        if (grid[x][y] == 0 && !vis[x][y][k]) {
                            q.push({x, y, k});
                            vis[x][y][k] = true;
                        } else if (grid[x][y] == 1 && k > 0 && !vis[x][y][k - 1]) {
                            q.push({x, y, k - 1});
                            vis[x][y][k - 1] = true;
                        }
                    }
                }
            }
        }
        return -1;
    }
};
}

// 解法 2 · 哈希计数与位运算
// 时间 O(m * n * k)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-in-a-grid-with-obstacles-elimination.cpp
namespace method2 {
// Time:  O(m * n * k)
// Space: O(m * n)

// A* Search Algorithm without heap
class Solution {
public:
    int shortestPath(vector<vector<int>>& grid, int k) {
        pair<int, int> b = {0, 0};
        pair<int, int> t = {grid.size() - 1, grid[0].size() - 1}; 
        return a_star(grid, b, t, k);
    }

private:
    int a_star(const vector<vector<int>>& grid,
               const pair<int, int>& b,
               const pair<int, int>& t,
               int k) {

        int f = g(b, t), dh = 2;
        vector<pair<pair<int, int>, int>> closer{{b, k}}, detour;
        unordered_map<int, int> lookup;
        while (!closer.empty() || !detour.empty()) {
            if (closer.empty()) {
                f += dh;
                swap(closer, detour);
            }
            const auto [b, k] = closer.back(); closer.pop_back();
            if (b == t) {
                return f;
            }
            if (lookup.count(b.first * grid[0].size() + b.second) &&
                lookup[b.first * grid[0].size() + b.second] >= k) {
                continue;
            }
            lookup[b.first * grid[0].size() + b.second] = k;
            for (const auto& [dx, dy] : directions) {
                pair<int, int> nb = {b.first + dx, b.second + dy};
                if (!(0 <= nb.first && nb.first < grid.size() &&
                      0 <= nb.second && nb.second < grid[0].size() &&
                      (grid[nb.first][nb.second] == 0 || k > 0) &&
                      (!lookup.count(nb.first * grid[0].size() + nb.second) ||
                       lookup[nb.first * grid[0].size() + nb.second] < k))) {
                    continue;
                }
                if (dot({dx, dy}, {t.first - b.first, t.second - b.second}) > 0) {
                    closer.emplace_back(nb, k - int(grid[nb.first][nb.second] != 0));
                } else {
                    detour.emplace_back(nb, k - int(grid[nb.first][nb.second] != 0));
                }
            }
        }
        return -1;
    }
    
    inline int g(const pair<int, int>& a,
                 const pair<int, int>& b) {
        return abs(a.first - b.first) + abs(a.second - b.second);
    }
    
    inline int dot(const pair<int, int>& a,
                   const pair<int, int>& b) {
        return a.first * b.first + a.second * b.second;
    }
    
    static const vector<pair<int, int>> directions;
};

// 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
const vector<pair<int, int>> Solution::directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
}

using Solution = method1::Solution;
