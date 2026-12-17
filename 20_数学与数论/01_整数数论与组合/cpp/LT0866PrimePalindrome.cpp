// LeetCode 866 · 回文质数 / Prime Palindrome · Medium
// 配套笔记  ../LT_0866_数学与数论_回文质数.md
// 手算样例 1（参数列表 → 参考结果）  [6] → 7
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1257
// https://leetcode.cn/problems/prime-palindrome/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0866.Prime%20Palindrome/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 构造回文候选并判素数
// 求不小于 $n$ 的最小回文素数。 $n$ 达 $10^8$，从 $n$ 起逐个判断素数在最坏情况下偏慢，但偶数位数回文必被 $11$ 整除。 因此在 $(10^7,10^8)$ 直接跳到 $10^8$。其余情况递增并同时检测回文与素性，保证找到的第一个即答案。
// 设总共尝试了 P 个候选、最大候选 M。逐候选试除最多 O(P√M) 时间，构造和核对回文数至多 O(log M) 空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0866.Prime%20Palindrome/README.md
namespace method1 {
class Solution {
public:
    int primePalindrome(int n) {
        while (1) {
            if (reverse(n) == n && isPrime(n)) return n;
            if (n > 10000000 && n < 100000000) n = 100000000;
            ++n;
        }
    }

    bool isPrime(int x) {
        if (x < 2) return false;
        for (int v = 2; v * v <= x; ++v)
            if (x % v == 0)
                return false;
        return true;
    }

    int reverse(int x) {
        int res = 0;
        while (x) {
            // res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
            res = res * 10 + x % 10;
            x /= 10;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
