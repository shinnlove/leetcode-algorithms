// LeetCode 890 · 查找和替换模式 / Find and Replace Pattern · Medium
// 配套笔记  ../LT_0890_数组与哈希_查找和替换模式.md
// 哈希表：每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
// 手算样例 1（参数列表 → 参考结果）  [["abc","deq","mee","aqq","dkd","ccc"],"abb"] → ["mee","aqq"]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #859
// https://leetcode.cn/problems/find-and-replace-pattern/
// 哈希表、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0890.Find%20and%20Replace%20Pattern/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-and-replace-pattern.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
// 总输入字符数S，平均时间O(S)，辅助空间O(字符集大小)，返回匹配单词引用的列表另计。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0890.Find%20and%20Replace%20Pattern/README.md
namespace method1 {
class Solution {
public:
    vector<string> findAndReplacePattern(vector<string>& words, string pattern) {
        vector<string> ans;
        auto match = [](string& s, string& t) {
            int m1[128] = {0};
            int m2[128] = {0};
            for (int i = 0; i < s.size(); ++i) {
                if (m1[s[i]] != m2[t[i]]) return 0;
                m1[s[i]] = i + 1;
                m2[t[i]] = i + 1;
            }
            return 1;
        };
        for (auto& word : words)
            if (match(word, pattern)) ans.emplace_back(word);
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 先从 lookup[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 时间 O(n * l)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-and-replace-pattern.cpp
namespace method2 {
// Time:  O(n * l)
// Space: O(1)

class Solution {
public:
    vector<string> findAndReplacePattern(vector<string>& words, string pattern) {
        vector<string> result;
        for (const auto& word: words) {
            if (match(word, pattern)) {
                result.emplace_back(word);
            }
        }
        return result;
    }

private:
    bool match(const string& word, const string& pattern) {
        unordered_map<char, char> lookup;
        unordered_set<char> char_set;
        for (int i = 0; i < word.length(); ++i) {
            const auto& c = word[i], &p = pattern[i];
            if (!lookup.count(c)) {
                if (char_set.count(p)) {
                    return false;
                }
                char_set.emplace(p);
                lookup[c] = p;
            }
            if (lookup[c] != p) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 3 · 递归调用实现
// L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/890.%20Find%20and%20Replace%20Pattern
namespace method3 {
class Solution {
 public:
  vector<string> findAndReplacePattern(vector<string>& words, string pattern) {
    vector<string> ans;

    for (const string& word : words)
      if (isIsomorphic(word, pattern))
        ans.push_back(word);

    return ans;
  }

 private:
  bool isIsomorphic(const string& w, const string& p) {
    vector<int> map_w(128);
    vector<int> map_p(128);

    for (int i = 0; i < w.length(); ++i) {
      if (map_w[w[i]] != map_p[p[i]])
        return false;
      map_w[w[i]] = i + 1;
      map_p[p[i]] = i + 1;
    }

    return true;
  }
};
}

using Solution = method1::Solution;
