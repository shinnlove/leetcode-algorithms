// LeetCode 3562 · 折扣价交易股票的最大利润 / Maximum Profit from Trading Stocks with Discounts · Hard
// 配套笔记  ../LT_3562_二叉树与多叉树_折扣价交易股票的最大利润.md
// 手算样例 1（参数列表 → 参考结果）  [2,[1,2],[4,3],[[1,2]],3] → 5
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1678
// https://leetcode.cn/problems/maximum-profit-from-trading-stocks-with-discounts/
// 树形动态规划、深度优先搜索, 树 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3562.Maximum%20Profit%20from%20Trading%20Stocks%20with%20Discounts/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-profit-from-trading-stocks-with-discounts.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 树形动态规划
// 以 dfs(dfs, v) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 公司层级是树，折扣依赖上司是否已买，预算为容量，属于树上背包。对每个结点维护 $f[j][pre]$：子树预算不超过 $j$、上司购买状态为 $pre$ 时的最大利润。 先把子女的背包按预算做多重合并得到 $nxt$，再决定本结点是否购买（费用为 $⌊ present/(pre+1)⌋$）。根的上司视为未买，答案为 $f_1[budget][0]$。
// 时间复杂度 O(n budget^2)，空间复杂度 O(n budget)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3562.Maximum%20Profit%20from%20Trading%20Stocks%20with%20Discounts/README.md
namespace method1 {
class Solution {
public:
    int maxProfit(int n, vector<int>& present, vector<int>& future, vector<vector<int>>& hierarchy, int budget) {
        vector<vector<int>> g(n + 1);
        for (auto& e : hierarchy) {
            g[e[0]].push_back(e[1]);
        }

        auto dfs = [&](const auto& dfs, int u) -> vector<array<int, 2>> {
            vector<array<int, 2>> nxt(budget + 1);
            for (int j = 0; j <= budget; j++) nxt[j] = {0, 0};

            for (int v : g[u]) {
                auto fv = dfs(dfs, v);
                for (int j = budget; j >= 0; j--) {
                    for (int jv = 0; jv <= j; jv++) {
                        for (int pre = 0; pre < 2; pre++) {
                            int val = nxt[j - jv][pre] + fv[jv][pre];
                            if (val > nxt[j][pre]) {
                                nxt[j][pre] = val;
                            }
                        }
                    }
                }
            }

            vector<array<int, 2>> f(budget + 1);
            int price = future[u - 1];

            for (int j = 0; j <= budget; j++) {
                for (int pre = 0; pre < 2; pre++) {
                    int cost = present[u - 1] / (pre + 1);
                    if (j >= cost) {
                        // 写入 f[j][pre] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[j][pre] = max(nxt[j][0], nxt[j - cost][1] + (price - cost));
                    } else {
                        f[j][pre] = nxt[j][0];
                    }
                }
            }

            return f;
        };

        return dfs(dfs, 1)[budget][0];
    }
};
}

// 解法 2 · 深度优先搜索, 树 动态规划
// 时间 O(n * b)，空间 O(n + b)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-profit-from-trading-stocks-with-discounts.cpp
namespace method2 {
class Solution {
public:
    int maxProfit(int n, vector<int>& present, vector<int>& future, vector<vector<int>>& hierarchy, int budget) {
        vector<vector<int>> adj(n);
        const function<vector<unordered_map<int, int>> (int)> dfs = [&](int u) {
            vector<unordered_map<int, int>> dp(2);
            dp[0][0] = dp[1][0] = 0;
            for (const auto& v : adj[u]) {
                const auto& new_dp = dfs(v);
                for (int i = 0; i < 2; ++i) {
                    unordered_map<int, int> copy_dp(dp[i]);
                    for (const auto& [j1, v1] : copy_dp) {
                        for (const auto& [j2, v2] : new_dp[i]) {
                            if (j1 + j2 <= budget) {
                                // 1. 写入 dp[i][j1 + j2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                dp[i][j1 + j2] = max(dp[i][j1 + j2], v1 + v2);
                            }
                        }
                    }
                }
            }
            vector<unordered_map<int, int>> result(2);
            for (int i = 0; i < 2; ++i) {
                for (const auto& [j, v] : dp[0]) {
                    result[i][j] = max(result[i][j], v);
                }
                const int cost = present[u] >> i;
                if (cost > budget) {
                    continue;
                }
                const int profit = future[u] - cost;
                for (const auto& [j, v] : dp[1]) {
                    if (j + cost <= budget) {
                        result[i][j + cost] = max(result[i][j + cost], v + profit);
                    }
                }
            }
            return result;  // result[i][j]: max profit for budget j with i discount
        };

        for (const auto& h: hierarchy) {
            adj[h[0] - 1].emplace_back(h[1] - 1);
        }
        const auto& ret = dfs(0);
        int result = 0;
        for (const auto& [_, v] : ret[0]) {
            // 2. result 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
            result = max(result, v);
        }
        return result;
    }
};
}

