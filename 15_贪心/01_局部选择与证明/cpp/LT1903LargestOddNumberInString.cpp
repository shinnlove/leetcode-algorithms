// LeetCode 1903 · 字符串中的最大奇数 / Largest Odd Number in String · Easy
// 配套笔记  ../LT_1903_贪心_字符串中的最大奇数.md
// 手算样例 1（参数列表 → 参考结果）  ["52"] → "5"
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #518
// https://leetcode.cn/problems/largest-odd-number-in-string/
// 逆序遍历、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1903.Largest%20Odd%20Number%20in%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-odd-number-in-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逆序遍历
// 数值上最大的奇子串必是原串的某个前缀，且该前缀应以奇数结尾。 $n≤ 10^5$，不能把所有前缀转成整数再比较。 从右向左扫描即可：第一个奇数数字使以其为结尾的前缀同时满足“奇数”与“最长”，因而也最大。 若不存在奇数位，则答案为空串。整段扫描一次，额外空间为常数。 我们可以从后往前遍历字符串，找到第一个奇数，然后返回从开头到该奇数的子字符串即可。如果不存在奇数，则返回空字符串。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 num 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1903.Largest%20Odd%20Number%20in%20String/README.md
namespace method1 {
class Solution {
public:
    string largestOddNumber(string num) {
        for (int i = num.size() - 1; i >= 0; --i) {
            int c = num[i] - '0';
            if ((c & 1) == 1) {
                return num.substr(0, i + 1);
            }
        }
        return "";
    }
};
}

// 解法 2 · 枚举所有候选
// A number is odd if and only if its last digit is odd (1, 3, 5, 7, or 9). To find the largest odd substring, we could check every possible substring. However, since we want the largest value, we need to consider both length (longer is generally larger) and numeric value (for equal lengths, compare digit by digit). The brute force approach generates all substrings ending with an odd digit and tracks the maximum one found.
// 时间: O(n ^ 3) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-odd-number-in-string.md
namespace method2 {
class Solution {
public:
    string largestOddNumber(string num) {
        string res = "";
        int n = num.size();

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int onesDigit = num[j] - '0';
                if (onesDigit & 1) {
                    string cur = num.substr(i, j - i + 1);
                    if (res.size() < cur.size() ||
                       (res.size() == cur.size() && res < cur)) {
                        res = cur;
                    }
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
