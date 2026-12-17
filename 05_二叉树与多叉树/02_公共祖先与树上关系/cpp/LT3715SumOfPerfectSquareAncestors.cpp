// LeetCode 3715 · 完全平方数的祖先个数总和 / Sum of Perfect Square Ancestors · Hard
// 配套笔记  ../LT_3715_二叉树与多叉树_完全平方数的祖先个数总和.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2]],[2,8,2]] → 3
// 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1834
// https://leetcode.cn/problems/sum-of-perfect-square-ancestors/
// 平方自由核与路径计数、DFS、哈希计数
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-perfect-square-ancestors.cpp
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/471/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 平方自由核与路径计数
// 两个数乘积为完全平方数，当且仅当只保留奇数次幂后的核相同。进入节点时查询当前祖先路径，退出时撤销该核。
// 设 M=max(nums)，筛与分解 O(M log log M + n log M)，遍历 O(n)，辅助 O(M+n)。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-perfect-square-ancestors.cpp
namespace method1 {
// Time:  precompute: O(r)
//        runtime:    O(nlogx)
// Space: O(r + n)

vector<int> linear_sieve_of_eratosthenes(int n) {  // Time: O(n), Space: O(n)
    vector<int> spf(n + 1, -1);
    vector<int> primes;
    for (int i = 2; i <= n; ++i) {
        if (spf[i] == -1) {
            spf[i] = i;
            primes.emplace_back(i);
        }
        for (const auto& p : primes) {
            if (i * p > n || p > spf[i]) {
                break;
            }
            spf[i * p] = p;
        }
    }
    return spf;
}

const int MAX_NUMS = 1e5;
const auto& SPF = linear_sieve_of_eratosthenes(MAX_NUMS);

// number theory, iterative dfs, freq table
class Solution {
public:
    long long sumOfAncestors(int n, vector<vector<int>>& edges, vector<int>& nums) {
        const auto& prime_factors = [](int x) {
            int result = 1;
            for (; x != 1; x /= SPF[x]) {
                if (result % SPF[x] == 0) {
                    result /= SPF[x];
                } else {
                    result *= SPF[x];
                }
            }
            return result;
        };

        vector<vector<int>> adj(n);
        for (const auto& e : edges) {
            adj[e[0]].emplace_back(e[1]);
            adj[e[1]].emplace_back(e[0]);
        }
        unordered_map<int, int> cnt;
        const auto& iter_dfs = [&]() {
            int64_t result = 0;
            using P = tuple<int, int, int, int, int>;
            vector<P> stk = {{1, 0, -1, -1, 0}};
            while (!empty(stk)) {
                const auto [step, u, p, i, x] = stk.back(); stk.pop_back();
                if (step == 1) {
                    const auto& x = prime_factors(nums[u]);
                    result += cnt[x]++;
                    stk.emplace_back(3, -1, -1, -1, x);
                    stk.emplace_back(2, u, p, 0, 0);
                } else if (step == 2) {
                    if (i == size(adj[u])) {
                        continue;
                    }
                    stk.emplace_back(2, u, p, i + 1, 0);
                    const auto& v = adj[u][i];
                    if (v == p) {
                        continue;
                    }
                    stk.emplace_back(1, v, u, -1, 0);
                } else if (step == 3) {
                    --cnt[x];
                }
            }
            return result;
        };

        return iter_dfs();
    }
};
}

// 解法 2 · DFS、哈希计数
// 以 dfs(y, x) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 定义 $e_p(n)$ 为 $n$ 的质因子分解中质数 $p$ 的指数。 对于 $x· y = k^2$，我们有 $$ e_p(x) + e_p(y) = e_p(k^2) = 2· e_p(k) $$ 所以 $e_p(x) + e_p(y)$ 是偶数，由于只有奇+奇=偶或者偶+偶=偶，所以 $e_p(x)$ 和 $e_p(y)$ 的奇偶性相同，即 $$ e_p(x)\bmod 2 = e_p(y)\bmod 2 $$ 根据这一等式，定义无平方因子核 $\text{core}(n)$ 为 $n$ 除去完全平方因子后的剩余结果。 例如 $\text{core}(8)=8/4=2,\ \text{core}(12)=12/4=3, \text{core}(25)=25/25=1, \text{core}(5)=5/1=5$。
// 时间复杂度：O(n)。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/471/d/README.md
namespace method2 {
// 预处理 core
const int MX = 100'001;
int core[MX];

int init = [] {
    for (int i = 1; i < MX; ++i) {
        if (core[i] == 0) {
            for (int j = 1; i * j * j < MX; ++j) {
                core[i * j * j] = i;
            }
        }
    }
    return 0;
}();

class Solution {
public:
    long long sumOfAncestors(int n, vector<vector<int>>& edges, vector<int>& nums) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int x = e[0], y = e[1];
            g[x].push_back(y);
            g[y].push_back(x);
        }

        unordered_map<int, int> cnt;
        long long ans = 0;

        auto dfs = [&](this auto&& dfs, int x, int fa) -> void {
            int c = core[nums[x]];
            // 本题 x 的祖先不包括 x 自己
            ans += cnt[c];
            cnt[c]++;
            for (int y : g[x]) {
                if (y != fa) {
                    dfs(y, x);
                }
            }
            cnt[c]--; // 恢复现场
        };

        dfs(0, -1);
        return ans;
    }
};
}

using Solution = method1::Solution;
