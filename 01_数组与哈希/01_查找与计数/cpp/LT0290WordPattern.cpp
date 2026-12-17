// LeetCode 290 · 单词规律 / Word Pattern · Easy
// 配套笔记  ../LT_0290_数组与哈希_单词规律.md
// 把字符映射对象改为单词。
// 手算样例 1（参数列表 → 参考结果）  ["abba","dog cat cat dog"] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #205
// https://leetcode.cn/problems/word-pattern/
// 哈希表、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0290.Word%20Pattern/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-pattern.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 先从 d1[a] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 模式与单词须一一对应，长度不等则否。与同构字符串相同，用两张表分别记录字符到单词、单词到字符。 一旦与已有映射冲突则失败。 我们先将字符串 $s$ 按照空格分割成单词数组 $ws$，如果 $pattern$ 和 $ws$ 的长度不相等，直接返回 `false`。否则，我们使用两个哈希表 $d_1$ 和 $d_2$，分别记录 $pattern$ 和 $ws$ 中每个字符和单词的对应关系。 接下来，我们遍历 $pattern$ 和 $ws$，对于每个字符 $a$ 和单词 $b$，如果 $d_1$ 中存在 $a$ 的映射，且映射的单词不是 $b$，或者 $d_2$ 中存在 $b$ 的映射，且映射的字符不是 $a$，则返回 `false`。否则，我们将 $a$ 和 $b$ 的映射分别加入 $d_1$ 和 $d_2$ 中。 遍历结束后，返回 `true`。
// 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别是 pattern 和字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0290.Word%20Pattern/README.md
namespace method1 {
class Solution {
public:
    bool wordPattern(string pattern, string s) {
        istringstream is(s);
        vector<string> ws;
        while (is >> s) {
            ws.push_back(s);
        }
        if (pattern.size() != ws.size()) {
            return false;
        }
        unordered_map<char, string> d1;
        unordered_map<string, char> d2;
        for (int i = 0; i < ws.size(); ++i) {
            char a = pattern[i];
            string b = ws[i];
            if ((d1.count(a) && d1[a] != b) || (d2.count(b) && d2[b] != a)) {
                return false;
            }
            d1[a] = b;
            d2[b] = a;
        }
        return true;
    }
};
}

// 解法 2 · 哈希集合
// 先从 charToWord[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// We can use a hash map to track character to word mappings and a hash set to track which words have already been assigned to some character. When we encounter a new `character`, we check if its corresponding `word` is already used by another character. This ensures the bijection property using less memory than two full maps.
// 时间: O(n + m) 空间: O(m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-pattern.md
namespace method2 {
class Solution {
public:
    bool wordPattern(string pattern, string s) {
        stringstream ss(s);
        string word;
        vector<string> words;

        while (ss >> word) {
            words.push_back(word);
        }

        if (pattern.length() != words.size()) return false;

        unordered_map<char, int> charToWord;
        set<string> store;

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern[i];

            if (charToWord.count(c)) {
                if (words[charToWord[c]] != words[i]) {
                    return false;
                }
            } else {
                if (store.count(words[i])) {
                    return false;
                }
                charToWord[c] = i;
                store.insert(words[i]);
            }
        }

        return true;
    }
};
}

using Solution = method1::Solution;
