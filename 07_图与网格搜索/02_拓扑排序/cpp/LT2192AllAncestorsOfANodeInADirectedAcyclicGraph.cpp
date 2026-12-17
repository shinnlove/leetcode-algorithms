// LeetCode 2192 · 有向无环图中一个节点的所有祖先 / All Ancestors of a Node in a Directed Acyclic Graph · Medium
// 配套笔记  ../LT_2192_图与网格搜索_有向无环图中一个节点的所有祖先.md
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #809
// https://leetcode.cn/problems/all-ancestors-of-a-node-in-a-directed-acyclic-graph/
// BFS、BFS、排序、哈希集合、DFS、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2192.All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// DAG 中求每个点的全部祖先，并按编号升序。若对每个点反向 DFS，重复走入边较多时偏慢，且还要去重排序。 $n≤ 1000$，从每个点正向遍历子孙，把该点写入子孙的祖先列表， naturally 按起点编号有序。 先建邻接表，再对每个 $i$ 做 BFS，把 $i$ 追加到所有可达点。访问集合避免重复入队。 答案数组的每一行在插入时已按 $i$ 递增。 我们先根据二维数组 $edges$ 构建邻接表 $g$，其中 $g[i]$ 表示节点 $i$ 的所有后继节点。 然后我们从小到大枚举节点 $i$ 作为祖先节点，使用 BFS 搜索节点 $i$ 的所有后继节点，把节点 $i$ 加入这些后继节点的祖先列表中。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2192.All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> getAncestors(int n, vector<vector<int>>& edges) {
        vector<int> g[n];
        for (auto& e : edges) {
            g[e[0]].push_back(e[1]);
        }
        vector<vector<int>> ans(n);
        auto bfs = [&](int s) {
            queue<int> q;
            q.push(s);
            bool vis[n];
            memset(vis, 0, sizeof(vis));
            // 1. 记录已访问的位置 s。若其他路径也能到达这里，需要判断标记的有效期。
            vis[s] = true;
            while (q.size()) {
                int i = q.front();
                q.pop();
                for (int j : g[i]) {
                    if (!vis[j]) {
                        // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = true;
                        ans[j].push_back(s);
                        q.push(j);
                    }
                }
            }
        };
        for (int i = 0; i < n; ++i) {
            bfs(i);
        }
        return ans;
    }
};
}

// 解法 2 · BFS、排序、哈希集合
// 时间 O(／edges／)，空间 O(／edges／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
namespace method2 {
class Solution {
 public:
  vector<vector<int>> getAncestors(int n, vector<vector<int>>& edges) {
    vector<vector<int>> ans;
    vector<vector<int>> graph(n);
    vector<set<int>> ancestors(n);  //  {u: {ancestors}}
    vector<int> inDegrees(n);
    queue<int> q;

    // Build the graph.
    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].push_back(v);
      ++inDegrees[v];
    }

    // Perform topological sorting.
    for (int i = 0; i < n; ++i)
      if (inDegrees[i] == 0)
        q.push(i);

    while (!q.empty())
      // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
      for (int sz = q.size(); sz > 0; --sz) {
        const int u = q.front();
        q.pop();
        for (const int v : graph[u]) {
          ancestors[v].insert(u);
          std::copy(ancestors[u].begin(), ancestors[u].end(),
                    std::inserter(ancestors[v], ancestors[v].end()));
          if (--inDegrees[v] == 0)
            q.push(v);
        }
      }

    for (const set<int>& nodes : ancestors)
      ans.push_back({nodes.begin(), nodes.end()});

    return ans;
  }
};
}

// 解法 3 · DFS、哈希集合
// 对每个顶点搜索可达祖先，时间保守上界 O(V(V+E)+V² log V)，保存可达关系与结果 O(V²+E)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
namespace method3 {
class Solution {
 public:
  vector<vector<int>> getAncestors(int n, vector<vector<int>>& edges) {
    vector<vector<int>> ans(n);
    vector<vector<int>> graph(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].push_back(v);
    }

    for (int i = 0; i < n; ++i)
      dfs(graph, i, i, vector<bool>(n), ans);

    return ans;
  }

 private:
  void dfs(const vector<vector<int>>& graph, int u, int ancestor,
           vector<bool>&& seen, vector<vector<int>>& ans) {
    // 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
    seen[u] = true;
    for (const int v : graph[u]) {
      if (seen[v])
        continue;
      ans[v].push_back(ancestor);
      dfs(graph, v, ancestor, std::move(seen), ans);
    }
  }
};
}

using Solution = method1::Solution;
