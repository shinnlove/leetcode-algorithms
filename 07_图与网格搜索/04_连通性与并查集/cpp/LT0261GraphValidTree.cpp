// LeetCode 261 · 以图判树 / Graph Valid Tree · Medium
// 配套笔记  ../LT_0261_图与网格搜索_以图判树.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[0,1],[0,2],[0,3],[1,4]]] → true
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #784
// https://leetcode.cn/problems/graph-valid-tree/
// 并查集、DFS、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 无向图是树当且仅当连通且无环，边数必为 $n-1$。并查集在加边时若两端已同属一个集合则成环。 每合并一次连通分量减一，全部边处理完后分量应为 $1$。 判断是否是树，需要满足以下两个条件： 1. 边的数量等于节点数减一； 2. 不存在环。 我们可以使用并查集来判断是否存在环。遍历边，如果两个节点已经在同一个集合中，说明存在环。否则，我们将两个节点合并到同一个集合中。然后将连通分量的数量减一，最后判断连通分量的数量是否为 $1$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
namespace method1 {
class Solution {
public:
    bool validTree(int n, vector<vector<int>>& edges) {
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find = [&](int x) {
            if (p[x] != x) {
                // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };
        for (auto& e : edges) {
            int pa = find(e[0]), pb = find(e[1]);
            if (pa == pb) {
                return false;
            }
            p[pa] = pb;
            --n;
        }
        return n == 1;
    }
};
}

// 解法 2 · DFS
// 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 并查集按边检测环。也可先要求边数为 $n-1$，再从 $0$ 做 DFS，访问结点数等于 $n$ 则连通且无额外边。 我们也可以使用深度优先搜索来判断是否存在环。我们可以使用一个数组 $vis$ 来记录访问过的节点，搜索时，我们先将节点标记为已访问，然后遍历与该节点相邻的节点，如果相邻节点已经访问过，则跳过，否则递归访问相邻节点。最后，我们判断是否所有节点都被访问过，如果有未访问过的节点，说明无法构成树，返回 `false`。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
namespace method2 {
class Solution {
public:
    bool validTree(int n, vector<vector<int>>& edges) {
        if (edges.size() != n - 1) {
            return false;
        }
        vector<int> g[n];
        vector<int> vis(n);
        function<void(int)> dfs = [&](int i) {
            // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = true;
            --n;
            for (int j : g[i]) {
                if (!vis[j]) {
                    dfs(j);
                }
            }
        };
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        dfs(0);
        return n == 0;
    }
};
}

// 解法 3 · 广度优先搜索
// A graph is a valid tree if: 1. It has no cycles 2. It is fully connected Using BFS, we traverse the graph level by level. - If we ever reach a node that was already visited (and is not the parent) → a cycle exists. - After BFS, if all nodes are visited, the graph is connected. Also, a tree with `n` nodes can have at most `n - 1` edges.
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-tree.md
namespace method3 {
class Solution {
public:
    bool validTree(int n, vector<vector<int>>& edges) {
        if (edges.size() > n - 1) {
            return false;
        }

        vector<vector<int>> adj(n);
        for (const auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
            adj[edge[1]].push_back(edge[0]);
        }

        unordered_set<int> visit;
        queue<pair<int, int>> q;
        q.push({0, -1});  // {current node, parent node}
        visit.insert(0);

        while (!q.empty()) {
            auto [node, parent] = q.front();
            q.pop();
            for (int nei : adj[node]) {
                if (nei == parent) {
                    continue;
                }
                if (visit.count(nei)) {
                    return false;
                }
                visit.insert(nei);
                q.push({nei, node});
            }
        }

        return visit.size() == n;
    }
};
}

using Solution = method1::Solution;
