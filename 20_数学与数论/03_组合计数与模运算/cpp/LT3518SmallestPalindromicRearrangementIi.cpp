// LeetCode 3518 · 最小回文排列 II / Smallest Palindromic Rearrangement II · Hard
// 配套笔记  ../LT_3518_数学与数论_最小回文排列_II.md
// 手算样例 1（参数列表 → 参考结果）  ["abba",2] → "baab"
// 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
// 20_数学与数论 / 03_组合计数与模运算 · 全局 #1659
// https://leetcode.cn/problems/smallest-palindromic-rearrangement-ii/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3518.Smallest%20Palindromic%20Rearrangement%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 回溯
// 上一题只求最小回文；此处要第 $k$ 个不同回文， $|s| ≤ 10^4$ 且 $k ≤ 10^6$，不能列出全部前半排列。 前半多重集的排列数可用组合数计算，超过 $k$ 时截断以免溢出。从左到右试填字母：若将该字母放在当前位置后后缀排列数不少于剩余名次，则选定；否则累减名次并换下一个字母。最后镜像并插入中心字符。
// 半串长 h、字母表 A=26。试填至多 hA 个候选，每个重新计算多项式系数的保守代价 O(hA)，总 O(h²A²) 次限幅整数操作，辅助 O(h+A)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3518.Smallest%20Palindromic%20Rearrangement%20II/README.md
namespace method1 {
class Solution {
public:
    string smallestPalindrome(string s, int k) {
        int freq[26]{};
        int n = s.size();
        for (char c : s) {
            ++freq[c - 'a'];
        }
        int odd = 0, mid = 26;
        for (int i = 0; i < 26; ++i) {
            if (freq[i] & 1) {
                ++odd;
                mid = i;
            }
        }
        // 边界自测  令 odd 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (odd > 1) {
            return "";
        }
        int half[26]{};
        int halfLen = 0;
        for (int i = 0; i < 26; ++i) {
            half[i] = freq[i] / 2;
            halfLen += half[i];
        }
        if (k > countPermutations(half)) {
            return "";
        }
        string pal(n, 0);
        int rank = k, pos = 0;
        for (int t = 0; t < halfLen; ++t) {
            for (int i = 0; i < 26; ++i) {
                if (half[i] == 0) {
                    continue;
                }
                --half[i];
                int suffix = countPermutations(half);
                if (suffix >= rank) {
                    pal[pos++] = char('a' + i);
                    break;
                }
                rank -= suffix;
                ++half[i];
            }
        }
        if (mid < 26) {
            pal[halfLen] = char('a' + mid);
        }
        for (int i = 0; i < halfLen; ++i) {
            pal[n - 1 - i] = pal[i];
        }
        return pal;
    }

private:
    static constexpr int LIMIT = 1000001;

    int countPermutations(const int counts[26]) {
        int remaining = 0;
        for (int i = 0; i < 26; ++i) {
            remaining += counts[i];
        }
        long long perms = 1;
        for (int i = 0; i < 26; ++i) {
            int count = counts[i];
            if (count == 0) {
                continue;
            }
            int selected = min(count, remaining - count);
            long long combos = 1;
            for (int step = 1; step <= selected; ++step) {
                combos = combos * (remaining - step + 1) / step;
                if (combos >= LIMIT) {
                    combos = LIMIT;
                    break;
                }
            }
            perms *= combos;
            if (perms >= LIMIT) {
                return LIMIT;
            }
            remaining -= count;
        }
        return (int) perms;
    }
};
}

// 解法 2 · 频数表, 计数排序, 贪心, 组合计数
// 时间 O(26 * n)，空间 O(26)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-palindromic-rearrangement-ii.cpp
namespace method2 {
// Time:  O(26 * n)
// Space: O(26)

// freq table, counting sort, greedy, combinatorics
class Solution {
public:
    string smallestPalindrome(string s, int k) {
        vector<int> cnt(26);
        for (int i = 0; i < size(s) / 2; ++i) {
            ++cnt[s[i] - 'a'];
        }
        int total = 0, count = 1, remain = 0;
        int i;
        for (i = size(cnt) - 1; i >= 0; --i) {
            for (int c = 1; c <= cnt[i]; ++c) {
                ++total;
                count = count * total / c;
                // 边界自测  令 count 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (count >= k) {
                    remain = cnt[i] - c;
                    break;
                }
            }
            if (count >= k) {
                break;
            }
        }
        if (count < k) {
            return "";
        }
        string result(size(s), 0);
        int l = 0;
        for (int j = 0; j <= i; ++j) {
            const char x = 'a' + j;
            const int c = j != i ? cnt[j] : remain;
            for (int _ = 0; _ < c; ++_) {
                --cnt[j];
                result[l++] = x;
            }
        }
        while (total) {
            for (int j = i; j < size(cnt); ++j) {
                if (!cnt[j]) {
                    continue;
                }
                const auto new_count = static_cast<int64_t>(count) * cnt[j] / total;
                if (new_count < k) {
                    k -= new_count;
                    continue;
                }
                count = new_count;
                --cnt[j];
                --total;
                result[l++] = 'a' + j;
                break;
            }
        }
        if (size(s) % 2) {
            result[l++] = s[size(s) / 2];
        }
        for (int i = l - 1 - size(s) % 2; i >= 0; --i) {
            result[l++] = result[i];
        }
        return result;
    }
};
}

using Solution = method1::Solution;
