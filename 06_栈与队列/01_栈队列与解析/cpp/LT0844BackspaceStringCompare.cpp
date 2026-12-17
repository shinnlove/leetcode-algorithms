// LeetCode 844 · 比较含退格的字符串 / Backspace String Compare · Easy
// 配套笔记  ../LT_0844_栈与队列_比较含退格的字符串.md
// 可分别构造结果，也可逆向跳过待删字符。
// 手算样例 1（参数列表 → 参考结果）  ["ab#c","ad#c"] → true
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #453
// https://leetcode.cn/problems/backspace-string-compare/
// 双指针、栈、Reverse iteration
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0844.Backspace%20String%20Compare/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/backspace-string-compare.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 退格后两串是否相等。若先构造退格后的新串，额外线性空间即可；题目更希望在原串上比较。 从右向左扫，用计数器消化 `#` 及其左侧应删字符，再比较当前有效字符。一侧先结束而另一侧仍有字符则不等。 我们用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 和 $t$ 的末尾。 每次向前移动一个字符，如果当前字符是退格符，则跳过当前字符，同时退格符的数量加一，如果当前字符不是退格符，则判断退格符的数量，如果退格符的数量大于 $0$，则跳过当前字符，同时退格符的数量减一，如果退格符的数量等于 $0$，那么该字符需要进行比较。 我们每次找到两个字符串中需要比较的字符，然后进行比较，如果两个字符不相等，则返回 $false$，如果遍历完两个字符串，都没有发现不相等的字符，则返回 $true$。
// 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 s 和 t 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0844.Backspace%20String%20Compare/README.md
namespace method1 {
class Solution {
public:
    bool backspaceCompare(string s, string t) {
        // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int i = s.size() - 1, j = t.size() - 1;
        int skip1 = 0, skip2 = 0;
        for (; i >= 0 || j >= 0; --i, --j) {
            while (i >= 0) {
                if (s[i] == '#') {
                    ++skip1;
                    --i;
                } else if (skip1) {
                    --skip1;
                    --i;
                } else
                    break;
            }
            while (j >= 0) {
                if (t[j] == '#') {
                    ++skip2;
                    --j;
                } else if (skip2) {
                    --skip2;
                    --j;
                } else
                    break;
            }
            if (i >= 0 && j >= 0) {
                if (s[i] != t[j]) return false;
            } else if (i >= 0 || j >= 0)
                return false;
        }
        return true;
    }
};
}

// 解法 2 · 栈
// The backspace character `#` removes the previous character, which is exactly what a stack does well. We can simulate typing each string by pushing regular characters onto a stack and popping when we see a `#`. After processing both strings this way, we just compare the resulting stacks.
// 时间: O(n + m) 空间: O(n + m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/backspace-string-compare.md
namespace method2 {
class Solution {
public:
    bool backspaceCompare(string s, string t) {
        return convert(s) == convert(t);
    }

private:
    string convert(const string& s) {
        string res = "";
        for (char c : s) {
            if (c == '#') {
                if (!res.empty()) {
                    res.pop_back();
                }
            } else {
                res += c;
            }
        }
        return res;
    }
};
}

// 解法 3 · Reverse iteration
// Instead of building the result from the beginning, we can iterate from the end. When we encounter a `#`, we know we need to skip the next valid character. By counting backspaces as we go backward, we can skip the right number of characters before adding one to our result. This still uses extra space for storing the result, but gives us a different perspective on the problem.
// 时间: O(n + m) 空间: O(n + m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/backspace-string-compare.md
namespace method3 {
class Solution {
public:
    bool backspaceCompare(string s, string t) {
        return convert(s) == convert(t);
    }

private:
    string convert(string s) {
        string res;
        int backspace = 0;
        for (int i = s.size() - 1; i >= 0; i--) {
            if (s[i] == '#') {
                backspace++;
            } else if (backspace > 0) {
                backspace--;
            } else {
                res += s[i];
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
