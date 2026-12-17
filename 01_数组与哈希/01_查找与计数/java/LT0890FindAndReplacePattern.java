package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 890 · 查找和替换模式 / Find and Replace Pattern · Medium
 * 配套笔记  ../LT_0890_数组与哈希_查找和替换模式.md
 * 哈希表：每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
 * 手算样例 1（参数列表 → 参考结果）  [["abc","deq","mee","aqq","dkd","ccc"],"abb"] → ["mee","aqq"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #859
 * https://leetcode.cn/problems/find-and-replace-pattern/
 * 哈希表、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0890.Find%20and%20Replace%20Pattern/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-and-replace-pattern.cpp
 */
public class LT0890FindAndReplacePattern {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        return new Method1.Solution().findAndReplacePattern(words, pattern);
    }

    public List<String> findAndReplacePatternV2(String[] words, String pattern) {
        return new Method2.Solution().findAndReplacePattern(words, pattern);
    }

    /**
     * 解法 1 · 哈希表
     * 每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
     * 总输入字符数S，平均时间O(S)，辅助空间O(字符集大小)，返回匹配单词引用的列表另计。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0890.Find%20and%20Replace%20Pattern/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> findAndReplacePattern(String[] words, String pattern) {
                // 每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
                List<String> ans = new ArrayList<>();
                for (String word : words) {
                    if (match(word, pattern)) {
                        ans.add(word);
                    }
                }
                return ans;
            }

            private boolean match(String s, String t) {
                int[] m1 = new int[128];
                int[] m2 = new int[128];
                for (int i = 0; i < s.length(); ++i) {
                    // 样例 1 中，观察本行执行后 c1 的变化（节选）  a → b → c → d。
                    char c1 = s.charAt(i);
                    char c2 = t.charAt(i);
                    if (m1[c1] != m2[c2]) {
                        return false;
                    }
                    m1[c1] = i + 1;
                    m2[c2] = i + 1;
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n * l)，空间 O(1)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_890.java
     */
    public static class Method2 {
        public static class Solution {
        public List<String> findAndReplacePattern(String[] words, String pattern) {
            List<String> result = new ArrayList<>();
            for (String word : words) {
                Map<Character, Character> map = new HashMap<>();
                Set<Character> set = new HashSet<>();
                boolean match = true;
                for (int i = 0; i < pattern.length(); i++) {
                    if (map.containsKey(pattern.charAt(i))) {
                        if (word.charAt(i) != map.get(pattern.charAt(i))) {
                            match = false;
                            break;
                        }
                    } else {
                        // 样例 1 中，观察本行执行后 map 的变化（节选）  {a:a} → {a:a,b:b} → {a:d} → {a:d,b:e}。
                        map.put(pattern.charAt(i), word.charAt(i));
                        if (!set.add(word.charAt(i))) {
                            match = false;
                        }
                    }
                }
                if (match) {
                    result.add(word);
                }
            }
            return result;
        }

        }
    }


    /**
     * 解法 3 · 散列表实现
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/890.%20Find%20and%20Replace%20Pattern
     */
    public static class Method3 {
        public static class Solution {
          public List<String> findAndReplacePattern(String[] words, String pattern) {
            List<String> ans = new ArrayList<>();

            for (final String word : words)
              if (isIsomorphic(word, pattern))
                ans.add(word);

            return ans;
          }

          private boolean isIsomorphic(final String w, final String p) {
            Map<Character, Integer> map_w = new HashMap<>();
            Map<Character, Integer> map_p = new HashMap<>();

            for (Integer i = 0; i < w.length(); ++i)
              if (map_w.put(w.charAt(i), i) != map_p.put(p.charAt(i), i))
                return false;

            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(890, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":890,\"name\":\"findAndReplacePattern\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"abc\",\"deq\",\"mee\",\"aqq\",\"dkd\",\"ccc\"],\"abb\"],\"expected\":[\"mee\",\"aqq\"]},{\"inputs\":[[\"a\",\"b\",\"c\"],\"a\"],\"expected\":[\"a\",\"b\",\"c\"]}]}";
}
