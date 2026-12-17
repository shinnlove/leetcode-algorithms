// LeetCode 500 · 键盘行 / Keyboard Row · Easy
// 配套笔记  ../LT_0500_字符串专项_键盘行.md
// 手算样例 1（参数列表 → 参考结果）  [["Hello","Alaska","Dad","Peace"]] → ["Alaska","Dad"]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1369
// https://leetcode.cn/problems/keyboard-row/
// 字符映射、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0500.Keyboard%20Row/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/500.%20Keyboard%20Row
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字符映射
// 集合判断已经是线性扫描，但每个单词都要新建集合并做三次子集比较，常数偏大。 将二十六字母预先映射到行号后，只需核对单词内所有字母是否与首字母同行。映射表长度为字符集大小，判断仍是一遍扫描，实现更直接。
// 时间复杂度 O(L)，空间复杂度 O(C)。其中 L 为所有字符串的长度之和；而 C 为字符集的大小，本题中 C = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0500.Keyboard%20Row/README.md
namespace method1 {
class Solution {
public:
    vector<string> findWords(vector<string>& words) {
        string s = "12210111011122000010020202";
        vector<string> ans;
        for (auto& w : words) {
            char x = s[tolower(w[0]) - 'a'];
            bool ok = true;
            for (char& c : w) {
                if (s[tolower(c) - 'a'] != x) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                ans.emplace_back(w);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/500.%20Keyboard%20Row
namespace method2 {
class Solution {
 public:
  vector<string> findWords(vector<string>& words) {
    vector<string> ans;
    const vector<int> rows{2, 3, 3, 2, 1, 2, 2, 2, 1, 2, 2, 2, 3,
                           3, 1, 1, 1, 1, 2, 1, 1, 3, 1, 3, 1, 3};

    for (const string& word : words) {
      string lowerWord = word;
      ranges::transform(lowerWord, lowerWord.begin(), ::tolower);
      const int row = rows[lowerWord[0] - 'a'];
      const bool isValid = ranges::all_of(
          lowerWord, [&](int c) { return rows[c - 'a'] == row; });
      if (isValid)
        ans.push_back(word);
    }

    return ans;
  }
};
}

// 解法 3 · 哈希集合实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/keyboard-row.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    vector<string> findWords(vector<string>& words) {
        static const vector<unordered_set<char>> rows{{'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p'},
                                                      {'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l'}, 
                                                      {'z', 'x', 'c', 'v', 'b' ,'n', 'm'}};

        vector<string> result;
        for (const auto& word : words) {
            int k = 0;
            for (int i = 0; i < rows.size(); ++i) {
                if (rows[i].count(tolower(word[0]))) {
                    k = i;
                    break;
                }
            }
            result.emplace_back(word);
            for (const auto& c: word) {
                if (!rows[k].count(tolower(c))) {
                    result.pop_back();
                    break;
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
