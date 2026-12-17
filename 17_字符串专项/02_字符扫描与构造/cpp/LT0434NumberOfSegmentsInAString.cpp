// LeetCode 434 · 字符串中的单词数 / Number of Segments in a String · Easy
// 配套笔记  ../LT_0434_字符串专项_字符串中的单词数.md
// 手算样例 1（参数列表 → 参考结果）  ["Hello, my name is John"] → 5
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1551
// https://leetcode.cn/problems/number-of-segments-in-a-string/
// 字符串分割、模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0434.Number%20of%20Segments%20in%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字符串分割
// 段由空格分隔。手写扫描要处理首尾与连续空格； $split$ 默认按空白切开并丢掉空段，直接得到段数。 语言库一次遍历即可，适合作为第一解。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0434.Number%20of%20Segments%20in%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int countSegments(string s) {
        int ans = 0;
        istringstream ss(s);
        while (ss >> s) ++ans;
        return ans;
    }
};
}

// 解法 2 · 模拟
// 方法一分配了单词列表。若只计数，遇到「非空格且前一格是空格（或位于开头）」即新段开始，额外空间降为常数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0434.Number%20of%20Segments%20in%20a%20String/README.md
namespace method2 {
class Solution {
public:
    int countSegments(string s) {
        int ans = 0;
        for (int i = 0; i < s.size(); ++i) {
            if (s[i] != ' ' && (i == 0 || s[i - 1] == ' ')) {
                ++ans;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
