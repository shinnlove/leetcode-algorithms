package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.Arrays;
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
 * LeetCode 3438 · 找到字符串中合法的相邻数字 / Find Valid Pair of Adjacent Digits in String · Easy
 * 配套笔记  ../LT_3438_字符串专项_找到字符串中合法的相邻数字.md
 * 手算样例 1（参数列表 → 参考结果）  ["2523533"] → "23"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1833
 * https://leetcode.cn/problems/find-valid-pair-of-adjacent-digits-in-string/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3438.Find%20Valid%20Pair%20of%20Adjacent%20Digits%20in%20String/README.md
 */
public class LT3438FindValidPairOfAdjacentDigitsInString {
    public String findValidPair(String s) {
        return new Method1.Solution().findValidPair(s);
    }

    /**
     * 解法 1 · 计数
     * 合法对要求两数字不同，且各自在全串中的出现次数恰好等于该数字本身。 $|s|≤ 100$，先计数再扫相邻对即可。 若边扫边计数，右侧尚未出现的数字会把频次算错。 先用长为 $10$ 的数组统计全局频次，再按从左到右的相邻对检查 $x\neq y$ 且 $cnt[x]=x$、 $cnt[y]=y$，返回第一对。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 \Sigma 为字符串 s 中出现的字符集，本题中 \Sigma = \{1, 2, \ldots, 9\}。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3438.Find%20Valid%20Pair%20of%20Adjacent%20Digits%20in%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String findValidPair(String s) {
                int[] cnt = new int[10];
                for (char c : s.toCharArray()) {
                    // cnt 以 c - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[c - '0'];
                }
                for (int i = 1; i < s.length(); ++i) {
                    int x = s.charAt(i - 1) - '0';
                    int y = s.charAt(i) - '0';
                    if (x != y && cnt[x] == x && cnt[y] == y) {
                        return s.substring(i - 1, i + 1);
                    }
                }
                return "";
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3438.java
     */
    public static class Method2 {
        public static class Solution {
        public String findValidPair(String s) {
            Map<Integer, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                int val = Character.getNumericValue(c);
                // 1. 查 map 时，键 val 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(val, map.getOrDefault(val, 0) + 1);
            }
            for (int i = 0; i < s.length() - 1; i++) {
                // 2. 样例 1 中，观察本行执行后 val 的变化（节选）  2 → 5 → 2。
                int val = Character.getNumericValue(s.charAt(i));
                int nextVal = Character.getNumericValue(s.charAt(i + 1));
                if (val != nextVal && val == map.get(val) && nextVal == map.get(nextVal)) {
                    return val + "" + nextVal + "";
                }
            }
            return "";
        }

        }
    }


    /**
     * 解法 3 · 字符编码表实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3438_find_valid_pair_of_adjacent_digits_in_string/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            String findValidPair(String s) {
                int[] t = new int[26];
                Arrays.fill(t, 0);
                for (int i = 0; i < s.length(); ++i) {
                    // t 以 s.charAt(i) - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    t[s.charAt(i) - '0']++;
                }
                for (int i = 1; i < s.length(); ++i) {
                    if (s.charAt(i - 1) == s.charAt(i)
                            || t[s.charAt(i - 1) - '0'] != s.charAt(i - 1) - '0'
                            || t[s.charAt(i) - '0'] != s.charAt(i) - '0') {
                        continue;
                    }
                    return s.substring(i - 1, i + 1);
                }
                return "";
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3438, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3438,\"name\":\"findValidPair\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2523533\"],\"expected\":\"23\"},{\"inputs\":[\"221\"],\"expected\":\"21\"},{\"inputs\":[\"22\"],\"expected\":\"\"}]}";
}
