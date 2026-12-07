package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2384 · 最大回文数字 / Largest Palindromic Number · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1846
 * https://leetcode.cn/problems/largest-palindromic-number/
 * 统计 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2384.Largest%20Palindromic%20Number/README.md
 */
public class LT2384LargestPalindromicNumber {
    public String largestPalindromic(String num) {
        return new Method1.Solution().largestPalindromic(num);
    }

    /**
     * 解法 1 · 统计 + 贪心
     * 用给定数字重排成最大回文，可丢弃部分数字。 $n ≤ 10^5$，应按数位贪心而非搜索排列。 统计频次后，最大的奇数次数字做中心并留偶数次。再从 $0$ 到 $9$ 把一半贴到两侧。去掉两端的 $0$；若空则答案为 $0$。
     * 时间复杂度 O(n)。其中 n 为 num 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2384.Largest%20Palindromic%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String largestPalindromic(String num) {
                int[] cnt = new int[10];
                for (char c : num.toCharArray()) {
                    ++cnt[c - '0'];
                }
                String mid = "";
                for (int i = 9; i >= 0; --i) {
                    if (cnt[i] % 2 == 1) {
                        mid += i;
                        --cnt[i];
                        break;
                    }
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < 10; ++i) {
                    if (cnt[i] > 0) {
                        cnt[i] >>= 1;
                        sb.append(("" + i).repeat(cnt[i]));
                    }
                }
                while (sb.length() > 0 && sb.charAt(sb.length() - 1) == '0') {
                    sb.deleteCharAt(sb.length() - 1);
                }
                String t = sb.toString();
                String ans = sb.reverse().toString() + mid + t;
                return "".equals(ans) ? "0" : ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2384.%20Largest%20Palindromic%20Number
     */
    public static class Method2 {
        public static class Solution {
          public String largestPalindromic(String num) {
            Map<Character, Integer> count = new HashMap<>();

            for (final char c : num.toCharArray())
              count.merge(c, 1, Integer::sum);

            final String firstHalf = getFirstHalf(count);
            final String mid = getMid(count);
            final String ans = firstHalf + mid + reversed(firstHalf);
            return ans.isEmpty() ? "0" : ans;
          }

          private String getFirstHalf(Map<Character, Integer> count) {
            StringBuilder sb = new StringBuilder();
            for (char c = '9'; c >= '0'; --c) {
              final int freq = count.getOrDefault(c, 0);
              sb.append(String.valueOf(c).repeat(freq / 2));
            }
            final int index = firstNotZeroIndex(sb);
            return index == -1 ? "" : sb.substring(index);
          }

          private int firstNotZeroIndex(StringBuilder sb) {
            for (int i = 0; i < sb.length(); ++i)
              if (sb.charAt(i) != '0')
                return i;
            return -1;
          }

          private String getMid(Map<Character, Integer> count) {
            StringBuilder sb = new StringBuilder();
            for (char c = '9'; c >= '0'; --c) {
              final int freq = count.getOrDefault(c, 0);
              if (freq % 2 == 1)
                return String.valueOf(c);
            }
            return "";
          }

          private String reversed(final String s) {
            return new StringBuilder(s).reverse().toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2384, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2384,\"name\":\"largestPalindromic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"444947137\"],\"expected\":\"7449447\"},{\"inputs\":[\"00009\"],\"expected\":\"9\"}]}";
}
