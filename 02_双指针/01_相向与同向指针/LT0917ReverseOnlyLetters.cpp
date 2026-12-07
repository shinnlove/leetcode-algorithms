// LeetCode 917 · 仅仅反转字母 / Reverse Only Letters · Easy
// 02_双指针 / 01_相向与同向指针 · 全局 #1060
// https://leetcode.cn/problems/reverse-only-letters/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0917.Reverse%20Only%20Letters/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/917.%20Reverse%20Only%20Letters
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 只反转字母，其他字符留在原位。另开数组收集字母再倒填可行，双指针可一次完成。首尾相向跳过非字母后交换，字符串不可变故先转为数组。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0917.Reverse%20Only%20Letters/README.md
namespace method1 {
class Solution {
public:
    string reverseOnlyLetters(string s) {
        int i = 0, j = s.size() - 1;
        while (i < j) {
            while (i < j && !isalpha(s[i])) {
                ++i;
            }
            while (i < j && !isalpha(s[j])) {
                --j;
            }
            if (i < j) {
                swap(s[i++], s[j--]);
            }
        }
        return s;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return s` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/917.%20Reverse%20Only%20Letters
namespace method2 {
class Solution {
 public:
  string reverseOnlyLetters(string s) {
    for (int i = 0, j = s.length() - 1; i < j; ++i, --j) {
      while (i < j && !isalpha(s[i]))
        ++i;
      while (i < j && !isalpha(s[j]))
        --j;
      swap(s[i], s[j]);
    }
    return s;
  }
};
}

using Solution = method1::Solution;
