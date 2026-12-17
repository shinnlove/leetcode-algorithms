package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2947 · 统计美丽子字符串 I / Count Beautiful Substrings I · Medium
 * 配套笔记  ../LT_2947_前后缀与差分_统计美丽子字符串_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["baeyh",2] → 2
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1670
 * https://leetcode.cn/problems/count-beautiful-substrings-i/
 * 枚举、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2947.Count%20Beautiful%20Substrings%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2947.%20Count%20Beautiful%20Substrings%20I
 */
public class LT2947CountBeautifulSubstringsI {
    public int beautifulSubstrings(String s, int k) {
        return new Method1.Solution().beautifulSubstrings(s, k);
    }

    public int beautifulSubstringsV2(String s, int k) {
        return new Method2.Solution().beautifulSubstrings(s, k);
    }

    /**
     * 解法 1 · 枚举
     * 美丽子串元辅音个数相等且乘积能被 $k$ 整除。 $n ≤ 1000$，枚举左右端点并维护元音计数即可，辅音数为长度减元音。 每次判断两个条件，总时间 $O(n^2)$。无需前缀哈希。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2947.Count%20Beautiful%20Substrings%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int beautifulSubstrings(String s, int k) {
                int n = s.length();
                int[] vs = new int[26];
                for (char c : "aeiou".toCharArray()) {
                    vs[c - 'a'] = 1;
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int vowels = 0;
                    for (int j = i; j < n; ++j) {
                        // 样例 1 中，观察本行执行后 vowels 的变化（节选）  0 → 1 → 2 → 2。
                        vowels += vs[s.charAt(j) - 'a'];
                        int consonants = j - i + 1 - vowels;
                        if (vowels == consonants && vowels * consonants % k == 0) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(／s／ + k)，空间 O(／s／ + k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2947.%20Count%20Beautiful%20Substrings%20I
     */
    public static class Method2 {
        public static class Solution {
          public int beautifulSubstrings(String s, int k) {
            final int root = getRoot(k);
            int ans = 0;
            int vowels = 0;
            int vowelsMinusConsonants = 0;
            // {(vowels, vowelsMinusConsonants): count}
            Map<Pair<Integer, Integer>, Integer> prefixCount = new HashMap<>();
            prefixCount.put(new Pair<>(0, 0), 1);

            for (final char c : s.toCharArray()) {
              if (isVowel(c)) {
                // 1. 样例 1 中，观察本行执行后 vowels 的变化（节选）  1 → 0。
                vowels = (vowels + 1) % root;
                ++vowelsMinusConsonants;
              } else {
                --vowelsMinusConsonants;
              }
              Pair<Integer, Integer> prefix = new Pair<>(vowels, vowelsMinusConsonants);
              // 2. 查 prefixCount 时，键 prefix 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              ans += prefixCount.getOrDefault(prefix, 0);
              prefixCount.merge(prefix, 1, Integer::sum);
            }

            return ans;
          }

          private boolean isVowel(char c) {
            return "aeiou".indexOf(c) != -1;
          }

          private int getRoot(int k) {
            for (int i = 1; i <= k; ++i)
              if (i * i % k == 0)
                return i;
            throw new IllegalArgumentException();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2947, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2947,\"name\":\"beautifulSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"baeyh\",2],\"expected\":2},{\"inputs\":[\"abba\",1],\"expected\":3},{\"inputs\":[\"bcdf\",1],\"expected\":0}]}";
}
