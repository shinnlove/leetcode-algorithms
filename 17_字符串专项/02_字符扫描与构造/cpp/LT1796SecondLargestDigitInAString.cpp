// LeetCode 1796 · 字符串中第二大的数字 / Second Largest Digit in a String · Easy
// 配套笔记  ../LT_1796_字符串专项_字符串中第二大的数字.md
// 手算样例 1（参数列表 → 参考结果）  ["dfa12321afd"] → 2
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1528
// https://leetcode.cn/problems/second-largest-digit-in-a-string/
// 一次遍历、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1796.Second%20Largest%20Digit%20in%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 只要数字中严格第二大的值，没有则 $-1$。一遍扫描维护最大 $a$ 与次大 $b$ 即可。 遇到更大数字则次大接过原最大；介于两者之间则只更新次大。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1796.Second%20Largest%20Digit%20in%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int secondHighest(string s) {
        int a = -1, b = -1;
        for (char& c : s) {
            if (isdigit(c)) {
                int v = c - '0';
                // 边界自测  令 v 恰好等于 a，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (v > a) {
                    b = a, a = v;
                } else if (v > b && v < a) {
                    b = v;
                }
            }
        }
        return b;
    }
};
}

// 解法 2 · 位运算
// 也可以用十位掩码记录出现过的数字，再从高位找第二个置位，不必同时维护两个变量。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1796.Second%20Largest%20Digit%20in%20a%20String/README.md
namespace method2 {
class Solution {
public:
    int secondHighest(string s) {
        int mask = 0;
        for (char& c : s)
            if (isdigit(c)) mask |= 1 << c - '0';
        for (int i = 9, cnt = 0; ~i; --i)
            if (mask >> i & 1 && ++cnt == 2) return i;
        return -1;
    }
};
}

using Solution = method1::Solution;
