// LeetCode 126 · 单词接龙 II / Word Ladder II · Hard
// 配套笔记  ../LT_0126_图与网格搜索_单词接龙_II.md
// 还要输出全部最短路径，保留同层的多个前驱。
// 手算样例 2（参数列表 → 参考结果）  ["hit","cog",["hot","dot","dog","lot","log"]] → []
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #494
// https://leetcode.cn/problems/word-ladder-ii/
// 题解实现、哈希计数、哈希集合、回溯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0126.Word%20Ladder%20II/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/word-ladder-ii.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 最短层次与前驱路径还原
// 以 dfs(path, precursor) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 不但要最短变换序列，还要列出全部最短路径。单词最长 $5$，词表不超过 $500$，最短路层数有限，但路径条数可能很多。 单向 BFS 按层扩展，同时记下每个词的前驱集合：只有与当前层距离相等的边才收入，以保证路径最短。到达终点后，从终点沿前驱回溯即可还原所有最短序列。
// N 个长度 L 的单词，字母表 A，P 条最短路径。生成并哈希相邻串最多 O(ANL²)，另加输出路径总长度；前驱图 O(ANL)，另计输出。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0126.Word%20Ladder%20II/README.md
namespace method1 {
class Solution {
public:
    vector<vector<string>> findLadders(string beginWord, string endWord, vector<string>& wordList) {
        vector<vector<string>> ans;
        unordered_set<string> words(wordList.begin(), wordList.end());
        if (!words.count(endWord)) {
            return ans;
        }
        words.erase(beginWord);
        unordered_map<string, int> dist{{beginWord, 0}};
        unordered_map<string, unordered_set<string>> prev;
        queue<string> q{{beginWord}};
        bool found = false;
        int step = 0;
        while (!q.empty() && !found) {
            ++step;
            // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int i = q.size(); i > 0; --i) {
                string p = q.front();
                q.pop();
                string t = p;
                for (int j = 0; j < t.size(); ++j) {
                    char ch = t[j];
                    for (char k = 'a'; k <= 'z'; ++k) {
                        t[j] = k;
                        if (dist.count(t) && dist[t] == step) {
                            prev[t].insert(p);
                        }
                        if (!words.count(t)) {
                            continue;
                        }
                        prev[t].insert(p);
                        words.erase(t);
                        q.push(t);
                        dist[t] = step;
                        if (t == endWord) {
                            found = true;
                        }
                    }
                    t[j] = ch;
                }
            }
        }
        function<void(vector<string>&, const string&)> dfs = [&](vector<string>& path, const string& cur) {
            if (cur == beginWord) {
                ans.emplace_back(path.rbegin(), path.rend());
                return;
            }
            for (const string& precursor : prev[cur]) {
                path.push_back(precursor);
                dfs(path, precursor);
                path.pop_back();
            }
        };
        if (found) {
            vector<string> path{endWord};
            dfs(path, endWord);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数、哈希集合、回溯
// 时间 O(b^(d/2)), b is the branch factor of bfs, d is the result depth，空间 O(w * l), w is the number of words, l is the max length of words
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/word-ladder-ii.cpp
namespace method2 {
// Time:  O(b^(d/2)), b is the branch factor of bfs, d is the result depth
// Space: O(w * l), w is the number of words, l is the max length of words

class Solution {
public:
    vector<vector<string>> findLadders(string beginWord, string endWord, vector<string>& wordList) {
        unordered_set<string> words(cbegin(wordList), cend(wordList));
        if (!words.count(endWord)) {
            return {};
        }
        unordered_map<string, unordered_set<string>> tree;
        unordered_set<string> left = {beginWord}, right = {endWord};
        bool is_found = false, is_reversed = false;
        while (!empty(left)) {
            for (const auto& word : left) {
                words.erase(word);
            }
            unordered_set<string> new_left;
            for (const auto& word : left) {
                auto new_word = word;
                for (int i = 0; i < size(new_word); ++i) {
                    char prev = new_word[i];
                    for (int j = 0; j < 26; ++j) {
                        new_word[i] = 'a' + j;
                        if (!words.count(new_word)) {
                            continue;
                        }
                        if (right.count(new_word)) {
                            is_found = true;
                        } else {
                            new_left.emplace(new_word);
                        }
                        if (!is_reversed) {
                            tree[new_word].emplace(word);
                        } else {
                            tree[word].emplace(new_word);
                        }
                    }
                    new_word[i] = prev;
                }
            }
            if (is_found) {
                break;
            }
            left = move(new_left);
            if (size(left) > size(right)) {
                swap(left, right);
                is_reversed = !is_reversed;
            }
        }
        return backtracking(tree, beginWord, endWord);
    }

private:
    vector<vector<string>> backtracking(
        const unordered_map<string, unordered_set<string>>& tree,
        const string& beginWord,
        const string& word) {
        
        vector<vector<string>> result;
        if (word == beginWord) {
            result.emplace_back(vector<string>({beginWord}));
        } else {
            if (tree.count(word)) {
                for (const auto& new_word : tree.at(word)) {
                    if (word == new_word) {
                        continue;
                    }
                    auto paths = backtracking(tree, beginWord, new_word);
                    for (auto& path : paths) {
                        path.emplace_back(word);
                        result.emplace_back(move(path));
                    }
                }
            }
        }
        return result;
    }
};
}

// 解法 3 · 广度优先搜索 + 深度优先搜索 (TLE)
// 时间 O(／wordList／ · 26^{／wordlist[i]／})，空间 O(\Sigma ／wordlist[i]／ + \Sigma ／path[i]／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/126.%20Word%20Ladder%20II
namespace method3 {
class Solution {
 public:
  vector<vector<string>> findLadders(string beginWord, string endWord,
                                     vector<string>& wordList) {
    unordered_set<string> wordSet{wordList.begin(), wordList.end()};
    if (!wordSet.contains(endWord))
      return {};

    // {"hit": ["hot"], "hot": ["dot", "lot"], ...}
    unordered_map<string, vector<string>> graph;

    // Build the graph from the beginWord to the endWord.
    if (!bfs(beginWord, endWord, wordSet, graph))
      return {};

    vector<vector<string>> ans;
    dfs(graph, beginWord, endWord, {beginWord}, ans);
    return ans;
  }

 private:
  bool bfs(const string& beginWord, const string& endWord,
           unordered_set<string>& wordSet,
           unordered_map<string, vector<string>>& graph) {
    unordered_set<string> currentLevelWords{beginWord};

    while (!currentLevelWords.empty()) {
      for (const string& word : currentLevelWords)
        wordSet.erase(word);
      unordered_set<string> nextLevelWords;
      bool reachEndWord = false;
      for (const string& parent : currentLevelWords) {
        vector<string> children;
        getChildren(parent, wordSet, children);
        for (const string& child : children) {
          if (wordSet.contains(child)) {
            nextLevelWords.insert(child);
            graph[parent].push_back(child);
          }
          if (child == endWord)
            reachEndWord = true;
        }
      }
      if (reachEndWord)
        return true;
      currentLevelWords = std::move(nextLevelWords);
    }

    return false;
  }

  void getChildren(const string& parent, const unordered_set<string>& wordSet,
                   vector<string>& children) {
    string s(parent);

    for (int i = 0; i < s.length(); ++i) {
      const char cache = s[i];
      for (char c = 'a'; c <= 'z'; ++c) {
        if (c == cache)
          continue;
        s[i] = c;
        if (wordSet.contains(s))
          children.push_back(s);
      }
      s[i] = cache;
    }
  }

  void dfs(const unordered_map<string, vector<string>>& graph,
           const string& word, const string& endWord, vector<string>&& path,
           vector<vector<string>>& ans) {
    if (word == endWord) {
      ans.push_back(path);
      return;
    }
    if (!graph.contains(word))
      return;

    for (const string& child : graph.at(word)) {
      path.push_back(child);
      dfs(graph, child, endWord, std::move(path), ans);
      path.pop_back();
    }
  }
};
}

using Solution = method1::Solution;
