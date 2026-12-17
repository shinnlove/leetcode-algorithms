// LeetCode 318 · 最大单词长度乘积 / Maximum Product of Word Lengths · Medium
// 配套笔记  ../LT_0318_位运算_最大单词长度乘积.md
// 手算样例 1（参数列表 → 参考结果）  [["abcw","baz","foo","bar","xtfn","abcdef"]] → 16
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1035
// https://leetcode.cn/problems/maximum-product-of-word-lengths/
// 位运算、题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0318.Maximum%20Product%20of%20Word%20Lengths/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 两词无公共字母时长度乘积才计入。集合求交为 $O(\sigma)$，词数较多时需更快的正交判定。 把每个词压成 $26$ 位掩码，按位与为零即无公共字母。对每对 $i>j$ 检查掩码并更新最大乘积。 $n≤ 1000$ 时 $O(n^2)$ 可接受。 题目需要我们找到两个没有公共字母的字符串，使得它们的长度乘积最大。我们可以将每个字符串用一个二进制数 $mask[i]$ 表示，这个二进制数的每一位表示字符串中是否含有某个字母。如果两个字符串没有公共字母，那么这两个字符串对应的二进制数的按位与的结果为 $0$，即 $mask[i] \& mask[j] = 0$。
// 时间复杂度 O(n^2 + L)，空间复杂度 O(n)。其中 n 是字符串数组 words 的长度，而 L 是字符串数组所有字符串的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0318.Maximum%20Product%20of%20Word%20Lengths/README.md
namespace method1 {
class Solution {
public:
    int maxProduct(vector<string>& words) {
        int n = words.size();
        int mask[n];
        memset(mask, 0, sizeof(mask));
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (char& c : words[i]) {
                mask[i] |= 1 << (c - 'a');
            }
            for (int j = 0; j < i; ++j) {
                if ((mask[i] & mask[j]) == 0) {
                    ans = max(ans, (int) (words[i].size() * words[j].size()));
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数与位运算
// 方法一对相同字母集合的词会重复比较。用哈希表保留每种掩码的最大长度，枚举时只与已出现掩码比较。相同集合只留最长串，比较次数下降。
// N 个词总长 L。生成位掩码 O(L)，枚举词对 O(N²)，辅助 O(N)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0318.Maximum%20Product%20of%20Word%20Lengths/README.md
namespace method2 {
class Solution {
public:
    int maxProduct(vector<string>& words) {
        unordered_map<int, int> mask;
        int ans = 0;
        for (auto& s : words) {
            int a = s.size();
            int x = 0;
            for (char& c : s) {
                x |= 1 << (c - 'a');
            }
            for (auto& [y, b] : mask) {
                if ((x & y) == 0) {
                    // ans 是滚动维护的历史最大值。新候选 a * b 不能改进时保留原值。
                    ans = max(ans, a * b);
                }
            }
            mask[x] = max(mask[x], a);
        }
        return ans;
    }
};
}

// 解法 3 · 排序、位运算
// 时间 O(nlogn) ~ O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-of-word-lengths.cpp
namespace method3 {
class Solution {
public:
    int maxProduct(vector<string>& words) {
        sort(words.begin(), words.end(), [](const string& a, const string& b) { return a.length() > b.length(); });
        vector<int> bits(words.size());
        for (int i = 0; i < words.size(); ++i) {
            for (const auto& c : words[i]) {
                bits[i] |= (1 << (c - 'a'));
            }
        }
        int max_product = 0;
        for (int i = 0; i + 1 < words.size() && pow(words[i].length(), 2) > max_product; ++i) {
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < words.size() && words[i].length() * words[j].length() > max_product; ++j) {
                if (!(bits[i] & bits[j])) {
                    max_product = words[i].length() * words[j].length();
                }
            }
        }
        return max_product;
    }
};
}

using Solution = method1::Solution;
