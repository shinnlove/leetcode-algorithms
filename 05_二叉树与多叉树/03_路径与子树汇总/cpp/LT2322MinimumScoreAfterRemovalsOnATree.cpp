// LeetCode 2322 · 从树中删除边的最小分数 / Minimum Score After Removals on a Tree · Hard
// 配套笔记  ../LT_2322_二叉树与多叉树_从树中删除边的最小分数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,5,5,4,11],[[0,1],[1,2],[1,3],[3,4]]] → 9
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1266
// https://leetcode.cn/problems/minimum-score-after-removals-on-a-tree/
// DFS + 子树异或和、显式栈 + 子树异或和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 子树异或和
// 删两条边得到三块，分数为三块异或和的极差。 $n ≤ 1000$，枚举边对再各算一遍异或过于笨重。整树异或 $s$ 固定，一块的异或等于其子树异或。 先指定一条被删边，得到含根块异或 $s_1$。再在该块内 DFS，每个子树异或 $s_2$ 对应第二条删除。三块即为 $s\oplus s_1$、 $s_2$、 $s_1\oplus s_2$。枚举根与邻边覆盖所有无序边对。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
namespace method1 {
class Solution {
public:
    int minimumScore(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        vector<int> g[n];
        for (const auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        int s = 0, s1 = 0;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;
        for (int x : nums) {
            s ^= x;
        }
        auto dfs = [&](this auto&& dfs, int i, int fa) -> int {
            int res = nums[i];
            for (int j : g[i]) {
                if (j != fa) {
                    res ^= dfs(j, i);
                }
            }
            return res;
        };
        auto dfs2 = [&](this auto&& dfs2, int i, int fa) -> int {
            int res = nums[i];
            for (int j : g[i]) {
                if (j != fa) {
                    int s2 = dfs2(j, i);
                    res ^= s2;
                    int mx = max({s ^ s1, s2, s1 ^ s2});
                    int mn = min({s ^ s1, s2, s1 ^ s2});
                    // 2. ans 是滚动维护的历史最小值。新候选 mx - mn 不能改进时保留原值。
                    ans = min(ans, mx - mn);
                }
            }
            return res;
        };
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                s1 = dfs(i, j);
                dfs2(i, j);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 显式栈 + 子树异或和
// 删去两条边会得到三个连通块，分数是这三块异或和的极差。 $n ≤ 1000$，若对每对边都重新遍历整棵树，常数会偏大。整树异或 $s$ 是定值，删去一条边后，一侧连通块的异或等于按该边定向后的子树异或。先枚举第一条被删边，求出含当前根的那一块异或 $s_1$，再把该块里每个子树异或 $s_2$ 当作第二条删除，三块就是 $s \oplus s_1$、 $s_2$ 和 $s_1 \oplus s_2$。沿一条链递归计算这些子树异或时，调用深度等于节点数，在 $n = 1000$ 时会超出 Python 的递归上限。因此栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子树异或就绪后写回当前节点。第一次栈求出 $s_1$，第二次栈对每个子树 $s_2$ 更新极差。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
namespace method2 {
class Solution {
public:
    int minimumScore(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        vector<vector<int>> g(n);
        for (const auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        int s = 0;
        for (int x : nums) {
            s ^= x;
        }
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                int s1 = componentXor(nums, g, i, j);
                // 2. ans 是滚动维护的历史最小值。新候选 collect(nums, g, i, j, s, s1) 不能改进时保留原值。
                ans = min(ans, collect(nums, g, i, j, s, s1));
            }
        }
        return ans;
    }

private:
    int componentXor(vector<int>& nums, vector<vector<int>>& g, int root, int ban) {
        int n = nums.size();
        vector<int> sub(n);
        vector<array<int, 3>> stk{{root, ban, 0}};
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
                int res = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        res ^= sub[j];
                    }
                }
                sub[i] = res;
            }
        }
        return sub[root];
    }

