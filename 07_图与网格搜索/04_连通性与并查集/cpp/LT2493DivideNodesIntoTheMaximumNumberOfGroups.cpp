// LeetCode 2493 · 将节点分成尽可能多的组 / Divide Nodes Into the Maximum Number of Groups · Hard
// 配套笔记  ../LT_2493_图与网格搜索_将节点分成尽可能多的组.md
// 手算样例 1（参数列表 → 参考结果）  [6,[[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]] → 4
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1106
// https://leetcode.cn/problems/divide-nodes-into-the-maximum-number-of-groups/
// BFS + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2493.Divide%20Nodes%20Into%20the%20Maximum%20Number%20of%20Groups/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS + 枚举
// 分组要求相邻点组号差 $1$，故图必须是二分图，一组连通块的最大组数是其最大 BFS 深度。 $n ≤ 500$，对每个起点 BFS：距离差不为 $1$ 则不是二分图；用分量中最小编号作根，记录该分量见过的最大深度，最后对各分量求和。
// 时间复杂度 O(n(n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2493.Divide%20Nodes%20Into%20the%20Maximum%20Number%20of%20Groups/README.md
namespace method1 {
class Solution {
public:
    int magnificentSets(int n, vector<vector<int>>& edges) {
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> d(n);
        for (int i = 0; i < n; ++i) {
            queue<int> q{{i}};
            vector<int> dist(n);
            dist[i] = 1;
            int mx = 1;
            int root = i;
            while (q.size()) {
                int a = q.front();
                q.pop();
                // 1. root 是滚动维护的历史最小值。新候选 a 不能改进时保留原值。
                root = min(root, a);
                for (int b : g[a]) {
                    if (dist[b] == 0) {
                        dist[b] = dist[a] + 1;
                        // 2. mx 是滚动维护的历史最大值。新候选 dist[b] 不能改进时保留原值。
                        mx = max(mx, dist[b]);
                        q.push(b);
                    } else if (abs(dist[b] - dist[a]) != 1) {
                        return -1;
                    }
                }
            }
            d[root] = max(d[root], mx);
        }
        return accumulate(d.begin(), d.end(), 0);
    }
};
}

// 解法 2 · 广度优先搜索
// --- 题目所说的 $|y-x|=1$ 这个要求，其实就是 BFS 这张图，让同一层的节点分到同一个编号。 由于数据范围比较小，枚举每个点作为起点，跑 BFS，求出最大编号（最大深度）。 每个连通块的最大深度相加，即为答案。 进一步地，$|y-x|=1$ 这个要求，也可以看成是从某一点出发，通过两条不同路径到达另一个点时，这两条路径长度的奇偶性是相同的。
// 时间复杂度：O(nm)，其中 m 为 edges 的长度。 空间复杂度：O(n+m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/322/d/README.md
namespace method2 {
class Solution {
public:
    int magnificentSets(int n, vector<vector<int>> &edges) {
        vector<vector<int>> g(n);
        for (auto &e : edges) {
            int x = e[0] - 1, y = e[1] - 1;
            g[x].push_back(y);
            g[y].push_back(x);
        }

        int time[n], clock = 0; // time 充当 vis 数组的作用（避免在 BFS 内部重复创建 vis 数组）
        memset(time, 0, sizeof(time));
        auto bfs = [&](int start) -> int { // 返回从 start 出发的最大深度
            int depth = 0;
            time[start] = ++clock;
            vector<int> q = {start};
            while (!q.empty()) {
                vector<int> nxt;
                for (int x : q)
                    for (int y : g[x])
                        if (time[y] != clock) { // 没有在同一次 BFS 中访问过
                            time[y] = clock;
                            nxt.push_back(y);
                        }
                q = move(nxt);
                ++depth;
            }
            return depth;
        };

        int8_t color[n]; memset(color, 0, sizeof(color));
        vector<int> nodes;
        function<bool(int, int8_t)> is_bipartite = [&](int x, int8_t c) -> bool { // 二分图判定，原理见视频讲解
            nodes.push_back(x);
            color[x] = c;
            for (int y : g[x])
                if (color[y] == c || color[y] == 0 && !is_bipartite(y, -c))
                    return false;
            return true;
        };

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (color[i]) continue;
            nodes.clear();
            if (!is_bipartite(i, 1)) return -1; // 如果不是二分图（有奇环），则无法分组
            // 否则一定可以分组
            int max_depth = 0;
            for (int x : nodes) // 枚举连通块的每个点，作为起点 BFS，求最大深度
                // max_depth 是滚动维护的历史最大值。新候选 bfs(x) 不能改进时保留原值。
                max_depth = max(max_depth, bfs(x));
            ans += max_depth;
        }
        return ans;
    }
};
}

// 解法 3 · 显式栈深搜, 广度优先搜索
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/divide-nodes-into-the-maximum-number-of-groups.cpp
namespace method3 {
// Time:  O(n^2)
// Space: O(n)

// iterative dfs, bfs
class Solution {
public:
    int magnificentSets(int n, vector<vector<int>>& edges) {
        vector<vector<int>> adj(n);
        for (const auto& e : edges) {
            adj[e[0] - 1].emplace_back(e[1] - 1);
            adj[e[1] - 1].emplace_back(e[0] - 1);
        }
        vector<int> lookup(n, -1);
        const auto& iter_dfs = [&](int u) {
            vector<int> group;
            vector<int> stk = {u};
            lookup[u] = 0;
            while (!empty(stk)) {
                const auto u = stk.back(); stk.pop_back();
                group.emplace_back(u);
                for (const auto& v : adj[u]) {
                    if (lookup[v] != -1) {
                        if (lookup[v] == lookup[u]) {  // odd-length cycle, not bipartite
                            return vector<int>();
                        }
                        continue;
                    }
                    lookup[v] = lookup[u] ^ 1;
                    stk.emplace_back(v);
                }
            }
            return group;
        };
        const auto& bfs = [&](int u) {
            int result = 0;
            vector<bool> lookup(n);
            vector<int> q = {u};
            lookup[u] = true;
            for (; !empty(q); ++result) {
                vector<int> new_q;
                for (const auto& u : q) {
                    for (const auto& v : adj[u]) {
                        if (lookup[v]) {
                            continue;
                        }
                        lookup[v] = true;
                        new_q.emplace_back(v);
                    }
                }
                q = move(new_q);
            }
            return result;
        };

        int result = 0;
        for (int u = 0; u < n; ++u) {
            if (lookup[u] != -1) {
                continue;
            }
            const auto& group = iter_dfs(u);
            if (empty(group)) {
                return -1;
            }
            int mx = 0;
            for (const auto& u : group) {
                // mx 是滚动维护的历史最大值。新候选 bfs(u) 不能改进时保留原值。
                mx = max(mx, bfs(u));
            }
            result += mx;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
