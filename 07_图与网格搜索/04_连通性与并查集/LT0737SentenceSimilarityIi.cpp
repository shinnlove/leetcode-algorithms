// LeetCode 737 · 句子相似性 II / Sentence Similarity II · Medium
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1229
// https://leetcode.cn/problems/sentence-similarity-ii/
// 题解实现、DFS、哈希计数、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0737.Sentence%20Similarity%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/737.%20Sentence%20Similarity%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集传递相似性
// 与「句子相似性」不同，相似关系可传递。直接存边对不够，需要知道两词是否落在同一连通分量。词数由相似对规模限制，并查集合适。 先给出现过的词编号，相似对做一次合并。比较句子时，相同词通过；否则两者都必须出现在并查集中且根相同。 长度不同直接失败。查找带路径压缩，总时间与词数及句长近线性。
// 设 N 为两句长度，M 为相似词对数，U 为不同词数，哈希并查集的保守摊还上界 O((M+N) log(U+1))，辅助 O(U+M)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0737.Sentence%20Similarity%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> p;
    bool areSentencesSimilarTwo(vector<string>& sentence1, vector<string>& sentence2, vector<vector<string>>& similarPairs) {
        if (sentence1.size() != sentence2.size())
            return false;
        int n = similarPairs.size();
        p.resize(n << 1);
        for (int i = 0; i < p.size(); ++i)
            p[i] = i;
        unordered_map<string, int> words;
        int idx = 0;
        for (auto e : similarPairs) {
            string a = e[0], b = e[1];
            if (!words.count(a))
                words[a] = idx++;
            if (!words.count(b))
                words[b] = idx++;
            p[find(words[a])] = find(words[b]);
        }
        for (int i = 0; i < sentence1.size(); ++i) {
            if (sentence1[i] == sentence2[i])
                continue;
            if (!words.count(sentence1[i]) || !words.count(sentence2[i]) || find(words[sentence1[i]]) != find(words[sentence2[i]]))
                return false;
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x)
            p[x] = find(p[x]);
        return p[x];
    }
};
}

// 解法 2 · DFS、哈希计数、哈希集合
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(max(／sentence1／, ／sentence2／) · ／similarPairs／)，空间 O(／similarPairs／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/737.%20Sentence%20Similarity%20II
namespace method2 {
class Solution {
 public:
  bool areSentencesSimilarTwo(vector<string>& words1, vector<string>& words2,
                              vector<vector<string>>& pairs) {
    if (words1.size() != words2.size())
      return false;

    // graph[key] := all the similar words of key
    unordered_map<string, unordered_set<string>> graph;

    for (const vector<string>& pair : pairs) {
      graph[pair[1]].insert(pair[0]);
      graph[pair[0]].insert(pair[1]);
    }

    for (int i = 0; i < words1.size(); ++i) {
      if (words1[i] == words2[i])
        continue;
      if (!graph.contains(words1[i]))
        return false;
      if (!dfs(graph, words1[i], words2[i], {}))
        return false;
    }

    return true;
  }

 private:
  bool dfs(const unordered_map<string, unordered_set<string>>& graph,
           const string& source, const string& target,
           unordered_set<string>&& seen) {
    if (graph.at(source).contains(target))
      return true;

    seen.insert(source);

    for (const string& child : graph.at(source)) {
      if (seen.contains(child))
        continue;
      if (dfs(graph, child, target, std::move(seen)))
        return true;
    }

    return false;
  }
};
}

// 解法 3 · 并查集
// 先把关系映射到代表元，再对代表元做合并或比较。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n + p)，空间 O(p)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sentence-similarity-ii.cpp
namespace method3 {
// Time:  O(n + p)
// Space: O(p)

class Solution {
public:
    bool areSentencesSimilarTwo(vector<string>& words1, vector<string>& words2, vector<pair<string, string>> pairs) {
        if (words1.size() != words2.size()) {
            return false;
        }
        unordered_map<string, int> lookup;
        UnionFind union_find(2 * pairs.size());
        for (const auto& pair : pairs) {
            if (!lookup.count(pair.first)) {
                lookup.emplace(pair.first, lookup.size());
            }
            if (!lookup.count(pair.second)) {
                lookup.emplace(pair.second, lookup.size());
            }
            union_find.union_set(lookup[pair.first], lookup[pair.second]);
        }
        for (int i = 0; i < words1.size(); ++i) {
            if (words1[i] != words2[i] && 
                (!lookup.count(words1[i]) || !lookup.count(words2[i]) ||
                union_find.find_set(lookup[words1[i]]) != 
                union_find.find_set(lookup[words2[i]]))) {
                return false;
            }
        }
        return true;
    }

private:
    class UnionFind {
        public:
            UnionFind(const int n) : set_(n) {
                iota(set_.begin(), set_.end(), 0);
            }

            int find_set(const int x) {
               if (set_[x] != x) {
                   set_[x] = find_set(set_[x]);  // Path compression.
               }
               return set_[x];
            }

            bool union_set(const int x, const int y) {
                int x_root = find_set(x), y_root = find_set(y);
                if (x_root == y_root) {
                    return false;
                }
                set_[min(x_root, y_root)] = max(x_root, y_root);
                return true;
            }

        private:
            vector<int> set_;
    };
};
}

using Solution = method1::Solution;
