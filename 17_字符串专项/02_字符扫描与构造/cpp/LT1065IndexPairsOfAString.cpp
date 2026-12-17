// LeetCode 1065 · 字符串的索引对 / Index Pairs of a String · Easy
// 配套笔记  ../LT_1065_字符串专项_字符串的索引对.md
// 手算样例 1（参数列表 → 参考结果）  ["thestoryofleetcodeandme",["story","fleet","leetcode"]] → [[3,7],[9,13],[10,17]]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1949
// https://leetcode.cn/problems/index-pairs-of-a-string/
// 暴力枚举、前缀树、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/index-pairs-of-a-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力枚举
// 对 $text$ 每个子串查询是否落在单词表中。文本与单词都不长，把单词放入集合后枚举全部 $[i,j]$ 切片即可。 集合给出 $O(1)$ 平均查询，按下标序枚举自然有序。
// 文本长 n，词表总长 D，最长词 W。Trie 版 O(D+nW+输出数) 时间、O(D) 辅助；枚举子串切片核对最长 W 时最坏 O(nW²)，另计结果排序。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> indexPairs(string text, vector<string>& words) {
        unordered_set<string> s(words.begin(), words.end());
        int n = text.size();
        vector<vector<int>> ans;
        for (int i = 0; i < n; ++i) {
            for (int j = i; j < n; ++j) {
                if (s.count(text.substr(i, j - i + 1))) {
                    ans.push_back({i, j});
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀树
// 枚举全部切片在文本较长时做许多失败查询。单词共享前缀时，从每个起点沿前缀树走，失配即可停止。 先把单词插入字典树，对每个 $i$ 从根向右延伸，遇到结束标记则记录 $[i,j]$。
// 文本长 n，词表总长 D，最长词 W。Trie 版 O(D+nW+输出数) 时间、O(D) 辅助；枚举子串切片核对最长 W 时最坏 O(nW²)，另计结果排序。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
namespace method2 {
class Trie {
public:
    vector<Trie*> children;
    bool isEnd = false;

    Trie() {
        children.resize(26);
    }

    void insert(string word) {
        Trie* node = this;
        for (char c : word) {
            c -= 'a';
            if (!node->children[c]) node->children[c] = new Trie();
            node = node->children[c];
        }
        node->isEnd = true;
    }
};

class Solution {
public:
    vector<vector<int>> indexPairs(string text, vector<string>& words) {
        Trie* trie = new Trie();
        for (auto w : words) trie->insert(w);
        int n = text.size();
        vector<vector<int>> ans;
        for (int i = 0; i < n; ++i) {
            Trie* node = trie;
            for (int j = i; j < n; ++j) {
                int idx = text[j] - 'a';
                if (!node->children[idx]) break;
                node = node->children[idx];
                if (node->isEnd) ans.push_back({i, j});
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希集合
// 时间: O(m * k + n ^ 3) 空间: O(m * k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/index-pairs-of-a-string.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> indexPairs(string text, vector<string>& words) {
        unordered_set<string> wordSet(words.begin(), words.end());
        int n = text.size();
        vector<vector<int>> res;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (wordSet.count(text.substr(i, j - i + 1))) {
                    res.push_back({i, j});
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
