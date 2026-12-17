// LeetCode 3753 · 范围内总波动值 II / Total Waviness of Numbers in Range II · Hard
// 11_动态规划 / 11_数位约束 · 全局 #1700
// https://leetcode.cn/problems/total-waviness-of-numbers-in-range-ii/
// 数位 DP
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数位 DP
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
// 完整实现位于本题的 C++ 文件。返回处 `return count(num2) - count(num1 - 1)` 给出了这一版最终取值的位置。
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
                        cnt += new_cnt;
                        if (!zero && prev2 != -1 && ((prev2 < prev && prev > d) || (prev2 > prev && prev < d))) {
                            w += new_cnt;
                        }
                        w += nw;
                    }
                    lookup[key] = {cnt, w};
                }
                return lookup[key];
            };

            return dp(0, -1, -1, true, true).second;
        };

        return count(num2) - count(num1 - 1);
    }
};
}

// 解法 3 · 记忆化 by dict
// 代码使用散列表、数位或集合异或。与首解相比，省去递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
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
                        cnt += new_cnt;
                        if (!zero && prev2 != -1 && ((prev2 < prev && prev > d) || (prev2 > prev && prev < d))) {
                            w += new_cnt;
                        }
                        w += nw;
                    }
                    lookup[key] = {cnt, w};
                }
                return lookup[key];
            };

            return dp(0, -1, -1, true, true).second;
        };

        return count(num2) - count(num1 - 1);
    }
};
}

using Solution = method1::Solution;
