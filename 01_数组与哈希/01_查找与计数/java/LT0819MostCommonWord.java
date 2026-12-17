package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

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
 * LeetCode 819 · 最常见的单词 / Most Common Word · Easy
 * 配套笔记  ../LT_0819_数组与哈希_最常见的单词.md
 * 正则匹配/双指针 + 哈希表：正则只取连续字母，先转小写，标点作为分隔符而不是简单删除。跳过禁用词，统计剩余词频并选最大者。
 * 手算样例 1（参数列表 → 参考结果）  ["Bob hit a ball, the hit BALL flew far after it was hit.",["hit"]] → "ball"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #720
 * https://leetcode.cn/problems/most-common-word/
 * 正则匹配/双指针 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0819.Most%20Common%20Word/README.md
 */
public class LT0819MostCommonWord {
    public String mostCommonWord(String paragraph, String[] banned) {
        return new Method1.Solution().mostCommonWord(paragraph, banned);
    }

    /**
     * 解法 1 · 正则匹配/双指针 + 哈希表
     * 正则只取连续字母，先转小写，标点作为分隔符而不是简单删除。跳过禁用词，统计剩余词频并选最大者。 正则匹配（或双指针）找出所有单词，用哈希表统计每个单词出现的频率，找到出现未在 banned 中出现且频率最大的单词。
     * 段落字符数n、禁用词总字符数b：平均时间O(n+b)，辅助空间O(n+b)，含小写副本和保存的词。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0819.Most%20Common%20Word/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static Pattern pattern = Pattern.compile("[a-z]+");

            public String mostCommonWord(String paragraph, String[] banned) {
                Set<String> bannedWords = new HashSet<>();
                for (String word : banned) {
                    bannedWords.add(word);
                }
                Map<String, Integer> counter = new HashMap<>();
                Matcher matcher = pattern.matcher(paragraph.toLowerCase());
                while (matcher.find()) {
                    // 1. 样例 1 中，观察本行执行后 word 的变化（节选）  "bob" → "hit" → "a" → "ball"。
                    String word = matcher.group();
                    if (bannedWords.contains(word)) {
                        continue;
                    }
                    // 2. 查 counter 时，键 word 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    counter.put(word, counter.getOrDefault(word, 0) + 1);
                }
                // 3. 给 max 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int max = Integer.MIN_VALUE;
                String ans = null;
                for (Map.Entry<String, Integer> entry : counter.entrySet()) {
                    if (entry.getValue() > max) {
                        max = entry.getValue();
                        ans = entry.getKey();
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0819_most_common_word/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String mostCommonWord(String paragraph, String[] banned) {
                paragraph = paragraph.replaceAll("\\p{Punct}", " ").toLowerCase();
                String[] a = paragraph.split(" ");
                for (int i = 0; i < banned.length; i++) {
                    banned[i] = banned[i].toLowerCase();
                }
                Map<String, Integer> map = new HashMap<>();
                for (String s : a) {
                    // 查 map 时，键 s 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    int x = map.getOrDefault(s, 0);
                    map.put(s, x + 1);
                }
                for (String s : banned) {
                    map.remove(s);
                    map.remove("");
                }
                return Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
            }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * 与首解相比，省去正则匹配。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/28-string/1-Basic/0819-most-common-word/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public String mostCommonWord(String paragraph, String[] banned) {
                Set<String> set = new HashSet<>(Arrays.asList(banned));
                Map<String, Integer> map = new HashMap<>();
                String[] ps = paragraph.toLowerCase().split("[^a-z]");
                // 注意会有空的字符串出现
                // System.out.println(Arrays.toString(ps));
                for (String p : ps) {
                    if ("".equals(p)) {
                        continue;
                    }
                    if (!set.contains(p)) {
                        if (map.containsKey(p)) {
                            map.put(p, map.get(p) + 1);
                        } else {
                            map.put(p, 1);
                        }
                    }
                }
                int max = 0;
                String mcw = "";
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if (entry.getValue() > max) {
                        // 样例 1 中，观察本行执行后 max 的变化（节选）  1 → 2。
                        max = entry.getValue();
                        mcw = entry.getKey();
                    }
                }
                return mcw;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(819, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":819,\"name\":\"mostCommonWord\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"Bob hit a ball, the hit BALL flew far after it was hit.\",[\"hit\"]],\"expected\":\"ball\"},{\"inputs\":[\"a.\",[]],\"expected\":\"a\"}]}";
}
