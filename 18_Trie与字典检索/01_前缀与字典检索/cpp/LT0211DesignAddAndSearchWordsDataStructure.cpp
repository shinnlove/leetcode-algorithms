// LeetCode 211 · 添加与搜索单词 - 数据结构设计 / Design Add and Search Words Data Structure · Medium
// 配套笔记  ../LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md
// 点可以匹配任意字母，需要分支 DFS。
// 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
// 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #136
// https://leetcode.cn/problems/design-add-and-search-words-data-structure/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Trie 分支搜索通配符
// 以 dfs(word, 0, root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 精确匹配可用哈希表，但模式中的 $.$ 可代表任一字母，按词枚举无法高效处理通配。单词由小写字母构成，适合前缀树。 添加时沿 $26$ 叉路径建结点；搜索遇到普通字符则走固定边，遇到 $.$ 则对所有非空孩子分支，终点需为词尾。
// 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md
namespace method1 {
class trie {
public:
    vector<trie*> children;
    bool is_end;

    trie() {
        children = vector<trie*>(26, nullptr);
        is_end = false;
    }

    void insert(const string& word) {
        trie* cur = this;
        for (char c : word) {
            c -= 'a';
            if (cur->children[c] == nullptr) {
                cur->children[c] = new trie;
            }
            cur = cur->children[c];
        }
        cur->is_end = true;
    }
};

class WordDictionary {
private:
    trie* root;

public:
    WordDictionary()
        : root(new trie) {}

    void addWord(string word) {
        root->insert(word);
    }

    bool search(string word) {
        return dfs(word, 0, root);
    }

private:
    bool dfs(const string& word, int i, trie* cur) {
        if (i == word.size()) {
            return cur->is_end;
        }
        char c = word[i];
        if (c != '.') {
            trie* child = cur->children[c - 'a'];
            if (child != nullptr && dfs(word, i + 1, child)) {
                return true;
            }
        } else {
            for (trie* child : cur->children) {
                if (child != nullptr && dfs(word, i + 1, child)) {
                    return true;
                }
            }
        }
        return false;
    }
};

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary* obj = new WordDictionary();
 * obj->addWord(word);
 * bool param_2 = obj->search(word);
 */
}

// 解法 2 · param_2 = obj.search(word)
// 时间复杂度：添加单词为 O(字符串长度)，查询为 O(26 ^ {字符串长度})。 空间复杂度： O(所有添加了单词的字符串长度 * 26)。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/211.%20Design%20Add%20and%20Search%20Words%20Data%20Structure%20%E6%B7%BB%E5%8A%A0%E4%B8%8E%E6%90%9C%E7%B4%A2%E5%8D%95%E8%AF%8D%20-%20%E6%95%B0%E6%8D%AE%E7%BB%93%E6%9E%84%E8%AE%BE%E8%AE%A1.md
namespace method2 {
class TrieNode{
public:
    vector<TrieNode*> child;
    bool isWord;
    TrieNode() : child(26, nullptr), isWord(false) {};
    ~TrieNode() {
        for (auto c : child) delete c;
    }
};
class WordDictionary {
public:
    /** Initialize your data structure here. */
    WordDictionary() {
        root = new TrieNode();
    }
    ~WordDictionary() {
        delete root;
    }
    /** Adds a word into the data structure. */
    void addWord(string word) {
        TrieNode* p = root;
        for (char c : word) {
            int i = c - 'a';
            if (!p->child[i])
                p->child[i] = new TrieNode();
            p = p->child[i];
        }
        p->isWord = true;
    }
    
    /** Returns if the word is in the data structure. A word could contain the dot character '.' to represent any one letter. */
    bool search(string word) {
        return match(word, root, 0);
    }
    
    bool match(string& word, TrieNode* p, int start) {
        if (!p) return false;
        if (start == word.size()) return p->isWord;
        char c = word[start];
        if (c != '.') {
            return match(word, p->child[c - 'a'], start + 1);
        } else {
            for (const auto& child : p->child) {
                if (match(word, child, start + 1))
                    return true;
            }
        }
        return false;
    }
private:
    TrieNode* root;
};

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * bool param_2 = obj.search(word);
 */
}

using WordDictionary = method1::WordDictionary;
