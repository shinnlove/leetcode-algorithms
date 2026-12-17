// LeetCode 2825 · 循环增长使字符串子序列等于另一个字符串 / Make String a Subsequence Using Cyclic Increments · Medium
// 配套笔记  ../LT_2825_双指针_循环增长使字符串子序列等于另一个字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["abc","ad"] → true
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1404
// https://leetcode.cn/problems/make-string-a-subsequence-using-cyclic-increments/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2825.Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2825.%20Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// $str2$ 须成为 $str1$ 的子序列，且每位至多做一次循环加一。从左到右扫描 $str1$，若当前字符或其后继等于 $str2$ 的待匹配位则推进指针；指针走完即成功。
// 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 str1 和 str2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2825.Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments/README.md
namespace method1 {
class Solution {
public:
    bool canMakeSubsequence(string str1, string str2) {
        int i = 0, n = str2.size();
        for (char c : str1) {
            char d = c == 'z' ? 'a' : c + 1;
            if (i < n && (str2[i] == c || str2[i] == d)) {
                ++i;
            }
        }
        return i == n;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2825.%20Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments
namespace method2 {
class Solution {
 public:
  bool canMakeSubsequence(string str1, string str2) {
    int i = 0;  // str2's index

    for (const char c : str1)
      if (c == str2[i] || ('a' + ((c - 'a' + 1) % 26)) == str2[i])
        if (++i == str2.length())
          return true;

    return false;
  }
};
}

using Solution = method1::Solution;
