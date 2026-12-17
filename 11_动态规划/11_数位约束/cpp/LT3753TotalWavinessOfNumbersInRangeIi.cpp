// LeetCode 3753 · 范围内总波动值 II / Total Waviness of Numbers in Range II · Hard
// 配套笔记  ../LT_3753_动态规划_范围内总波动值_II.md
// 手算样例 1（参数列表 → 参考结果）  [120,130] → 3
// 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
// 11_动态规划 / 11_数位约束 · 全局 #1700
// https://leetcode.cn/problems/total-waviness-of-numbers-in-range-ii/
// 数位 DP
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数位 DP
// 以 dfs(0, 10, 10, 0, true) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 上界到 $10^{15}$，不能再逐个数模拟。区间和化为 $calc(num2)-calc(num1-1)$。从高位填数时，峰谷只取决于已经写下的前两位，状态记录位置、前两位、是否已开始、是否贴上界，同时累加个数与波动值。
// 时间复杂度 O(log x)，空间复杂度 O(log x)。其中 x 为上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
namespace method1 {
class Solution {
public:
    long long totalWaviness(long long num1, long long num2) {
        return calc(num2) - calc(num1 - 1);
    }

private:
    string s;
    long long fCnt[20][11][11][2];
    long long fWav[20][11][11][2];
    bool vis[20][11][11][2];

    long long calc(long long x) {
        if (x < 0) {
            return 0;
        }
        s = to_string(x);
        memset(vis, 0, sizeof(vis));
        return dfs(0, 10, 10, 0, true).second;
    }

    pair<long long, long long> dfs(int pos, int prev2, int prev1, int started, bool limit) {
        if (pos == s.size()) {
            return {started, 0};
        }
        if (!limit && vis[pos][prev2][prev1][started]) {
            return {fCnt[pos][prev2][prev1][started], fWav[pos][prev2][prev1][started]};
        }
        int up = limit ? s[pos] - '0' : 9;
        long long c = 0, w = 0;
        for (int d = 0; d <= up; ++d) {
            bool nlimit = limit && d == up;
            int ns, np2, np1, add = 0;
            if (started == 0) {
                if (d == 0) {
                    ns = 0;
                    np2 = 10;
                    np1 = 10;
                } else {
                    ns = 1;
                    np2 = 10;
                    np1 = d;
                }
            } else {
                ns = 1;
                np2 = prev1;
                np1 = d;
                if (prev2 != 10 && ((prev1 > prev2 && prev1 > d) || (prev1 < prev2 && prev1 < d))) {
                    add = 1;
                }
            }
            auto [tc, tw] = dfs(pos + 1, np2, np1, ns, nlimit);
            c += tc;
            w += tw + tc * add;
        }
        if (!limit) {
            vis[pos][prev2][prev1][started] = true;
            fCnt[pos][prev2][prev1][started] = c;
            fWav[pos][prev2][prev1][started] = w;
        }
        return {c, w};
    }
};
}

// 解法 2 · 记忆化 by list
// 时间 O(logn * 11 * 11 * 2 * 2 * 10)，空间 O(logn * 11 * 11 * 2 * 2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-waviness-of-numbers-in-range-ii.cpp
namespace method2 {
// Time:  O(logn * 11 * 11 * 2 * 2 * 10)
// Space: O(logn * 11 * 11 * 2 * 2)

// memoization by list
class Solution {
public:
    long long totalWaviness(long long num1, long long num2) {
        const auto& count = [&](long long x) {
            auto encode = [&](int i, int prev, int prev2, bool zero, bool tight) {
                long long key = i;
                key = key * (10 + 1) + (prev + 1);
                key = key * (10 + 1) + (prev2 + 1);
                key = key * 2 + (zero ? 1 : 0);
                key = key * 2 + (tight ? 1 : 0);
                return key;
            };

            const auto& s = to_string(x);
            vector<pair<long long, long long>> lookup(size(s) * (10 + 1) * (10 + 1) * 2 * 2, {-1, -1});
            const auto dp = [&](this auto&& dp, int i, int prev, int prev2, bool zero, bool tight) -> pair<long long, long long> {
                if (i == size(s)) {
                    return {1, 0};
                }
                long long key = encode(i, prev, prev2, zero, tight);
                if (lookup[key].first == -1) {
                    long long cnt = 0, w = 0;
                    const auto& mx = tight ? s[i] - '0' : 9;
                    for (int d = 0; d <= mx; ++d) {
                        const auto& new_tight = tight && (d == s[i] - '0');
                        const auto& new_zero = zero && (d == 0);
                        const auto& new_prev2 = prev;
                        const auto& new_prev = !new_zero ? d : -1;
                        const auto& [new_cnt, nw] = dp(i + 1, new_prev, new_prev2, new_zero, new_tight);
                        // 1. 本轮对 cnt 的贡献是 new_cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += new_cnt;
                        if (!zero && prev2 != -1 && ((prev2 < prev && prev > d) || (prev2 > prev && prev < d))) {
                            w += new_cnt;
                        }
                        w += nw;
                    }
                    lookup[key] = {cnt, w};
                }
                // 2. 需要交出的状态是 lookup[key]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return lookup[key];
            };

            return dp(0, -1, -1, true, true).second;
        };

        return count(num2) - count(num1 - 1);
    }
};
}

// 解法 3 · 记忆化 by dict
// 时间 O(logn * 11 * 11 * 2 * 2 * 10)，空间 O(logn * 11 * 11 * 2 * 2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-waviness-of-numbers-in-range-ii.cpp
namespace method3 {
class Solution {
private:
    struct TupleHash {
        template <typename... T>
        std::size_t operator()(const std::tuple<T...>& t) const {
            return apply([](const auto&... args) {
                std::size_t seed = 0;
                ((seed ^= std::hash<std::decay_t<decltype(args)>>{}(args) +
                        0x9e3779b9 + (seed << 6) + (seed >> 2)), ...);
                return seed;
            }, t);
        }
    };

public:
    long long totalWaviness(long long num1, long long num2) {
        auto count = [&](long long x) {
            const auto& s = to_string(x);
            using State = tuple<int, int, int, bool, bool>;
            unordered_map<State, pair<long long, long long>, TupleHash> lookup;
            const auto dp = [&](this auto&& dp, int i, int prev, int prev2, bool zero, bool tight) -> pair<long long, long long> {
                if (i == size(s)) {
                    return {1, 0};
                }
                State key = {i, prev, prev2, zero, tight};
                if (!lookup.count(key)) {
                    long long cnt = 0, w = 0;
                    const auto& mx = tight ? (s[i] - '0') : 9;
                    for (int d = 0; d <= mx; ++d) {
                        const auto& new_tight = tight && (d == mx);
                        const auto& new_zero = zero && (d == 0);
                        const auto& new_prev2 = prev;
                        const auto& new_prev = !new_zero ? d : -1;
                        const auto& [new_cnt, nw] = dp(i + 1, new_prev, new_prev2, new_zero, new_tight);
                        // 1. 本轮对 cnt 的贡献是 new_cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += new_cnt;
                        if (!zero && prev2 != -1 && ((prev2 < prev && prev > d) || (prev2 > prev && prev < d))) {
                            w += new_cnt;
                        }
                        w += nw;
                    }
                    lookup[key] = {cnt, w};
                }
                // 2. 需要交出的状态是 lookup[key]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return lookup[key];
            };

            return dp(0, -1, -1, true, true).second;
        };

        return count(num2) - count(num1 - 1);
    }
};
}

using Solution = method1::Solution;
