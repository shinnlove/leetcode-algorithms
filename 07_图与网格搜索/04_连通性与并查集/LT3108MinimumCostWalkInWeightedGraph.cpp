// LeetCode 3108 · 带权图里旅途的最小代价 / Minimum Cost Walk in Weighted Graph · Hard
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1117
// https://leetcode.cn/problems/minimum-cost-walk-in-weighted-graph/
// 贪心 + 并查集、并查集、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3108.Minimum%20Cost%20Walk%20in%20Weighted%20Graph/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3108.%20Minimum%20Cost%20Walk%20in%20Weighted%20Graph
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 并查集
// 路径代价是沿途边权的按位与，多次经过边只会让结果不增。若对每个查询单独搜最短（最小与）路， $q$ 较大时重复遍历同一连通块。 正整数反复按位与只会单调变小，同一连通分量内走遍所有边得到的与值即该分量能达到的最小代价。不同分量之间不存在路径。 因此用并查集合并所有边，再对每个分量把其边权全部与进根上的 $g[root]$。查询时若两端同根则返回该值，同点为 $0$，否则为 $-1$。
// 时间复杂度 O((n + m + q) α(n))，空间复杂度 O(n)。其中 n, m 和 q 分别表示节点数、边数和查询数，而 α(n) 表示 Ackermann 函数的反函数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3108.Minimum%20Cost%20Walk%20in%20Weighted%20Graph/README.md
namespace method1 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    int getSize(int x) {
        return size[find(x)];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    vector<int> minimumCost(int n, vector<vector<int>>& edges, vector<vector<int>>& queries) {
        g = vector<int>(n, -1);
        uf = new UnionFind(n);
        for (auto& e : edges) {
            uf->unite(e[0], e[1]);
        }
        for (auto& e : edges) {
            int root = uf->find(e[0]);
            g[root] &= e[2];
        }
        vector<int> ans;
        for (auto& q : queries) {
            ans.push_back(f(q[0], q[1]));
        }
        return ans;
    }

private:
    UnionFind* uf;
    vector<int> g;

    int f(int u, int v) {
        if (u == v) {
            return 0;
        }
        int a = uf->find(u), b = uf->find(v);
        return a == b ? g[a] : -1;
    }
};
}

// 解法 2 · 并查集、位运算
// 先把关系映射到代表元，再对代表元做合并或比较。
// 时间 O(nlog^* n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3108.%20Minimum%20Cost%20Walk%20in%20Weighted%20Graph
namespace method2 {
class UnionFind {
 public:
  // 2^17 - 1 is the minimum number in the form 2^x - 1 > 10^5.
  UnionFind(int n) : id(n), rank(n), weight(n, (1 << 17) - 1) {
    iota(id.begin(), id.end(), 0);
  }

  void unionByRank(int u, int v, int w) {
    const int i = find(u);
    const int j = find(v);
    const int newWeight = weight[i] & weight[j] & w;
    weight[i] = newWeight;
    weight[j] = newWeight;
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

  int getMinCost(int u, int v) {
    if (u == v)
      return 0;
    const int i = find(u);
    const int j = find(v);
    return i == j ? weight[i] : -1;
  }

 private:
  vector<int> id;
  vector<int> rank;
  vector<int> weight;

  int find(int u) {
    return id[u] == u ? u : id[u] = find(id[u]);
  }
};

class Solution {
 public:
  vector<int> minimumCost(int n, vector<vector<int>>& edges,
                          vector<vector<int>>& queries) {
    vector<int> ans;
    UnionFind uf(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      const int w = edge[2];
      uf.unionByRank(u, v, w);
    }

    for (const vector<int>& query : queries) {
      const int u = query[0];
      const int v = query[1];
      ans.push_back(uf.getMinCost(u, v));
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
