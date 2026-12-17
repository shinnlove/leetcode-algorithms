// LeetCode 745 · 前缀和后缀搜索 / Prefix and Suffix Search · Hard
// 配套笔记  ../LT_0745_数据结构设计_前缀和后缀搜索.md
// 手算样例 1（参数列表 → 参考结果）  [["WordFilter","f"],[[["apple"]],["a","e"]]] → [null,0]
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1728
// https://leetcode.cn/problems/prefix-and-suffix-search/
// 暴力哈希、哈希表、Trie
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0745.Prefix%20and%20Suffix%20Search/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/prefix-and-suffix-search.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力哈希
// 询问同时匹配前缀与后缀的最大下标。词长不超过 $7$，词数与询问均为 $10^4$，把每个词的全部前缀–后缀对预先存起来，询问即可 $O(1)$。 后出现的词下标更大，按顺序覆盖哈希表即可保留最大下标。空前缀、空后缀也要存，以支持整词匹配的边界。 键为 $(pref,suff)$，值为下标。 $f$ 查表，缺失返回 $-1$。
// N 个词，最大词长 L。枚举前后缀对有 O(NL²) 个键，计入构造与保存字符串，预处理时间与空间上界 O(NL³)。查询按键长 O(前缀长+后缀长)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0745.Prefix%20and%20Suffix%20Search/README.md
namespace method1 {
class WordFilter {
public:
    unordered_map<string, int> d;

    WordFilter(vector<string>& words) {
        for (int k = 0; k < words.size(); ++k) {
            string w = words[k];
            int n = w.size();
            for (int i = 0; i <= n; ++i) {
                string a = w.substr(0, i);
                for (int j = 0; j <= n; ++j) {
                    string b = w.substr(j, n - j);
                    d[a + "." + b] = k;
                }
            }
        }
    }

    int f(string pref, string suff) {
        string key = pref + "." + suff;
        if (d.count(key)) return d[key];
        return -1;
    }
};

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter* obj = new WordFilter(words);
 * int param_1 = obj->f(pref,suff);
 */
}

// 解法 2 · 哈希表
// We can precompute all possible prefix-suffix combinations for each word during initialization. By concatenating every prefix with every suffix using a special delimiter (like `$`), we store the word's index in a hash map. During queries, we simply look up the combined key. This trades space for speed, making queries extremely fast.
// 时间: 空间: O(n * m ^ 3)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/prefix-and-suffix-search.md
namespace method2 {
class WordFilter {
private:
    unordered_map<string, int> mp;

public:
    WordFilter(vector<string>& words) {
        for (int i = 0; i < words.size(); i++) {
            string w = words[i];
            for (int j = 0; j < w.size(); j++) {
                string pref = w.substr(0, j + 1);
                for (int k = 0; k < w.size(); k++) {
                    string cur = pref + "$" + w.substr(k);
                    mp[cur] = i;
                }
            }
        }
    }

    int f(string pref, string suff) {
        string s = pref + "$" + suff;
        if (mp.find(s) == mp.end()) {
            return -1;
        }
        return mp[s];
    }
};
}

// 解法 3 · Trie
// A Trie is ideal for prefix matching, but we also need suffix matching. The trick is to insert modified strings that encode both. For each word, we insert all rotations of the form `suffix + "{" + prefix` into the Trie. The character `{` is chosen because it comes right after `z` in ASCII, giving us a unique separator. When querying, we search for `suff + "{" + pref`, which finds words matching both conditions simultaneously.
// 时间: 空间: O(n * m ^ 3)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/prefix-and-suffix-search.md
namespace method3 {
class TrieNode {
public:
    TrieNode* children[27];
    int index;

    TrieNode() {
        for (int i = 0; i < 27; i++) {
            children[i] = nullptr;
        }
        index = -1;
    }
};

class Trie {
private:
    TrieNode* root;

public:
    Trie() {
        root = new TrieNode();
    }

    void addWord(const string& word, int i) {
        TrieNode* cur = root;
        for (char ch : word) {
            int c = (ch == '{') ? 26 : (ch - 'a');
            if (cur->children[c] == nullptr) {
                cur->children[c] = new TrieNode();
            }
            cur = cur->children[c];
        }
        cur->index = i;
    }

    int search(const string& word) {
        TrieNode* cur = root;
        for (char ch : word) {
            int c = (ch == '{') ? 26 : (ch - 'a');
            if (cur->children[c] == nullptr) {
                return -1;
            }
            cur = cur->children[c];
        }
        return cur->index;
    }
};

class WordFilter {
private:
    Trie trie;
    const char CHAR = '{';

public:
    WordFilter(vector<string>& words) {
        for (int i = 0; i < words.size(); i++) {
            string word = words[i];
            int wLen = word.length();
            for (int j = 0; j < wLen; j++) {
                string suffix = word.substr(j);
                for (int k = 0; k <= wLen; k++) {
                    string prefix = word.substr(0, k);
                    trie.addWord(suffix + CHAR + prefix, i);
                }
            }
        }
    }

    int f(string pref, string suff) {
        return trie.search(suff + CHAR + pref);
    }
};
}

using WordFilter = method1::WordFilter;
