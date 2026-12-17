// LeetCode 1763 · 最长的美好子字符串 / Longest Nice Substring · Easy
// 配套笔记  ../LT_1763_滑动窗口_最长的美好子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["YazaAay"] → "aAa"
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1376
// https://leetcode.cn/problems/longest-nice-substring/
// 枚举 + 哈希表、枚举 + 位运算、哈希集合、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1763.%20Longest%20Nice%20Substring
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 哈希表
// 美好子串要求每个出现的字母大小写都在。 $n$ 很小，可枚举全部子串。 固定左端 $i$，向右扩张并用集合记录字符；集合内每个字母的大小写都在且更长时更新答案。同长时保留先出现的那段。
// 时间复杂度 O(n^2C)，空间复杂度 O(C)。其中 n 为字符串 s 的长度，而 C 为字符集的大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
namespace method1 {
class Solution {
public:
    string longestNiceSubstring(string s) {
        int n = s.size();
        int k = -1, mx = 0;
        for (int i = 0; i < n; ++i) {
            unordered_set<char> ss;
            for (int j = i; j < n; ++j) {
                ss.insert(s[j]);
                bool ok = true;
                for (auto& a : ss) {
                    char b = a ^ 32;
                    if (!(ss.count(a) && ss.count(b))) {
                        ok = false;
                        break;
                    }
                }
                if (ok && mx < j - i + 1) {
                    mx = j - i + 1;
                    k = i;
                }
            }
        }
        return k == -1 ? "" : s.substr(k, mx);
    }
};
}

// 解法 2 · 枚举 + 位运算
// 方法一对每个窗口扫描集合判断大小写，多一个 $C$ 因子。字母只有 $26$ 对，可用两个位掩码分别记小写与大写，窗口合法当且仅当两掩码相等。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
namespace method2 {
class Solution {
public:
    string longestNiceSubstring(string s) {
        int n = s.size();
        int k = -1, mx = 0;
        for (int i = 0; i < n; ++i) {
            int lower = 0, upper = 0;
            for (int j = i; j < n; ++j) {
                char c = s[j];
                if (islower(c))
                    lower |= 1 << (c - 'a');
                else
                    upper |= 1 << (c - 'A');
                if (lower == upper && mx < j - i + 1) {
                    mx = j - i + 1;
                    k = i;
                }
            }
        }
        return k == -1 ? "" : s.substr(k, mx);
    }
};
}

// 解法 3 · 哈希集合、前缀和
// 时间 O(nlog n) \to O(n^2)，空间 O(nlog n) \to O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1763.%20Longest%20Nice%20Substring
namespace method3 {
class Solution {
 public:
  string longestNiceSubstring(string s) {
    if (s.length() < 2)
      return "";

    unordered_set<char> seen{s.begin(), s.end()};

    for (int i = 0; i < s.size(); ++i)
      // If both upper and lower case letters exists in the string, keep moving,
      // else take the erroneous character as a partition and check for its left
      // and right parts to be nice strings.
      if (!seen.contains(toggleCase(s[i]))) {
        const string prefix = longestNiceSubstring(s.substr(0, i));
        const string suffix = longestNiceSubstring(s.substr(i + 1));
        return prefix.length() >= suffix.length() ? prefix : suffix;
      }

    return s;
  }

 private:
  char toggleCase(char c) {
    return islower(c) ? toupper(c) : tolower(c);
  }
};
}

using Solution = method1::Solution;
