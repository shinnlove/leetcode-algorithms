// LeetCode 1129 · 颜色交替的最短路径 / Shortest Path with Alternating Colors · Medium
// 配套笔记  ../LT_1129_图与网格搜索_颜色交替的最短路径.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2]],[]] → [0,1,-1]
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1142
// https://leetcode.cn/problems/shortest-path-with-alternating-colors/
// BFS、广度优先搜索 - II、深度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1129.Shortest%20Path%20with%20Alternating%20Colors/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-path-with-alternating-colors.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 边有红蓝两种颜色，相邻边必须异色，同一结点可能因到达颜色不同而需要分别访问。把状态定为 $(\text{结点},\text{上一条边颜色})$，从 $0$ 分别以红、蓝虚边出发做 BFS，首次到达某结点的层数即最短路。 按颜色分存邻接表，扩展时翻转颜色，避免走同色边。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1129.Shortest%20Path%20with%20Alternating%20Colors/README.md
namespace method1 {
class Solution {
public:
    vector<int> shortestAlternatingPaths(int n, vector<vector<int>>& redEdges, vector<vector<int>>& blueEdges) {
        vector<vector<vector<int>>> g(2, vector<vector<int>>(n));
        for (auto& e : redEdges) {
            g[0][e[0]].push_back(e[1]);
        }
        for (auto& e : blueEdges) {
            g[1][e[0]].push_back(e[1]);
        }
        queue<pair<int, int>> q;
        q.emplace(0, 0);
        q.emplace(0, 1);
        bool vis[n][2];
        memset(vis, false, sizeof vis);
        vector<int> ans(n, -1);
        int d = 0;
        while (!q.empty()) {
            // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                auto [i, c] = q.front();
                q.pop();
                if (ans[i] == -1) {
                    ans[i] = d;
                }
                // 2. 记录已访问的位置 i, c。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i][c] = true;
                c ^= 1;
                for (int& j : g[c][i]) {
                    if (!vis[j][c]) {
                        q.emplace(j, c);
                    }
                }
            }
            ++d;
        }
        return ans;
    }
};
}

// 解法 2 · 广度优先搜索 - II
// This approach uses a cleaner state representation. Instead of tracking the edge color explicitly, we use `0` for red and `1` for blue, and toggle between them using XOR (`color ^ 1`). We maintain a 2D distance array where `dist[node][color]` stores the shortest distance to reach `node` when the last edge used was `color`. Starting from node `0` with both colors as valid starting points, we relax edges only when we find a sh…
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-path-with-alternating-colors.md
namespace method2 {
class Solution {
public:
    vector<int> shortestAlternatingPaths(int n, vector<vector<int>>& redEdges, vector<vector<int>>& blueEdges) {
        vector<vector<int>> red = buildGraph(n, redEdges);
        vector<vector<int>> blue = buildGraph(n, blueEdges);
        vector<vector<int>> adj[] = {red, blue};

        const int INF = 1e6;
        vector<vector<int>> dist(n, vector<int>(2, INF));
        dist[0][0] = dist[0][1] = 0;

        queue<pair<int, int>> q;
        q.push({0, 0});
        q.push({0, 1});

        while (!q.empty()) {
            auto [node, color] = q.front();q.pop();
            for (int nei : adj[color][node]) {
                if (dist[nei][color ^ 1] > dist[node][color] + 1) {
                    dist[nei][color ^ 1] = dist[node][color] + 1;
                    q.push({nei, color ^ 1});
                }
            }
        }

        vector<int> answer(n, -1);
        for (int i = 0; i < n; i++) {
            answer[i] = min(dist[i][0], dist[i][1]);
            if (answer[i] == INF) answer[i] = -1;
        }
        return answer;
    }

private:
    vector<vector<int>> buildGraph(int n, vector<vector<int>>& edges) {
        vector<vector<int>> adj(n);
        for (auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
        }
        return adj;
    }
};
}

// 解法 3 · 深度优先搜索
// 以 dfs(0, 0, adj, dist) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// While `BFS` is typically preferred for shortest path problems, `DFS` can also work here because we are tracking distances and only updating when we find a shorter path. The recursion naturally handles the alternating color constraint. We start `DFS` from node `0` twice: once beginning with red edges and once with blue. Whenever we find a shorter path to a node with a particular ending color, we update the distance and conti…
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-path-with-alternating-colors.md
namespace method3 {
class Solution {
public:
    vector<int> shortestAlternatingPaths(int n, vector<vector<int>>& redEdges, vector<vector<int>>& blueEdges) {
        vector<vector<int>> adj[2] = {buildGraph(n, redEdges), buildGraph(n, blueEdges)};

        int INF = numeric_limits<int>::max();
        vector<vector<int>> dist(n, vector<int>(2, INF));
        dist[0][0] = dist[0][1] = 0;

        dfs(0, 0, adj, dist);
        dfs(0, 1, adj, dist);

        vector<int> answer(n, -1);
        for (int i = 0; i < n; i++) {
            answer[i] = min(dist[i][0], dist[i][1]);
            if (answer[i] == INF) answer[i] = -1;
        }
        return answer;
    }

private:
    void dfs(int node, int color, vector<vector<int>> adj[], vector<vector<int>>& dist) {
        for (int nei : adj[color][node]) {
            if (dist[nei][color ^ 1] > dist[node][color] + 1) {
                dist[nei][color ^ 1] = dist[node][color] + 1;
                dfs(nei, color ^ 1, adj, dist);
            }
        }
    }

    vector<vector<int>> buildGraph(int n, vector<vector<int>>& edges) {
        vector<vector<int>> adj(n);
        for (auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
        }
        return adj;
    }
};
}

using Solution = method1::Solution;
