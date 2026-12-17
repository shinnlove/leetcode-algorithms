package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3713 · 最长的平衡子串 I / Longest Balanced Substring I · Medium
 * 配套笔记  ../LT_3713_数组与哈希_最长的平衡子串_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["abbac"] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #953
 * https://leetcode.cn/problems/longest-balanced-substring-i/
 * 枚举 + 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3713.Longest%20Balanced%20Substring%20I/README.md
 */
public class LT3713LongestBalancedSubstringI {
    public int longestBalanced(String s) {
        return new Method1.Solution().longestBalanced(s);
    }

    /**
     * 解法 1 · 枚举 + 计数
     * $n≤ 1000$，枚举所有子串可行。平衡意味着每种出现过的字符次数相同，即「最大频次 $×$ 种类数 $=$ 长度」。固定左端点向右扫描并维护频次与种类数，即可在 $O(n^2)$ 内更新答案。 我们可以在 $[0,..n-1]$ 范围内枚举子串的起始位置 $i$，然后在 $[i,..,n-1]$ 范围内枚举子串的结束位置 $j$，并使用哈希表 $cnt$ 记录子串 $s[i..j]$ 中每个字符出现的次数。我们使用变量 $mx$ 记录子串中出现次数最多的字符的出现次数，使用变量 $v$ 记录子串中不同字符的个数。如果在某个位置 $j$，满足 $mx × v = j - i + 1$，则说明子串 $s[i..j]$ 是一个平衡子串，我们更新答案 $ans = max(ans, j - i + 1)$。
     * 时间复杂度 O(n^2)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3713.Longest%20Balanced%20Substring%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestBalanced(String s) {
                // n\le 1000，枚举所有子串可行。平衡意味着每种出现过的字符次数相同，即「最大频次 \times 种类数 = 长度」。固定左端点向右扫描并维护频次与种类数，即可在 O(n^2) 内更新答案。
                int n = s.length();
                int[] cnt = new int[26];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    Arrays.fill(cnt, 0);
                    int mx = 0, v = 0;
                    for (int j = i; j < n; ++j) {
                        int c = s.charAt(j) - 'a';
                        if (++cnt[c] == 1) {
                            ++v;
                        }
                        // 1. mx 是滚动维护的历史最大值。新候选 cnt[c] 不能改进时保留原值。
                        mx = Math.max(mx, cnt[c]);
                        if (mx * v == j - i + 1) {
                            // 2. ans 是滚动维护的历史最大值。新候选 j - i + 1 不能改进时保留原值。
                            ans = Math.max(ans, j - i + 1);
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3713, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3713,\"name\":\"longestBalanced\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abbac\"],\"expected\":4},{\"inputs\":[\"zzabccy\"],\"expected\":4},{\"inputs\":[\"aba\"],\"expected\":2}]}";
}
