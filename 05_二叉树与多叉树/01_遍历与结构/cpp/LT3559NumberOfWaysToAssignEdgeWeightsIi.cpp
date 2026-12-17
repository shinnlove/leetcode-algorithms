// LeetCode 3559 · 给边赋权值的方案数 II / Number of Ways to Assign Edge Weights II · Hard
// 配套笔记  ../LT_3559_二叉树与多叉树_给边赋权值的方案数_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2]],[[1,1],[1,2]]] → [0,1]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1454
// https://leetcode.cn/problems/number-of-ways-to-assign-edge-weights-ii/
// LCA + 数学、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3559.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3559.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · LCA + 数学
// 上一题只有一条根到最深叶的路径；此处每次询问一条 $u$– $v$ 路径，条数 $d = depth[u]+depth[v]-2·depth[lca]$。 方案数仍为 $2^{d-1}$。BFS 加倍增预处理 LCA，并预处理 $2$ 的幂，每个询问 $O(log n)$。
// 时间复杂度 O((n + q) log n)，空间复杂度 O(n log n)。其中 n 是节点数， q 是询问数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3559.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> assignEdgeWeights(vector<vector<int>>& edges, vector<vector<int>>& queries) {
        int n = edges.size() + 1;
        int m = 32 - __builtin_clz(n);
        vector<vector<int>> g(n + 1);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        vector<vector<int>> f(n + 1, vector<int>(m));
        vector<int> p(n + 1), depth(n + 1);
        queue<int> q;
        q.push(1);
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            f[i][0] = p[i];
            for (int j = 1; j < m; ++j) {
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
            for (int j : g[i]) {
                if (j != p[i]) {
                    p[j] = i;
                    depth[j] = depth[i] + 1;
                    q.push(j);
                }
            }
        }
        const int mod = 1e9 + 7;
        vector<int> pow2(n, 1);
        for (int i = 1; i < n; ++i) {
            pow2[i] = pow2[i - 1] * 2 % mod;
        }
        vector<int> ans;
        for (auto& qq : queries) {
            int u = qq[0], v = qq[1];
            int x = u, y = v;
            if (depth[x] < depth[y]) {
                swap(x, y);
            }
            for (int j = m - 1; ~j; --j) {
                if (depth[x] - depth[y] >= (1 << j)) {
                    x = f[x][j];
                }
            }
            for (int j = m - 1; ~j; --j) {
                if (f[x][j] != f[y][j]) {
                    x = f[x][j];
                    y = f[y][j];
                }
            }
            if (x != y) {
                x = p[x];
            }
            int d = depth[u] + depth[v] - 2 * depth[x];
            ans.push_back(d == 0 ? 0 : pow2[d - 1]);
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 时间 O(nlog n + qlog n)，空间 O(n + q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3559.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II
namespace method2 {
class Solution {
 public:
  vector<int> assignEdgeWeights(vector<vector<int>>& edges,
                                vector<vector<int>>& queries) {
    const int n = edges.size() + 1;
    vector<int> ans;
    vector<int> depth(n + 1);
    vector<vector<int>> graph(n + 1);
    vector<vector<int>> parent(kLog, vector<int>(n + 1, -1));

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].push_back(v);
      graph[v].push_back(u);
    }

    dfs(1, -1, graph, parent, depth);

    for (int k = 1; k < kLog; ++k)
      for (int v = 1; v <= n; ++v)
        if (parent[k - 1][v] != -1)
          parent[k][v] = parent[k - 1][parent[k - 1][v]];

    for (const vector<int>& query : queries) {
      const int u = query[0];
      const int v = query[1];
      if (u == v) {
        ans.push_back(0);
      } else {
        const int a = lca(u, v, parent, depth);
        const int d = depth[u] + depth[v] - 2 * depth[a];
        ans.push_back(modPow(2, d - 1));
      }
    }

    return ans;
  }

 private:
  static constexpr int kMod = 1'000'000'007;
  static constexpr int kLog = 17;  // since 2^17 > 1e5

  void dfs(int u, int p, const vector<vector<int>>& graph,
           vector<vector<int>>& parent, vector<int>& depth) {
    parent[0][u] = p;
    for (const int v : graph[u])
      if (v != p) {
        depth[v] = depth[u] + 1;
        dfs(v, u, graph, parent, depth);
      }
  }

  int lca(int u, int v, const vector<vector<int>>& parent,
          const vector<int>& depth) {
    if (depth[u] < depth[v])
      swap(u, v);

    for (int k = kLog - 1; k >= 0; --k)
      if (parent[k][u] != -1 && depth[parent[k][u]] >= depth[v])
        u = parent[k][u];

    if (u == v)
      return u;

    for (int k = kLog - 1; k >= 0; --k)
      if (parent[k][u] != -1 && parent[k][u] != parent[k][v]) {
        u = parent[k][u];
        v = parent[k][v];
      }

    return parent[0][u];
  }

  long modPow(long x, long n) {
    if (n == 0)
      return 1;
    if (n % 2 == 1)
      return x * modPow(x % kMod, (n - 1)) % kMod;
    return modPow(x * x % kMod, (n / 2)) % kMod;
  }
};
}

