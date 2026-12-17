// LeetCode 3419 · 图的最大边权的最小值 / Minimize the Maximum Edge Weight of Graph · Medium
// 配套笔记  ../LT_3419_二分查找_图的最大边权的最小值.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]],2] → 1
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1873
// https://leetcode.cn/problems/minimize-the-maximum-edge-weight-of-graph/
// 二分查找、哈希集合、双指针、二分答案 + DFS、Dijkstra
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3419.%20Minimize%20the%20Maximum%20Edge%20Weight%20of%20Graph
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找、哈希集合、双指针
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3419.%20Minimize%20the%20Maximum%20Edge%20Weight%20of%20Graph
namespace method1 {
class Solution {
 public:
  int minMaxWeight(int n, vector<vector<int>>& edges, int threshold) {
    constexpr int kMax = 1'000'000;
    vector<vector<pair<int, int>>> reversedGraph(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      const int w = edge[2];
      reversedGraph[v].push_back({u, w});
    }

    int l = 1;
    int r = kMax + 1;

    while (l < r) {
      const int m = (l + r) / 2;
      if (dfs(reversedGraph, 0, m, vector<bool>(n)) == n)
        r = m;
      else
        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
    }

    return l == (kMax + 1) ? -1 : l;
  }

 private:
  // Returns the number of nodes reachable from u with weight <= m.
  int dfs(const vector<vector<pair<int, int>>>& reversedGraph, int u,
          int maxWeight, vector<bool>&& seen) {
    int res = 1;
    seen[u] = true;
    for (const auto& [v, w] : reversedGraph[u]) {
      if (w > maxWeight || seen[v])
        continue;
      res += dfs(reversedGraph, v, maxWeight, std::move(seen));
    }
    return res;
  }
};
}

// 解法 2 · 二分答案 + DFS
// 把图中的每条边反向，那么原问题等价于删边之后： - 从 $0$ 出发，必须能访问到所有点。 - 每个点的入度至多为 $threshold$。 在这种情况下，由于从 $0$ 出发，在不访问重复节点的情况下，DFS 过程是一棵树（叫做 DFS 树），每个节点都只有一个父节点（除了根节点 $0$ 没有父节点）。所以一定存在一种删边方案，使得每个点的入度恰好为 $1$（除了根节点 $0$ 没有入度），因此我们一定能满足 $threshold$ 的要求。 所以 $threshold$ 是多余的。 设最大边权为 $upper$。 由于 $upper$ 越大，越能够从 $0$ 出发，访问到所有点。据此，可以二分猜答案。 于是问题变成： - 从 $0$ 出发，只经过边权 $≤ upper$ 的边，能否访问到所有点。 DFS 即可，过程中统计访问到的节点个数（或者剩余未访问的节点个数）。 关于二分算法的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。
// 时间复杂度：O(mlog U)，其中 m 是 edges 的长度，U 是所有边权的最大值。 空间复杂度：O(m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
namespace method2 {
class Solution {
public:
    int minMaxWeight(int n, vector<vector<int>>& edges, int) {
        if (edges.size() < n - 1) {
            return -1;
        }

        vector<vector<pair<int, int>>> g(n);
        int max_w = 0;
        for (auto& e : edges) {
            int x = e[0], y = e[1], w = e[2];
            g[y].emplace_back(x, w);
            // 1. max_w 是滚动维护的历史最大值。新候选 w 不能改进时保留原值。
            max_w = max(max_w, w);
        }

        vector<int> vis(n);
        auto check = [&](int upper) -> bool {
            int left = n;
            auto dfs = [&](this auto&& dfs, int x) -> void {
                vis[x] = upper; // 避免每次二分重新创建 vis 数组
                left--;
                for (auto& [y, w] : g[x]) {
                    if (w <= upper && vis[y] != upper) {
                        dfs(y);
                    }
                }
            };
            dfs(0);
            return left == 0;
        };

        int left = 0, right = max_w + 1;
        while (left + 1 < right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = left + (right - left) / 2;
            (check(mid) ? right : left) = mid;
        }
        return right > max_w ? -1 : right;
    }
};
}

// 解法 3 · Dijkstra
// - 时间复杂度：$O(mlog U)$，其中 $m$ 是 $edges$ 的长度，$U$ 是所有边权的最大值。 - 空间复杂度：$O(m)$。 前置知识：Dijkstra 算法介绍。 也可以从 $0$ 出发，每次走当前能访问到的边中，边权最小的边，这类似 Dijkstra 求最短路。 本题是计算路径边权最大值，把 Dijkstra 算法中的 $+$ 改成 $max$ 即可。 最终答案为 $max(dis)$。 问：能否只用 DFS 做？每次优先访问边权小的边。
// 时间复杂度：O(mlog m)，其中 m 是 edges 的长度。 空间复杂度：O(m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
namespace method3 {
class Solution {
public:
    int minMaxWeight(int n, vector<vector<int>>& edges, int) {
        if (edges.size() < n - 1) {
            return -1;
        }

        vector<vector<pair<int, int>>> g(n);
        for (auto& e : edges) {
            int x = e[0], y = e[1], w = e[2];
            g[y].emplace_back(x, w);
        }

        vector<int> dis(n, INT_MAX);
        dis[0] = 0;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> pq;
        pq.emplace(0, 0); // (路径最大边权, 节点编号)
        while (!pq.empty()) {
            auto [d, x] = pq.top();
            pq.pop();
            if (d > dis[x]) {
                continue;
            }
            for (auto& [y, w] : g[x]) {
                int new_d = max(d, w);
                if (new_d < dis[y]) {
                    dis[y] = new_d;
                    pq.emplace(new_d, y);
                }
            }
        }

        int ans = ranges::max(dis);
        return ans == INT_MAX ? -1 : ans;
    }
};
}

using Solution = method1::Solution;
