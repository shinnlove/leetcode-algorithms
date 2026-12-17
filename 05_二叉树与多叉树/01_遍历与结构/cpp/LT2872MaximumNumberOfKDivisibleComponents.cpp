// LeetCode 2872 · 可以被 K 整除连通块的最大数目 / Maximum Number of K-Divisible Components · Hard
// 配套笔记  ../LT_2872_二叉树与多叉树_可以被_K_整除连通块的最大数目.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[0,2],[1,2],[1,3],[2,4]],[1,8,1,4,4],6] → 2
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1622
// https://leetcode.cn/problems/maximum-number-of-k-divisible-components/
// DFS、显式栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 整棵树的权和已被 $k$ 整除，删去一棵权和也被 $k$ 整除的子树后，剩余各连通块仍然合法。自底向上 DFS 累计子树和，每遇到一个能被 $k$ 整除的子树便计一份连通块。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
namespace method1 {
class Solution {
public:
    int maxKDivisibleComponents(int n, vector<vector<int>>& edges, vector<int>& values, int k) {
        int ans = 0;
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        auto dfs = [&](this auto&& dfs, int i, int fa) -> long long {
            long long s = values[i];
            for (int j : g[i]) {
                if (j != fa) {
                    s += dfs(j, i);
                }
            }
            ans += s % k == 0;
            return s;
        };
        dfs(0, -1);
        return ans;
    }
};
}

// 解法 2 · 显式栈
// 整棵树的权和已被 $k$ 整除，删去一棵权和也被 $k$ 整除的子树后，剩余各连通块仍然合法。 $n ≤ 3 × 10^4$，自底向上累计子树和即可。 从根递归进入孩子，链上的调用深度就是 $n$，会超出递归栈。子树和与兄弟的访问顺序无关。 因此用显式栈按 $(\text{节点}, \text{父节点}, \text{状态})$ 做后序。进入时先压出栈标记再压孩子，离开时把子女的子树和加上自己的点权；和能被 $k$ 整除就计一份连通块。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
namespace method2 {
class Solution {
public:
    int maxKDivisibleComponents(int n, vector<vector<int>>& edges, vector<int>& values, int k) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<long long> sub(n);
        int ans = 0;
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.push_back({i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                long long s = values[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        // 本轮对 s 的贡献是 sub[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += sub[j];
                    }
                }
                ans += s % k == 0;
                sub[i] = s;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 广度优先搜索, 贪心
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-k-divisible-components.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

// bfs, greedy
class Solution {
public:
    int maxKDivisibleComponents(int n, vector<vector<int>>& edges, vector<int>& values, int k) {
        vector<vector<int>> adj(n);
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        const auto& bfs = [&]() {
            vector<int> cnt(n);
            for (int u = 0; u < n; ++u) {
                cnt[u] = size(adj[u]);
            }
            int result = 0;
            vector<int> dp(size(values));
            transform(cbegin(values), cend(values), begin(dp), [&](const auto& x) {
                return x % k;
            });
            vector<int> q;
            for (int u = 0; u < n; ++u) {
                if (cnt[u] == 1) {
                    q.emplace_back(u);
                }
            }
            while (!empty(q)) {
                vector<int> new_q;
                for (const auto& u : q) {
                    if (!dp[u]) {
                        ++result;
                    }
                    for (const auto& v : adj[u]) {
                        dp[v] = (dp[v] + dp[u]) % k;
                        if (--cnt[v] == 1) {
                            new_q.emplace_back(v);
                        }
                    }
                }
                q = move(new_q);
            }
            return max(result, 1);
        };

        return bfs();
    }
};
}

using Solution = method1::Solution;
