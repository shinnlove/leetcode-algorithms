// LeetCode 1957 · 删除字符使字符串变好 / Delete Characters to Make Fancy String · Easy
// 配套笔记  ../LT_1957_字符串专项_删除字符使字符串变好.md
// 手算样例 1（参数列表 → 参考结果）  ["leeetcode"] → "leetcode"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1414
// https://leetcode.cn/problems/delete-characters-to-make-fancy-string/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1957.Delete%20Characters%20to%20Make%20Fancy%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// fancy 串不含连续三个相同字符，删除次数应尽可能少，等价于从左到右保留能留下的字符。 扫到 $s[i]$ 时，若它与前两个已保留字符不全相同则追加。这样每次只删必须删的那个，得到最长 fancy 串。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1957.Delete%20Characters%20to%20Make%20Fancy%20String/README.md
namespace method1 {
class Solution {
public:
    string makeFancyString(string s) {
        string ans = "";
        for (int i = 0; i < s.length(); ++i) {
            char c = s[i];
            if (i < 2 || c != s[i - 1] || c != s[i - 2]) {
                ans += c;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
