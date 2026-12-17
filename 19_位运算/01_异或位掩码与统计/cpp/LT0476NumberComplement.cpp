// LeetCode 476 · 数字的补数 / Number Complement · Easy
// 配套笔记  ../LT_0476_位运算_数字的补数.md
// 手算样例 1（参数列表 → 参考结果）  [5] → 2
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1530
// https://leetcode.cn/problems/number-complement/
// 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0476.Number%20Complement/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 补数是在不含前导零的二进制长度内按位取反。直接取反会连高位的 $0$ 一起翻成 $1$。 用 $2^{bit\_length}-1$ 做掩码，与原数异或，只翻转有效位。 掩码长度恰好等于最高位 $1$ 的位置，前导零不会进入结果。
// 时间复杂度 O(log num)，空间复杂度 O(1)。其中 num 为输入的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0476.Number%20Complement/README.md
namespace method1 {
class Solution {
public:
    int findComplement(int num) {
        return num ^ ((1LL << (64 - __builtin_clzll(num))) - 1);
    }
};
}

// 解法 2 · 省去位集合的实现
// 与首解相比，省去位集合。 完整实现位于本题的 C++ 文件。返回处 `return (i - 1) ^ num` 给出了这一版最终取值的位置。
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-complement.cpp
namespace method2 {
// Time:  O(1)
// Space: O(1)

class Solution {
public:
    int findComplement(int num) {
        unsigned int i = 1;
        // 边界自测  令 i 恰好等于 num，仍会进入循环体。若改变比较符号，最小反例是什么？
        while (i <= num) {
            i <<= 1;
        }
        return (i - 1) ^ num;
    }
};
}

using Solution = method1::Solution;
