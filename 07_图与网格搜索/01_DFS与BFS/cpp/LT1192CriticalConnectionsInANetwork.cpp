// LeetCode 1192 · 查找集群内的关键连接 / Critical Connections in a Network · Hard
// 配套笔记  ../LT_1192_图与网格搜索_查找集群内的关键连接.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[0,1],[1,2],[2,0],[1,3]]] → [[1,3]]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #579
// https://leetcode.cn/problems/critical-connections-in-a-network/
// Tarjan 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1192.Critical%20Connections%20in%20a%20Network/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Tarjan 算法
// 关键连接即桥：删除后连通分量增加。对每条边判断连通性若用并查集或 BFS，边数大时达不到要求。Tarjan 在一次 DFS 中维护发现序 $dfn$ 与最早返祖 $low$，树边满足 $low[v]>dfn[u]$ 时即为桥。无向图需跳过父边，避免把树边误当返祖。
// 每个顶点、每条边访问常数次，时间及邻接表空间 O(V+E)，DFS 调用栈 O(V)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1192.Critical%20Connections%20in%20a%20Network/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> criticalConnections(int n, vector<vector<int>>& connections) {
        int now = 0;
        vector<int> dfn(n);
        vector<int> low(n);
        vector<int> g[n];
        for (auto& e : connections) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<vector<int>> ans;
        function<void(int, int)> tarjan = [&](int a, int fa) -> void {
            dfn[a] = low[a] = ++now;
            for (int b : g[a]) {
                if (b == fa) {
                    continue;
                }
                if (!dfn[b]) {
                    tarjan(b, a);
                    low[a] = min(low[a], low[b]);
                    if (low[b] > dfn[a]) {
                        ans.push_back({a, b});
                    }
                } else {
                    low[a] = min(low[a], dfn[b]);
                }
            }
        };
        tarjan(0, -1);
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/critical-connections-in-a-network.cpp
namespace method2 {
// Time:  O(|V| + |E|)
// Space: O(|V| + |E|)

// variant of Tarjan's algorithm (https://www.geeksforgeeks.org/bridge-in-a-graph/)
class Solution {
public:
    vector<vector<int>> criticalConnections(int n, vector<vector<int>>& connections) {
        vector<vector<int>> edges(n);
        int idx = 0;
        vector<int> lowlinks(n);
        vector<bool> lookup(n);
        vector<vector<int>> result;
        for (const auto& c : connections) {
            edges[c.front()].emplace_back(c.back());
            edges[c.back()].emplace_back(c.front());
        }
        dfs(edges, -1, 0, &idx, &lowlinks, &lookup, &result);
        return result;
    }

private:
    void dfs(const vector<vector<int>>& edges,
             int parent, int u,
             int *idx, vector<int> *lowlinks,
             vector<bool> *lookup, vector<vector<int>> *result) {

        if ((*lookup)[u]) {
            return;
        }
        (*lookup)[u] = true;
        const auto curr_idx = (*lowlinks)[u] = (*idx)++;
        for (const auto& v : edges[u]) {
            if (v == parent) {
                continue;
            }
            dfs(edges, u, v, idx, lowlinks, lookup, result);
            (*lowlinks)[u] = min((*lowlinks)[u], (*lowlinks)[v]);
            if ((*lowlinks)[v] > curr_idx) {
                // if any lowlink of neighbors is larger than curr_idx
                result->push_back({u, v});
            }
        }
    }
};
}

using Solution = method1::Solution;
