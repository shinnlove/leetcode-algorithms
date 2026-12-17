// LeetCode 1334 · 阈值距离内邻居最少的城市 / Find the City With the Smallest Number of Neighbors at a Threshold Distance · Medium
// 配套笔记  ../LT_1334_图与网格搜索_阈值距离内邻居最少的城市.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,3],[1,2,1],[1,3,4],[2,3,1]],4] → 3
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1202
// https://leetcode.cn/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/
// Dijkstra 算法、Floyd 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1334.Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Dijkstra 算法
// 对每个城市统计阈值内可达城市数，取个数最少且编号最大者。 $n ≤ 100$，可对每个起点做最短路。建邻接矩阵后，从编号大到小跑 Dijkstra，统计 $dist[j] ≤ distanceThreshold$ 的个数，遇到更小计数就更新答案，从而在并列时保留较大编号。
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为城市个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1334.Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance/README.md
namespace method1 {
class Solution {
public:
    int findTheCity(int n, vector<vector<int>>& edges, int distanceThreshold) {
        int g[n][n];
        int dist[n];
        bool vis[n];
        memset(g, 0x3f, sizeof(g));
        for (auto& e : edges) {
            int f = e[0], t = e[1], w = e[2];
            g[f][t] = g[t][f] = w;
        }
        auto dijkstra = [&](int u) {
            memset(dist, 0x3f, sizeof(dist));
            memset(vis, 0, sizeof(vis));
            dist[u] = 0;
            for (int i = 0; i < n; ++i) {
                int k = -1;
                for (int j = 0; j < n; ++j) {
                    if (!vis[j] && (k == -1 || dist[j] < dist[k])) {
                        k = j;
                    }
                }
                // 记录已访问的位置 k。若其他路径也能到达这里，需要判断标记的有效期。
                vis[k] = true;
                for (int j = 0; j < n; ++j) {
                    dist[j] = min(dist[j], dist[k] + g[k][j]);
                }
            }
            return count_if(dist, dist + n, [&](int d) { return d <= distanceThreshold; });
        };
        int ans = n, cnt = n + 1;
        for (int i = n - 1; ~i; --i) {
            int t = dijkstra(i);
            if (t < cnt) {
                cnt = t;
                ans = i;
            }
        }
        return ans;
    }
};
}

// 解法 2 · Floyd 算法
// 逐源 Dijkstra 要跑 $n$ 遍。Floyd 一次求出全源最短路，之后对每行统计不超过阈值的个数即可，实现更直，渐近仍为 $O(n^3)$。
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为城市个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1334.Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance/README.md
namespace method2 {
class Solution {
public:
    int findTheCity(int n, vector<vector<int>>& edges, int distanceThreshold) {
        int g[n][n];
        memset(g, 0x3f, sizeof(g));
        for (auto& e : edges) {
            int f = e[0], t = e[1], w = e[2];
            g[f][t] = g[t][f] = w;
        }
        for (int k = 0; k < n; ++k) {
            g[k][k] = 0;
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }
        int ans = n, cnt = n + 1;
        for (int i = n - 1; ~i; --i) {
            int t = count_if(g[i], g[i] + n, [&](int x) { return x <= distanceThreshold; });
            // 边界自测  令 t 恰好等于 cnt，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (t < cnt) {
                cnt = t;
                ans = i;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 前缀和与位运算
// 时间 O(n^3)，空间 O(n^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance.cpp
namespace method3 {
// Time:  O(n^3)
// Space: O(n^2)

class Solution {
public:
    int findTheCity(int n, vector<vector<int>>& edges, int distanceThreshold) {
        vector<vector<int>> dist(n, vector<int>(n, numeric_limits<int>::max()));
        for (const auto& e : edges) {
            dist[e[0]][e[1]] = dist[e[1]][e[0]] = e[2];
        }
        for (int i = 0; i < n; ++i) {
            dist[i][i] = 0;
        }
        for (int k = 0; k < n; ++k) {
             for (int i = 0; i < n; ++i) {
                 for (int j = 0; j < n; ++j) {
                     if (dist[i][k] != numeric_limits<int>::max() &&
                         dist[k][j] != numeric_limits<int>::max()) {
                        dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]);
                     }
                 }
             }
        }
        int result = -1, min_num = numeric_limits<int>::max();
        for (int i = n - 1; i >= 0; --i) {
            int num = accumulate(dist[i].cbegin(), dist[i].cend(), 0,
                                 [&distanceThreshold](const auto& a, const auto& b) {
                                     return a + (b <= distanceThreshold);
                                 });
            // 边界自测  令 num 恰好等于 min_num，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (num < min_num) {
                min_num = num;
                result = i;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
