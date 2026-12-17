// LeetCode 2127 · 参加会议的最多员工数 / Maximum Employees to Be Invited to a Meeting · Hard
// 配套笔记  ../LT_2127_图与网格搜索_参加会议的最多员工数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,2,1,2]] → 3
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1410
// https://leetcode.cn/problems/maximum-employees-to-be-invited-to-a-meeting/
// 图的最大环 + 最长链
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2127.Maximum%20Employees%20to%20Be%20Invited%20to%20a%20Meeting/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 图的最大环 + 最长链
// 每人恰好喜欢一人，图由若干基环内向树组成。圆桌要求相邻都互相喜欢，因而要么坐在同一个环上，要么利用长度为 $2$ 的互喜欢对把两侧的链拼在一起。不同环互不连通，不能混坐。 环长至少为 $3$ 时，只能取该环本身，答案候选为全局最长环。所有长度为 $2$ 的环彼此可以同时入席，各自再接上指向该点的最长入链，这些链的长度可在拓扑消点后得到。 为此分别求最大环长，以及所有二元环上 $dist$ 之和，取较大者。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 favorite 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2127.Maximum%20Employees%20to%20Be%20Invited%20to%20a%20Meeting/README.md
namespace method1 {
class Solution {
public:
    int maximumInvitations(vector<int>& favorite) {
        return max(maxCycle(favorite), topologicalSort(favorite));
    }

    int maxCycle(vector<int>& fa) {
        int n = fa.size();
        vector<bool> vis(n);
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) continue;
            vector<int> cycle;
            int j = i;
            while (!vis[j]) {
                cycle.push_back(j);
                // 1. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                vis[j] = true;
                j = fa[j];
            }
            for (int k = 0; k < cycle.size(); ++k) {
                if (cycle[k] == j) {
                    // 2. ans 是滚动维护的历史最大值。新候选 (int) cycle.size() - k 不能改进时保留原值。
                    ans = max(ans, (int) cycle.size() - k);
                    break;
                }
            }
        }
        return ans;
    }

    int topologicalSort(vector<int>& fa) {
        int n = fa.size();
        vector<int> indeg(n);
        vector<int> dist(n, 1);
        for (int v : fa) ++indeg[v];
        queue<int> q;
        for (int i = 0; i < n; ++i)
            if (indeg[i] == 0) q.push(i);
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            dist[fa[i]] = max(dist[fa[i]], dist[i] + 1);
            // 3. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
            if (--indeg[fa[i]] == 0) q.push(fa[i]);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i)
            if (i == fa[fa[i]]) ans += dist[i];
        return ans;
    }
};
}

// 解法 2 · 广度优先搜索、哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2127.%20Maximum%20Employees%20to%20Be%20Invited%20to%20a%20Meeting
namespace method2 {
enum class State { kInit, kVisiting, kVisited };

class Solution {
 public:
  int maximumInvitations(vector<int>& favorite) {
    const int n = favorite.size();
    int sumComponentsLength = 0;  // the component: a -> b -> c <-> x <- y
    vector<vector<int>> graph(n);
    vector<int> inDegrees(n);
    vector<int> maxChainLength(n, 1);
    queue<int> q;

    // Build the graph.
    for (int i = 0; i < n; ++i) {
      graph[i].push_back(favorite[i]);
      ++inDegrees[favorite[i]];
    }

    // Perform topological sorting.
    for (int i = 0; i < n; ++i)
      if (inDegrees[i] == 0)
        q.push(i);

    while (!q.empty()) {
      const int u = q.front();
      q.pop();
      for (const int v : graph[u]) {
        if (--inDegrees[v] == 0)
          q.push(v);
        maxChainLength[v] = max(maxChainLength[v], 1 + maxChainLength[u]);
      }
    }

    for (int i = 0; i < n; ++i)
      if (favorite[favorite[i]] == i)
        // i <-> favorite[i] (the cycle's length = 2)
        sumComponentsLength += maxChainLength[i] + maxChainLength[favorite[i]];

    int maxCycleLength = 0;  // the cycle : a -> b -> c -> a
    vector<int> parent(n, -1);
    vector<bool> seen(n);
    vector<State> states(n);

    for (int i = 0; i < n; ++i)
      if (!seen[i])
        findCycle(graph, i, parent, seen, states, maxCycleLength);

    return max(sumComponentsLength / 2, maxCycleLength);
  }

 private:
  void findCycle(const vector<vector<int>>& graph, int u, vector<int>& parent,
                 vector<bool>& seen, vector<State>& states,
                 int& maxCycleLength) {
    // 1. 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
    seen[u] = true;
    states[u] = State::kVisiting;

    for (const int v : graph[u]) {
      if (!seen[v]) {
        parent[v] = u;
        findCycle(graph, v, parent, seen, states, maxCycleLength);
      } else if (states[v] == State::kVisiting) {
        // Find the cycle's length.
        int curr = u;
        int cycleLength = 1;
        while (curr != v) {
          curr = parent[curr];
          ++cycleLength;
        }
        // 2. maxCycleLength 是滚动维护的历史最大值。新候选 cycleLength 不能改进时保留原值。
        maxCycleLength = max(maxCycleLength, cycleLength);
      }
    }

    states[u] = State::kVisited;
  }
};
}

// 解法 3 · 广度优先搜索、哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-employees-to-be-invited-to-a-meeting.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int maximumInvitations(vector<int>& favorite) {
        vector<vector<int>> inv_adj(size(favorite));
        for (int u = 0; u < size(favorite); ++u) {
            inv_adj[favorite[u]].emplace_back(u);
        }
        int result = 0, cycle_2s = 0;
        for (const auto& [u, l] : find_cycles(favorite)) {
            if (l > 2) {
                // result 是滚动维护的历史最大值。新候选 l 不能改进时保留原值。
                result = max(result, l);
                continue;
            }
            cycle_2s += bfs(inv_adj, u, favorite[u]) + bfs(inv_adj, favorite[u], u);
        }
        return max(result, cycle_2s);
    }

private:
    vector<pair<int, int>> find_cycles(const vector<int>& adj) {
        vector<pair<int, int>> result;
        vector<bool> lookup(size(adj));
        for (int i = 0; i < size(adj); ++i) {
            unordered_map<int, int> cnt;
            int u = i;
            while (!lookup[u]) {
                lookup[u] = true;
                cnt[u] = size(cnt);
                u = adj[u];
            }
            if (cnt.count(u)) {
                result.emplace_back(u, size(cnt) - cnt[u]);
            }
        }
        return result;
    }

    int bfs(const vector<vector<int>>& adj, int u, int exclude) {
        int result = 0;
        vector<int> q = {u};
        while (!empty(q)) {
            ++result;
            vector<int> new_q;
            for (const auto& u : q) {
                for (const auto& v : adj[u]) {
                    if (v == exclude) {
                        continue;
                    }
                    new_q.emplace_back(v);
                }
            }
            q = move(new_q);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
