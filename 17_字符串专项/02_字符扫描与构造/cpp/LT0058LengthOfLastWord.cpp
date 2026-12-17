// LeetCode 58 · 最后一个单词的长度 / Length of Last Word · Easy
// 配套笔记  ../LT_0058_字符串专项_最后一个单词的长度.md
// 逆向跳过末尾空格再数单词长度。
// 手算样例 1（参数列表 → 参考结果）  ["Hello World"] → 5
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #152
// https://leetcode.cn/problems/length-of-last-word/
// 逆向遍历 + 双指针、Iteration - I、Iteration - II
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0058.Length%20of%20Last%20Word/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-last-word.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逆向遍历 + 双指针
// 题目保证至少有一个单词，答案只取决于最后一个单词的长度。若按空格切分再取末段， $n ≤ 10^4$ 可以通过，但会扫完整串并分配若干子串。 中间的单词无需处理。最后一个单词贴在串尾，其右侧可能还有空格。 因此从右向左先跳过尾部空格，再继续走到该单词的左边界，两端下标之差即为长度。 我们从字符串 $s$ 末尾开始遍历，找到第一个不为空格的字符，即为最后一个单词的最后一个字符，下标记为 $i$。然后继续向前遍历，找到第一个为空格的字符，即为最后一个单词的第一个字符的前一个字符，记为 $j$。那么最后一个单词的长度即为 $i - j$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0058.Length%20of%20Last%20Word/README.md
namespace method1 {
class Solution {
public:
    int lengthOfLastWord(string s) {
        int i = s.size() - 1;
        while (~i && s[i] == ' ') {
            --i;
        }
        int j = i;
        while (~j && s[j] != ' ') {
            --j;
        }
        return i - j;
    }
};
}

// 解法 2 · 迭代推进 - I
// We need to find the length of the last word, where words are separated by spaces. Trailing spaces complicate matters since the last word might not be at the very end of the string. By scanning forward, we track the current word's length and reset it when we encounter a new word after spaces.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-last-word.md
namespace method2 {
class Solution {
public:
    int lengthOfLastWord(string s) {
        int length = 0, i = 0;
        // 边界自测  令 i 恰好等于 s.length()，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < s.length()) {
            if (s[i] == ' ') {
                while (i < s.length() && s[i] == ' ') {
                    i++;
                }
                if (i == s.length()) {
                    return length;
                }
                length = 0;
            } else {
                length++;
                i++;
            }
        }
        return length;
    }
};
}

// 解法 3 · 迭代推进 - II
// Scanning from the end is more direct since we only care about the last word. First skip any trailing spaces, then count characters until we hit a space or the beginning of the string. This avoids processing earlier parts of the string entirely.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-last-word.md
namespace method3 {
class Solution {
public:
    int lengthOfLastWord(string s) {
        int n = s.length();
        int i = n - 1, length = 0;
        while (s[i] == ' ') i--;
        while (i >= 0 && s[i] != ' ') {
            i--;
            length++;
        }
        return length;
    }
};
}

using Solution = method1::Solution;
