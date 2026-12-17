// LeetCode 524 · 通过删除字母匹配到字典里最长单词 / Longest Word in Dictionary through Deleting · Medium
// 配套笔记  ../LT_0524_双指针_通过删除字母匹配到字典里最长单词.md
// 手算样例 1（参数列表 → 参考结果）  ["abpcplea",["ale","apple","monkey","plea"]] → "apple"
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1999
// https://leetcode.cn/problems/longest-word-in-dictionary-through-deleting/
// 判断子序列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0524.Longest%20Word%20in%20Dictionary%20through%20Deleting/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 判断子序列
// 要从字典里选一个可通过删除 $s$ 中字符得到的最长串，并列时取字典序最小。对 $s$ 的每个子序列查字典不现实。 反过来对字典中每个词判断它是否为 $s$ 的子序列，双指针一次扫描即可。同时用长度优先、字典序其次的规则维护当前最优。字典大小与词长均不大，总代价可接受。
// 时间复杂度 O(d(m + n))，空间复杂度 O(1)。其中 d 是字符串列表的长度，而 m 和 n 分别是字符串 s 的长度和字符串列表中字符串的平均长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0524.Longest%20Word%20in%20Dictionary%20through%20Deleting/README.md
namespace method1 {
class Solution {
public:
    string findLongestWord(string s, vector<string>& dictionary) {
        string ans = "";
        auto check = [&](const string& s, const string& t) {
            int m = s.size(), n = t.size();
            int i = 0;
            for (int j = 0; i < m && j < n; ++j) {
                if (s[i] == t[j]) {
                    ++i;
                }
            }
            return i == m;
        };
        for (auto& t : dictionary) {
            int a = ans.size(), b = t.size();
            if (check(t, s) && (a < b || (a == b && ans > t))) {
                ans = t;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O((d * l) * logd), l is the average length of words，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-word-in-dictionary-through-deleting.cpp
namespace method2 {
// Time:  O((d * l) * logd), l is the average length of words
// Space: O(1)

class Solution {
public:
    string findLongestWord(string s, vector<string>& d) {
        sort(d.begin(), d.end(), 
             [](const string& a, const string&b) {
                return a.length() != b.length() ? a.length() > b.length() : a < b;
             });

        for (const auto& word : d) {
            int i = 0;
            for (const auto& c : s) {
                if (i < word.length() && word[i] == c) {
                    ++i;
                }
            }
            if (i == word.length()) {
                return word;
            }
        }
        return "";
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(／d／／s／)，空间 O(／s／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/524.%20Longest%20Word%20in%20Dictionary%20through%20Deleting
namespace method3 {
class Solution {
 public:
  string findLongestWord(string s, vector<string>& d) {
    string ans;

    for (const string& word : d)
      if (isSubsequence(word, s))
        if (word.length() > ans.length() ||
            word.length() == ans.length() && word.compare(ans) < 0)
          ans = word;

    return ans;
  }

 private:
  // Returns true if a is a subsequence of b.
  bool isSubsequence(const string& a, const string& b) {
    int i = 0;
    for (const char c : b)
      if (i < a.length() && c == a[i])
        ++i;
    return i == a.length();
  };
};
}

using Solution = method1::Solution;
