package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;
import java.util.HashMap;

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
 * LeetCode 2949 · 统计美丽子字符串 II / Count Beautiful Substrings II · Hard
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1967
 * https://leetcode.cn/problems/count-beautiful-substrings-ii/
 * 哈希计数
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2949.%20Count%20Beautiful%20Substrings%20II
 */
public class LT2949CountBeautifulSubstringsIi {
    public int beautifulSubstrings(String s, int k) {
        return new Method1.Solution().beautifulSubstrings(s, k);
    }

    /**
     * 解法 1 · 哈希计数
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(／s／ + k)，空间 O(／s／ + k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2949.%20Count%20Beautiful%20Substrings%20II
     */
    public static class Method1 {
        public static class Solution {
          // Same as 2947. Count Beautiful Substrings I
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
                vowels = (vowels + 1) % root;
                ++vowelsMinusConsonants;
              } else {
                --vowelsMinusConsonants;
              }
              Pair<Integer, Integer> prefix = new Pair<>(vowels, vowelsMinusConsonants);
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


    /**
     * 解法 2 · 哈希表
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2949_count_beautiful_substrings_ii/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            public long beautifulSubstrings(String s, int k) {
                long res = 0;
                int n = s.length();
                int l = 1;
                while ((l * l) % (4 * k) != 0) {
                    l++;
                }
                HashMap<Integer, Integer>[] seen = new HashMap[l];
                for (int i = 0; i < l; ++i) {
                    seen[i] = new HashMap<>();
                }
                int v = 0;
                seen[l - 1].put(0, 1);
                for (int i = 0; i < n; ++i) {
                    char c = s.charAt(i);
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                        v += 1;
                    } else {
                        v -= 1;
                    }
                    int cnt = seen[i % l].getOrDefault(v, 0);
                    res += cnt;
                    seen[i % l].put(v, cnt + 1);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2949, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2949,\"name\":\"beautifulSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"baeyh\",2],\"expected\":2},{\"inputs\":[\"abba\",1],\"expected\":3},{\"inputs\":[\"bcdf\",1],\"expected\":0}]}";
}
