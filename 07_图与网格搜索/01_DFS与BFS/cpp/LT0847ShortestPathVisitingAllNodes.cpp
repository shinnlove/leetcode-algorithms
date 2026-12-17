// LeetCode 847 · 访问所有节点的最短路径 / Shortest Path Visiting All Nodes · Hard
// 配套笔记  ../LT_0847_图与网格搜索_访问所有节点的最短路径.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[0],[0],[0]]] → 4
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #762
// https://leetcode.cn/problems/shortest-path-visiting-all-nodes/
// 状态压缩 + BFS、BFS(A\* 算法)、BFS、动态规划、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-visiting-all-nodes.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态压缩 + BFS
// 求访问所有结点的最短路，边可重复走。 $n≤ 12$，路径本身不能当状态，但「当前点 + 已访问集合」只有 $n· 2^n$ 个。 从每个点出发做状态压缩 BFS，状态 $(i,mask)$ 表示位于 $i$ 且访问集合为 $mask$。首次使 $mask$ 为全集的层数即最短长度。 我们注意到 $n$ 的范围不超过 $12$，因此，我们可以用一个 $12$ 位的二进制数来表示每个节点的访问情况，其中第 $i$ 位为 $1$ 表示第 $i$ 个节点已经被访问过，为 $0$ 表示该节点还没有被访问过。 我们初始化队列 $q$，其中每个元素是一个二元素 $(i, st)$，表示当前位于节点 $i$，且已经遍历过的节点的集合为 $st$。初始时，队列中只有 $n$ 个元素，即 $(i, 2^i)$，表示可以从任一节点出发开始遍历。另外，我们用一个哈希表或数组 $vis$ 记录每个状态是否已经被搜索过，防止无效的重复搜索。
// 时间复杂度 O(n^2 2^n)，空间复杂度 O(n 2^n)。其中 n 是图中的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
namespace method1 {
class Solution {
public:
    int shortestPathLength(vector<vector<int>>& graph) {
        int n = graph.size();
        queue<pair<int, int>> q;
        bool vis[n][1 << n];
        memset(vis, false, sizeof(vis));
        for (int i = 0; i < n; ++i) {
            q.emplace(i, 1 << i);
            // 1. 记录已访问的位置 i, 1 << i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i][1 << i] = true;
        }
        for (int ans = 0;; ++ans) {
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                auto [i, st] = q.front();
                q.pop();
                if (st == (1 << n) - 1) {
                    return ans;
                }
                for (int j : graph[i]) {
                    int nst = st | 1 << j;
                    if (!vis[j][nst]) {
                        // 3. 记录已访问的位置 j, nst。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j][nst] = true;
                        q.emplace(j, nst);
                    }
                }
            }
        }
    }
};
}

// 解法 2 · BFS(A\* 算法)
// 普通 BFS 按层扩展，启发式可优先扩展「未访问点更少」的状态。以未访问点数为估计，用优先队列按 $dist+h$ 出队。 松弛条件仍是边权 $1$ 的最短路。启发可采纳，不会漏掉最优；在稠密访问后期往往更早碰到全集。 因为每条边权值一样，所以用 BFS 就能得出最短路径，过程中可以用状态压缩记录节点的访问情况。另外，同一个节点 u 以及对应的节点访问情况需要保证只被搜索过一次，因此可以用 `vis(u, state)` 表示是否已经被搜索过，防止无效的重复搜索。 本题也属于 BFS 最小步数模型，可以使用 A\* 算法优化搜索。
// 时间复杂度 O(n^2 2^n)，空间复杂度 O(n 2^n)。其中 n 是图中的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
namespace method2 {
class Solution {
public:
    int n;

    int shortestPathLength(vector<vector<int>>& graph) {
        n = graph.size();
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> q;
        vector<vector<int>> dist(n, vector<int>(1 << n, INT_MAX));
        for (int i = 0; i < n; ++i) {
            q.push({f(1 << i), i, 1 << i});
            dist[i][1 << i] = 0;
        }
        while (!q.empty()) {
            auto [_, u, state] = q.top();
            q.pop();
            if (state == (1 << n) - 1) return dist[u][state];
            for (int v : graph[u]) {
                int nxt = state | (1 << v);
                if (dist[v][nxt] > dist[u][state] + 1) {
                    dist[v][nxt] = dist[u][state] + 1;
                    q.push({dist[v][nxt] + f(nxt), v, nxt});
                }
            }
        }
        return 0;
    }

    int f(int state) {
        int ans = 0;
        for (int i = 0; i < n; ++i)
            if (((state >> i) & 1) == 0)
                ++ans;
        return ans;
    }
};
}

// 解法 3 · BFS、动态规划、位运算
// 我们注意到 $n$ 的范围不超过 $12$，因此，我们可以用一个 $12$ 位的二进制数来表示每个节点的访问情况，其中第 $i$ 位为 $1$ 表示第 $i$ 个节点已经被访问过，为 $0$ 表示该节点还没有被访问过。 我们初始化队列 $q$，其中每个元素是一个二元素 $(i, st)$，表示当前位于节点 $i$，且已经遍历过的节点的集合为 $st$。初始时，队列中只有 $n$ 个元素，即 $(i, 2^i)$，表示可以从任一节点出发开始遍历。另外，我们用一个哈希表或数组 $vis$ 记录每个状态是否已经被搜索过，防止无效的重复搜索。 在 BFS 的过程中，我们每次取出队首元素 $(i, st)$，如果当前 $st$ 包含 $n$ 个 $1$，那么我们就找到了一条从起点出发的遍历路径，返回当前的步数即可。
// 时间 O(n * 2^n)，空间 O(n * 2^n)；时间复杂度 O(n^2 2^n)，空间复杂度 O(n 2^n)。其中 n 是图中的节点数。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-visiting-all-nodes.cpp
namespace method3 {
// Time:  O(n * 2^n)
// Space: O(n * 2^n)

class Solution {
public:
    int shortestPathLength(vector<vector<int>>& graph) {
        static const auto& INF = numeric_limits<int>::max();
        vector<vector<int>> dp(1 << graph.size(),
                               vector<int>(graph.size(), INF));
        queue<pair<int, int>> q;
        for (int i = 0; i < graph.size(); ++i) {
            dp[1 << i][i] = 0;
            q.emplace(1 << i, i);
        }
        while (!q.empty()) {
            int state, node;
            tie(state, node) = q.front(); q.pop();
            auto steps = dp[state][node];
            for (const auto& nei : graph[node]) {
                auto new_state = state | (1 << nei);								
                if (dp[new_state][nei] == INF) {
                    dp[new_state][nei] = steps + 1;
                    q.emplace(new_state, nei);
                }
            }
        }
        return *min_element(dp.back().cbegin(), dp.back().cend());
    }
};
}

using Solution = method1::Solution;
