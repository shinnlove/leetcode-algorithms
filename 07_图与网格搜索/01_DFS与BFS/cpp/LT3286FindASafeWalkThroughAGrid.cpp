// LeetCode 3286 · 穿越网格图的安全路径 / Find a Safe Walk Through a Grid · Medium
// 配套笔记  ../LT_3286_图与网格搜索_穿越网格图的安全路径.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]],1] → true
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1236
// https://leetcode.cn/problems/find-a-safe-walk-through-a-grid/
// BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3286.Find%20a%20Safe%20Walk%20Through%20a%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 格子 $1$ 消耗 $1$ 点生命，需以剩余生命为正走到终点。 $m,n≤ 50$，普通 BFS 只记到达与否不够，因为更少消耗的路径可能后到。 $dist[i][j]$ 为到达该格的最小消耗，松弛成功则入队。边权为 $0/1$，队列 BFS 仍正确。终点消耗小于 $health$ 则可行。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩形的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3286.Find%20a%20Safe%20Walk%20Through%20a%20Grid/README.md
namespace method1 {
class Solution {
public:
    bool findSafeWalk(vector<vector<int>>& grid, int health) {
        int m = grid.size();
        int n = grid[0].size();
        vector<vector<int>> dist(m, vector<int>(n, INT_MAX));
        dist[0][0] = grid[0][0];
        queue<pair<int, int>> q;
        q.emplace(0, 0);
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto [x, y] = q.front();
            q.pop();
            for (int i = 0; i < 4; ++i) {
                int nx = x + dirs[i];
                int ny = y + dirs[i + 1];
                if (nx >= 0 && nx < m && ny >= 0 && ny < n && dist[nx][ny] > dist[x][y] + grid[nx][ny]) {
                    dist[nx][ny] = dist[x][y] + grid[nx][ny];
                    q.emplace(nx, ny);
                }
            }
        }
        return dist[m - 1][n - 1] < health;
    }
};
}

// 解法 2 · 广度优先搜索、哈希集合
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-a-safe-walk-through-a-grid.cpp
namespace method2 {
// Time:  O(m * n)
// Space: O(m * n)

// 0-1 bfs, deque
class Solution {
public:
    bool findSafeWalk(vector<vector<int>>& grid, int health) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions = {{0, 1}, {0, -1},
                                                          {1, 0}, {-1, 0}};
        const pair<int, int> b = {0, 0}, t = {size(grid) - 1, size(grid[0]) - 1};
        if (!(0 + grid[0][0] < health)) {
            return false;
        }
        deque<pair<pair<int, int>, int>> dq = {{b, grid[0][0]}};
        unordered_set<int> lookup;
        while (!empty(dq)) {
            const auto [b, d] = dq.front(); dq.pop_front();
            if (b == t) {
                return true;
            }
            if (lookup.count(b.first * size(grid[0]) + b.second)) {
                continue;
            }
            lookup.emplace(b.first * size(grid[0]) + b.second);
            for (const auto& [dr, dc] : directions) {
                const auto& nb = make_pair(b.first + dr, b.second + dc);
                if (!(0 <= nb.first && nb.first < size(grid) &&
                      0 <= nb.second && nb.second < size(grid[0]) &&
                      !lookup.count(nb.first * size(grid[0]) + nb.second))) {
                    continue;
                }
                if (!grid[nb.first][nb.second]) {
                    dq.emplace_front(nb, d);
                } else if (d + 1 < health) {
                    dq.emplace_back(nb, d + 1);
                }
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
