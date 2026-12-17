// LeetCode 734 · 句子相似性 / Sentence Similarity · Easy
// 配套笔记  ../LT_0734_数组与哈希_句子相似性.md
// 手算样例 2（参数列表 → 参考结果）  [["great"],["great"],[]] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1913
// https://leetcode.cn/problems/sentence-similarity/
// 哈希表、哈希计数、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0734.Sentence%20Similarity/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/734.%20Sentence%20Similarity
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sentence-similarity.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 两句等长时，对应位置要么相同，要么是给定的相似对。相似关系不传递。线性扫一遍即可，需要快速判断一对词是否相似。 把 $similarPairs$ 放进集合，查询为 $O(1)$。对无序对要同时存放两种顺序，或查询时试两个方向。 长度不同直接否；否则逐位比较，既不相同也不在集合中则失败。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为题目中所有字符串的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0734.Sentence%20Similarity/README.md
namespace method1 {
class Solution {
public:
    bool areSentencesSimilar(vector<string>& sentence1, vector<string>& sentence2, vector<vector<string>>& similarPairs) {
        if (sentence1.size() != sentence2.size()) {
            return false;
        }
        unordered_set<string> s;
        for (const auto& p : similarPairs) {
            s.insert(p[0] + "#" + p[1]);
            s.insert(p[1] + "#" + p[0]);
        }
        for (int i = 0; i < sentence1.size(); ++i) {
            if (sentence1[i] != sentence2[i] && !s.contains(sentence1[i] + "#" + sentence2[i])) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(max(／sentence1／, ／sentence2／) + ／similarPairs／)，空间 O(／similarPairs／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/734.%20Sentence%20Similarity
namespace method2 {
class Solution {
 public:
  bool areSentencesSimilar(vector<string>& sentence1, vector<string>& sentence2,
                           vector<vector<string>>& similarPairs) {
    if (sentence1.size() != sentence2.size())
      return false;

    // map[key] := all the similar words of key
    unordered_map<string, unordered_set<string>> map;

    for (const vector<string>& pair : similarPairs) {
      map[pair[1]].insert(pair[0]);
      map[pair[0]].insert(pair[1]);
    }

    for (int i = 0; i < sentence1.size(); ++i) {
      if (sentence1[i] == sentence2[i])
        continue;
      if (!map.contains(sentence1[i]))
        return false;
      if (!map[sentence1[i]].contains(sentence2[i]))
        return false;
    }

    return true;
  }
};
}

// 解法 3 · 哈希集合
// Two sentences are similar if they have the same length and each pair of corresponding words is either identical or defined as similar in the given pairs. To check similarity efficiently, we build a lookup structure: a hash map where each word maps to a set of its similar words. Since similarity is symmetric, we add both directions for each pair. Then we simply iterate through both sentences and verify each word pair using `…
// 时间 O(n + p)，空间 O(p)；时间: O((n + k) · m) 空间: O(k· m)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sentence-similarity.cpp
namespace method3 {
// Time:  O(n + p)
// Space: O(p)

class Solution {
public:
    bool areSentencesSimilar(vector<string>& words1, vector<string>& words2, vector<pair<string, string>> pairs) {
        if (words1.size() != words2.size()) {
            return false;
        }
        unordered_set<pair<string, string>, PairHash<string>> lookup;
        for (const auto& pair : pairs) {
            lookup.emplace(pair.first, pair.second);
            lookup.emplace(pair.second, pair.first);
        }
        for (int i = 0; i < words1.size(); ++i) {
            if (words1[i] != words2[i] && 
                !lookup.count(make_pair(words1[i], words2[i]))) {
                return false;
            }
        }
        return true;
    }

private:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };
};
}

using Solution = method1::Solution;
