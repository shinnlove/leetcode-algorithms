// LeetCode 472 · 连接词 / Concatenated Words · Hard
// 配套笔记  ../LT_0472_Trie与字典检索_连接词.md
// 手算样例 2（参数列表 → 参考结果）  [["cat","dog","catdog"]] → ["catdog"]
// 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
// 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1470
// https://leetcode.cn/problems/concatenated-words/
// 前缀树 + DFS、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0472.Concatenated%20Words/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀树 + DFS
// 以 dfs(w) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 连接词由至少两个更短的词典单词拼成。对每个词枚举分割点并查集合， $n$ 与长度都会偏大。 按长度排序后，短词先入前缀树。当前词在树上 DFS：走到单词结尾就对后缀递归；整词能切完则是连接词，否则把自己插入树中。 连接词不再插入，因为更长的词总可以拆到更短的原子词。空串是递归成功的出口。
// N 个词总长 L，最长 W。Trie+记忆化对每词最多 O(W²) 次字符转移，合计 O(LW)；若未缓存分割位置，最坏需枚举 O(2^W) 种切分。Trie O(L)，递归/缓存 O(W)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0472.Concatenated%20Words/README.md
namespace method1 {
class Trie {
public:
    vector<Trie*> children;
    bool isEnd;
    Trie()
        : children(26)
        , isEnd(false) {}

    void insert(string w) {
        Trie* node = this;
        for (char c : w) {
            c -= 'a';
            if (!node->children[c]) node->children[c] = new Trie();
            node = node->children[c];
        }
        node->isEnd = true;
    }
};

class Solution {
public:
    Trie* trie = new Trie();

    vector<string> findAllConcatenatedWordsInADict(vector<string>& words) {
        sort(words.begin(), words.end(), [&](const string& a, const string& b) {
            return a.size() < b.size();
        });
        vector<string> ans;
        for (auto& w : words) {
            if (dfs(w))
                ans.push_back(w);
            else
                trie->insert(w);
        }
        return ans;
    }

    bool dfs(string w) {
        if (w == "") return true;
        Trie* node = trie;
        for (int i = 0; i < w.size(); ++i) {
            int idx = w[i] - 'a';
            if (!node->children[idx]) return false;
            node = node->children[idx];
            if (node->isEnd && dfs(w.substr(i + 1))) return true;
        }
        return false;
    }
};
}

// 解法 2 · 递归
// 以 dfs(w, wordSet) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// For each word, we check if it can be split into parts where each part exists in the word set. We try every possible prefix; if a prefix is in the set, we recursively check if the remaining suffix can also be decomposed (or is itself in the set).
// 时间: O(n * m ^ 4) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md
namespace method2 {
class Solution {
public:
    vector<string> findAllConcatenatedWordsInADict(vector<string>& words) {
        unordered_set<string> wordSet(words.begin(), words.end());
        vector<string> res;

        for (const string& w : words) {
            if (dfs(w, wordSet)) {
                res.push_back(w);
            }
        }
        return res;
    }

private:
    bool dfs(const string& word, unordered_set<string>& wordSet) {
        for (int i = 1; i < word.size(); i++) {
            string prefix = word.substr(0, i);
            string suffix = word.substr(i);

            if ((wordSet.count(prefix) && wordSet.count(suffix)) ||
                (wordSet.count(prefix) && dfs(suffix, wordSet))) {
                return true;
            }
        }
        return false;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 以 dfs(w, wordSet) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The recursive approach has overlapping subproblems since the same suffix may be checked multiple times. By memoizing results for each suffix, we avoid recomputing whether a substring can be decomposed.
// 时间: O(n * m ^ 3) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md
namespace method3 {
class Solution {
    unordered_map<string, bool> dp;

public:
    vector<string> findAllConcatenatedWordsInADict(vector<string>& words) {
        unordered_set<string> wordSet(words.begin(), words.end());
        vector<string> res;

        for (const string& w : words) {
            if (dfs(w, wordSet)) {
                res.push_back(w);
            }
        }
        return res;
    }

private:
    bool dfs(const string& word, unordered_set<string>& wordSet) {
        if (dp.count(word)) {
            return dp[word];
        }

        for (int i = 1; i < word.size(); i++) {
            string prefix = word.substr(0, i);
            string suffix = word.substr(i);

            if ((wordSet.count(prefix) && wordSet.count(suffix)) ||
                (wordSet.count(prefix) && dfs(suffix, wordSet))) {
                dp[word] = true;
                return true;
            }
        }
        dp[word] = false;
        return false;
    }
};
}

using Solution = method1::Solution;