// 解法 3 · 显式栈深搜, 树 动态规划
// 时间 O(n * b)，空间 O(n + b)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-profit-from-trading-stocks-with-discounts.cpp
namespace method3 {
// Time:  O(n * b)
// Space: O(n + b)

// iterative dfs, tree dp
class Solution {
public:
    int maxProfit(int n, vector<int>& present, vector<int>& future, vector<vector<int>>& hierarchy, int budget) {
        vector<vector<int>> adj(n);
        const auto& iter_dfs = [&]() {
            using RET = vector<unordered_map<int, int>>;
            RET ret(2);
            vector<tuple<int, int, int, shared_ptr<RET>, RET *>> stk = {{1, 0, -1, nullptr, &ret}};
            while (!empty(stk)) {
                const auto [step, u, i, new_ret, ret] = stk.back(); stk.pop_back();
                if (step == 1) {
                    (*ret)[0][0] = (*ret)[1][0] = 0;
                    stk.emplace_back(4, u, -1, nullptr, ret);
                    stk.emplace_back(2, u, 0, nullptr, ret);
                } else if (step == 2) {
                    if (i == size(adj[u])) {
                        continue;
                    }
                    const auto& v = adj[u][i];
                    stk.emplace_back(2, u, i + 1, nullptr, ret);
                    const auto& new_ret = make_shared<RET>(2);
                    stk.emplace_back(3, -1, -1, new_ret, ret);
                    stk.emplace_back(1, v, -1, nullptr, new_ret.get());
                } else if (step == 3) {
                    for (int i = 0; i < 2; ++i) {
                        unordered_map<int, int> copy_dp((*ret)[i]);
                        for (const auto& [j1, v1] : copy_dp) {
                            for (const auto& [j2, v2] : (*new_ret)[i]) {
                                if (j1 + j2 <= budget) {
                                    (*ret)[i][j1 + j2] = max((*ret)[i][j1 + j2], v1 + v2);
                                }
                            }
                        }
                    }
                } else if (step == 4) {
                    RET new_ret(2);
                    for (int i = 0; i < 2; ++i) {
                        for (const auto& [j, v] : (*ret)[0]) {
                            new_ret[i][j] = max(new_ret[i][j], v);
                        }
                        const int cost = present[u] >> i;
                        if (cost > budget) {
                            continue;
                        }
                        const int profit = future[u] - cost;
                        for (const auto& [j, v] : (*ret)[1]) {
                            if (j + cost <= budget) {
                                new_ret[i][j + cost] = max(new_ret[i][j + cost], v + profit);
                            }
                        }
                    }
                    *ret = move(new_ret);
                }
            }
            int result = 0;
            for (const auto& [_, v] : ret[0]) {
                // result 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                result = max(result, v);
            }
            return result;
        };

        for (const auto& h: hierarchy) {
            adj[h[0] - 1].emplace_back(h[1] - 1);
        }
        return iter_dfs();
    }
};
}

using Solution = method1::Solution;
