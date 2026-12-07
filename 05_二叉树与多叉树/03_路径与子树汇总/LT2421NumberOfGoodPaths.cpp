// LeetCode 2421 · 好路径的数目 / Number of Good Paths · Hard
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1198
// https://leetcode.cn/problems/number-of-good-paths/
// 排序 + 并查集、枚举所有候选 (DFS)、枚举所有候选 (BFS)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2421.Number%20of%20Good%20Paths/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 并查集
// 好路径要求两端点的值不小于路径上任一点。 $n ≤ 3× 10^4$，枚举路径不可行。若按点值从小到大加入，则新点一定是当前连通块中的最大值，块内以该值为端点的路径均为好路径。 按 $vals$ 排序后并查集合并：仅与值不超过当前点的邻居合并，贡献为两块中值为 $v$ 的点数之积。单点路径先计入 $n$。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2421.Number%20of%20Good%20Paths/README.md
namespace method1 {
class Solution {
public:
    int numberOfGoodPaths(vector<int>& vals, vector<vector<int>>& edges) {
        int n = vals.size();
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find;
        find = [&](int x) {
            if (p[x] != x) {
                p[x] = find(p[x]);
            }
            return p[x];
        };
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        unordered_map<int, unordered_map<int, int>> size;
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = {vals[i], i};
            size[i][vals[i]] = 1;
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(arr.begin(), arr.end());
        int ans = n;
        for (auto [v, a] : arr) {
            for (int b : g[a]) {
                if (vals[b] > v) {
                    continue;
                }
                int pa = find(a), pb = find(b);
                if (pa != pb) {
                    ans += size[pa][v] * size[pb][v];
                    p[pa] = pb;
                    size[pb][v] += size[pa][v];
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选 (DFS)
// A good path starts and ends with nodes having the same value, and all nodes along the path have values less than or equal to that value. For each node, we can run a `dfs` to explore all reachable nodes where path values stay at or below the starting node's value. We count nodes with the same value as valid endpoints.
// 时间: O(n ^ 2) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
namespace method2 {
class Solution {
public:
    int numberOfGoodPaths(vector<int>& vals, vector<vector<int>>& edges) {
        int n = vals.size();
        vector<vector<int>> adj(n);
        for (auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
            adj[edge[1]].push_back(edge[0]);
        }

        int res = 0;
        for (int node = 0; node < n; node++) {
            res += dfs(node, node, -1, vals, adj);
        }
        return res;
    }

private:
    int dfs(int node, int startNode, int parent, vector<int>& vals, vector<vector<int>>& adj) {
        if (vals[node] > vals[startNode]) {
            return 0;
        }

        int res = 0;
        if (vals[node] == vals[startNode] && node >= startNode) {
            res += 1;
        }

        for (int child : adj[node]) {
            if (child == parent) {
                continue;
            }
            res += dfs(child, startNode, node, vals, adj);
        }
        return res;
    }
};
}

// 解法 3 · 枚举所有候选 (BFS)
// This is the same logic as the `dfs` approach but uses `bfs` instead. Starting from each node, we explore all reachable nodes using a queue, only visiting neighbors with values at or below the starting node's value. We count valid endpoints with matching values.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
namespace method3 {
class Solution {
public:
    int numberOfGoodPaths(vector<int>& vals, vector<vector<int>>& edges) {
        int n = vals.size();
        vector<vector<int>> adj(n);
        for (auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
            adj[edge[1]].push_back(edge[0]);
        }

        int res = 0;
        for (int startNode = 0; startNode < n; startNode++) {
            queue<int> q;
            unordered_set<int> visited;
            q.push(startNode);
            visited.insert(startNode);
            int count = 0;

            while (!q.empty()) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                int node = q.front();
                q.pop();
                if (vals[node] == vals[startNode] && node >= startNode) {
                    count++;
                }

                for (int child : adj[node]) {
                    if (visited.find(child) == visited.end() && vals[child] <= vals[startNode]) {
                        visited.insert(child);
                        q.push(child);
                    }
                }
            }

            res += count;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
