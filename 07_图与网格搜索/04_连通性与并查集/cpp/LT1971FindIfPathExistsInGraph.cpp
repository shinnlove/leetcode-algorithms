// LeetCode 1971 · 寻找图中是否存在路径 / Find if Path Exists in Graph · Easy
// 配套笔记  ../LT_1971_图与网格搜索_寻找图中是否存在路径.md
// 无向图连通性，可 DFS/BFS 或并查集。
// 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2],[2,0]],0,2] → true
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #421
// https://leetcode.cn/problems/find-if-path-exists-in-graph/
// DFS、BFS、并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 无向图上判断两点是否连通。建邻接表后 DFS，用访问集合避免环路，到达终点即成功。时间与点数边数线性。 我们首先将 $edges$ 转换成邻接表 $g$，然后使用 DFS，判断是否存在从 $source$ 到 $destination$ 的路径。 过程中，我们用数组 $vis$ 记录已经访问过的顶点，避免重复访问。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
namespace method1 {
class Solution {
public:
    bool validPath(int n, vector<vector<int>>& edges, int source, int destination) {
        vector<int> g[n];
        vector<bool> vis(n);
        for (const auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        function<bool(int)> dfs = [&](int i) -> bool {
            if (i == destination) {
                return true;
            }
            // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = true;
            for (int j : g[i]) {
                if (!vis[j] && dfs(j)) {
                    return true;
                }
            }
            return false;
        };
        return dfs(source);
    }
};
}

// 解法 2 · BFS
// 方法一用递归按深度优先扩展。队列按层扩展同样能判断连通：起点入队并标记，取出的点若是终点即成功，否则把未访问邻居入队。队列空则不可达。 我们也可以使用 BFS，判断是否存在从 $source$ 到 $destination$ 的路径。 具体地，我们定义一个队列 $q$，初始时将 $source$ 加入队列。另外，我们用一个集合 $vis$ 记录已经访问过的顶点，避免重复访问。 接下来，我们不断从队列中取出顶点 $i$，如果 $i = destination$，则说明存在从 $source$ 到 $destination$ 的路径，返回 $true$。否则，我们遍历 $i$ 的所有邻接顶点 $j$，如果 $j$ 没有被访问过，我们将 $j$ 加入队列 $q$，并且标记 $j$ 为已访问。 最后，如果队列为空，说明不存在从 $source$ 到 $destination$ 的路径，返回 $false$。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
namespace method2 {
class Solution {
public:
    bool validPath(int n, vector<vector<int>>& edges, int source, int destination) {
        vector<vector<int>> g(n);
        for (const auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        queue<int> q{{source}};
        vector<bool> vis(n);
        // 1. 记录已访问的位置 source。若其他路径也能到达这里，需要判断标记的有效期。
        vis[source] = true;
        while (q.size()) {
            int i = q.front();
            q.pop();
            if (i == destination) {
                return true;
            }
            for (int j : g[i]) {
                if (!vis[j]) {
                    // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[j] = true;
                    q.push(j);
                }
            }
        }
        return false;
    }
};
}

// 解法 3 · 并查集
// 只需连通性、不要路径本身时，并查集把每条边两端合并，最后比较两点根是否相同。不必再在图上行走。 并查集是一种树形的数据结构，顾名思义，它用于处理一些不交集的合并及查询问题。 它支持两种操作： 对于本题，我们可以利用并查集，将 `edges` 中的边进行合并，然后判断 `source` 和 `destination` 是否在同一个集合中。
// 1. 查找（Find）：确定某个元素处于哪个子集，单次操作时间复杂度 O(α(n)) 1. 合并（Union）：将两个子集合并成一个集合，单次操作时间复杂度 O(α(n)) 时间复杂度 O(n log n + m) 或 O(n α(n) + m)，空间复杂度 O(n)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
namespace method3 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    void unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            if (size[pa] > size[pb]) {
                p[pb] = pa;
                size[pa] += size[pb];
            } else {
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }

    int find(int x) {
        if (p[x] != x) {
            // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    bool validPath(int n, vector<vector<int>>& edges, int source, int destination) {
        UnionFind uf(n);
        for (const auto& e : edges) {
            uf.unite(e[0], e[1]);
        }
        return uf.find(source) == uf.find(destination);
    }
};
}

using Solution = method1::Solution;