// 解法 3 · 显式栈深搜, Tarjan's Offline LCA Algorithm, 组合计数
// 时间 O(n + q)，辅助 O(n + q)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-ways-to-assign-edge-weights-ii.cpp
namespace method3 {
// Time:  O(n + q)
// Space: O(n + q)

class UnionFind {
public:
    UnionFind(int n)
        : set_(n)
        , rank_(n) { 
        iota(begin(set_), end(set_), 0);
    }

    int find_set(int x) {
        vector<int> stk;
        while (set_[x] != x) {  // path compression
            stk.emplace_back(x);
            x = set_[x];
        }
        while (!empty(stk)) {
            const int y = stk.back(); stk.pop_back();
            set_[y] = x;
        }
        return x;
    }

    bool union_set(int x, int y) {
        x = find_set(x), y = find_set(y);
        if (x == y) {
            return false;
        }
        if (rank_[x] > rank_[y]) {
            swap(x, y);
        }
        set_[x] = y;  // Union by rank.
        if (rank_[x] == rank_[y]) {
            ++rank_[y];
        }
        return true;
    }

private:
    vector<int> set_;
    vector<int> rank_;
};

// iterative dfs, Tarjan's Offline LCA Algorithm, combinatorics
class Solution {
public:
    vector<int> assignEdgeWeights(vector<vector<int>>& edges, vector<vector<int>>& queries) {
        static const int MOD = 1e9 + 7;

        vector<vector<int>> adj(size(edges) + 1);
        for (const auto& e : edges) {
            adj[e[0] - 1].emplace_back(e[1] - 1);
            adj[e[1] - 1].emplace_back(e[0] - 1);
        }
        const auto& iter_dfs = [&]() {
            vector<bool> lookup(size(adj));
            vector<vector<int>> lookup2(size(adj));
            for (int i = 0; i < size(queries); ++i) {
                for (const auto& x : queries[i]) {
                    lookup2[x - 1].emplace_back(i);
                }
            }
            UnionFind uf(size(adj));
            vector<int> ancestor(size(adj));
            iota(begin(ancestor), end(ancestor), 0);
            vector<int> dist(size(adj));
            vector<int> result(size(queries));
            vector<tuple<int, int, int, int>> stk = {{1, 0, -1, -1}};
            while (!empty(stk)) {
                const auto [step, u, p, i] = stk.back(); stk.pop_back();
                if (step == 1) {
                    for (const auto& i : lookup2[u]) {
                        if (queries[i][0] == queries[i][1]) {
                            continue;
                        }
                        result[i] += dist[u];
                        for (const auto& x : queries[i]) {
                            if (lookup[x - 1]) {
                                result[i] -= 2 * dist[ancestor[uf.find_set(x - 1)]];
                            }
                        }
                    }
                    lookup[u] = true;
                    stk.emplace_back(2, u, -1, 0);
                } else if (step == 2) {
                    if (i == size(adj[u])) {
                        continue;
                    }
                    const auto& v = adj[u][i];
                    stk.emplace_back(2, u, -1, i + 1);
                    if (lookup[v]) {
                        continue;
                    }
                    dist[v] = dist[u] + 1;
                    stk.emplace_back(3, v, u, -1);
                    stk.emplace_back(1, v, -1, -1);
                } else if (step == 3) {
                    uf.union_set(u, p);
                    ancestor[uf.find_set(p)] = p;
                }
            }
            return result;
        };

        const auto& result = iter_dfs();
        vector<int> POW2(size(adj) - 1, 1);
        for (int i = 0; i + 1 < size(POW2); ++i) {
            POW2[i + 1] = (POW2[i] * 2) % MOD;
        }
        vector<int> ret(size(result));
        for (int i = 0; i < size(ret); ++i) {
            ret[i] = result[i] - 1 >= 0 ? POW2[result[i] - 1] : 0;
        }
        return ret;
    }
};
}

using Solution = method1::Solution;
