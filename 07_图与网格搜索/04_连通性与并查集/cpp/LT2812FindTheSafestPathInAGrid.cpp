// LeetCode 2812 · 找出最安全路径 / Find the Safest Path in a Grid · Medium
// 配套笔记  ../LT_2812_图与网格搜索_找出最安全路径.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0,0],[0,0,0],[0,0,1]]] → 0
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #562
// https://leetcode.cn/problems/find-the-safest-path-in-a-grid/
// 多源 BFS + 排序 + 并查集、Multi Source BFS + Dijkstra's Algorithm、Multi Source BFS + Dijkstra's Algorithm (Overwriting the Input)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2812.Find%20the%20Safest%20Path%20in%20a%20Grid/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-safest-path-in-a-grid.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 多源 BFS + 排序 + 并查集
// 路径安全系数是其上到最近小偷的最小距离，要求最大化该值。先从所有小偷做多源 BFS 得到每格距离，再按距离从大到小把格子加入并查集；一旦起点与终点连通，当前距离即为最优安全系数。 我们可以先找出所有小偷的位置，然后从这些位置开始进行多源 BFS，得到每个位置到小偷的最短距离，然后按照距离从大到小排序，将每个位置逐个加入并查集，如果最终起点和终点在同一个连通分量中，那么当前距离就是答案。
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2812.Find%20the%20Safest%20Path%20in%20a%20Grid/README.md
namespace method1 {
class UnionFind {
public:
    vector<int> p;
    int n;

    UnionFind(int _n)
        : n(_n)
        , p(_n) {
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) return false;
        p[pa] = pb;
        --n;
        return true;
    }

    int find(int x) {
        // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};

class Solution {
public:
    int maximumSafenessFactor(vector<vector<int>>& grid) {
        int n = grid.size();
        if (grid[0][0] || grid[n - 1][n - 1]) {
            return 0;
        }
        queue<pair<int, int>> q;
        int dist[n][n];
        memset(dist, 0x3f, sizeof(dist));
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j]) {
                    dist[i][j] = 0;
                    q.emplace(i, j);
                }
            }
        }
        // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto [i, j] = q.front();
            q.pop();
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < n && y >= 0 && y < n && dist[x][y] == 0x3f3f3f3f) {
                    dist[x][y] = dist[i][j] + 1;
                    q.emplace(x, y);
                }
            }
        }
        vector<tuple<int, int, int>> t;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                t.emplace_back(dist[i][j], i, j);
            }
        }
        // 3. 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(t.begin(), t.end());
        reverse(t.begin(), t.end());
        UnionFind uf(n * n);
        for (auto [d, i, j] : t) {
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < n && y >= 0 && y < n && dist[x][y] >= d) {
                    uf.unite(i * n + j, x * n + y);
                }
            }
            if (uf.find(0) == uf.find(n * n - 1)) {
                return d;
            }
        }
        return 0;
    }
};
}

// 解法 2 · Multi Source BFS + Dijkstra's Algorithm
// The safeness factor of a path is the minimum distance to any thief along that path. We want to maximize this minimum. First, we need to know the distance from every cell to the nearest thief, which we can compute using multi-source BFS from all thief positions. Then, finding the safest path becomes a modified shortest path problem where we maximize the minimum edge weight along the path, which Dijkstra's algorithm with a ma…
// 时间: O(n ^ 2 log n) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-safest-path-in-a-grid.md
namespace method2 {
class Solution {
    // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    static constexpr int directions[4][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

public:
    int maximumSafenessFactor(vector<vector<int>>& grid) {
        int N = grid.size();
        vector<vector<int>> minDist = precompute(grid, N);
        // 2. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<vector<int>> maxHeap;
        vector<vector<bool>> visit(N, vector<bool>(N, false));

        maxHeap.push({minDist[0][0], 0, 0});
        visit[0][0] = true;

        while (!maxHeap.empty()) {
            vector<int> cur = maxHeap.top(); maxHeap.pop();
            int dist = cur[0], r = cur[1], c = cur[2];

            if (r == N - 1 && c == N - 1) {
                return dist;
            }

            for (const auto& dir : directions) {
                int r2 = r + dir[0], c2 = c + dir[1];
                if (inBounds(r2, c2, N) && !visit[r2][c2]) {
                    visit[r2][c2] = true;
                    int dist2 = min(dist, minDist[r2][c2]);
                    maxHeap.push({dist2, r2, c2});
                }
            }
        }
        return 0;
    }

private:
    vector<vector<int>> precompute(vector<vector<int>>& grid, int N) {
        vector<vector<int>> minDist(N, vector<int>(N, -1));
        queue<vector<int>> q;

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == 1) {
                    q.push({r, c, 0});
                    minDist[r][c] = 0;
                }
            }
        }

        while (!q.empty()) {
            vector<int> cur = q.front();
            q.pop();
            int r = cur[0], c = cur[1], dist = cur[2];

            for (const auto& dir : directions) {
                int r2 = r + dir[0], c2 = c + dir[1];
                if (inBounds(r2, c2, N) && minDist[r2][c2] == -1) {
                    minDist[r2][c2] = dist + 1;
                    q.push({r2, c2, dist + 1});
                }
            }
        }
        return minDist;
    }

    bool inBounds(int r, int c, int N) {
        return r >= 0 && c >= 0 && r < N && c < N;
    }
};
}

// 解法 3 · Multi Source BFS + Dijkstra's Algorithm (Overwriting the Input)
// This approach is identical to the previous one but optimizes space by reusing the input grid to store the precomputed minimum distances. Additionally, it uses a `safeFactor` array to track the best safeness factor found so far for each cell, allowing us to skip cells if we have already found a better path to them.
// 时间: O(n ^ 2 log n) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-safest-path-in-a-grid.md
namespace method3 {
class Solution {
public:
    int maximumSafenessFactor(vector<vector<int>>& grid) {
        int N = grid.size();
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> directions = {0, 1, 0, -1, 0};
        vector<vector<int>>& minDist = grid;

        queue<int> q;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == 1) {
                    q.push(r * N + c);
                    minDist[r][c] = 0;
                } else {
                    minDist[r][c] = -1;
                }
            }
        }

        while (!q.empty()) {
            int node = q.front(); q.pop();
            int r = node / N, c = node % N;
            for (int i = 0; i < 4; i++) {
                int r2 = r + directions[i], c2 = c + directions[i + 1];
                if (r2 >= 0 && c2 >= 0 && r2 < N && c2 < N && minDist[r2][c2] == -1) {
                    minDist[r2][c2] = minDist[r][c] + 1;
                    q.push(r2 * N + c2);
                }
            }
        }

        priority_queue<pair<int, int>> maxHeap;
        vector<int> safeFactor(N * N, 0);
        safeFactor[0] = minDist[0][0];
        maxHeap.push({safeFactor[0], 0});

        while (!maxHeap.empty()) {
            auto [dist, node] = maxHeap.top(); maxHeap.pop();
            int r = node / N, c = node % N;
            if (r == N - 1 && c == N - 1) {
                return dist;
            }
            if (safeFactor[node] > dist) {
                continue;
            }

            for (int i = 0; i < 4; i++) {
                int r2 = r + directions[i], c2 = c + directions[i + 1], node2 = r2 * N + c2;
                if (r2 >= 0 && c2 >= 0 && r2 < N && c2 < N) {
                    int dist2 = min(dist, minDist[r2][c2]);
                    if (dist2 > safeFactor[node2]) {
                        safeFactor[node2] = dist2;
                        maxHeap.push({dist2, node2});
                    }
                }
            }
        }
        return 0;
    }
};
}

using Solution = method1::Solution;
