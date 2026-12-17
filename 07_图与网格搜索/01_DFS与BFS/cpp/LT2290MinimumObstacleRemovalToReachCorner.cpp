// LeetCode 2290 · 到达角落需要移除障碍物的最小数目 / Minimum Obstacle Removal to Reach Corner · Hard
// 配套笔记  ../LT_2290_图与网格搜索_到达角落需要移除障碍物的最小数目.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1,1],[1,1,0],[1,1,0]]] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1314
// https://leetcode.cn/problems/minimum-obstacle-removal-to-reach-corner/
// 双端队列 BFS、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2290.Minimum%20Obstacle%20Removal%20to%20Reach%20Corner/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2290.%20Minimum%20Obstacle%20Removal%20to%20Reach%20Corner
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双端队列 BFS
// 从左上走到右下，进入障碍格算一次移除，求最少移除次数。 $mn ≤ 10^5$，不能按障碍子集搜索。空地边权为 $0$、障碍边权为 $1$，这是 $0$-$1$ 最短路，可用双端队列 BFS。 走到空地时把新点放队首（代价不变），走到障碍时放队尾（代价加一）。首次到达终点即为最少移除。格子至多入队常数次。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2290.Minimum%20Obstacle%20Removal%20to%20Reach%20Corner/README.md
namespace method1 {
class Solution {
public:
    int minimumObstacles(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        deque<tuple<int, int, int>> q{{0, 0, 0}};
        bool vis[m][n];
        memset(vis, 0, sizeof vis);
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (1) {
            auto [i, j, k] = q.front();
            q.pop_front();
            if (i == m - 1 && j == n - 1) {
                return k;
            }
            if (vis[i][j]) {
                continue;
            }
            // 2. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i][j] = true;
            for (int h = 0; h < 4; ++h) {
                int x = i + dirs[h], y = j + dirs[h + 1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    if (grid[x][y] == 0) {
                        q.push_front({x, y, k});
                    } else {
                        q.push_back({x, y, k + 1});
                    }
                }
            }
        }
    }
};
}

// 解法 2 · 堆
// 时间 O(mnlog mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2290.%20Minimum%20Obstacle%20Removal%20to%20Reach%20Corner
namespace method2 {
class Solution {
 public:
  int minimumObstacles(vector<vector<int>>& grid) {
    const int m = grid.size();
    const int n = grid[0].size();
    constexpr int kDirs[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    using T = tuple<int, int, int>;  // (d, i, j)
    // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<T, vector<T>, greater<>> minHeap;
    vector<vector<int>> dist(m, vector<int>(n, INT_MAX));

    minHeap.emplace(grid[0][0], 0, 0);
    dist[0][0] = grid[0][0];

    while (!minHeap.empty()) {
      const auto [d, i, j] = minHeap.top();
      minHeap.pop();
      if (i == m - 1 && j == n - 1)
        return d;
      for (const auto& [dx, dy] : kDirs) {
        const int x = i + dx;
        const int y = j + dy;
        if (x < 0 || x == m || y < 0 || y == n)
          continue;
        const int newDist = d + grid[i][j];
        if (newDist < dist[x][y]) {
          dist[x][y] = newDist;
          minHeap.emplace(newDist, x, y);
        }
      }
    }

    return dist[m - 1][n - 1];
  }
};
}

// 解法 3 · 哈希集合
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-obstacle-removal-to-reach-corner.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(m * n)

// A* Search Algorithm without heap
class Solution {
public:
    int minimumObstacles(vector<vector<int>>& grid) {
        const pair<int, int> b = {0, 0}, t = {grid.size() - 1, grid[0].size() - 1}; 
        return a_star(grid, b, t);
    }

private:
    int a_star(const vector<vector<int>>& grid,
               const pair<int, int>& b,
               const pair<int, int>& t) {

        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions = {{0, 1}, {0, -1},
                                                          {1, 0}, {-1, 0}};
        int f = 0, dh = 1;
        vector<pair<int, int>> closer = {b}, detour;
        unordered_set<int> lookup;
        while (!closer.empty() || !detour.empty()) {
            if (closer.empty()) {
                f += dh;
                swap(closer, detour);
            }
            const auto b = closer.back(); closer.pop_back();
            if (lookup.count(b.first * size(grid[0]) + b.second)) {
                continue;
            }
            lookup.emplace(b.first * size(grid[0]) + b.second);
            if (b == t) {
                return f;
            }
            for (const auto& [dr, dc] : directions) {
                const pair<int, int>& nb = {b.first + dr, b.second + dc};
                if (!(0 <= nb.first && nb.first < grid.size() &&
                      0 <= nb.second && nb.second < grid[0].size() &&
                      !lookup.count(nb.first * size(grid[0]) + nb.second))) {
                    continue;
                }
                if (!grid[nb.first][nb.second]) {
                    closer.emplace_back(nb);
                } else {
                    detour.emplace_back(nb);
                }
            }
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
