// LeetCode 1281 · 整数的各位积和之差 / Subtract the Product and Sum of Digits of an Integer · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #969
// https://leetcode.cn/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1281.Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n ≤ 10^5$，逐位取模即可同时累乘与累加，最后相减。不必转成字符串。循环次数为位数。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1281.Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md
namespace method1 {
class Solution {
public:
    int subtractProductAndSum(int n) {
        int x = 1, y = 0;
        for (; n; n /= 10) {
            int v = n % 10;
            x *= v;
            y += v;
        }
        return x - y;
    }
};
}

using Solution = method1::Solution;
