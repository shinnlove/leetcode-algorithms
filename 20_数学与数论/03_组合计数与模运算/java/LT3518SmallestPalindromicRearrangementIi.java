package com.shinnlove.springall.algorithm.leetcode.math_20.combinatorics;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3518 · 最小回文排列 II / Smallest Palindromic Rearrangement II · Hard
 * 配套笔记  ../LT_3518_数学与数论_最小回文排列_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["abba",2] → "baab"
 * 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
 * 20_数学与数论 / 03_组合计数与模运算 · 全局 #1659
 * https://leetcode.cn/problems/smallest-palindromic-rearrangement-ii/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3518.Smallest%20Palindromic%20Rearrangement%20II/README.md
 */
public class LT3518SmallestPalindromicRearrangementIi {
    public String smallestPalindrome(String s, int k) {
        return new Method1.Solution().smallestPalindrome(s, k);
    }

    /**
     * 解法 1 · 回溯
     * 上一题只求最小回文；此处要第 $k$ 个不同回文， $|s| ≤ 10^4$ 且 $k ≤ 10^6$，不能列出全部前半排列。 前半多重集的排列数可用组合数计算，超过 $k$ 时截断以免溢出。从左到右试填字母：若将该字母放在当前位置后后缀排列数不少于剩余名次，则选定；否则累减名次并换下一个字母。最后镜像并插入中心字符。
     * 半串长 h、字母表 A=26。试填至多 hA 个候选，每个重新计算多项式系数的保守代价 O(hA)，总 O(h²A²) 次限幅整数操作，辅助 O(h+A)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3518.Smallest%20Palindromic%20Rearrangement%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int LIMIT = 1_000_001;

            public String smallestPalindrome(String s, int k) {
                int[] freq = new int[26];
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    ++freq[s.charAt(i) - 'a'];
                }
                int odd = 0;
                int mid = 26;
                for (int i = 0; i < 26; ++i) {
                    if ((freq[i] & 1) == 1) {
                        ++odd;
                        mid = i;
                    }
                }
                // 1. 边界自测  令 odd 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (odd > 1) {
                    return "";
                }
                int[] half = new int[26];
                int halfLen = 0;
                for (int i = 0; i < 26; ++i) {
                    half[i] = freq[i] / 2;
                    // 2. 样例 1 中，观察本行执行后 halfLen 的变化（节选）  1 → 2 → 2 → 2。
                    halfLen += half[i];
                }
                if (k > countPermutations(half)) {
                    return "";
                }
                char[] pal = new char[n];
                int rank = k;
                int pos = 0;
                for (int t = 0; t < halfLen; ++t) {
                    for (int i = 0; i < 26; ++i) {
                        if (half[i] == 0) {
                            continue;
                        }
                        --half[i];
                        int suffix = countPermutations(half);
                        if (suffix >= rank) {
                            pal[pos++] = (char) ('a' + i);
                            break;
                        }
                        rank -= suffix;
                        ++half[i];
                    }
                }
                if (mid < 26) {
                    pal[halfLen] = (char) ('a' + mid);
                }
                for (int i = 0; i < halfLen; ++i) {
                    pal[n - 1 - i] = pal[i];
                }
                return new String(pal);
            }

            private int countPermutations(int[] counts) {
                int remaining = 0;
                for (int c : counts) {
                    remaining += c;
                }
                long perms = 1;
                for (int count : counts) {
                    if (count == 0) {
                        continue;
                    }
                    int selected = Math.min(count, remaining - count);
                    long combos = 1;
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
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 半串长 h、字母表 A=26。试填至多 hA 个候选，每个重新计算多项式系数的保守代价 O(hA)，总 O(h²A²) 次限幅整数操作，辅助 O(h+A)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3518_smallest_palindromic_rearrangement_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final long MAX_K = 1000001;

            public String smallestPalindrome(String inputStr, int k) {
                int[] frequency = new int[26];
                for (int i = 0; i < inputStr.length(); i++) {
                    // 1. 样例 1 中，观察本行执行后 ch 的变化（节选）  a → b → b → a。
                    char ch = inputStr.charAt(i);
                    frequency[ch - 'a']++;
                }
                char mid = 0;
                for (int i = 0; i < 26; i++) {
                    if (frequency[i] % 2 == 1) {
                        mid = (char) ('a' + i);
                        frequency[i]--;
                        break;
                    }
                }
                int[] halfFreq = new int[26];
                int halfLength = 0;
                for (int i = 0; i < 26; i++) {
                    halfFreq[i] = frequency[i] / 2;
                    halfLength += halfFreq[i];
                }
                long totalPerms = multinomial(halfFreq);
                if (k > totalPerms) {
                    return "";
                }
                StringBuilder firstHalfBuilder = new StringBuilder();
                for (int i = 0; i < halfLength; i++) {
                    for (int c = 0; c < 26; c++) {
                        if (halfFreq[c] > 0) {
                            halfFreq[c]--;
                            long perms = multinomial(halfFreq);
                            if (perms >= k) {
                                firstHalfBuilder.append((char) ('a' + c));
                                break;
                            } else {
                                k -= (int) perms;
                                halfFreq[c]++;
                            }
                        }
                    }
                }
                String firstHalf = firstHalfBuilder.toString();
                String revHalf = new StringBuilder(firstHalf).reverse().toString();
                String result;
                if (mid == 0) {
                    result = firstHalf + revHalf;
                } else {
                    result = firstHalf + mid + revHalf;
                }
                return result;
            }

            private long multinomial(int[] counts) {
                int tot = 0;
                for (int cnt : counts) {
                    // 2. 本轮对 tot 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                    tot += cnt;
                }
                long res = 1;
                for (int i = 0; i < 26; i++) {
                    int cnt = counts[i];
                    res = res * binom(tot, cnt);
                    if (res >= MAX_K) {
                        return MAX_K;
                    }
                    tot -= cnt;
                }
                return res;
            }

            private long binom(int n, int k) {
                if (k > n) {
                    return 0;
                }
                if (k > n - k) {
                    k = n - k;
                }
                long result = 1;
                for (int i = 1; i <= k; i++) {
                    result = result * (n - i + 1) / i;
                    if (result >= MAX_K) {
                        return MAX_K;
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3518, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3518,\"name\":\"smallestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abba\",2],\"expected\":\"baab\"},{\"inputs\":[\"aa\",2],\"expected\":\"\"},{\"inputs\":[\"bacab\",1],\"expected\":\"abcba\"}]}";
}
