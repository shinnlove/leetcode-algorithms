// LeetCode 1135 · 最低成本连通所有城市 / Connecting Cities With Minimum Cost · Medium
// 配套笔记  ../LT_1135_图与网格搜索_最低成本连通所有城市.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[1,2,5],[1,3,6],[2,3,1]]] → 6
// 自测  有多条等权边时，换用其中另一条边后，先检查是否仍然连通，再比较总权重。
// 07_图与网格搜索 / 05_生成树与关键边 · 全局 #1712
// https://leetcode.cn/problems/connecting-cities-with-minimum-cost/
// Kruskal 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1135.Connecting%20Cities%20With%20Minimum%20Cost/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Kruskal 算法
// 要以最小总造价连通 $n$ 座城，即求最小生成树。边按造价排序后，用并查集只合并尚不连通的端点并累加费用；连通块减至 $1$ 时已是一棵树。若边用尽仍多于一块，图不连通，返回 $-1$。
// 时间复杂度 O(m log m)，空间复杂度 O(n)。其中 m 和 n 分别为边数和顶点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1135.Connecting%20Cities%20With%20Minimum%20Cost/README.md
namespace method1 {
class Solution {
public:
    int minimumCost(int n, vector<vector<int>>& connections) {
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        sort(connections.begin(), connections.end(), [](auto& a, auto& b) { return a[2] < b[2]; });
        int ans = 0;
        function<int(int)> find = [&](int x) -> int {
            if (p[x] != x) {
                // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };
        for (auto& e : connections) {
            int x = e[0] - 1, y = e[1] - 1, cost = e[2];
            if (find(x) == find(y)) {
                continue;
            }
            p[find(x)] = find(y);
            // 2. 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cost;
            if (--n == 1) {
                return ans;
            }
        }
        return -1;
    }
};
}

// 解法 2 · 并查集、排序
// 时间 O(nlog^* n)，空间 (n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1135.%20Connecting%20Cities%20With%20Minimum%20Cost
namespace method2 {
class UnionFind {
 public:
  UnionFind(int n) : id(n), rank(n) {
    iota(id.begin(), id.end(), 0);
  }

  void unionByRank(int u, int v) {
    const int i = find(u);
    const int j = find(v);
    if (i == j)
      return;
    if (rank[i] < rank[j]) {
      id[i] = j;
    } else if (rank[i] > rank[j]) {
      id[j] = i;
    } else {
      id[i] = j;
      ++rank[j];
    }
  }

  int find(int u) {
    return id[u] == u ? u : id[u] = find(id[u]);
  }

 private:
  vector<int> id;
  vector<int> rank;
};

class Solution {
 public:
  int minimumCost(int n, vector<vector<int>>& connections) {
    int ans = 0;
    UnionFind uf(n + 1);

    // Sort by cost.
    ranges::sort(connections, ranges::less{},
                 [](const vector<int>& connection) { return connection[2]; });

    for (const vector<int>& connection : connections) {
      const int u = connection[0];
      const int v = connection[1];
      const int cost = connection[2];
      if (uf.find(u) == uf.find(v))
        continue;
      uf.unionByRank(u, v);
      // 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += cost;
    }

    const int root = uf.find(1);
    for (int i = 1; i <= n; ++i)
      if (uf.find(i) != root)
        return -1;

    return ans;
  }
};
}

using Solution = method1::Solution;
