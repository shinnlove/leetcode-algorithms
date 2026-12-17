// LeetCode 1768 · 交替合并字符串 / Merge Strings Alternately · Easy
// 配套笔记  ../LT_1768_字符串专项_交替合并字符串.md
// 两个字符串交替追加，最后补剩余段。
// 手算样例 1（参数列表 → 参考结果）  ["abc","pqr"] → "apbqcr"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #126
// https://leetcode.cn/problems/merge-strings-alternately/
// 直接模拟、双指针 - I、双指针 - II
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1768.Merge%20Strings%20Alternately/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-strings-alternately.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接模拟
// 按交替顺序拼接两串，较短的一方用尽后接上另一串剩余。一次配对遍历即可。 $zip\_longest$ 按位取出字符（缺省为空串）再连接，得到交替合并结果。 我们遍历 `word1`, `word2` 两个字符串，依次取出字符，拼接到结果字符串中。Python 代码可以简化为一行。
// 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1768.Merge%20Strings%20Alternately/README.md
namespace method1 {
class Solution {
public:
    string mergeAlternately(string word1, string word2) {
        int m = word1.size(), n = word2.size();
        string ans;
        for (int i = 0; i < m || i < n; ++i) {
            if (i < m) ans += word1[i];
            if (i < n) ans += word2[i];
        }
        return ans;
    }
};
}

// 解法 2 · 双指针 - I
// We want to interleave characters from both strings, taking one from each in turn. Using two pointers, we can walk through both strings simultaneously. While both strings have characters remaining, we append one from each. Once one string is exhausted, we append whatever remains from the other string.
// 时间: O(n + m) 空间: O(n + m) for the output string.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-strings-alternately.md
namespace method2 {
class Solution {
public:
    string mergeAlternately(string word1, string word2) {
        string res;
        int i = 0, j = 0;
        while (i < word1.size() && j < word2.size()) {
            res += word1[i++];
            res += word2[j++];
        }
        res += word1.substr(i);
        res += word2.substr(j);
        return res;
    }
};
}

// 解法 3 · 双指针 - II
// Instead of handling the remaining characters separately after the main loop, we can continue the loop as long as either string has characters left. In each iteration, we check if each pointer is still valid before appending. This approach handles unequal length strings naturally within a single loop.
// 时间: O(n + m) 空间: O(n + m) for the output string.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-strings-alternately.md
namespace method3 {
class Solution {
public:
    string mergeAlternately(string word1, string word2) {
        int n = word1.size(), m = word2.size();
        string res;
        int i = 0, j = 0;
        while (i < n || j < m) {
            if (i < n) res += word1[i++];
            if (j < m) res += word2[j++];
        }
        return res;
    }
};
}

using Solution = method1::Solution;
