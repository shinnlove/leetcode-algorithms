// LeetCode 2062 · 统计字符串中的元音子字符串 / Count Vowel Substrings of a String · Easy
// 配套笔记  ../LT_2062_数组与哈希_统计字符串中的元音子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["aeiouu"] → 2
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1432
// https://leetcode.cn/problems/count-vowel-substrings-of-a-string/
// 暴力枚举 + 哈希表、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2062.Count%20Vowel%20Substrings%20of%20a%20String/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2062.%20Count%20Vowel%20Substrings%20of%20a%20String
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力枚举 + 哈希表
// $n ≤ 100$，子串 $O(n^2)$ 可全部检查。元音子串须只含元音且五种都出现。固定左端向右扩，遇辅音则该左端结束；越界集合大小为 $5$ 时计一。 哈希集合维护当前窗口出现过的元音。
// 时间复杂度 O(n^2)，空间复杂度 O(C)。其中 n 为字符串 word 的长度；而 C 为字符集大小，本题中 C=5。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2062.Count%20Vowel%20Substrings%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int countVowelSubstrings(string word) {
        int ans = 0;
        int n = word.size();
        for (int i = 0; i < n; ++i) {
            unordered_set<char> t;
            for (int j = i; j < n; ++j) {
                char c = word[j];
                if (!isVowel(c)) break;
                t.insert(c);
                ans += t.size() == 5;
            }
        }
        return ans;
    }

    bool isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2062.%20Count%20Vowel%20Substrings%20of%20a%20String
namespace method2 {
class Solution {
 public:
  int countVowelSubstrings(string word) {
    return countVowelSubstringsAtMost(word, 5) -
           countVowelSubstringsAtMost(word, 4);
  }

 private:
  int countVowelSubstringsAtMost(const string& s, int goal) {
    int ans = 0;
    int k = goal;
    vector<int> count(26);

    for (int l = 0, r = 0; r < s.length(); ++r) {
      if (!isVowel(s[r])) {  // Fresh start.
        l = r + 1;
        k = goal;
        count = vector<int>(26);
        continue;
      }
      if (++count[s[r] - 'a'] == 1)
        --k;
      while (k == -1)
        if (--count[s[l++] - 'a'] == 0)
          ++k;
      ans += r - l + 1;  // s[l..r], s[l + 1..r], ..., s[r]
    }

    return ans;
  }

  bool isVowel(char c) {
    static constexpr string_view kVowels = "aeiou";
    // 在 kVowels 中查找 c。用 find 查询可以避免下标访问在缺失时插入新键。
    return kVowels.find(c) != string_view::npos;
  }
};
}

// 解法 3 · 哈希计数、哈希集合
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-vowel-substrings-of-a-string.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int countVowelSubstrings(string word) {
        static const int k = 5;
        return atLeastK(word, k);
    }

private:
    int atLeastK(const string& word, int k) {
        static const unordered_set<int> VOWELS = {'a', 'e', 'i', 'o', 'u'};

        unordered_map<int, int> cnt;
        int result = 0;
        for (int i = 0, left = 0, right = 0; i < size(word); ++i) {
            if (!VOWELS.count(word[i])) {
                cnt.clear();
                left = right = i + 1;
                continue;
            }
            // cnt 以 word[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[word[i]];
            for (; size(cnt) > k - 1; ++right) {
                if (!--cnt[word[right]]) {
                    cnt.erase(word[right]);
                }
            }
            result += right - left;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
