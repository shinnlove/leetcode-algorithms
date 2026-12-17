package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1358 · 包含所有三种字符的子字符串数目 / Number of Substrings Containing All Three Characters · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #467
 * https://leetcode.cn/problems/number-of-substrings-containing-all-three-characters/
 * 一次遍历、滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1358.Number%20of%20Substrings%20Containing%20All%20Three%20Characters/README.md
 */
public class LT1358NumberOfSubstringsContainingAllThreeCharacters {
    public int numberOfSubstrings(String s) {
        return new Method1.Solution().numberOfSubstrings(s);
    }

    public int numberOfSubstringsV2(String s) {
        return new Method2.Solution().numberOfSubstrings(s);
    }

    /**
     * 解法 1 · 一次遍历
     * 统计同时含 $a,b,c$ 的子串个数。 $n ≤ 5 × 10^4$，枚举两端为平方级。以 $i$ 为右端时，左端只需落到三个字母最近出现位置的最小值（含）之前。维护三个字母的最后下标，每次加上 $min(d[a],d[b],d[c])+1$。 我们用一个长度为 $3$ 的数组 $d$ 记录三种字符最近一次出现的位置，初始时均为 $-1$。 遍历字符串 $s$，对于当前位置 $i$，我们先更新 $d[s[i]]=i$，然后合法的字符串个数为 $min(d[0], d[1], d[2]) + 1$，累加到答案中。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1358.Number%20of%20Substrings%20Containing%20All%20Three%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfSubstrings(String s) {
                // 统计同时含 a,b,c 的子串个数。 n \le 5 \times 10^4，枚举两端为平方级。以 i 为右端时，左端只需落到三个字母最近出现位置的最小值（含）之前。维护三个字母的最后下标，每次加上 \min(d[a],d[b],d[c])+1。
                int[] d = new int[] {-1, -1, -1};
                int ans = 0;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    d[c - 'a'] = i;
                    ans += Math.min(d[0], Math.min(d[1], d[2])) + 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * 方法一依赖「最近出现」的闭式。也可用计数窗口：右端纳入后，当三种字母都出现时收缩左端，直到缺一种；此时以 $r$ 为右端的合法左端个数恰为当前的 $l$。两种线性写法，后者不显式存最后位置。 我们可以使用滑动窗口的方法求解。维护一个窗口 $[l, r]$ 和一个数组 $cnt$ 记录窗口内各字符的出现次数。 遍历字符串，不断右移右边界 $r$，将 $s[r]$ 加入窗口。若窗口内 $a$、 $b$、 $c$ 均至少出现一次，则不断右移左边界 $l$，直到窗口内不再同时包含三种字符为止。 此时，所有以 $r$ 为右端点且包含 $a$、 $b$、 $c$ 的子字符串的左端点可取 $0, 1, \ldots, l - 1$，共 $l$ 个，累加到答案中。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1358.Number%20of%20Substrings%20Containing%20All%20Three%20Characters/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numberOfSubstrings(String s) {
                // 方法一依赖「最近出现」的闭式。也可用计数窗口：右端纳入后，当三种字母都出现时收缩左端，直到缺一种；此时以 r 为右端的合法左端个数恰为当前的 l。两种线性写法，后者不显式存最后位置。
                int ans = 0, l = 0;
                int[] cnt = new int[3];
                for (int r = 0; r < s.length(); r++) {
                    char c = s.charAt(r);
                    cnt[c - 'a']++;
                    while (cnt[0] > 0 && cnt[1] > 0 && cnt[2] > 0) {
                        cnt[s.charAt(l) - 'a']--;
                        l++;
                    }
                    ans += l;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1358, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1358,\"name\":\"numberOfSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcabc\"],\"expected\":10},{\"inputs\":[\"aaacb\"],\"expected\":3},{\"inputs\":[\"abc\"],\"expected\":1}]}";
}
