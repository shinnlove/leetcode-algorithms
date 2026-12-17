// LeetCode 2264 · 字符串中最大的 3 位相同数字 / Largest 3-Same-Digit Number in String · Easy
// 配套笔记  ../LT_2264_字符串专项_字符串中最大的_3_位相同数字.md
// 手算样例 1（参数列表 → 参考结果）  ["6777133339"] → "777"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1313
// https://leetcode.cn/problems/largest-3-same-digit-number-in-string/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2264.Largest%203-Same-Digit%20Number%20in%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 要找 $num$ 中出现过的最大「三位相同」子串。长度 $10^3$，从大到小检查 $999,\ldots,000$ 是否为子串即可，命中即最大。 对 $i$ 从 $9$ 到 $0$，判断 $str(i)*3$ 是否在 $num$ 中。都没有则返回空串。
// 时间复杂度 O(10n)，空间复杂度 O(1)。其中 n 是字符串 num 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2264.Largest%203-Same-Digit%20Number%20in%20String/README.md
namespace method1 {
class Solution {
public:
    string largestGoodInteger(string num) {
        for (char i = '9'; i >= '0'; --i) {
            string s(3, i);
            if (num.find(s) != string::npos) {
                return s;
            }
        }
        return "";
    }
};
}

using Solution = method1::Solution;
