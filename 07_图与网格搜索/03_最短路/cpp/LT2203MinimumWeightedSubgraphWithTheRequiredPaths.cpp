// LeetCode 2203 · 包含要求路径的最小带权子图 / Minimum Weighted Subgraph With the Required Paths · Hard
// 配套笔记  ../LT_2203_图与网格搜索_包含要求路径的最小带权子图.md
// 手算样例 1（参数列表 → 参考结果）  [6,[[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]],0,1,5] → 9
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1290
// https://leetcode.cn/problems/minimum-weighted-subgraph-with-the-required-paths/
// 堆
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2203.%20Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 堆
// 时间 O(／V／log ／E／)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2203.%20Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths
namespace method1 {
class Solution {
 public:
  long long minimumWeight(int n, vector<vector<int>>& edges, int src1, int src2,
                          int dest) {
    vector<vector<pair<int, int>>> graph(n);
    vector<vector<pair<int, int>>> reversedGraph(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      const int w = edge[2];
      graph[u].emplace_back(v, w);
      reversedGraph[v].emplace_back(u, w);
    }

    const vector<long> fromSrc1 = dijkstra(graph, src1);
    const vector<long> fromSrc2 = dijkstra(graph, src2);
    const vector<long> fromDest = dijkstra(reversedGraph, dest);
    long ans = kMax;

    for (int i = 0; i < n; ++i) {
      if (fromSrc1[i] == kMax || fromSrc2[i] == kMax || fromDest[i] == kMax)
        continue;
      ans = min(ans, fromSrc1[i] + fromSrc2[i] + fromDest[i]);
    }

    return ans == kMax ? -1 : ans;
  }

 private:
  static constexpr long kMax = 10'000'000'000;

  vector<long> dijkstra(const vector<vector<pair<int, int>>>& graph, int src) {
    vector<long> dist(graph.size(), kMax);

    dist[src] = 0;
    using P = pair<long, int>;  // (d, u)
    // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<P, vector<P>, greater<>> minHeap;
    minHeap.emplace(dist[src], src);

    while (!minHeap.empty()) {
      const auto [d, u] = minHeap.top();
      minHeap.pop();
      if (d > dist[u])
        continue;
      for (const auto& [v, w] : graph[u])
        if (d + w < dist[v]) {
          dist[v] = d + w;
          minHeap.emplace(dist[v], v);
        }
    }

    return dist;
  }
};
}

using Solution = method1::Solution;
