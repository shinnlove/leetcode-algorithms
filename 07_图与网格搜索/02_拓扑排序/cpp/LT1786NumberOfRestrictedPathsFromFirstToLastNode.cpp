// LeetCode 1786 · 从第一个节点出发到最后一个节点的受限路径数 / Number of Restricted Paths From First to Last Node · Medium
// 配套笔记  ../LT_1786_图与网格搜索_从第一个节点出发到最后一个节点的受限路径数.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]] → 3
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1643
// https://leetcode.cn/problems/number-of-restricted-paths-from-first-to-last-node/
// 堆优化 Dijkstra + 记忆化搜索、堆优化 Dijkstra + 动态规划、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1786.%20Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 堆优化 Dijkstra + 记忆化搜索
// 限制路径要求沿途到 $n$ 的最短路严格下降。先要求出每个点到 $n$ 的距离，再在这张「距离递减」的 DAG 上计数。 从 $n$ 做堆优化 Dijkstra 得到 $dist$。记忆化 $dfs(i)$：走向 $dist$ 更小的邻居，到达 $n$ 计 $1$，对 $10^9+7$ 取模。
// V 个点、E 条边。堆 Dijkstra 与按距离做递推或记忆化，时间 O((V+E)log(V+E))，辅助 O(V+E)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
namespace method1 {
using pii = pair<int, int>;

class Solution {
public:
    // 1. 给 inf 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    const int inf = INT_MAX;
    const int mod = 1e9 + 7;
    vector<vector<pii>> g;
    vector<int> dist;
    vector<int> f;
    int n;

    int countRestrictedPaths(int n, vector<vector<int>>& edges) {
        this->n = n;
        g.resize(n + 1);
        dist.assign(n + 1, inf);
        f.assign(n + 1, -1);
        dist[n] = 0;
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].emplace_back(v, w);
            g[v].emplace_back(u, w);
        }
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> q;
        q.emplace(0, n);
        while (!q.empty()) {
            auto [_, u] = q.top();
            q.pop();
            for (auto [v, w] : g[u]) {
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.emplace(dist[v], v);
                }
            }
        }
        return dfs(1);
    }

    int dfs(int i) {
        if (f[i] != -1) return f[i];
        if (i == n) return 1;
        int ans = 0;
        for (auto [j, _] : g[i]) {
            if (dist[i] > dist[j]) {
                ans = (ans + dfs(j)) % mod;
            }
        }
        f[i] = ans;
        return ans;
    }
};
}

// 解法 2 · 堆优化 Dijkstra + 动态规划
// 限制路径要求沿途到 $n$ 的最短路严格下降。若对每个点记忆化搜索，只走向距离更小的邻居，一条 $n$ 个点的链会把调用栈拉到 $2× 10^4$，超出递归上限。 瓶颈在这条下降链本身：每一步都进入尚未算完的更近点，搜索深度与 $n$ 同阶。 这些下降边构成有向无环图，点 $i$ 的方案数只依赖距离严格更小的邻居。 因此先从 $n$ 做堆优化 Dijkstra 得到 $dist$，再把节点按 $dist$ 升序处理。令 $f[n]=1$，对其余点把已算完的 $f[j]$ 加进来，并对 $10^9+7$ 取模。距离更小的点排在前面，依赖在累加时已经就绪。
// V 个点、E 条边。堆 Dijkstra 与按距离做递推或记忆化，时间 O((V+E)log(V+E))，辅助 O(V+E)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
namespace method2 {
using pii = pair<int, int>;

class Solution {
public:
    int countRestrictedPaths(int n, vector<vector<int>>& edges) {
        // 1. 给 inf 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        const int inf = INT_MAX;
        const int mod = 1e9 + 7;
        vector<vector<pii>> g(n + 1);
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].emplace_back(v, w);
            g[v].emplace_back(u, w);
        }
        vector<int> dist(n + 1, inf);
        dist[n] = 0;
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> q;
        q.emplace(0, n);
        while (!q.empty()) {
            auto [_, u] = q.top();
            q.pop();
            for (auto [v, w] : g[u]) {
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.emplace(dist[v], v);
                }
            }
        }
        vector<int> order(n);
        iota(order.begin(), order.end(), 1);
        sort(order.begin(), order.end(), [&](int a, int b) { return dist[a] < dist[b]; });
        vector<int> f(n + 1);
        f[n] = 1;
        for (int i : order) {
            for (auto [j, _] : g[i]) {
                if (dist[i] > dist[j]) {
                    f[i] = (f[i] + f[j]) % mod;
                }
            }
        }
        return f[1];
    }
};
}

// 解法 3 · 堆
// 时间 O((／V／ + ／E／)log ／V／)，空间 O(／E／ + ／V／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1786.%20Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node
namespace method3 {
class Solution {
 public:
  int countRestrictedPaths(int n, vector<vector<int>>& edges) {
    vector<vector<pair<int, int>>> graph(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0] - 1;
      const int v = edge[1] - 1;
      const int w = edge[2];
      graph[u].emplace_back(v, w);
      graph[v].emplace_back(u, w);
    }

    return dijkstra(graph, 0, n - 1);
  }

 private:
  int dijkstra(const vector<vector<pair<int, int>>>& graph, int src, int dst) {
    constexpr int kMod = 1'000'000'007;
    // ways[i] := the number of restricted path from i to n
    vector<long> ways(graph.size());
    // dist[i] := the distance to the last node of i
    vector<long> dist(graph.size(), LONG_MAX);

    ways[dst] = 1;
    dist[dst] = 0;
    using P = pair<long, int>;  // (d, u)
    // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<P, vector<P>, greater<>> minHeap;
    minHeap.emplace(dist[dst], dst);

    while (!minHeap.empty()) {
      const auto [d, u] = minHeap.top();
      minHeap.pop();
      if (d > dist[u])
        continue;
      for (const auto& [v, w] : graph[u]) {
        if (d + w < dist[v]) {
          dist[v] = d + w;
          minHeap.emplace(dist[v], v);
        }
        if (dist[v] < dist[u]) {
          ways[u] += ways[v];
          ways[u] %= kMod;
        }
      }
    }

    return ways[src];
  }
};
}

using Solution = method1::Solution;
