// LeetCode 1790 · 仅执行一次字符串交换能否使两个字符串相等 / Check if One String Swap Can Make Strings Equal · Easy
// 配套笔记  ../LT_1790_字符串专项_仅执行一次字符串交换能否使两个字符串相等.md
// 手算样例 1（参数列表 → 参考结果）  ["bank","kanb"] → true
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #943
// https://leetcode.cn/problems/check-if-one-string-swap-can-make-strings-equal/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1790.Check%20if%20One%20String%20Swap%20Can%20Make%20Strings%20Equal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 至多交换 $s1$ 中两个位置使其等于 $s2$。差异位置只能是 $0$ 个（已相等）或 $2$ 个（正好互换）。 扫描记下至多两处不同的字符对：超过两处，或第二处不能与第一处对调，则失败。恰好一处不同也无法靠一次交换修复。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1790.Check%20if%20One%20String%20Swap%20Can%20Make%20Strings%20Equal/README.md
namespace method1 {
class Solution {
public:
    bool areAlmostEqual(string s1, string s2) {
        int cnt = 0;
        char c1 = 0, c2 = 0;
        for (int i = 0; i < s1.size(); ++i) {
            char a = s1[i], b = s2[i];
            if (a != b) {
                if (++cnt > 2 || (cnt == 2 && (a != c2 || b != c1))) {
                    return false;
                }
                c1 = a, c2 = b;
            }
        }
        return cnt != 1;
    }
};
}

using Solution = method1::Solution;
