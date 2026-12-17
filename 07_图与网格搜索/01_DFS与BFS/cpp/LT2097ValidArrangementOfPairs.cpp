// LeetCode 2097 · 合法重新排列数对 / Valid Arrangement of Pairs · Hard
// 配套笔记  ../LT_2097_图与网格搜索_合法重新排列数对.md
// 手算样例 1（参数列表 → 参考结果）  [[[5,1],[4,5],[11,9],[9,4]]] → [[11,9],[9,4],[4,5],[5,1]]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1830
// https://leetcode.cn/problems/valid-arrangement-of-pairs/
// 欧拉路径、哈希计数、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2097.Valid%20Arrangement%20of%20Pairs/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2097.%20Valid%20Arrangement%20of%20Pairs
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 欧拉路径
// 以 dfs(v) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// $m$ 达到 $10^5$，把数对全排列再检查首尾相接无法通过。 合法排列要求每条有向边恰好用一次，开销在寻找这条顺序。 每个数对 $[u,v]$ 是从 $u$ 到 $v$ 的边，题目保证存在欧拉路径。出度比入度多 $1$ 的点是唯一起点。若所有点出入度相等，从任意有出边的点出发都可以，代码取 $pairs[0][0]$。 因此用邻接表保存尚未使用的出边。Hierholzer 先弹出一条边并递归走完，返回后再把这条边记入答案，最后整体反转。后序记录是因为死胡同必须先写入，回到分叉点再走剩下的边。
// 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是 pairs 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2097.Valid%20Arrangement%20of%20Pairs/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {
        unordered_map<int, vector<pair<int, int>>> g;
        unordered_map<int, int> indeg;

        for (int i = 0; i < pairs.size(); i++) {
            int u = pairs[i][0], v = pairs[i][1];
            g[u].emplace_back(v, i);
            indeg[v]++;
        }

        int start = pairs[0][0];
        for (auto& [u, vs] : g) {
            if (vs.size() == indeg[u] + 1) {
                start = u;
                break;
            }
        }

        vector<vector<int>> ans;
        auto dfs = [&](this auto&& dfs, int u) -> void {
            while (!g[u].empty()) {
                auto [v, i] = g[u].back();
                g[u].pop_back();
                dfs(v);
                ans.push_back(pairs[i]);
            }
        };

        dfs(start);
        ranges::reverse(ans);
        return ans;
    }
};
}

// 解法 2 · 哈希计数、栈
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2097.%20Valid%20Arrangement%20of%20Pairs
namespace method2 {
class Solution {
 public:
  vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {
    vector<vector<int>> ans;
    unordered_map<int, stack<int>> graph;
    unordered_map<int, int> outDegree;
    unordered_map<int, int> inDegrees;

    for (const vector<int>& pair : pairs) {
      const int start = pair[0];
      const int end = pair[1];
      graph[start].push(end);
      ++outDegree[start];
      ++inDegrees[end];
    }

    const int startNode = getStartNode(graph, outDegree, inDegrees, pairs);
    euler(graph, startNode, ans);
    ranges::reverse(ans);
    return ans;
  }

 private:
  int getStartNode(const unordered_map<int, stack<int>>& graph,
                   unordered_map<int, int>& outDegree,
                   unordered_map<int, int>& inDegrees,
                   const vector<vector<int>>& pairs) {
    for (const auto& [u, _] : graph)
      if (outDegree[u] - inDegrees[u] == 1)
        return u;
    return pairs[0][0];  // Arbitrarily choose a node.
  }

  void euler(unordered_map<int, stack<int>>& graph, int u,
             vector<vector<int>>& ans) {
    auto& stack = graph[u];
    while (!stack.empty()) {
      const int v = stack.top();
      stack.pop();
      euler(graph, v, ans);
      ans.push_back({u, v});
    }
  }
};
}

// 解法 3 · Hierholzer Algorithm
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/valid-arrangement-of-pairs.cpp
namespace method3 {
// Time:  O(|V| + |E|)
// Space: O(|V| + |E|)

// Hierholzer Algorithm
class Solution {
public:
    vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {
        unordered_map<int, vector<int>> adj;
        unordered_map<int, int> degree;
        for (const auto& pair : pairs) {
            adj[pair[0]].emplace_back(pair[1]);
            ++degree[pair[0]];
            --degree[pair[1]];
        }
        int x = -1;
        for (auto& [k, v] : degree) {
            if (v == 1) {
                x = k;
                break;
            }
            if (x == -1) {
                x = k;
            }
        }
        vector<int> route;
        vector<int> stk = {x};
        while (!empty(stk)) {
            while (!empty(adj[stk.back()])) { 
                auto x = adj[stk.back()].back();
                adj[stk.back()].pop_back();
                stk.emplace_back(x);
                
            }
            route.emplace_back(stk.back());
            stk.pop_back();
        }
        reverse(begin(route), end(route));
        vector<vector<int>> result;
        for (int i = 0; i + 1 < size(route); ++i) {
            result.push_back({route[i], route[i + 1]});
        }
        return result;
    }
};
}

using Solution = method1::Solution;
