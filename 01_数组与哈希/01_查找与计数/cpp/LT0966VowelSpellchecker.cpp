// LeetCode 966 · 元音拼写检查器 / Vowel Spellchecker · Medium
// 配套笔记  ../LT_0966_数组与哈希_元音拼写检查器.md
// 手算样例 2（参数列表 → 参考结果）  [["yellow"],["YellOw"]] → ["yellow"]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #924
// https://leetcode.cn/problems/vowel-spellchecker/
// 哈希表、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0966.Vowel%20Spellchecker/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/966.%20Vowel%20Spellchecker
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 先从 low[t] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 查询按“完全匹配、忽略大小写、元音视为相同”三级规则映射到词表，同级取词表中最先出现者。预处理三张表：原词集合、小写首次出现、元音替换为 `*` 后的首次出现。查询依次查三张表。 我们遍历 $wordlist$，将单词按照大小写不敏感、元音不敏感的规则分别存入哈希表 $low$ 和 $pat$ 中，其中 $low$ 的键为单词的小写形式， $pat$ 的键为将单词的元音字母替换为 `*` 后的字符串，值为单词本身。用哈希表 $s$ 存储 $wordlist$ 中的单词。 遍历 $queries$，对于每个单词 $q$，如果 $q$ 在 $s$ 中，说明 $q$ 在 $wordlist$ 中，直接将 $q$ 加入答案数组 $ans$ 中。 否则，如果 $q$ 的小写形式在 $low$ 中，说明 $q$ 在 $wordlist$ 中，且大小写不敏感，将 $low[q.lower()]$ 加入答案数组 $ans$ 中。
// 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别为 wordlist 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0966.Vowel%20Spellchecker/README.md
namespace method1 {
class Solution {
public:
    vector<string> spellchecker(vector<string>& wordlist, vector<string>& queries) {
        unordered_set<string> s(wordlist.begin(), wordlist.end());
        unordered_map<string, string> low;
        unordered_map<string, string> pat;
        auto f = [](string& w) {
            string res;
            for (char& c : w) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    res += '*';
                } else {
                    // 本轮对 res 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += c;
                }
            }
            return res;
        };
        for (const auto& w : wordlist) {
            string t = w;
            transform(t.begin(), t.end(), t.begin(), ::tolower);
            if (!low.contains(t)) {
                low[t] = w;
            }
            t = f(t);
            if (!pat.contains(t)) {
                pat[t] = w;
            }
        }
        vector<string> ans;
        for (auto& q : queries) {
            if (s.contains(q)) {
                ans.emplace_back(q);
                continue;
            }
            transform(q.begin(), q.end(), q.begin(), ::tolower);
            if (low.contains(q)) {
                ans.emplace_back(low[q]);
                continue;
            }
            q = f(q);
            if (pat.contains(q)) {
                ans.emplace_back(pat[q]);
                continue;
            }
            ans.emplace_back("");
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 预处理精确、小写、元音折叠三种键。令 L 为全部输入单词与查询字符数，哈希版期望 O(L) 时间，字典占词表字符总长的线性空间。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/966.%20Vowel%20Spellchecker
namespace method2 {
class Solution {
 public:
  vector<string> spellchecker(vector<string>& wordlist,
                              vector<string>& queries) {
    vector<string> ans;
    unordered_map<string, string> dict;

    for (const string& word : wordlist) {
      dict.insert({word, word});
      dict.insert({lowerKey(word), word});
      dict.insert({vowelKey(word), word});
    }

    for (const string& query : queries)
      // 1. 在 dict 中查找 query。用 find 查询可以避免下标访问在缺失时插入新键。
      if (const auto it = dict.find(query); it != dict.cend())
        ans.push_back(it->second);
      else if (const auto it = dict.find(lowerKey(query)); it != dict.cend())
        ans.push_back(it->second);
      else if (const auto it = dict.find(vowelKey(query)); it != dict.cend())
        ans.push_back(it->second);
      else
        ans.push_back("");

    return ans;
  }

 private:
  string lowerKey(const string& word) {
    string s{"$"};
    for (const char c : word)
      // 2. 本轮对 s 的贡献是 tolower(c)。手推时保留累加前后的两个值，检查是否多算了一次。
      s += tolower(c);
    return s;
  }

  string vowelKey(const string& word) {
    string s;
    for (const char c : word)
      s += isVowel(c) ? '*' : tolower(c);
    return s;
  }

  bool isVowel(char c) {
    static constexpr string_view kVowels = "aeiouAEIOU";
    // 3. 在 kVowels 中查找 c。用 find 查询可以避免下标访问在缺失时插入新键。
    return kVowels.find(c) != string_view::npos;
  }
};
}

// 解法 3 · 哈希集合
// 时间 O(n)，空间 O(w)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/vowel-spellchecker.cpp
namespace method3 {
// Time:  O(n)
// Space: O(w)

class Solution {
public:
    vector<string> spellchecker(vector<string>& wordlist, vector<string>& queries) {
        unordered_set<string> words(wordlist.cbegin(), wordlist.cend());
        unordered_map<string, string> caps, vows;
        for (const auto& word : wordlist) {
            const auto& lower = tolow(word);
            caps.emplace(lower, word);
            vows.emplace(todev(lower), word);
        }

        for (auto& query : queries) {
            if (words.count(query)) {
                continue;
            }
            const auto& lower = tolow(query);
            const auto& devow = todev(lower);
            if (caps.count(lower)) {
                query = caps[lower];
            } else if (vows.count(devow)) {
                query = vows[devow];
            } else {
                query = "";
            }
        }
        return queries;
    }

private:
    string tolow(string word) {
        for (auto& c: word) {
            c = tolower(c);
        }
        return word;
    }

    string todev(string word) {
        static unordered_set<char> vowels{'a', 'e', 'i', 'o', 'u'};
        for (auto& c: word) {
            if (vowels.count(c)) {
                c = '*';
            }
        }
        return word;
    }
};
}

using Solution = method1::Solution;
