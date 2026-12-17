// LeetCode 3794 · 反转字符串前缀 / Reverse String Prefix · Easy
// 配套笔记  ../LT_3794_双指针_反转字符串前缀.md
// 手算样例 1（参数列表 → 参考结果）  ["abcd",2] → "bacd"
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1450
// https://leetcode.cn/problems/reverse-string-prefix/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3794.Reverse%20String%20Prefix/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 只需反转前 $k$ 个字符， $k$ 不超过串长。切片取前缀反转再拼回后缀即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3794.Reverse%20String%20Prefix/README.md
namespace method1 {
class Solution {
public:
    string reversePrefix(string s, int k) {
        string t = s.substr(0, k);
        reverse(t.begin(), t.end());
        return t + s.substr(k);
    }
};
}

using Solution = method1::Solution;
