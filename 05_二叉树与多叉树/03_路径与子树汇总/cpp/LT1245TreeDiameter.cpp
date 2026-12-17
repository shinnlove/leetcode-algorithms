// LeetCode 1245 · 树的直径 / Tree Diameter · Medium
// 配套笔记  ../LT_1245_二叉树与多叉树_树的直径.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2]]] → 2
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #614
// https://leetcode.cn/problems/tree-diameter/
// 两次 DFS、两次显式栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次 DFS
// 以 dfs(j, i, t + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 树的直径是最长简单路径。 $n ≤ 10^4$，枚举所有端点对过慢。树上任意点出发的最远点必为某条直径的一端，再从该端走最远即得直径。 两次 DFS：第一次从 $0$ 找到最远点 $a$，第二次从 $a$ 得到距离即为直径长度。树无环，DFS 与 BFS 等价于求最远点。 我们首先任选一个节点，从该节点开始进行深度优先搜索，找到距离该节点最远的节点，记为节点 $a$。然后从节点 $a$ 开始进行深度优先搜索，找到距离节点 $a$ 最远的节点，记为节点 $b$。可以证明，节点 $a$ 和节点 $b$ 之间的路径即为树的直径。 相似题目： - 1522. N 叉树的直径 🔒
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
namespace method1 {
class Solution {
public:
    int treeDiameter(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        int ans = 0, a = 0;
        auto dfs = [&](this auto&& dfs, int i, int fa, int t) -> void {
            for (int j : g[i]) {
                if (j != fa) {
                    dfs(j, i, t + 1);
                }
            }
            if (ans < t) {
                ans = t;
                a = i;
            }
        };
        dfs(0, -1, 0);
        dfs(a, -1, 0);
        return ans;
    }
};
}

// 解法 2 · 两次显式栈
// 树的直径是最长简单路径的边数。 $n ≤ 10^4$，枚举所有端点对再两两求距离无法接受。从任意一点走到最远的点，一定是某条直径的一个端点，再从该端点走到最远就得到直径长度。沿一条链递归时调用深度等于节点数，长度达到 $1000$ 就会超出 Python 的递归上限。因此每次搜索用栈保存 $(\text{节点}, \text{父节点}, \text{距离})$：弹出时若距离更大就记下当前点，再把其余邻接点以距离加一压入。第一次从 $0$ 得到端点 $a$，第二次从 $a$ 得到的最远距离就是直径。 我们从节点 $0$ 出发，用显式栈找出离它最远的节点 $a$，再从 $a$ 做同样的搜索。第二次得到的最远距离就是树的直径。 栈里每个元素是 $(i, fa, t)$，表示走到节点 $i$、父节点为 $fa$、已经经过 $t$ 条边。弹出后如果 $t$ 更大，就更新最远点和答案，然后把除父节点以外的邻接点以距离 $t + 1$ 压入。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
namespace method2 {
class Solution {
public:
    int treeDiameter(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        auto farthest = [&](int start) -> pair<int, int> {
            int ans = 0, node = start;
            vector<array<int, 3>> stk{{start, -1, 0}};
            while (!stk.empty()) {
                auto [i, fa, t] = stk.back();
                stk.pop_back();
                // 边界自测  令 ans 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (ans < t) {
                    ans = t;
                    node = i;
                }
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, t + 1});
                    }
                }
            }
            return {node, ans};
        };
        int node = farthest(0).first;
        return farthest(node).second;
    }
};
}

// 解法 3 · 广度优先搜索, 树 动态规划
// 时间 O(／V／ + ／E／)，空间 O(／E／)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/tree-diameter.cpp
namespace method3 {
class Solution {
public:
    int treeDiameter(vector<vector<int>>& edges) {
        vector<vector<int>> adj(size(edges) + 1);
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        int result = 0;
        const auto& bfs = [&]() {
            int result = 0;
            vector<int> dp(size(adj));
            vector<int> degree(size(adj));
            vector<int> q;
            for (int u = 0; u < size(adj); ++u) {
                degree[u] = size(adj[u]);
                if (degree[u] == 1) {
                    q.emplace_back(u);
                }
            }
            while (!empty(q)) {
                vector<int> new_q;
                for (const auto& u : q) {
                    if (degree[u] == 0) {
                        continue;
                    }
                    --degree[u];
                    for (const auto& v : adj[u]) {
                        if (degree[v] == 0) {
                            continue;
                        }
                        // 1. result 是滚动维护的历史最大值。新候选 dp[v] + (dp[u] + 1) 不能改进时保留原值。
                        result = max(result, dp[v] + (dp[u] + 1));
                        // 2. 写入 dp[v] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[v] = max(dp[v], dp[u] + 1);
                        if (--degree[v] == 1) {
                            new_q.emplace_back(v);
                        }
                    }
                }
                q = move(new_q);
            }
            return result;
        };

        return bfs();
    }
};
}

using Solution = method1::Solution;
