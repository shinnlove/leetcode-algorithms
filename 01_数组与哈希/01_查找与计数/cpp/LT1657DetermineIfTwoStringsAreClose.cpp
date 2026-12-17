// LeetCode 1657 · 确定两个字符串是否接近 / Determine if Two Strings Are Close · Medium
// 配套笔记  ../LT_1657_数组与哈希_确定两个字符串是否接近.md
// 字符集合必须相同，频数多重集相同。
// 手算样例 1（参数列表 → 参考结果）  ["abc","bca"] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #449
// https://leetcode.cn/problems/determine-if-two-strings-are-close/
// 计数 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1657.Determine%20if%20Two%20Strings%20Are%20Close/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 排序
// 操作一交换任意两字符，操作二把某种字母整体改成另一种。前者不改变字母集合与频次数组的多重集合，后者在字母集合不变时可以重排频次。 因此两串接近当且仅当字母种类相同，且频次排序后相等。 各做一次计数，比较键集合与排序后的值列表。 根据题目描述，两个字符串接近，需要同时满足以下两个条件： 1. 字符串 `word1` 和 `word2` 包含的字母种类必须相同； 1. 将字符串 `word1` 和 `word2` 的所有字符出现次数排序，得到的两个数组必须相同。 因此，我们可以先用数组或哈希表分别统计 `word1` 和 `word2` 中每种字母出现的次数，然后比较两者是否相同，不相同则提前返回 `false`。 否则，我们将对应的次数排序，然后依次比较对应位置的两个次数是否相同，不同则返回 `false`。 遍历结束，返回 `true`。
// 时间复杂度 O(m + n + C log C)，空间复杂度 O(C)。其中 m 和 n 分别为字符串 word1 和 word2 的长度，而 C 是字母种类。本题中 C=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1657.Determine%20if%20Two%20Strings%20Are%20Close/README.md
namespace method1 {
class Solution {
public:
    bool closeStrings(string word1, string word2) {
        int cnt1[26]{};
        int cnt2[26]{};
        for (char& c : word1) {
            // 1. cnt1 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt1[c - 'a'];
        }
        for (char& c : word2) {
            // 2. cnt2 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt2[c - 'a'];
        }
        for (int i = 0; i < 26; ++i) {
            if ((cnt1[i] == 0) != (cnt2[i] == 0)) {
                return false;
            }
        }
        // 3. 直接重排 cnt1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(cnt1, cnt1 + 26);
        sort(cnt2, cnt2 + 26);
        return equal(cnt1, cnt1 + 26, cnt2);
    }
};
}

// 解法 2 · 哈希计数、哈希集合
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/determine-if-two-strings-are-close.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool closeStrings(string word1, string word2) {
        if (size(word1) != size(word2)) {
            return false;
        }
        vector<int> cnt1(26), cnt2(26);
        for (const auto& c : word1) {
            // 1. cnt1 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt1[c - 'a'];
        }
        for (const auto& c : word2) {
            // 2. cnt2 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt2[c - 'a'];
        }
        unordered_map<int, int> diff;
        for (int i = 0; i < size(cnt1); ++i) {
            if (!cnt1[i] && !cnt2[i]) {
                continue;
            }
            if (!cnt1[i] || !cnt2[i]) {
                return false;
            }
            // 3. diff 以 cnt1[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++diff[cnt1[i]];
            --diff[cnt2[i]];
        }
        return all_of(cbegin(diff), cend(diff),
                      [](const auto& kvp) {
                          return kvp.second == 0;
                      });
    }
};
}

// 解法 3 · 排序、哈希计数
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1657.%20Determine%20if%20Two%20Strings%20Are%20Close
namespace method3 {
class Solution {
 public:
  bool closeStrings(string word1, string word2) {
    if (word1.length() != word2.length())
      return false;

    unordered_map<char, int> count1;
    unordered_map<char, int> count2;
    string s1;           // Unique chars in word1
    string s2;           // Unique chars in word2
    vector<int> freqs1;  // Freqs of unique chars in word1
    vector<int> freqs2;  // Freqs of unique chars in word2

    for (const char c : word1)
      // 1. count1 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count1[c];

    for (const char c : word2)
      // 2. count2 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count2[c];

    for (const auto& [c, freq] : count1) {
      s1 += c;
      freqs1.push_back(freq);
    }

    for (const auto& [c, freq] : count2) {
      s2 += c;
      freqs2.push_back(freq);
    }

    // 3. 直接重排 s1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(s1);
    ranges::sort(s2);

    if (s1 != s2)
      return false;

    ranges::sort(freqs1);
    ranges::sort(freqs2);
    return freqs1 == freqs2;
  }
};
}

using Solution = method1::Solution;
