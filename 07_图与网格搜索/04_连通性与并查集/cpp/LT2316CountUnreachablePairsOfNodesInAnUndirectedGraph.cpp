// LeetCode 2316 · 统计无向图中无法互相到达点对数 / Count Unreachable Pairs of Nodes in an Undirected Graph · Medium
// 配套笔记  ../LT_2316_图与网格搜索_统计无向图中无法互相到达点对数.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2],[1,2]]] → 0
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1188
// https://leetcode.cn/problems/count-unreachable-pairs-of-nodes-in-an-undirected-graph/
// DFS、显式栈、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2316.Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2316.%20Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 不可达点对来自不同连通块。 $n ≤ 10^5$，不宜枚举点对。块与块之间的对数等于块大小的两两乘积。 DFS 求出每个连通块大小 $t$，与此前所有块大小之和 $s$ 相乘累加，再把 $t$ 并入 $s$。每个点边只访问一次。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2316.Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph/README.md
namespace method1 {
class Solution {
public:
    long long countPairs(int n, vector<vector<int>>& edges) {
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        bool vis[n];
        memset(vis, 0, sizeof(vis));
        function<int(int)> dfs = [&](int i) {
            if (vis[i]) {
                return 0;
            }
            // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = true;
            int cnt = 1;
            for (int j : g[i]) {
                // 2. 本轮对 cnt 的贡献是 dfs(j)。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += dfs(j);
            }
            return cnt;
        };
        long long ans = 0, s = 0;
        for (int i = 0; i < n; ++i) {
            int t = dfs(i);
            ans += s * t;
            // 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
            s += t;
        }
        return ans;
    }
};
}

// 解法 2 · 显式栈
// 不可达点对来自不同连通块。 $n ≤ 10^5$，不宜枚举点对。块与块之间的对数等于块大小的两两乘积。 从块内一点递归走进邻居，链上的调用深度就是块的大小；Python 里 `sum` 的生成器还会再占一层，几百个点就会超出递归栈。块的大小与访问顺序无关。 因此每个连通块改用显式栈：入栈时标记，弹出时计数，只把未标记的邻居压入。块大小 $t$ 与此前各块大小之和 $s$ 相乘累加，再把 $t$ 并入 $s$。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2316.Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph/README.md
namespace method2 {
class Solution {
public:
    long long countPairs(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<char> vis(n);
        auto dfs = [&](int i) {
            if (vis[i]) {
                return 0;
            }
            // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = 1;
            int cnt = 0;
            vector<int> stk{i};
            while (!stk.empty()) {
                int u = stk.back();
                stk.pop_back();
                ++cnt;
                for (int j : g[u]) {
                    if (!vis[j]) {
                        // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = 1;
                        stk.push_back(j);
                    }
                }
            }
            return cnt;
        };
        long long ans = 0, s = 0;
        for (int i = 0; i < n; ++i) {
            int t = dfs(i);
            ans += s * t;
            // 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
            s += t;
        }
        return ans;
    }
};
}

// 解法 3 · DFS与前缀和
// 以 dfs(graph, i, seen) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2316.%20Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph
namespace method3 {
class Solution {
 public:
  long long countPairs(int n, vector<vector<int>>& edges) {
    long ans = 0;
    vector<vector<int>> graph(n);
    vector<bool> seen(n);
    int unreached = n;

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].push_back(v);
      graph[v].push_back(u);
    }

    for (int i = 0; i < n; ++i) {
      const int reached = dfs(graph, i, seen);
      unreached -= reached;
      ans += static_cast<long>(unreached) * reached;
    }
    return ans;
  }

 private:
  int dfs(const vector<vector<int>>& graph, int u, vector<bool>& seen) {
    if (seen[u])
      return 0;
    // 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
    seen[u] = true;
    return accumulate(graph[u].begin(), graph[u].end(), 1, [&](int acc, int v) {
      return acc + dfs(graph, v, seen);
    });
  }
};
}

using Solution = method1::Solution;
