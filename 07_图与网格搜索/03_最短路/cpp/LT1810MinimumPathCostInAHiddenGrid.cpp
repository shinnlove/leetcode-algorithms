// LeetCode 1810 · 隐藏网格下的最小消耗路径 / Minimum Path Cost in a Hidden Grid · Medium
// 配套笔记  ../LT_1810_图与网格搜索_隐藏网格下的最小消耗路径.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,3],[1,1]],0,1,1,0] → 2
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1072
// https://leetcode.cn/problems/minimum-path-cost-in-a-hidden-grid/
// DFS 建图 + 堆优化版 Dijkstra 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1810.Minimum%20Path%20Cost%20in%20a%20Hidden%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS 建图 + 堆优化版 Dijkstra 算法
// 网格不可见，只能通过 $canMove$、 $move$ 与 $isTarget$ 探路，且移动具有花费。在未知图上直接边走边求最短路，无法保证回退与重复访问的代价被正确计入。 网格不超过 $100× 100$，把起点放在 $(100,100)$，用 DFS 配合反向移动完整建图，记录每条边进入格子的花费，并记下终点。图已知后，边权非负，再用堆优化 Dijkstra 从起点计算到终点的最小花费；若 DFS 未发现终点则返回 $-1$。
// 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1810.Minimum%20Path%20Cost%20in%20a%20Hidden%20Grid/README.md
namespace method1 {
/**
 * // This is the GridMaster's API interface.
 * // You should not implement it, or speculate about its implementation
 * class GridMaster {
 *   public:
 *     bool canMove(char direction);
 *     int move(char direction);
 *     boolean isTarget();
 * };
 */

class Solution {
public:
    int findShortestPath(GridMaster& master) {
        const int m = 200, n = 200;
        const int sx = 100, sy = 100;
        const int INF = INT_MAX / 2;
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        char s[4] = {'U', 'R', 'D', 'L'};

        vector<vector<int>> g(m, vector<int>(n, -1));
        pair<int, int> target = {-1, -1};

        auto dfs = [&](this auto& dfs, int x, int y) -> void {
            if (master.isTarget()) {
                target = {x, y};
            }
            for (int k = 0; k < 4; ++k) {
                int dx = dirs[k], dy = dirs[k + 1];
                int nx = x + dx, ny = y + dy;
                if (0 <= nx && nx < m && 0 <= ny && ny < n && g[nx][ny] == -1 && master.canMove(s[k])) {
                    g[nx][ny] = master.move(s[k]);
                    dfs(nx, ny);
                    master.move(s[(k + 2) % 4]);
                }
            }
        };

        g[sx][sy] = 0;
        dfs(sx, sy);

        if (target.first == -1 && target.second == -1) {
            return -1;
        }

        vector<vector<int>> dist(m, vector<int>(n, INF));
        dist[sx][sy] = 0;

        using Node = tuple<int, int, int>;
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<Node, vector<Node>, greater<Node>> pq;
        pq.emplace(0, sx, sy);

        while (!pq.empty()) {
            auto [w, x, y] = pq.top();
            pq.pop();
            if (x == target.first && y == target.second) {
                return w;
            }
            if (w > dist[x][y]) {
                continue;
            }

            for (int k = 0; k < 4; ++k) {
                int nx = x + dirs[k], ny = y + dirs[k + 1];
                if (0 <= nx && nx < m && 0 <= ny && ny < n && g[nx][ny] != -1) {
                    int nd = w + g[nx][ny];
                    if (nd < dist[nx][ny]) {
                        dist[nx][ny] = nd;
                        pq.emplace(nd, nx, ny);
                    }
                }
            }
        }

        return -1;
    }
};
}

// 解法 2 · 堆、深度优先搜索、哈希计数
// 时间 O(m * n * log(m * n))，辅助 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-path-cost-in-a-hidden-grid.cpp
namespace method2 {
// Time:  O(m * n * log(m * n))
// Space: O(m * n)

/**
 * class GridMaster {
 *   public:
 *     bool canMove(char direction);
 *     void move(char direction);
 *     boolean isTarget();
 * };
 */

class Solution {
public:
    int findShortestPath(GridMaster &master) {
        const pair<int, int> start = {MAX_M, MAX_N};
        pair<int, int> target = {0, 0};
        bool found = false;
        unordered_set<int> lookup;
        unordered_map<int, unordered_map<int, int>> adj;
        dfs(start, &target, &master, &found, &lookup, &adj);
        if (!found) {
            return -1;
        }
        return dijkstra(adj, start, target);
    }

private:
    int index(pair<int, int> p) {
        return (2 * MAX_N + 1) * p.first + p.second;
    }

    int dijkstra(const unordered_map<int, unordered_map<int, int>>& adj,
                 const pair<int, int>& start,
                 const pair<int, int>& target) {
        unordered_map<int, int> dist = {{index(start), 0}};
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap;
        min_heap.emplace(0, index(start));
        while (!empty(min_heap)) {
            const auto [curr, u] = min_heap.top(); min_heap.pop();
            if (dist[u] < curr) {
                continue;
            }
            for (const auto& [v, w] : adj.at(u)) {
                if ((dist.count(v) && dist[v] - curr <= w)) {
                    continue;
                }
                dist[v] = curr + w;
                min_heap.emplace(curr + w, v);
            }
        }
        return dist.count(index(target)) ? dist[index(target)] : -1;
    }

    void dfs(const pair<int, int>& pos,
             pair<int, int> *target,
             GridMaster *master,
             bool *found,
             unordered_set<int> *lookup,
             unordered_map<int, unordered_map<int, int>> *adj) {
        static const unordered_map<char, char> rollback = {
            {'L', 'R'}, {'R', 'L'}, {'U', 'D'}, {'D', 'U'}
        };
        static const unordered_map<char, pair<int, int>> directions = {
            {'L', {0, -1}},
            {'R', {0, 1}},
            {'U', {-1, 0}},
            {'D', {1, 0}}
        };
        
        if (!(*found) && master->isTarget()) {
            *found = true;
            *target = pos;
        }
        lookup->emplace(index(pos));
        for (const auto& [d, dir] : directions) {
            if (!master->canMove(d)) {
                continue;
            }
            pair<int, int> nei = {pos.first + dir.first, pos.second + dir.second};
            if ((*adj)[index(pos)].count(index(nei))) {
                continue;
            }
            (*adj)[index(pos)][index(nei)] = master->move(d);
            if (!lookup->count(index(nei))) {
                dfs(nei, target, master, found, lookup, adj);
            }
            (*adj)[index(nei)][index(pos)] = master->move(rollback.at(d));
        }
    }

    static constexpr int MAX_M = 100;
    static constexpr int MAX_N = 100;
};
}

using Solution = method1::Solution;
