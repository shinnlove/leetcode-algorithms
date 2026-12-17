// LeetCode 787 · K 站中转内最便宜的航班 / Cheapest Flights Within K Stops · Medium
// 配套笔记  ../LT_0787_图与网格搜索_K_站中转内最便宜的航班.md
// 最多 K 次中转使步数成为状态，不能只保存一个距离。
// 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],0,3,1] → 700
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #208
// https://leetcode.cn/problems/cheapest-flights-within-k-stops/
// Bellman Ford 算法、DFS + 记忆化搜索、Dijkstra's Algorithm
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cheapest-flight-path.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Bellman Ford 算法
// 最多 $k$ 次中转的最便宜机票，边权非负但中转限制使普通 Dijkstra 要带上剩余步数。 $n≤ 100$，限制松弛轮次的 Bellman-Ford 更直接。 最多 $k$ 次中转即最多 $k+1$ 条边。每轮用上一轮的距离备份松弛，避免同一轮内走多条边。 $k+1$ 轮后 $dist[dst]$ 若仍为无穷则无解。 每轮只使用上一轮距离备份，保证增加至多一条航线；中转 k 次最多乘 k+1 段。直接原地用本轮更新值继续松弛会越过步数限制。
// 时间 O((k+1)(E+n))，空间 O(n)；每轮备份 n 个距离后松弛全部 E 条航线。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
namespace method1 {
class Solution {
public:
    int findCheapestPrice(int n, vector<vector<int>>& flights, int src, int dst, int k) {
        const int inf = 0x3f3f3f3f;
        vector<int> dist(n, inf);
        vector<int> backup;
        dist[src] = 0;
        for (int i = 0; i < k + 1; ++i) {
            backup = dist;
            for (auto& e : flights) {
                int f = e[0], t = e[1], p = e[2];
                dist[t] = min(dist[t], backup[f] + p);
            }
        }
        return dist[dst] == inf ? -1 : dist[dst];
    }
};
}

// 解法 2 · DFS + 记忆化搜索
// Bellman-Ford 枚举全部边。从 $src$ 出发、还剩 $k$ 条边时的最小花费也可记忆化搜索：到达 $dst$ 为 $0$，边用尽为无穷。 $dfs(u,k)$ 枚举出边。边数仍是 $k+1$（含出发）。状态 $O(nk)$。 dfs(u,remaining) 表示从 u 出发、最多再走 remaining 条航线的最低成本。记忆化键必须同时含城市与剩余步数；走到终点返回零，额度耗尽且未到终点返回不可达。
// 时间 O((k+1)n²)，空间 O(n²)，邻接矩阵与记忆化数组均为平方规模。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> memo;
    vector<vector<int>> g;
    int dst;
    int inf = 1e6;

    int findCheapestPrice(int n, vector<vector<int>>& flights, int src, int dst, int k) {
        n += 10;
        memo.resize(n, vector<int>(n, -1));
        g.resize(n, vector<int>(n));
        for (auto& e : flights) g[e[0]][e[1]] = e[2];
        this->dst = dst;
        int ans = dfs(src, k + 1);
        return ans >= inf ? -1 : ans;
    }

    int dfs(int u, int k) {
        if (memo[u][k] != -1) return memo[u][k];
        if (u == dst) return 0;
        if (k <= 0) return inf;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = inf;
        for (int v = 0; v < g[u].size(); ++v)
            if (g[u][v] > 0)
                // 2. ans 是滚动维护的历史最小值。新候选 dfs(v, k - 1) + g[u][v] 不能改进时保留原值。
                ans = min(ans, dfs(v, k - 1) + g[u][v]);
        memo[u][k] = ans;
        return memo[u][k];
    }
};
}

// 解法 3 · Dijkstra's Algorithm
// We want the cheapest cost to go from `src` to `dst`, but we can take at most `k` stops (so at most `k+1` flights/edges). Normal Dijkstra finds the cheapest path, but it ignores stop limits. So we treat a "state" as: (current city, how many stops used). That way, reaching the same city with different stop counts is considered different, and we can enforce the limit. We always expand the currently cheapest state first using a…
// 时间: O(n · K + m · K · log(m · K)), commonly written as O(m · k · log(m · k)) 空间: O(m + n · K + m · K)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cheapest-flight-path.md
namespace method3 {
class Solution {
public:
    int findCheapestPrice(int n, vector<vector<int>>& flights, int src, int dst, int k) {
        int INF = 1e9;
        vector<vector<pair<int, int>>> adj(n);
        vector<vector<int>> dist(n, vector<int>(k + 5, INF));

        for (auto& flight : flights) {
            adj[flight[0]].emplace_back(flight[1], flight[2]);
        }

        dist[src][0] = 0;
        priority_queue<tuple<int, int, int>,
                       vector<tuple<int, int, int>>, greater<>> minHeap;
        minHeap.emplace(0, src, -1);

        while (!minHeap.empty()) {
            auto [cst, node, stops] = minHeap.top();
            minHeap.pop();
            if (node == dst) return cst;
            if (stops == k || dist[node][stops + 1] < cst) continue;
            for (auto& [nei, w] : adj[node]) {
                int nextCst = cst + w;
                int nextStops = stops + 1;
                if (dist[nei][nextStops + 1] > nextCst) {
                    dist[nei][nextStops + 1] = nextCst;
                    minHeap.emplace(nextCst, nei, nextStops);
                }
            }
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
