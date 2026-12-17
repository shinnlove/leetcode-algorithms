// LeetCode 2351 · 第一个出现两次的字母 / First Letter to Appear Twice · Easy
// 配套笔记  ../LT_2351_数组与哈希_第一个出现两次的字母.md
// 手算样例 1（参数列表 → 参考结果）  ["abccbaacz"] → "c"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1818
// https://leetcode.cn/problems/first-letter-to-appear-twice/
// 数组或哈希表、位运算、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2351.First%20Letter%20to%20Appear%20Twice/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2351.%20First%20Letter%20to%20Appear%20Twice
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组或哈希表
// 求第一次使某字母累计两次的字符。 $s$ 很短且保证有解，扫一遍计数即可。 哈希表或数组累加出现次数，某键变为 $2$ 时立刻返回。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度，而 C 为字符集大小。本题中 C = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2351.First%20Letter%20to%20Appear%20Twice/README.md
namespace method1 {
class Solution {
public:
    char repeatedCharacter(string s) {
        int cnt[26]{};
        for (int i = 0;; ++i) {
            if (++cnt[s[i] - 'a'] == 2) {
                return s[i];
            }
        }
    }
};
}

// 解法 2 · 位运算
// 方法一占用与字母表同阶的计数空间。只需「是否出现过」，一个整型掩码的对应位即可，空间为常数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2351.First%20Letter%20to%20Appear%20Twice/README.md
namespace method2 {
class Solution {
public:
    char repeatedCharacter(string s) {
        int mask = 0;
        for (int i = 0;; ++i) {
            if (mask >> (s[i] - 'a') & 1) {
                return s[i];
            }
            mask |= 1 << (s[i] - 'a');
        }
    }
};
}

// 解法 3 · 逐项维护状态
// 时间 O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2351.%20First%20Letter%20to%20Appear%20Twice
namespace method3 {
class Solution {
 public:
  char repeatedCharacter(string s) {
    vector<bool> seen(26);

    for (const char c : s) {
      if (seen[c - 'a'])
        return c;
      seen[c - 'a'] = true;
    }

    throw;
  }
};
}

using Solution = method1::Solution;
