// LeetCode 263 · 丑数 / Ugly Number · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #439
// https://leetcode.cn/problems/ugly-number/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0263.Ugly%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐次除去因子 2、3、5
// 丑数的质因子只能是 $2,3,5$。非正数直接否决；否则不断除掉这三个因子，最后剩 $1$ 则为丑数。
// 每几步至少消去一位二进制位，时间 O(log(n+1))，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0263.Ugly%20Number/README.md
namespace method1 {
class Solution {
public:
    bool isUgly(int n) {
        if (n < 1) return false;
        while (n % 2 == 0) {
            n /= 2;
        }
        while (n % 3 == 0) {
            n /= 3;
        }
        while (n % 5 == 0) {
            n /= 5;
        }
        return n == 1;
    }
};
}

using Solution = method1::Solution;
