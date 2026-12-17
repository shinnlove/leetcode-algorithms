// LeetCode 2222 · 选择建筑的方案数 / Number of Ways to Select Buildings · Medium
// 配套笔记  ../LT_2222_前后缀与差分_选择建筑的方案数.md
// 手算样例 1（参数列表 → 参考结果）  ["001101"] → 6
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1627
// https://leetcode.cn/problems/number-of-ways-to-select-buildings/
// 计数 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2222.Number%20of%20Ways%20to%20Select%20Buildings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 枚举
// 要从 $01$ 串中选三个位置，相邻所选不能同色，即子序列只能是 $010$ 或 $101$。 $n ≤ 10^5$，枚举三元组不可行。固定中间那一座楼后，左右必须都是相反颜色，方案数等于左侧相反色个数乘右侧相反色个数。 先统计全串两种颜色的个数作为右侧计数 $r$，再从左扫描：经过 $x$ 前先从 $r$ 中去掉它，把 $l[x\oplus 1]× r[x\oplus 1]$ 加入答案，再把 $x$ 计入左侧。线性即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2222.Number%20of%20Ways%20to%20Select%20Buildings/README.md
namespace method1 {
class Solution {
public:
    long long numberOfWays(string s) {
        int n = s.size();
        int l[2]{};
        int r[2]{};
        r[0] = ranges::count(s, '0');
        r[1] = n - r[0];
        long long ans = 0;
        for (int i = 0; i < n; ++i) {
            int x = s[i] - '0';
            // 1. r 以 x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            r[x]--;
            ans += 1LL * l[x ^ 1] * r[x ^ 1];
            // 2. l 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            l[x]++;
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(k * n) = O(n)，空间 O(k) = O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-ways-to-select-buildings.cpp
namespace method2 {
// Time:  O(k * n) = O(n)
// Space: O(k) = O(1)

// dp
class Solution {
public:
    long long numberOfWays(string s) {
        static const int K = 3;
        vector<vector<int64_t>> dp(K, vector<int64_t>(2));  // dp[i][j]: number of ways of selecting i+1 buildings ending with type j
        for (const auto& c : s) {
            int j = c - '0';
            // dp 以 0][j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++dp[0][j];
            for (int i = 1; i < size(dp); ++i) {
                dp[i][j] += dp[i - 1][1 ^ j];
            }
        }
        return dp.back()[0] + dp.back()[1];
    }
};
}

using Solution = method1::Solution;
