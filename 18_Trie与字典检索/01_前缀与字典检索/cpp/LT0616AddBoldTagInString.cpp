// LeetCode 616 · 给字符串添加加粗标签 / Add Bold Tag in String · Medium
// 配套笔记  ../LT_0616_Trie与字典检索_给字符串添加加粗标签.md
// 手算样例 1（参数列表 → 参考结果）  ["abcxyz123",["abc","123"]] → "<b>abc</b>xyz<b>123</b>"
// 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
// 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #975
// https://leetcode.cn/problems/add-bold-tag-in-string/
// 前缀树 + 区间合并、Mark Bold Characters
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀树 + 区间合并
// 从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签。 相似题目： - 1065. 字符串的索引对 - 758. 字符串中的加粗单词
// 文本长n、词典总长S、最长词长L、命中区间数M：时间O(S+nL+M)，空间O(128S+M+n)，包含Trie定长孩子数组和输出；128为固定字符集。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md
namespace method1 {
class Trie {
public:
    vector<Trie*> children;
    bool isEnd;

    Trie() {
        children.resize(128);
        isEnd = false;
    }

    void insert(string word) {
        Trie* node = this;
        for (char c : word) {
            if (!node->children[c]) node->children[c] = new Trie();
            node = node->children[c];
        }
        node->isEnd = true;
    }
};

class Solution {
public:
    string addBoldTag(string s, vector<string>& words) {
        Trie* trie = new Trie();
        for (string w : words) trie->insert(w);
        int n = s.size();
        vector<pair<int, int>> pairs;
        for (int i = 0; i < n; ++i) {
            Trie* node = trie;
            for (int j = i; j < n; ++j) {
                int idx = s[j];
                if (!node->children[idx]) break;
                node = node->children[idx];
                if (node->isEnd) pairs.push_back({i, j});
            }
        }
        if (pairs.empty()) return s;
        vector<pair<int, int>> t;
        int st = pairs[0].first, ed = pairs[0].second;
        for (int i = 1; i < pairs.size(); ++i) {
            int a = pairs[i].first, b = pairs[i].second;
            if (ed + 1 < a) {
                t.push_back({st, ed});
                st = a, ed = b;
            } else
                // ed 是滚动维护的历史最大值。新候选 b 不能改进时保留原值。
                ed = max(ed, b);
        }
        t.push_back({st, ed});
        string ans = "";
        int i = 0, j = 0;
        while (i < n) {
            if (j == t.size()) {
                ans += s.substr(i);
                break;
            }
            st = t[j].first, ed = t[j].second;
            if (i < st) ans += s.substr(i, st - i);
            ans += "<b>";
            ans += s.substr(st, ed - st + 1);
            ans += "</b>";
            i = ed + 1;
            ++j;
        }
        return ans;
    }
};
}

// 解法 2 · Mark Bold Characters
// The key insight is that we need to track which characters should be bold, not which substrings. If we find all occurrences of each word in the string and mark every character position that falls within any match, we can then merge overlapping or adjacent bold regions naturally. We use a boolean array where each index corresponds to a character in the string. For every word, we find all its occurrences and mark the correspon…
// 时间: O(m · (n^2 · k - n · k^2)) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md
namespace method2 {
class Solution {
public:
    string addBoldTag(string s, vector<string>& words) {
        int n = s.size();
        vector<bool> bold(n);

        for (string word: words) {
            int start = s.find(word);
            while (start != -1) {
                for (int i = start; i < start + word.size(); i++) {
                    bold[i] = true;
                }

                start = s.find(word, start + 1);
            }
        }

        string openTag = "<b>";
        string closeTag = "</b>";
        string ans = "";

        for (int i = 0; i < n; i++) {
            if (bold[i] && (i == 0 || !bold[i - 1])) {
                ans += openTag;
            }

            ans += s[i];

            if (bold[i] && (i == n - 1 || !bold[i + 1])) {
                ans += closeTag;
            }
        }

        return ans;
    }
};
}

// 解法 3 · 遍历
// 这个题和758. Bold Words in String题是一模一样的题目。 先使用一个数组isBold保存S中的每个字符是否应该加粗，判断的方式暴力解决即可，即查找每个子串是否在words中出现过。 是否增加标签`<b>`的方法是当前字符需要加粗，但是其前面的字符不用加粗，或者当前字符是第一个字符。 是否增加标签`</b>`的方法是当前字符需要加粗，但是其后面的字符不用加粗，或者当前字符是最后一个字符。 C++代码如下：
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/616.%20Add%20Bold%20Tag%20in%20String%20%E7%BB%99%E5%AD%97%E7%AC%A6%E4%B8%B2%E6%B7%BB%E5%8A%A0%E5%8A%A0%E7%B2%97%E6%A0%87%E7%AD%BE.md
namespace method3 {
class Solution {
public:
    string addBoldTag(string s, vector<string>& dict) {
        const int N = s.size();
        vector<bool> isBold(N, false);
        unordered_set<string> wordset(dict.begin(), dict.end());
        for (string& word : dict) {
            for (int i = 0; i < N; ++i) {
                string sub = s.substr(i, word.size());
                if (sub == word) {
                    for (int k = i; k < i + word.size(); ++k) {
                        isBold[k] = true;
                    }
                }
            }
        }
        string res;
        for (int i = 0; i < N; ++i) {
            if (isBold[i] && (i == 0 || !isBold[i - 1])) {
                res += "<b>";
            }
            res += s[i];
            if (isBold[i] && (i == N - 1 || !isBold[i + 1])) {
                res += "</b>";
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
