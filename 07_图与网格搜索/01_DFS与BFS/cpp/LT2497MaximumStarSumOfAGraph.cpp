// LeetCode 2497 · 图中最大星和 / Maximum Star Sum of a Graph · Medium
// 配套笔记  ../LT_2497_图与网格搜索_图中最大星和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,10,-10,-20],[[0,1],[1,2],[1,3],[3,4],[3,5],[3,6]],2] → 16
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1242
// https://leetcode.cn/problems/maximum-star-sum-of-a-graph/
// 排序 + 模拟、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2497.Maximum%20Star%20Sum%20of%20a%20Graph/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 模拟
// 星图是中心加至多 $k$ 条边。负权邻居不必选。 $n ≤ 10^5$，把正权邻居按降序排序，每个中心取前 $k$ 个之和加自身，再在所有中心上取最大。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2497.Maximum%20Star%20Sum%20of%20a%20Graph/README.md
namespace method1 {
class Solution {
public:
    int maxStarSum(vector<int>& vals, vector<vector<int>>& edges, int k) {
        int n = vals.size();
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            if (vals[b] > 0) g[a].emplace_back(vals[b]);
            if (vals[a] > 0) g[b].emplace_back(vals[a]);
        }
        for (auto& e : g) sort(e.rbegin(), e.rend());
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MIN;
        for (int i = 0; i < n; ++i) {
            int v = vals[i];
            for (int j = 0; j < min((int) g[i].size(), k); ++j) v += g[i][j];
            // 2. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
            ans = max(ans, v);
        }
        return ans;
    }
};
}

// 解法 2 · 堆
// 时间 O(／E／ + n· (alog a + k)), 其中 a is # of all the adjacent nodes of each node，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
namespace method2 {
class Solution {
 public:
  int maxStarSum(vector<int>& vals, vector<vector<int>>& edges, int k) {
    const int n = vals.size();
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MIN;
    vector<vector<pair<int, int>>> graph(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].emplace_back(v, vals[v]);
      graph[v].emplace_back(u, vals[u]);
    }

    for (int i = 0; i < n; ++i) {
      // 2. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
      priority_queue<int> maxHeap;
      for (const auto& [_, val] : graph[i])
        if (val > 0)
          maxHeap.push(val);
      int starSum = vals[i];
      for (int j = 0; j < k && !maxHeap.empty(); ++j)
        starSum += maxHeap.top(), maxHeap.pop();
      // 3. ans 是滚动维护的历史最大值。新候选 starSum 不能改进时保留原值。
      ans = max(ans, starSum);
    }

    return ans;
  }
};
}

// 解法 3 · 快速选择
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-star-sum-of-a-graph.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

// quick select
class Solution {
public:
    int maxStarSum(vector<int>& vals, vector<vector<int>>& edges, int k) {
        vector<vector<int>> adj(size(vals));
        for (const auto& e : edges) {
            if (vals[e[1]] > 0) {
                adj[e[0]].emplace_back(e[1]);
            }
            if (vals[e[0]] > 0) {
                adj[e[1]].emplace_back(e[0]);
            }
        }
        int result = numeric_limits<int>::min();
        for (int u = 0; u < size(vals); ++u) {
            if (1 <= k && k <= size(adj[u])) {
                nth_element(begin(adj[u]), begin(adj[u]) + k - 1, end(adj[u]),
                            [&](const auto& a, const auto& b) {
                                return vals[a] > vals[b];
                            });
            }
            result = max(result, vals[u] + accumulate(cbegin(adj[u]), cbegin(adj[u]) + min(k, static_cast<int>(size(adj[u]))), 0,
                                                      [&](const auto& total, const auto& x) {
                                                          return total + vals[x];
                                                      }));
        }
        return result;
    }
};
}

using Solution = method1::Solution;
