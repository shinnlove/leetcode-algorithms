// LeetCode 2697 · 字典序最小回文串 / Lexicographically Smallest Palindrome · Easy
// 配套笔记  ../LT_2697_双指针_字典序最小回文串.md
// 手算样例 1（参数列表 → 参考结果）  ["egcfe"] → "efcfe"
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1397
// https://leetcode.cn/problems/lexicographically-smallest-palindrome/
// 贪心 + 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2697.Lexicographically%20Smallest%20Palindrome/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2697.%20Lexicographically%20Smallest%20Palindrome
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 双指针
// 只能把字母改小，且最终须为回文。两端应对称，字典序最小应取两端中的较小者同时写入。 $n ≤ 10^5$，双指针一次扫描即可，无需枚举改哪些位。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2697.Lexicographically%20Smallest%20Palindrome/README.md
namespace method1 {
class Solution {
public:
    string makeSmallestPalindrome(string s) {
        for (int i = 0, j = s.size() - 1; i < j; ++i, --j) {
            s[i] = s[j] = min(s[i], s[j]);
        }
        return s;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2697.%20Lexicographically%20Smallest%20Palindrome
namespace method2 {
class Solution {
 public:
  string makeSmallestPalindrome(string s) {
    for (int i = 0, j = s.length() - 1; i < j; ++i, --j) {
      const int minChar = min(s[i], s[j]);
      s[i] = minChar;
      s[j] = minChar;
    }
    return s;
  }
};
}

using Solution = method1::Solution;
