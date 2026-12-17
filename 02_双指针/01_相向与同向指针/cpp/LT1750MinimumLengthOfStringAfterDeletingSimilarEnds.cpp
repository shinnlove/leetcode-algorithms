// LeetCode 1750 · 删除字符串两端相同字符后的最短长度 / Minimum Length of String After Deleting Similar Ends · Medium
// 配套笔记  ../LT_1750_双指针_删除字符串两端相同字符后的最短长度.md
// 手算样例 1（参数列表 → 参考结果）  ["ca"] → 2
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1347
// https://leetcode.cn/problems/minimum-length-of-string-after-deleting-similar-ends/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1750.Minimum%20Length%20of%20String%20After%20Deleting%20Similar%20Ends/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1750.%20Minimum%20Length%20of%20String%20After%20Deleting%20Similar%20Ends
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 每次从两端删除相同字符组成的非空前缀与后缀。删除后新的两端若仍相同可继续。双指针向内收即可模拟全过程。 当两端字符相同且指针尚未交错，把该字符在两侧的整段跳过，再缩进一格。剩余长度 $max(0,j-i+1)$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1750.Minimum%20Length%20of%20String%20After%20Deleting%20Similar%20Ends/README.md
namespace method1 {
class Solution {
public:
    int minimumLength(string s) {
        // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int i = 0, j = s.size() - 1;
        while (i < j && s[i] == s[j]) {
            while (i + 1 < j && s[i] == s[i + 1]) {
                ++i;
            }
            while (i < j - 1 && s[j] == s[j - 1]) {
                --j;
            }
            ++i;
            --j;
        }
        return max(0, j - i + 1);
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1750.%20Minimum%20Length%20of%20String%20After%20Deleting%20Similar%20Ends
namespace method2 {
class Solution {
 public:
  int minimumLength(string s) {
    int i = 0;
    // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
    int j = s.length() - 1;

    while (i < j && s[i] == s[j]) {
      const char c = s[i];
      while (i <= j && s[i] == c)
        ++i;
      while (i <= j && s[j] == c)
        --j;
    }

    return j - i + 1;
  }
};
}

using Solution = method1::Solution;
