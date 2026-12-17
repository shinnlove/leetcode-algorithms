// LeetCode 371 · 两整数之和 / Sum of Two Integers · Medium
// 配套笔记  ../LT_0371_位运算_两整数之和.md
// 手算样例 1（参数列表 → 参考结果）  [1,2] → 3
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #512
// https://leetcode.cn/problems/sum-of-two-integers/
// 位运算、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0371.Sum%20of%20Two%20Integers/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 不用加减号求两整数之和。按位：无进位和为异或，进位为与再左移。重复直到进位为零。 Python 整数无限长，先与 `0xFFFFFFFF` 截到 $32$ 位；循环中同样掩码。结果若符号位为 $1$ 则按补码还原为负。 两数字的二进制形式 a,b ，求和 s = a + b ，a(i)、b(i) 分别表示 a、b 的第 i 个二进制位。一共有 4 种情况： | a(i) | b(i) | 不进位的和 | 进位 | | ---- | ---- | ---------- | ---- | | 0 | 0 | 0 | 0 | | 0 | 1 | 1 | 0 | | 1 | 0 | 1 | 0 | | 1 | 1 | 0 | 1 | 观察可以发现，“不进位的和”与“异或运算”有相同规律，而进位则与“与”运算规律相同，并且需要左移一位。
// 时间复杂度 O(log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0371.Sum%20of%20Two%20Integers/README.md
namespace method1 {
class Solution {
public:
    int getSum(int a, int b) {
        while (b) {
            unsigned int carry = (unsigned int) (a & b) << 1;
            // 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
            a = a ^ b;
            b = carry;
        }
        return a;
    }
};
}

// 解法 2 · 枚举所有候选
// The goal is to compute the sum of two integers. In the brute force approach, we rely directly on the language’s built-in arithmetic addition operator. This is the most straightforward and intuitive solution because: - Addition is a fundamental operation supported natively by all programming languages - The language runtime already handles all edge cases such as: - negative numbers - carry propagation - integer representatio…
// 时间: O(1) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
namespace method2 {
class Solution {
public:
    int getSum(int a, int b) {
        return a + b;
    }
};
}

using Solution = method1::Solution;
