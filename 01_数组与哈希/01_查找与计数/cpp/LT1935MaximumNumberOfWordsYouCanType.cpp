// LeetCode 1935 · 可以输入的最大单词数 / Maximum Number of Words You Can Type · Easy
// 配套笔记  ../LT_1935_数组与哈希_可以输入的最大单词数.md
// 手算样例 1（参数列表 → 参考结果）  ["hello world","ad"] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1522
// https://leetcode.cn/problems/maximum-number-of-words-you-can-type/
// 数组或哈希表、优化前
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1935.Maximum%20Number%20of%20Words%20You%20Can%20Type/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组或哈希表
// 一个单词能打出，当且仅当它不含任何损坏字母。先把损坏字母放入集合，再对 $text$ 按空格分词。 对每个词检查全部字符均不在集合中，计数即可。字母表大小为常数，总时间与文本长度线性。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 text 的长度，而 ／\Sigma／ 是字母表的大小，本题中 ／\Sigma／=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1935.Maximum%20Number%20of%20Words%20You%20Can%20Type/README.md
namespace method1 {
class Solution {
public:
    int canBeTypedWords(string text, string brokenLetters) {
        bool s[26]{};
        for (char c : brokenLetters) {
            s[c - 'a'] = true;
        }
        int ans = 0;
        stringstream ss(text);
        string w;
        while (ss >> w) {
            for (char c : w) {
                if (s[c - 'a']) {
                    --ans;
                    break;
                }
            }
            ++ans;
        }
        return ans;
    }
};
}

// 解法 2 · 优化前
// 把 $text$ 按照空格分割成单词。对于每个单词，如果单词中的所有字母都不在 $brokenLetters$ 中，那么把答案加一。
// 时间复杂度：O(nm)，其中 n 是 text 的长度，m 是 brokenLetters 的长度。 空间复杂度：O(n) 或 O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
namespace method2 {
class Solution {
public:
    int canBeTypedWords(string text, string brokenLetters) {
        istringstream iss(text);
        string word;
        int ans = 0;
        while (iss >> word) {
            if (ranges::all_of(word, [&](char c){ return brokenLetters.find(c) == string::npos; })) {
                ans++;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希集合
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-words-you-can-type.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int canBeTypedWords(string text, string brokenLetters) {
        unordered_set<char> lookup(cbegin(brokenLetters), cend(brokenLetters));
        int result = 0;
        bool broken = false;
        for (const auto& c : text) {
            if (c == ' ') {
              result += int(broken == false);
              broken = false;
            } else if (lookup.count(c)) {
                broken = true;
            }
        }
        return result + int(broken == false);
    }
};
}

using Solution = method1::Solution;
