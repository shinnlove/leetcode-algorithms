// LeetCode 3372 · 连接两棵树后最大目标节点数目 I / Maximize the Number of Target Nodes After Connecting Trees I · Medium
// 配套笔记  ../LT_3372_二叉树与多叉树_连接两棵树后最大目标节点数目_I.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[2,3],[2,4]],[[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]],2] → [9,7,9,8,8]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1930
// https://leetcode.cn/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/
// 枚举 + DFS、枚举 + 显式栈、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3372.Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3372.%20Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + DFS
// 以 dfs(g2, i, -1, k - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 把第一棵树的 $i$ 连到第二棵的某个 $j$，目标节点是距离不超过 $k$ 的点。 $n,m ≤ 1000$，可对每个起点 DFS。 连边后， $i$ 侧贡献为深度 $≤ k$ 的点数； $j$ 侧深度预算变成 $k-1$。第二棵树上这个量与 $i$ 无关，取全局最大即可。 因此先算第二棵每个点深度 $≤ k-1$ 的点数的最大值 $t$，再对第一棵每个 $i$ 加上深度 $≤ k$ 的点数。
// 时间复杂度 O(n^2 + m^2)，空间复杂度 O(n + m)。其中 n 和 m 分别为两棵树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3372.Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I/README.md
namespace method1 {
class Solution {
public:
    vector<int> maxTargetNodes(vector<vector<int>>& edges1, vector<vector<int>>& edges2, int k) {
        auto g2 = build(edges2);
        int m = edges2.size() + 1;
        int t = 0;
        for (int i = 0; i < m; ++i) {
            // t 是滚动维护的历史最大值。新候选 dfs(g2, i, -1, k - 1) 不能改进时保留原值。
            t = max(t, dfs(g2, i, -1, k - 1));
        }

        auto g1 = build(edges1);
        int n = edges1.size() + 1;

        vector<int> ans(n, t);
        for (int i = 0; i < n; ++i) {
            ans[i] += dfs(g1, i, -1, k);
        }

        return ans;
    }

private:
    vector<vector<int>> build(const vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (const auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        return g;
    }

    int dfs(const vector<vector<int>>& g, int a, int fa, int d) {
        if (d < 0) {
            return 0;
        }
        int cnt = 1;
        for (int b : g[a]) {
            if (b != fa) {
                cnt += dfs(g, b, a, d - 1);
            }
        }
        return cnt;
    }
};
}

// 解法 2 · 枚举 + 显式栈
// 以 dfs(g2, i, -1, k - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 把第一棵树的节点 $i$ 连到第二棵树的某个节点 $j$，目标节点是距离不超过 $k$ 的点。 $n, m, k ≤ 1000$，对每个起点各走一遍是 $O(n^2 + m^2)$，约束内可行。 从起点递归进入孩子、剩余深度每次减一，链上 $k$ 接近 $n$ 时调用深度就是 $n$，会超出递归栈。点数只与“是否落在预算内”有关，与兄弟的访问顺序无关。 因此每个起点改用显式栈，栈帧是 $(\text{节点}, \text{父节点}, \text{剩余深度})$。弹出时计入该点；剩余深度为 $0$ 就不再扩展，否则把另一侧邻居以剩余深度减一压入。第二棵树的预算是 $k - 1$，与 $i$ 无关，取最大值后再加到第一棵每个起点上。
// 时间复杂度 O(n^2 + m^2)，空间复杂度 O(n + m)。其中 n 和 m 分别为两棵树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3372.Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I/README.md
namespace method2 {
class Solution {
public:
    vector<int> maxTargetNodes(vector<vector<int>>& edges1, vector<vector<int>>& edges2, int k) {
        auto g2 = build(edges2);
        int m = edges2.size() + 1;
        int t = 0;
        for (int i = 0; i < m; ++i) {
            // t 是滚动维护的历史最大值。新候选 dfs(g2, i, -1, k - 1) 不能改进时保留原值。
            t = max(t, dfs(g2, i, -1, k - 1));
        }

        auto g1 = build(edges1);
        int n = edges1.size() + 1;

        vector<int> ans(n, t);
        for (int i = 0; i < n; ++i) {
            ans[i] += dfs(g1, i, -1, k);
        }

        return ans;
    }

private:
    vector<vector<int>> build(const vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (const auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        return g;
    }

    int dfs(const vector<vector<int>>& g, int a, int fa, int d) {
        if (d < 0) {
            return 0;
        }
        int cnt = 0;
        vector<array<int, 3>> stk{{a, fa, d}};
        while (!stk.empty()) {
            auto [u, p, rem] = stk.back();
            stk.pop_back();
            ++cnt;
            if (rem == 0) {
                continue;
            }
            for (int b : g[u]) {
                if (b != p) {
                    stk.push_back({b, u, rem - 1});
                }
            }
        }
        return cnt;
    }
};
}

// 解法 3 · DFS与位运算
// 以 dfs(graph2, i, -1, k - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(k(n + m))，空间 O(n + m)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3372.%20Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I
namespace method3 {
class Solution {
 public:
  vector<int> maxTargetNodes(vector<vector<int>>& edges1,
                             vector<vector<int>>& edges2, int k) {
    vector<int> ans;
    const vector<vector<int>> graph1 = buildGraph(edges1);
    const vector<vector<int>> graph2 = buildGraph(edges2);
    int maxReachableInGraph2 = 0;

    if (k > 0)
      for (int i = 0; i < edges2.size() + 1; ++i)
        maxReachableInGraph2 =
            max(maxReachableInGraph2, dfs(graph2, i, -1, k - 1));

    for (int i = 0; i < edges1.size() + 1; ++i)
      ans.push_back(maxReachableInGraph2 + dfs(graph1, i, -1, k));

    return ans;
  }

 private:
  // Returns the number of nodes that can be reached from u with k steps.
  int dfs(const vector<vector<int>>& graph, int u, int prev, int k) {
    if (k == 0)
      return 1;
    int res = 0;
    for (const int v : graph[u])
      if (v != prev)
        res += dfs(graph, v, u, k - 1);
    return 1 + res;
  }

  vector<vector<int>> buildGraph(const vector<vector<int>>& edges) {
    vector<vector<int>> graph(edges.size() + 1);
    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].push_back(v);
      graph[v].push_back(u);
    }
    return graph;
  }
};
}

using Solution = method1::Solution;
