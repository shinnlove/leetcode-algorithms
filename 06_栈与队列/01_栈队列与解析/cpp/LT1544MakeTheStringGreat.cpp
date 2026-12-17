// LeetCode 1544 · 整理字符串 / Make The String Great · Easy
// 配套笔记  ../LT_1544_栈与队列_整理字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["leEeetcode"] → "leetcode"
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1269
// https://leetcode.cn/problems/make-the-string-great/
// 栈模拟、双指针、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1544.Make%20The%20String%20Great/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-the-string-great.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈模拟
// 整理好的串不含相邻的大小写同一字母。反复从左扫描删除在 $n≤ 100$ 时可行，但一次删除可能让更早的一对撞上，需要来回走。 栈保存当前已整理前缀：新字符若与栈顶相差 $32$（恰为一对大小写），则弹出栈顶，相当于删掉这一对；否则入栈。线性扫完即得结果。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1544.Make%20The%20String%20Great/README.md
namespace method1 {
class Solution {
public:
    string makeGood(string s) {
        string stk;
        for (char c : s) {
            if (stk.empty() || abs(stk.back() - c) != 32) {
                stk += c;
            } else {
                stk.pop_back();
            }
        }
        return stk;
    }
};
}

// 解法 2 · 双指针
// Instead of using extra space for a stack, we can simulate it in-place using two pointers. The left pointer `l` represents the "top" of our virtual stack, while the right pointer `r` scans through the input. Characters before position `l` form our result. When we find a bad pair, we "pop" by decrementing `l`.
// 时间: O(n) 空间: O(1) or O(n) depending on the language.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-the-string-great.md
namespace method2 {
class Solution {
public:
    string makeGood(string s) {
        int l = 0;
        for (int r = 0; r < s.length(); r++) {
            if (l > 0 && abs(s[r] - s[l - 1]) == 32) {
                l--;
            } else {
                s[l++] = s[r];
            }
        }
        return s.substr(0, l);
    }
};
}

// 解法 3 · 枚举所有候选
// A "bad" pair consists of the same letter in different cases adjacent to each other (like "aA" or "Aa"). We repeatedly scan the string looking for such pairs. When we find one, we remove both characters and restart the scan since removing a pair might create a new bad pair from previously non-adjacent characters.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-the-string-great.md
namespace method3 {
class Solution {
public:
    string makeGood(string s) {
        int n = s.length();
        int i = 0;
        // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < n) {
            if (i > 0 && s[i] != s[i - 1] && tolower(s[i]) == tolower(s[i - 1])) {
                s = s.substr(0, i - 1) + s.substr(i + 1);
                n -= 2;
                i -= 2;
            }
            i++;
        }
        return s;
    }
};
}

using Solution = method1::Solution;
