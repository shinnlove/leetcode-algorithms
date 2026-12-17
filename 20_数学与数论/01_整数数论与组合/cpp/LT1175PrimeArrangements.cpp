// LeetCode 1175 · 质数排列 / Prime Arrangements · Easy
// 配套笔记  ../LT_1175_数学与数论_质数排列.md
// 手算样例 1（参数列表 → 参考结果）  [5] → 12
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1955
// https://leetcode.cn/problems/prime-arrangements/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1175.Prime%20Arrangements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 质数只能放在质数下标，合数只能放在合数下标，方案数为 $cnt!×(n-cnt)!$。 $n≤ 100$，用埃氏筛一次得到 $[1,n]$ 内质数个数，再算两个阶乘并取模。
// 时间复杂度 O(n log log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1175.Prime%20Arrangements/README.md
namespace method1 {
using ll = long long;
const int MOD = 1e9 + 7;

class Solution {
public:
    int numPrimeArrangements(int n) {
        int cnt = count(n);
        ll ans = f(cnt) * f(n - cnt);
        return (int) (ans % MOD);
    }

    ll f(int n) {
        ll ans = 1;
        for (int i = 2; i <= n; ++i) ans = (ans * i) % MOD;
        return ans;
    }

    int count(int n) {
        vector<bool> primes(n + 1, true);
        int cnt = 0;
        for (int i = 2; i <= n; ++i) {
            if (primes[i]) {
                ++cnt;
                for (int j = i + i; j <= n; j += i) primes[j] = false;
            }
        }
        return cnt;
    }
};
}

using Solution = method1::Solution;