    int collect(vector<int>& nums, vector<vector<int>>& g, int root, int ban, int s, int s1) {
        int n = nums.size();
        int ans = INT_MAX;
        vector<int> sub(n);
        vector<array<int, 3>> stk{{root, ban, 0}};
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
                int res = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        int s2 = sub[j];
                        res ^= s2;
                        int mx = max({s ^ s1, s2, s1 ^ s2});
                        int mn = min({s ^ s1, s2, s1 ^ s2});
                        // 3. ans 是滚动维护的历史最小值。新候选 mx - mn 不能改进时保留原值。
                        ans = min(ans, mx - mn);
                    }
                }
                sub[i] = res;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 深度优先搜索 with 递归
// 以 dfs(v, u, result) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-score-after-removals-on-a-tree.cpp
namespace method3 {
class Solution {
public:
    int minimumScore(vector<int>& nums, vector<vector<int>>& edges) {
        vector<vector<int>> adj(size(nums));
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        function<int(int, int, vector<int> *)> dfs = [&](int u, int p, vector<int> *result) {
            int total = nums[u];
            for (const auto& v : adj[u]) {
                if (v == p) {
                    continue;
                }
                total ^= dfs(v, u, result);
            }
            result->emplace_back(total);
            return total;
        };
        
        const int total = accumulate(cbegin(nums), cend(nums), 0,
                                     [](int x, int y) {
                                         return x ^ y;
                                     });
        int result = numeric_limits<int>::max();
        for (const auto& e : edges) {
            vector<vector<int>> xors(2);
            dfs(e[0], e[1], &xors[0]);
            dfs(e[1], e[0], &xors[1]);
            for (auto& candidates : xors) {
                const int total2 = candidates.back(); candidates.pop_back();
                for (const auto& x : candidates) {
                    const auto& [a, b, c] = tuple(total ^ total2, x, total2 ^ x);
                    // result 是滚动维护的历史最小值。新候选 max({a, b, c}) - min({a, b, c}) 不能改进时保留原值。
                    result = min(result, max({a, b, c}) - min({a, b, c}));
                }
            }
        }
        return result;
    }
};

// Time:  O(n^2)
// Space: O(n)
// dfs with stack
class Solution4_TLE {
public:
    int minimumScore(vector<int>& nums, vector<vector<int>>& edges) {
        vector<vector<int>> adj(size(nums));
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        const auto& iter_dfs = [&](int u, int p, vector<int> *result) {
            using RET = int;
            RET ret = 0;
            vector<tuple<int, int, int, shared_ptr<vector<shared_ptr<RET>>>, RET *>> stk;
            stk.emplace_back(1, u, p, nullptr, &ret);
            while (!empty(stk)) {
                auto [step, u, p, new_rets, ret] = stk.back(); stk.pop_back();
                if (step == 1) {
                    auto new_rets = make_shared<vector<shared_ptr<RET>>>();
                    stk.emplace_back(2, u, p, new_rets, ret);
                    for (const auto& v : adj[u]) {
                        if (v == p) {
                            continue;
                        }
                        new_rets->emplace_back(make_shared<RET>());
                        stk.emplace_back(1, v, u, nullptr, new_rets->back().get());
                    }
                } else if (step == 2) {
                    *ret = nums[u];
                    for (const auto& x : *new_rets) {
                        *ret ^= *x;
                    }
                    result->emplace_back(*ret);
                }
            }
        };
        
        const int total = accumulate(cbegin(nums), cend(nums), 0,
                                     [](int x, int y) {
                                         return x ^ y;
                                     });
        int result = numeric_limits<int>::max();
        for (const auto& e : edges) {
            vector<vector<int>> xors(2);
            iter_dfs(e[0], e[1], &xors[0]);
            iter_dfs(e[1], e[0], &xors[1]);
            for (auto& candidates : xors) {
                const int total2 = candidates.back(); candidates.pop_back();
                for (const auto& x : candidates) {
                    const auto& [a, b, c] = tuple(total ^ total2, x, total2 ^ x);
                    result = min(result, max({a, b, c}) - min({a, b, c}));
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
