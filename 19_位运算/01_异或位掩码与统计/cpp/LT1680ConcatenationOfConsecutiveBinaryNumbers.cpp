// LeetCode 1680 · 连接连续二进制数字 / Concatenation of Consecutive Binary Numbers · Medium
// 配套笔记  ../LT_1680_位运算_连接连续二进制数字.md
// 手算样例 1（参数列表 → 参考结果）  [1] → 1
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1377
// https://leetcode.cn/problems/concatenation-of-consecutive-binary-numbers/
// 位运算、位运算（优化）、暴力
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1680.Concatenation%20of%20Consecutive%20Binary%20Numbers/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/218/c/1680.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 把 $1$ 到 $n$ 的二进制依次拼接再模 $10^9+7$， $n$ 达 $10^5$，不能真的拼字符串。接到 $i$ 时，相当于把已有结果左移 $i$ 的二进制位数再或上 $i$。 循环中 $ans = (ans \ll i.bit\_length() \mid i) \bmod (10^9+7)$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1680.Concatenation%20of%20Consecutive%20Binary%20Numbers/README.md
namespace method1 {
class Solution {
public:
    int concatenatedBinary(int n) {
        const int mod = 1e9 + 7;
        long long ans = 0;
        for (int i = 1; i <= n; ++i) {
            ans = (ans << (32 - __builtin_clz(i)) | i) % mod;
        }
        return ans;
    }
};
}

// 解法 2 · 位运算（优化）
// 方法一每次调用 $bit\_length$。位数只在 $i$ 越过 $2$ 的幂时加一，用变量 $shift$ 在 $i$ 为 $2$ 的幂时自增即可少做位长计算。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1680.Concatenation%20of%20Consecutive%20Binary%20Numbers/README.md
namespace method2 {
class Solution {
public:
    int concatenatedBinary(int n) {
        const int mod = 1e9 + 7;
        long ans = 0;
        int shift = 0;
        for (int i = 1; i <= n; ++i) {
            if ((i & (i - 1)) == 0) {
                ++shift;
            }
            ans = (ans << shift | i) % mod;
        }
        return ans;
    }
};
}

// 解法 3 · 暴力
// 我们需要把二进制数 $1,10,11,100,101,110,111,\ldots,n$ 依次连接，然后把得到的结果模 $10^9+7$。 如何连接？比如把 $11011$ 和 $100$ 连接起来，我们可以先把 $11011$ 左移 $3$ 位（$3$ 是 $100$ 的长度），得到 $11011000$，然后和 $100$ 计算或运算（也可以用加法），得到 $11011100$。 注意取模。代码实现时，可以在循环内取模。为什么可以在中途取模？原理见 模运算的世界：当加减乘除遇上取模。
// 时间复杂度：O(n)。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/218/c/1680.md
namespace method3 {
class Solution {
public:
    int concatenatedBinary(int n) {
        constexpr int MOD = 1'000'000'007;
        long long ans = 0;
        for (int i = 1; i <= n; i++) {
            int w = bit_width((uint32_t) i);
            ans = (ans << w | i) % MOD;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
