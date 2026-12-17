// LeetCode 796 · 旋转字符串 / Rotate String · Easy
// 配套笔记  ../LT_0796_字符串专项_旋转字符串.md
// 旋转关系可转为 s+s 中的子串匹配。
// 手算样例 1（参数列表 → 参考结果）  ["abcde","cdeab"] → true
// 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
// 17_字符串专项 / 04_模式匹配 · 全局 #272
// https://leetcode.cn/problems/rotate-string/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0796.Rotate%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双倍串中的子串匹配
// 判断 $goal$ 是否为 $s$ 的旋转。长度不同则否；否则 $goal$ 必是 $s+s$ 的子串，一次查找即可。
// 拼接后做子串匹配。朴素匹配最坏 O(n²)，采用线性匹配可到 O(n)；拼接占 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0796.Rotate%20String/README.md
namespace method1 {
class Solution {
public:
    bool rotateString(string s, string goal) {
        return s.size() == goal.size() && strstr((s + s).data(), goal.data());
    }
};
}

// 解法 2 · KMP algorithm
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rotate-string.cpp
namespace method2 {
class Solution {
public:
    bool rotateString(string A, string B) {
        if (A.length() != B.length()) {
            return false;
        }
        return strStr(A + A, B) != -1;
    }
    
private:
    int strStr(string haystack, string needle) {
        if (needle.empty()) {
            return 0;
        }

        return KMP(haystack, needle);
    }

    int KMP(const string& text, const string& pattern) {
        const vector<int> prefix = getPrefix(pattern);
        int j = -1;
        for (int i = 0; i < text.length(); ++i) {
            while (j > -1 && pattern[j + 1] != text[i]) {
                j = prefix[j];
            }
            if (pattern[j + 1] == text[i]) {
                ++j;
            }
            if (j == pattern.length() - 1) {
                return i - j;
            }
        }
        return -1;
    }

    vector<int> getPrefix(const string& pattern) {
        vector<int> prefix(pattern.length(), -1);
        int j = -1;
        for (int i = 1; i < pattern.length(); ++i) {
            while (j > -1 && pattern[j + 1] != pattern[i]) {
                j = prefix[j];
            }
            if (pattern[j + 1] == pattern[i]) {
                ++j;
            }
            prefix[i] = j;
        }
        return prefix;
    }
};
}

using Solution = method1::Solution;
