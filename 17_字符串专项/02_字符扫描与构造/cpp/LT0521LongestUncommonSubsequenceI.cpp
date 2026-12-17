// LeetCode 521 · 最长特殊序列 Ⅰ / Longest Uncommon Subsequence I · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1428
// https://leetcode.cn/problems/longest-uncommon-subsequence-i/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0521.Longest%20Uncommon%20Subsequence%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 子序列通过删字符得到。两串若完全相同，删完后仍彼此是对方的子序列，不存在「独有」的非空子序列。 若两串不等，较长者本身不可能是较短者的子序列，其长度就是最长独有子序列。比较长度并判断相等即可，不必枚举子序列。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 a 和 b 中较长的字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0521.Longest%20Uncommon%20Subsequence%20I/README.md
namespace method1 {
class Solution {
public:
    int findLUSlength(string a, string b) {
        return a == b ? -1 : max(a.size(), b.size());
    }
};
}

using Solution = method1::Solution;
