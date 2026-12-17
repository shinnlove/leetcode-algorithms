// LeetCode 2608 · 图中的最短环 / Shortest Cycle in a Graph · Hard
// 配套笔记  ../LT_2608_图与网格搜索_图中的最短环.md
// 手算样例 1（参数列表 → 参考结果）  [7,[[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]] → 3
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1618
// https://leetcode.cn/problems/shortest-cycle-in-a-graph/
// 枚举删除的边 + BFS、枚举点 + BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举删除的边 + BFS
// 无向图最短环可对每条边「删边后求两端最短路」。 $n ≤ 1000$、 $m ≤ 1000$，每次 BFS 为 $O(n+m)$，总时间 $O(m(n+m))$ 可接受。 环必然包含某条边 $(u,v)$，删去它后 $u$ 到 $v$ 的最短路长度加 $1$ 即含该边的最短环。对全部边取最小；若均不连通则无环。
// 时间复杂度 O(m^2)，空间复杂度 O(m + n)。其中 m 和 n 分别为数组 edges 的长度以及顶点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
namespace method1 {
class Solution {
public:
    int findShortestCycle(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        const int inf = 1 << 30;
        auto bfs = [&](int u, int v) -> int {
            int dist[n];
            fill(dist, dist + n, inf);
            dist[u] = 0;
            queue<int> q{{u}};
            while (!q.empty()) {
                int i = q.front();
                q.pop();
                for (int j : g[i]) {
                    if ((i == u && j == v) || (i == v && j == u) || dist[j] != inf) {
                        continue;
                    }
                    dist[j] = dist[i] + 1;
                    q.push(j);
                }
            }
            return dist[v] + 1;
        };
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = inf;
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            // 2. ans 是滚动维护的历史最小值。新候选 bfs(u, v) 不能改进时保留原值。
            ans = min(ans, bfs(u, v));
        }
        return ans < inf ? ans : -1;
    }
};
}

// 解法 2 · 枚举点 + BFS
// 方法一对每条边各做一次 BFS。改为以每个顶点为源做一次 BFS：首次遇到非父节点的已访问邻居，即闭合一条环，长度为两边距离之和加 $1$。 边数较大时源点次数更少，复杂度变为 $O(n(n+m))$，实现上无需反复删边。
// 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为数组 edges 的长度以及顶点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
namespace method2 {
class Solution {
public:
    int findShortestCycle(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        const int inf = 1 << 30;
        auto bfs = [&](int u) -> int {
            int dist[n];
            memset(dist, -1, sizeof(dist));
            dist[u] = 0;
            queue<pair<int, int>> q;
            q.emplace(u, -1);
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = inf;
            while (!q.empty()) {
                auto p = q.front();
                u = p.first;
                int fa = p.second;
                q.pop();
                for (int v : g[u]) {
                    if (dist[v] < 0) {
                        dist[v] = dist[u] + 1;
                        q.emplace(v, u);
                    } else if (v != fa) {
                        // 2. ans 是滚动维护的历史最小值。新候选 dist[u] + dist[v] + 1 不能改进时保留原值。
                        ans = min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
            return ans;
        };
        int ans = inf;
        for (int i = 0; i < n; ++i) {
            // 3. ans 是滚动维护的历史最小值。新候选 bfs(i) 不能改进时保留原值。
            ans = min(ans, bfs(i));
        }
        return ans < inf ? ans : -1;
    }
};
}

// 解法 3 · 广度优先搜索
// 时间 O(n^2)，空间 O(n + e)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-cycle-in-a-graph.cpp
namespace method3 {
// Time:  O(n^2)
// Space: O(n + e)

// bfs
class Solution {
public:
    int findShortestCycle(int n, vector<vector<int>>& edges) {
        static const int INF = numeric_limits<int>::max();

        vector<vector<int>> adj(n);
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        const auto& bfs = [&](int u) {
            int result = INF;
            vector<int> dist(n, INF);
            dist[u] = 0;
            vector<int> q = {u};
            while (!empty(q)) {
                vector<int> new_q;
                for (const auto& u : q) {
                    for (const auto& v : adj[u]) {
                        if (dist[v] != INF) {
                            assert(abs(dist[v] - dist[u]) <= 1);
                            if (dist[v] != dist[u] - 1) {
                                result = min(result, 1 + dist[u] + dist[v]);  // d = dist[u]+1 >= 2, check if any cycle of length 2*d-1 or 2*d exists
                            }
                            continue;
                        }
                        dist[v] = dist[u] + 1;
                        new_q.emplace_back(v);
                    }
                }
                if (result != INF) {  // a cycle of length 2*d-1 or 2*d was found, early return
                    break;
                }
                q = move(new_q);
            }
            return result;
        };

        int result = INF;
        for (int u = 0; u < n; ++u) {
            // result 是滚动维护的历史最小值。新候选 bfs(u) 不能改进时保留原值。
            result = min(result, bfs(u));
        }
        return result != INF ? result : -1;
    }
};
}

using Solution = method1::Solution;
