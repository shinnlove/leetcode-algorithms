// LeetCode 3407 · 子字符串匹配模式 / Substring Matching Pattern · Easy
// 配套笔记  ../LT_3407_字符串专项_子字符串匹配模式.md
// 手算样例 1（参数列表 → 参考结果）  ["leetcode","ee*e"] → true
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1838
// https://leetcode.cn/problems/substring-matching-pattern/
// 字符串匹配、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3407.Substring%20Matching%20Pattern/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3407.%20Substring%20Matching%20Pattern
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字符串匹配
// $p$ 中恰有一个 $*$，且 $|s|,|p|≤ 50$，即使回溯也能通过。真正需要保证的是：星号两侧的字面量在 $s$ 中按顺序出现，中间允许任意（含空）间隔。 若把 $p$ 整段当成正则去匹配整串，会把「子串」误写成「全串匹配」。题目只要求 $p$ 替换后是 $s$ 的某个子串。 因此按 $*$ 拆开得到至多两段字面量，从左到右在 $s$ 中依次 $find$，指针只前进不回退。任一段找不到则失败。
// 时间复杂度 O(nm)，空间复杂度 O(m)。其中 n 和 m 分别是字符串 s 和模式字符串 p 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3407.Substring%20Matching%20Pattern/README.md
namespace method1 {
class Solution {
public:
    bool hasMatch(string s, string p) {
        int i = 0;
        int pos = 0;
        int start = 0, end;
        while ((end = p.find("*", start)) != string::npos) {
            string t = p.substr(start, end - start);
            pos = s.find(t, i);
            if (pos == string::npos) {
                return false;
            }
            i = pos + t.length();
            start = end + 1;
        }
        string t = p.substr(start);
        pos = s.find(t, i);
        if (pos == string::npos) {
            return false;
        }
        return true;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3407.%20Substring%20Matching%20Pattern
namespace method2 {
class Solution {
 public:
  bool hasMatch(const string& s, const string& p) {
    const int starPos = p.find('*');
    const string prefix = p.substr(0, starPos);
    const string suffix = p.substr(starPos + 1);
    const int i = s.find(prefix);
    return i != string::npos &&
           s.find(suffix, i + prefix.size()) != string::npos;
  }
};
}

using Solution = method1::Solution;
