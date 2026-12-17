// LeetCode 408 · 有效单词缩写 / Valid Word Abbreviation · Easy
// 配套笔记  ../LT_0408_双指针_有效单词缩写.md
// 缩写中的数字表示跳过长度，禁止前导零。
// 手算样例 1（参数列表 → 参考结果）  ["internationalization","i12iz4n"] → true
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #485
// https://leetcode.cn/problems/valid-word-abbreviation/
// 模拟、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0408.Valid%20Word%20Abbreviation/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-word-abbreviation.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 缩写由字母与数字交错组成，数字表示跳过的长度，且不能有前导零。若先把缩写展开再比较，数字可能很大，不必真的构造新串。 双指针扫描 $abbr$：遇数字则累加跳过长度并拒绝前导零；遇字母时先跳过再比对字符。结束时 $word$ 指针加上剩余跳过应恰好到末尾。 跳过与比对必须在同一趟完成，才能同时检查越界、失配与长度是否用尽。 我们可以直接模拟字符匹配替换。 假设字符串 $word$ 和字符串 $abbr$ 的长度分别为 $m$ 和 $n$，我们使用两个指针 $i$ 和 $j$ 分别指向字符串 $word$ 和字符串 $abbr$ 的初始位置，用一个整型变量 $x$ 记录当前匹配到的 $abbr$ 的数字。
// 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 word 和字符串 abbr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0408.Valid%20Word%20Abbreviation/README.md
namespace method1 {
class Solution {
public:
    bool validWordAbbreviation(string word, string abbr) {
        int m = word.size(), n = abbr.size();
        int i = 0, j = 0, x = 0;
        for (; i < m && j < n; ++j) {
            if (isdigit(abbr[j])) {
                if (abbr[j] == '0' && x == 0) {
                    return false;
                }
                x = x * 10 + (abbr[j] - '0');
            } else {
                i += x;
                x = 0;
                if (i >= m || word[i] != abbr[j]) {
                    return false;
                }
                ++i;
            }
        }
        return i + x == m && j == n;
    }
};
}

// 解法 2 · 双指针
// We need to verify that the abbreviation correctly represents the word. The abbreviation contains letters and numbers, where numbers indicate how many characters to skip. We use two pointers to traverse both strings simultaneously. When we see a letter in the abbreviation, it must match the current character in the word. When we see a number, we parse the full number and skip that many characters in the word. A leading zero …
// 时间: O(n + m) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-word-abbreviation.md
namespace method2 {
class Solution {
public:
    bool validWordAbbreviation(string word, string abbr) {
        int n = word.length(), m = abbr.length();
        int i = 0, j = 0;

        while (i < n && j < m) {
            if (abbr[j] == '0') return false;

            if (isalpha(abbr[j])) {
                if (word[i] == abbr[j]) {
                    i++; j++;
                } else {
                    return false;
                }
            } else {
                int subLen = 0;
                while (j < m && isdigit(abbr[j])) {
                    subLen = subLen * 10 + (abbr[j] - '0');
                    j++;
                }
                i += subLen;
            }
        }

        return i == n && j == m;
    }
};
}

using Solution = method1::Solution;
