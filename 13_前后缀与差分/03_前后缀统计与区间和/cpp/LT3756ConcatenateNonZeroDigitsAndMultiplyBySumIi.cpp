// LeetCode 3756 · 连接非零数字并乘以其数字和 II / Concatenate Non-Zero Digits and Multiply by Sum II · Medium
// 配套笔记  ../LT_3756_前后缀与差分_连接非零数字并乘以其数字和_II.md
// 手算样例 1（参数列表 → 参考结果）  ["10203004",[[0,7],[1,3],[4,6]]] → [12340,4,9]
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1388
// https://leetcode.cn/problems/concatenate-non-zero-digits-and-multiply-by-sum-ii/
// 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3756.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 询问多达 $10^5$，不能对每个区间重做拼接。预计算数字和、非零个数以及把非零数字连成的前缀整数；区间 $[l,r]$ 的 $x$ 可由两端前缀与 $10^{n_0}$ 相减得到，再乘区间数字和。
// 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 为字符串长度， q 为查询次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3756.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> sumAndMultiply(string s, vector<vector<int>>& queries) {
        static const int MX = 100001;
        static const int MOD = 1000000007;
        static vector<long long> pow10 = [] {
            vector<long long> p(MX);
            p[0] = 1;
            for (int i = 1; i < MX; i++) {
                p[i] = p[i - 1] * 10 % MOD;
            }
            return p;
        }();

        int n = s.size();
        vector<int> sumD(n + 1), cntN0(n + 1);
        vector<long long> p(n + 1);

        for (int i = 1; i <= n; i++) {
            int d = s[i - 1] - '0';
            sumD[i] = sumD[i - 1] + d;
            cntN0[i] = cntN0[i - 1] + (d > 0);
            p[i] = d ? (p[i - 1] * 10 + d) % MOD : p[i - 1];
        }

        vector<int> ans;
        ans.reserve(queries.size());
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            int n0 = cntN0[r + 1] - cntN0[l];
            int sd = sumD[r + 1] - sumD[l];
            long long x = (p[r + 1] - p[l] * pow10[n0] % MOD + MOD) % MOD;
            ans.push_back(x * sd % MOD);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
