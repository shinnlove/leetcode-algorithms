// LeetCode 3498 · 字符串的反转度 / Reverse Degree of a String · Easy
// 配套笔记  ../LT_3498_字符串专项_字符串的反转度.md
// 手算样例 1（参数列表 → 参考结果）  ["abc"] → 148
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1221
// https://leetcode.cn/problems/reverse-degree-of-a-string/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3498.Reverse%20Degree%20of%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 反转度定义为：字母在倒序字母表中的序号乘以它的 $1$ 起始下标，再求和。 $|s|≤ 1000$，一遍扫描即可。 $a$ 对应 $26$， $z$ 对应 $1$，即 $26-(ord(c)-ord(a))$。 枚举 $(i,c)$（ $i$ 从 $1$ 计），累加 $i$ 与该序号之积。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3498.Reverse%20Degree%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int reverseDegree(string s) {
        int n = s.length();
        int ans = 0;
        for (int i = 1; i <= n; ++i) {
            int x = 26 - (s[i - 1] - 'a');
            ans += i * x;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
