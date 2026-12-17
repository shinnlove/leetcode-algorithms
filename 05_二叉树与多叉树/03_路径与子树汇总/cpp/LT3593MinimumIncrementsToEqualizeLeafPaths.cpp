// LeetCode 3593 · 使叶子路径成本相等的最小增量 / Minimum Increments to Equalize Leaf Paths · Medium
// 配套笔记  ../LT_3593_二叉树与多叉树_使叶子路径成本相等的最小增量.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2]],[2,1,3]] → 1
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1804
// https://leetcode.cn/problems/minimum-increments-to-equalize-leaf-paths/
// 后序汇总子树最大路径和、DFS
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-increments-to-equalize-leaf-paths.cpp
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/455/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 后序汇总子树最大路径和
// 先确定父子关系，再逆序计算子树内最长根叶路径。每个低于兄弟最大值的分支都需要提升一个节点。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-increments-to-equalize-leaf-paths.cpp
namespace method1 {
// Time:  O(n)
// Space: O(n)

// iterative dfs
class Solution {
public:
    int minIncrease(int n, vector<vector<int>>& edges, vector<int>& cost) {
        vector<vector<int>> adj(n);
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        const auto& iter_dfs = [&]() {
            int result = n - 1;
            vector<int64_t> mx(n);
            vector<tuple<int, int, int>> stk = {{1, 0, -1}};
            while (!empty(stk)) {
                const auto [step, u, p] = stk.back(); stk.pop_back();
                if (step == 1) {
                    stk.emplace_back(2, u, p);
                    for (const auto& v : adj[u]) {
                        if (v == p) {
                            continue;
                        }
                        stk.emplace_back(1, v, u);
                    }
                } else if (step == 2) {
                    int cnt = 0;
                    for (const auto& v : adj[u]) {
                        if (v == p || mx[v] < mx[u]) {
                            continue;
                        }
                        if (mx[v] > mx[u]) {
                            mx[u] = mx[v];
                            cnt = 0;
                        }
                        ++cnt;
                    }
                    result -= cnt;
                    mx[u] += cost[u];
                }
            }
            return result;
        };

        return iter_dfs();
    }
};
}

// 解法 2 · DFS
// 以 dfs(y, x, path_sum) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 注意点权 $cost[i]$ 只能增大，不能减小。 比如一个子树 $x$ 有 $3$ 个叶子，根到叶子的路径和分别为 $2,3,4$。 那么其中的 $2$ 和 $3$ 都要（通过修改叶子的点权）改成 $4$。 修改次数就是不等于最大值的路径和的个数。 现在，从根经过 $x$ 到叶子的路径和都是 $4$。 如果后面要增大这些路径和，只需增大 $cost[x]$，就可以统一增大这些条路径和。这样我们可以视作子树 $x$ 只有一个叶子，且路径和为 $4$。 $\text{DFS}(x)$ 返回从根经过 $x$ 到叶子的最大路径和，对于 $x$ 的儿子 $y$ 返回的最大路径和，统计其中的最大值，以及等于最大值的个数 $cnt$，那么需要修改的节点个数就是 $x$ 的儿子个数减去 $cnt$。 如果 $x$ 是叶子（只有一个邻居），只需返回路径和。
// n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/455/c/README.md
namespace method2 {
class Solution {
public:
    int minIncrease(int n, vector<vector<int>>& edges, vector<int>& cost) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int x = e[0], y = e[1];
            g[x].push_back(y);
            g[y].push_back(x);
        }
        g[0].push_back(-1); // 避免误把根节点当作叶子

        int ans = 0;
        auto dfs = [&](this auto&& dfs, int x, int fa, long long path_sum) -> long long {
            path_sum += cost[x];
            if (g[x].size() == 1) {
                return path_sum;
            }

            // 在根到叶子的 path_sum 中，有 cnt 个 path_sum 等于 max_s
            long long max_s = 0;
            int cnt = 0;
            for (int y : g[x]) {
                if (y == fa) {
                    continue;
                }
                long long mx = dfs(y, x, path_sum);
                if (mx > max_s) {
                    max_s = mx;
                    cnt = 1;
                } else if (mx == max_s) {
                    cnt++;
                }
            }

            // 其余小于 max_s 的 path_sum，可以通过增大 cost[y] 的值，改成 max_s
            ans += g[x].size() - 1 - cnt; // -1 表示减去父节点，g[x].size()-1 是儿子个数
            return max_s;
        };
        dfs(0, -1, 0);
        return ans;
    }
};
}

using Solution = method1::Solution;
