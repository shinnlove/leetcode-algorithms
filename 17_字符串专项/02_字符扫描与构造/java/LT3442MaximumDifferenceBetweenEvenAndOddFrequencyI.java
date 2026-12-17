package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 3442 · 奇偶频次间的最大差值 I / Maximum Difference Between Even and Odd Frequency I · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1110
 * https://leetcode.cn/problems/maximum-difference-between-even-and-odd-frequency-i/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3442.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20I/README.md
 */
public class LT3442MaximumDifferenceBetweenEvenAndOddFrequencyI {
    public int maxDifference(String s) {
        return new Method1.Solution().maxDifference(s);
    }

    /**
     * 解法 1 · 计数
     * 只要最大奇数频次减去最小偶数频次。字符串只含小写字母，计数一次即可。 无需枚举子串，题面针对整串的频次。 用计数器扫一遍，奇数频次取最大，偶数频次取最小，作差返回。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符集，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3442.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDifference(String s) {
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    ++cnt[c - 'a'];
                }
                int a = 0, b = 1 << 30;
                for (int v : cnt) {
                    if (v % 2 == 1) {
                        a = Math.max(a, v);
                    } else if (v > 0) {
                        b = Math.min(b, v);
                    }
                }
                return a - b;
            }
        }
    }


    /**
     * 解法 2 · 计数 (优化)
     * Instead of checking all pairs, we can observe that to maximize `odd - even`, we should pick the largest odd frequency and the smallest even frequency. This gives us the optimal answer in a single pass through the frequency counts.
     * 时间: O(n) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-difference-between-even-and-odd-frequency-i.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxDifference(String s) {
                int[] count = new int[26];
                for (char c : s.toCharArray()) {
                    count[c - 'a']++;
                }

                int oddMax = 0, evenMin = s.length();
                for (int c : count) {
                    if ((c & 1) == 1) {
                        oddMax = Math.max(oddMax, c);
                    } else if (c > 0) {
                        evenMin = Math.min(evenMin, c);
                    }
                }

                return oddMax - evenMin;
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3442.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxDifference(String s) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            int oddHighest = 0;
            int evenLowest = s.length();
            for (char c : map.keySet()) {
                if (map.get(c) % 2 == 0) {
                    evenLowest = Math.min(evenLowest, map.get(c));
                } else {
                    oddHighest = Math.max(oddHighest, map.get(c));
                }
            }
            return oddHighest - evenLowest;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3442, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3442,\"name\":\"maxDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaaaabbc\"],\"expected\":3},{\"inputs\":[\"abcabcab\"],\"expected\":1}]}";
}
