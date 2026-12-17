// LeetCode 2000 · 反转单词前缀 / Reverse Prefix of Word · Easy
// 配套笔记  ../LT_2000_双指针_反转单词前缀.md
// 手算样例 1（参数列表 → 参考结果）  ["abcdefd","d"] → "dcbaefd"
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1129
// https://leetcode.cn/problems/reverse-prefix-of-word/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2000.Reverse%20Prefix%20of%20Word/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 字符串长度 $n ≤ 250$，线性定位 $ch$ 并反转前缀即可。若 $ch$ 不出现，则结果就是原串，无需额外处理。 关键在于只翻转「首次出现位置」及其左侧，右侧保持不动。`find` 一次扫描得到下标 $i$；若 $i=-1$ 则直接返回。 因此用切片 $word[i::-1]$ 得到含 $ch$ 的反转前缀，再拼接 $word[i+1:]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 word 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2000.Reverse%20Prefix%20of%20Word/README.md
namespace method1 {
class Solution {
public:
    string reversePrefix(string word, char ch) {
        int i = word.find(ch);
        if (i != string::npos) {
            reverse(word.begin(), word.begin() + i + 1);
        }
        return word;
    }
};
}

using Solution = method1::Solution;
