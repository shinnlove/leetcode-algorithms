// LeetCode 3754 · 连接非零数字并乘以其数字和 I / Concatenate Non-Zero Digits and Multiply by Sum I · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #976
// https://leetcode.cn/problems/concatenate-non-zero-digits-and-multiply-by-sum-i/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3754.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n$ 的位数很少，按定义去掉零再求和即可。从低位取数字，非零位同时累加到 $x$ 与数位和 $s$，最后返回 $x· s$。
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3754.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20I/README.md
namespace method1 {
class Solution {
public:
    long long sumAndMultiply(int n) {
        int p = 1;
        int x = 0, s = 0;
        for (; n > 0; n /= 10) {
            int v = n % 10;
            if (v != 0) {
                s += v;
                x += p * v;
                p *= 10;
            }
        }
        return 1LL * x * s;
    }
};
}

using Solution = method1::Solution;
