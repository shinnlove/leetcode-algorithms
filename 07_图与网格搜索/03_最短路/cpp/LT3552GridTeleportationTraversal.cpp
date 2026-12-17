// LeetCode 3552 · 网格传送门旅游 / Grid Teleportation Traversal · Medium
// 配套笔记  ../LT_3552_图与网格搜索_网格传送门旅游.md
// 手算样例 1（参数列表 → 参考结果）  [["A..",".A.","..."]] → 2
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1416
// https://leetcode.cn/problems/grid-teleportation-traversal/
// 0-1 BFS、堆、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3552.Grid%20Teleportation%20Traversal/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3552.%20Grid%20Teleportation%20Traversal
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 0-1 BFS
// 普通四向移动代价为 $1$，同字母传送代价为 $0$，且墙不可入。这是边权仅含 $0$、 $1$ 的最短路，0-1 BFS 优于通用 Dijkstra。 传送门按字母建表，第一次走到某字母时把该字母全部出口从队头扩展并把该字母从表中删除，避免重复传送。队尾放普通一步，队头放零代价传送。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3552.Grid%20Teleportation%20Traversal/README.md
namespace method1 {
class Solution {
public:
    int minMoves(vector<string>& matrix) {
        int m = matrix.size(), n = matrix[0].size();
        unordered_map<char, vector<pair<int, int>>> g;
        for (int i = 0; i < m; ++i)
            for (int j = 0; j < n; ++j) {
                char c = matrix[i][j];
                if (isalpha(c)) g[c].push_back({i, j});
            }
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        int INF = numeric_limits<int>::max() / 2;
        vector<vector<int>> dist(m, vector<int>(n, INF));
        dist[0][0] = 0;
        deque<pair<int, int>> q;
        q.push_back({0, 0});
        while (!q.empty()) {
            auto [i, j] = q.front();
            q.pop_front();
            int d = dist[i][j];
            if (i == m - 1 && j == n - 1) return d;
            char c = matrix[i][j];
            if (g.count(c)) {
                for (auto [x, y] : g[c])
                    if (d < dist[x][y]) {
                        dist[x][y] = d;
                        q.push_front({x, y});
                    }
                g.erase(c);
            }
            for (int idx = 0; idx < 4; ++idx) {
                int x = i + dirs[idx], y = j + dirs[idx + 1];
                if (0 <= x && x < m && 0 <= y && y < n && matrix[x][y] != '#' && d + 1 < dist[x][y]) {
                    dist[x][y] = d + 1;
                    q.push_back({x, y});
                }
            }
        }
        return -1;
    }
};
}

// 解法 2 · 堆、哈希集合
// 时间 O(mnlog mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3552.%20Grid%20Teleportation%20Traversal
namespace method2 {
class Solution {
 public:
  // Similar to 3341. Find Minimum Time to Reach Last Room I
  int minMoves(vector<string>& matrix) {
    if (matrix.back().back() == '#')
      return -1;

    vector<vector<pair<int, int>>> teleportPositions(26);

    for (int i = 0; i < matrix.size(); ++i)
      for (int j = 0; j < matrix[0].size(); ++j)
        if (matrix[i][j] != '.' && matrix[i][j] != '#')
          teleportPositions[matrix[i][j] - 'A'].emplace_back(i, j);

    return dijkstra(matrix, teleportPositions, {0, 0},
                    {matrix.size() - 1, matrix[0].size() - 1});
  }

 private:
  int dijkstra(const vector<string>& matrix,
               const vector<vector<pair<int, int>>>& teleportPositions,
               const pair<int, int>& src, const pair<int, int>& dst) {
    constexpr int kDirs[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    const int m = matrix.size();
    const int n = matrix[0].size();
    vector<vector<int>> dist(m, vector<int>(n, INT_MAX));
    vector<bool> seen(26);

    dist[0][0] = 0;
    using T = pair<int, pair<int, int>>;  // (d, u)
    // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<T, vector<T>, greater<>> minHeap;
    minHeap.push({dist[0][0], src});

    while (!minHeap.empty()) {
      const auto [d, u] = minHeap.top();
      minHeap.pop();
      if (u == dst)
        return d;
      const auto [i, j] = u;
      if (d > dist[i][j])
        continue;
      const char c = matrix[i][j];
      if (isupper(c) && !seen[c - 'A']) {
        // 2. 记录已访问的位置 c - 'A'。若其他路径也能到达这里，需要判断标记的有效期。
        seen[c - 'A'] = true;
        for (const auto& [x, y] : teleportPositions[c - 'A'])
          if (d < dist[x][y]) {
            dist[x][y] = d;
            minHeap.push({d, {x, y}});
          }
      }
      for (const auto& [dx, dy] : kDirs) {
        const int x = i + dx;
        const int y = j + dy;
        if (x < 0 || x == m || y < 0 || y == n)
          continue;
        if (matrix[x][y] == '#')
          continue;
        if (d + 1 < dist[x][y]) {
          dist[x][y] = d + 1;
          minHeap.push({d + 1, {x, y}});
        }
      }
    }

    return -1;
  }
};
}

// 解法 3 · 广度优先搜索
// 与首解相比，省去散列表。 完整实现位于本题的 C++ 文件。返回处 `return -1` 给出了这一版最终取值的位置。
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/grid-teleportation-traversal.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(m * n)

// 0-1 bfs
class Solution {
public:
    int minMoves(vector<string>& matrix) {
        static const vector<pair<int, int>> DIRECTIONS = {{0, 1}, {0, -1},
                                                          {1, 0}, {-1, 0}};
        const int m = size(matrix), n = size(matrix[0]);
        vector<vector<pair<int, int>>> lookup(26);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (matrix[i][j] == '.' || matrix[i][j] == '#') {
                    continue;
                }
                lookup[matrix[i][j] - 'A'].emplace_back(i, j);
            }
        }
        vector<vector<bool>> lookup2(m, vector<bool>(n));
        deque<tuple<int, int, int>> dq = {{0, 0, 0}};
        while (!empty(dq)) {
            const auto [step, i, j] = dq.front(); dq.pop_front();
            if (lookup2[i][j]) {
                continue;
            }
            lookup2[i][j] = true;
            if (i == m - 1 && j == n - 1) {
                return step;
            }
            for (const auto& [di, dj] : DIRECTIONS) {
                const int ni = i + di, nj = j + dj;
                if (!(0 <= ni && ni < m && 0 <= nj && nj < n && matrix[ni][nj] != '#' && !lookup2[ni][nj])) {
                    continue;
                }
                dq.emplace_back(step + 1, ni, nj);
            }
            if (matrix[i][j] == '.') {
                continue;
            }
            for (const auto& [ni, nj] : lookup[matrix[i][j] - 'A']) {
                if (lookup2[ni][nj]) {
                    continue;
                }
                dq.emplace_front(step, ni, nj);
            }
            lookup[matrix[i][j] - 'A'].clear();
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
