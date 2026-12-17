// LeetCode 258 · 各位相加 / Add Digits · Easy
// 配套笔记  ../LT_0258_数学与数论_各位相加.md
// 数位和反复操作可用模九性质。
// 手算样例 1（参数列表 → 参考结果）  [38] → 2
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #318
// https://leetcode.cn/problems/add-digits/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0258.Add%20Digits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 十进制数字根
// 反复求各位和最终得到一位数，即数根。对非负整数有闭式： $num=0$ 时为 $0$，否则为 $(num-1)\bmod 9+1$。
// 题面固定字长模型下时间 O(1)，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0258.Add%20Digits/README.md
namespace method1 {
class Solution {
public:
    int addDigits(int num) {
        return (num - 1) % 9 + 1;
    }
};
}

using Solution = method1::Solution;
