package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.TreeMap;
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
 * LeetCode 1859 · 将句子排序 / Sorting the Sentence · Easy
 * 配套笔记  ../LT_1859_字符串专项_将句子排序.md
 * 手算样例 1（参数列表 → 参考结果）  ["is2 sentence4 This1 a3"] → "This is a sentence"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1486
 * https://leetcode.cn/problems/sorting-the-sentence/
 * 字符串分割、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1859.Sorting%20the%20Sentence/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1859.%20Sorting%20the%20Sentence
 */
public class LT1859SortingTheSentence {
    public String sortSentence(String s) {
        return new Method1.Solution().sortSentence(s);
    }

    public String sortSentenceV2(String s) {
        return new Method2.Solution().sortSentence(s);
    }

    /**
     * 解法 1 · 字符串分割
     * 打乱后的单词末尾带有原位置编号，需要还原句子。编号范围与单词数一致，一次放置即可。 按空格切开后，用末位数字减一作为下标写入数组，去掉数字再按序拼接。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1859.Sorting%20the%20Sentence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String sortSentence(String s) {
                String[] ws = s.split(" ");
                int n = ws.length;
                String[] ans = new String[n];
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 w 的变化（节选）  "is2" → "sentence4" → "This1" → "a3"。
                    String w = ws[i];
                    ans[w.charAt(w.length() - 1) - '1'] = w.substring(0, w.length() - 1);
                }
                return String.join(" ", ans);
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1859.%20Sorting%20the%20Sentence
     */
    public static class Method2 {
        public static class Solution {
          public String sortSentence(String s) {
            String[] words = s.split(" ");

            Arrays.sort(words, (a, b) -> a.charAt(a.length() - 1) - b.charAt(b.length() - 1));

            StringBuilder sb = new StringBuilder(trim(words[0]));

            for (int i = 1; i < words.length; ++i)
              sb.append(" ").append(trim(words[i]));

            return sb.toString();
          }

          private String trim(final String s) {
            return s.substring(0, s.length() - 1);
          }
        }
    }


    /**
     * 解法 3 · 有序索引实现
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1801_1900/s1859_sorting_the_sentence/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String sortSentence(String s) {
                String[] words = s.split(" ");
                TreeMap<Integer, String> treeMap = new TreeMap<>();
                for (String word : words) {
                    // 样例 1 中，观察本行执行后 key 的变化（节选）  2 → 4 → 1 → 3。
                    int key = Integer.parseInt(word.charAt(word.length() - 1) + "");
                    treeMap.put(key, word.substring(0, word.length() - 1));
                }
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<Integer, String> entry : treeMap.entrySet()) {
                    sb.append(entry.getValue());
                    sb.append(" ");
                }
                return sb.substring(0, sb.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1859, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1859,\"name\":\"sortSentence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"is2 sentence4 This1 a3\"],\"expected\":\"This is a sentence\"},{\"inputs\":[\"Myself2 Me1 I4 and3\"],\"expected\":\"Me Myself and I\"}]}";
}
