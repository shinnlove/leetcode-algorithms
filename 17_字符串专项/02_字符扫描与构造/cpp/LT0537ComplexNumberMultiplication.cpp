// LeetCode 537 · 复数乘法 / Complex Number Multiplication · Medium
// 配套笔记  ../LT_0537_字符串专项_复数乘法.md
// 手算样例 1（参数列表 → 参考结果）  ["1+1i","1+1i"] → "0+2i"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1465
// https://leetcode.cn/problems/complex-number-multiplication/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0537.Complex%20Number%20Multiplication/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 复数乘法有闭式 $(a+bi)(c+di)=(ac-bd)+(ad+bc)i$。输入已是 `a+bi` 形式，拆出四个整数即可套公式。 去掉末尾 `i` 再按 `+` 分割，得到实部虚部；按公式计算后格式化回去。无需模拟多项式展开。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0537.Complex%20Number%20Multiplication/README.md
namespace method1 {
class Solution {
public:
    string complexNumberMultiply(string num1, string num2) {
        int a1, b1, a2, b2;
        sscanf(num1.c_str(), "%d+%di", &a1, &b1);
        sscanf(num2.c_str(), "%d+%di", &a2, &b2);
        return to_string(a1 * a2 - b1 * b2) + "+" + to_string(a1 * b2 + a2 * b1) + "i";
    }
};
}

using Solution = method1::Solution;
