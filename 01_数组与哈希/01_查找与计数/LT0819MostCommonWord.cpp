// LeetCode 819 · 最常见的单词 / Most Common Word · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #720
// https://leetcode.cn/problems/most-common-word/
// 正则匹配/双指针 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0819.Most%20Common%20Word/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 正则匹配/双指针 + 哈希表
// 正则只取连续字母，先转小写，标点作为分隔符而不是简单删除。跳过禁用词，统计剩余词频并选最大者。 正则匹配（或双指针）找出所有单词，用哈希表统计每个单词出现的频率，找到出现未在 banned 中出现且频率最大的单词。
// 段落字符数n、禁用词总字符数b：平均时间O(n+b)，辅助空间O(n+b)，含小写副本和保存的词。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0819.Most%20Common%20Word/README.md
namespace method1 {
class Solution {
public:
    string mostCommonWord(string paragraph, vector<string>& banned) {
        unordered_set<string> s(banned.begin(), banned.end());
        unordered_map<string, int> counter;
        string ans;
        for (int i = 0, mx = 0, n = paragraph.size(); i < n;) {
            if (!isalpha(paragraph[i]) && (++i > 0)) continue;
            int j = i;
            string word;
            while (j < n && isalpha(paragraph[j])) {
                word.push_back(tolower(paragraph[j]));
                ++j;
            }
            i = j + 1;
            if (s.count(word)) continue;
            ++counter[word];
            if (counter[word] > mx) {
                ans = word;
                mx = counter[word];
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
