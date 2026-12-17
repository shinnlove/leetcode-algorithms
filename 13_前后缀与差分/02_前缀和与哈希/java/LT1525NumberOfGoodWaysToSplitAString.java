package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;
import java.util.HashSet;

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
 * LeetCode 1525 · 字符串的好分割数目 / Number of Good Ways to Split a String · Medium
 * 配套笔记  ../LT_1525_前后缀与差分_字符串的好分割数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["aacaba"] → 2
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1222
 * https://leetcode.cn/problems/number-of-good-ways-to-split-a-string/
 * 哈希表、哈希集合、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1525.Number%20of%20Good%20Ways%20to%20Split%20a%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1525.%20Number%20of%20Good%20Ways%20to%20Split%20a%20String
 */
public class LT1525NumberOfGoodWaysToSplitAString {
    public int numSplits(String s) {
        return new Method1.Solution().numSplits(s);
    }

    public int numSplitsV2(String s) {
        return new Method2.Solution().numSplits(s);
    }

    /**
     * 解法 1 · 哈希表
     * 统计使左右两段不同字符种数相等的拆分位置。 $n≤ 10^5$，若对每个切点各扫一遍左右，总时间平方级。 右侧字符种数可由全局计数得到，左侧种数随指针单调增加。从左到右移动切点：把当前字符记入左侧集合，并从右侧计数中减一，计数归零则从右侧表删除。两侧键的个数相等时即可计入答案，一次遍历完成。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1525.Number%20of%20Good%20Ways%20to%20Split%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSplits(String s) {
                Map<Character, Integer> cnt = new HashMap<>();
                for (char c : s.toCharArray()) {
                    // 1. cnt 用 c 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(c, 1, Integer::sum);
                }
                Set<Character> vis = new HashSet<>();
                int ans = 0;
                for (char c : s.toCharArray()) {
                    // 2. 样例 1 中，观察本行执行后 vis 的变化（节选）  [a] → [a] → [a,c] → [a,c]。
                    vis.add(c);
                    if (cnt.merge(c, -1, Integer::sum) == 0) {
                        cnt.remove(c);
                    }
                    if (vis.size() == cnt.size()) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合、前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1525.%20Number%20of%20Good%20Ways%20to%20Split%20a%20String
     */
    public static class Method2 {
        public static class Solution {
          public int numSplits(String s) {
            final int n = s.length();
            int ans = 0;
            int[] prefix = new int[n];
            int[] suffix = new int[n];
            Set<Character> seen = new HashSet<>();

            for (int i = 0; i < n; ++i) {
              // 样例 1 中，观察本行执行后 seen 的变化（节选）  [a] → [a] → [a,c] → [a,c]。
              seen.add(s.charAt(i));
              prefix[i] = seen.size();
            }

            seen.clear();

            for (int i = n - 1; i >= 0; --i) {
              seen.add(s.charAt(i));
              suffix[i] = seen.size();
            }

            for (int i = 0; i + 1 < n; ++i)
              if (prefix[i] == suffix[i + 1])
                ++ans;

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 动态规划、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1525_number_of_good_ways_to_split_a_string/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int numSplits(String s) {
                HashSet<Character> hs = new HashSet<>();
                int[] dp1 = new int[s.length() - 1];
                int[] dp2 = new int[s.length() - 1];
                for (int i = 0; i < s.length() - 1; i++) {
                    // 样例 1 中，观察本行执行后 ch 的变化（节选）  a → a → c → a。
                    char ch = s.charAt(i);
                    hs.add(ch);
                    dp1[i] = hs.size();
                }
                HashSet<Character> hm = new HashSet<>();
                for (int i = s.length() - 1; i > 0; i--) {
                    char ch = s.charAt(i);
                    hm.add(ch);
                    dp2[i - 1] = hm.size();
                }
                int count = 0;
                for (int i = 0; i < s.length() - 1; i++) {
                    if (dp1[i] == dp2[i]) {
                        count++;
                    }
                }
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1525, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1525,\"name\":\"numSplits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aacaba\"],\"expected\":2},{\"inputs\":[\"abcd\"],\"expected\":1},{\"inputs\":[\"aaaaa\"],\"expected\":4},{\"inputs\":[\"acbadbaada\"],\"expected\":2}]}";
}
