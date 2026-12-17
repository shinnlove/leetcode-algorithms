// LeetCode 3650 · 边反转的最小路径总成本 / Minimum Cost Path with Edge Reversals · Medium
// 配套笔记  ../LT_3650_图与网格搜索_边反转的最小路径总成本.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,3],[3,1,1],[2,3,4],[0,2,2]]] → 5
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #661
// https://leetcode.cn/problems/minimum-cost-path-with-edge-reversals/
// Dijkstra 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3650.Minimum%20Cost%20Path%20with%20Edge%20Reversals/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Dijkstra 算法
// 沿原方向走边权为 $w$，反向走代价为 $2w$。求 $0$ 到 $n-1$ 的最小代价。若对每条路径枚举翻转集合，边数会使方案爆炸。 把反向边显式建进图： $(u,v,w)$ 保留正向，并加 $(v,u,2w)$。问题化为普通非负权最短路。 堆优化 Dijkstra 从 $0$ 出发，首次弹出 $n-1$ 即为答案；堆空则不可达。每条原边对应两条有向边，复杂度与 $mlog m$ 同阶。 我们可以按照题目描述，构造一个有向图 $g$，其中每条边 $(u, v)$ 有两种走法： - 直接走，花费 $w$，对应边 $(u, v)$。 - 反转走，花费 $2w$，对应边 $(v, u)$。 然后我们可以使用 Dijkstra 算法在图 $G$ 上求解从节点 $0$ 到节点 $n-1$ 的最短路径，即为所求的最小总成本。 具体地，我们定义一个优先队列 $pq$，其中每个元素为一个二元组 $(d, u)$，表示当前到达节点 $u$ 的最小花费为 $d$。
// 时间复杂度 O(n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3650.Minimum%20Cost%20Path%20with%20Edge%20Reversals/README.md
namespace method1 {
class Solution {
public:
    int minCost(int n, vector<vector<int>>& edges) {
        using pii = pair<int, int>;
        vector<vector<pii>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].push_back({v, w});
            g[v].push_back({u, w * 2});
        }

        const int inf = INT_MAX / 2;
        vector<int> dist(n, inf);
        dist[0] = 0;

        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> pq;
        pq.push({0, 0});

        while (!pq.empty()) {
            auto [d, u] = pq.top();
            pq.pop();
            if (d > dist[u]) {
                continue;
            }
            if (u == n - 1) {
                return d;
            }

            for (auto& [v, w] : g[u]) {
                int nd = d + w;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.push({nd, v});
                }
            }
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
