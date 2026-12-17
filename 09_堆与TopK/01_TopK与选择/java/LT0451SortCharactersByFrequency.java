package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 451 · 根据字符出现频率排序 / Sort Characters By Frequency · Medium
 * 配套笔记  ../LT_0451_堆与TopK_根据字符出现频率排序.md
 * 输出对象改为完整频率排序字符串。
 * 手算样例 1（参数列表 → 参考结果）  ["tree"] → "eert"
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #315
 * https://leetcode.cn/problems/sort-characters-by-frequency/
 * 哈希表 + 排序、Bucket Sort
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0451.Sort%20Characters%20By%20Frequency/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-characters-by-frequency.md
 */
public class LT0451SortCharactersByFrequency {
    public String frequencySort(String s) {
        return new Method1.Solution().frequencySort(s);
    }

    public String frequencySortV2(String s) {
        return new Method2.Solution().frequencySort(s);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。 哈希表统计频次，按次数降序排序，再把字符重复 $v$ 次拼接。 排序对象是不同字符而不是整个串，复杂度随字符集而非 $nlog n$ 的全串排序。 我们用哈希表 $cnt$ 统计字符串 $s$ 中每个字符出现的次数，然后将 $cnt$ 中的键值对按照出现次数降序排序，最后按照排序后的顺序拼接字符串即可。
     * 时间复杂度 O(n + k log k)，空间复杂度 O(n + k)。其中 n 为字符串 s 的长度，而 k 为不同字符的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0451.Sort%20Characters%20By%20Frequency/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String frequencySort(String s) {
                // 按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。 哈希表统计频次，按次数降序排序，再把字符重复 v 次拼接。 排序对象是不同字符而不是整个串，复杂度随字符集而非 n\log n 的全串排序。
                Map<Character, Integer> cnt = new HashMap<>(52);
                for (int i = 0; i < s.length(); ++i) {
                    // cnt 用 s.charAt(i) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(s.charAt(i), 1, Integer::sum);
                }
                List<Character> cs = new ArrayList<>(cnt.keySet());
                cs.sort((a, b) -> cnt.get(b) - cnt.get(a));
                StringBuilder ans = new StringBuilder();
                for (char c : cs) {
                    for (int v = cnt.get(c); v > 0; --v) {
                        ans.append(c);
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · Bucket Sort
     * Bucket sort avoids comparison-based sorting entirely. Since frequencies range from 1 to n (the string length), we create buckets indexed by frequency. Each bucket holds characters that appear exactly that many times. By iterating from the highest frequency bucket down to the lowest, we naturally process characters in the required order.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-characters-by-frequency.md
     */
    public static class Method2 {
        public static class Solution {
            public String frequencySort(String s) {
                Map<Character, Integer> count = new HashMap<>();
                for (char c : s.toCharArray()) {
                    // 1. 查 count 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(c, count.getOrDefault(c, 0) + 1);
                }

                List<List<Character>> buckets = new ArrayList<>(s.length() + 1);
                for (int i = 0; i <= s.length(); i++) {
                    // 2. 样例 1 中，观察本行执行后 buckets 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    buckets.add(new ArrayList<>());
                }

                for (Map.Entry<Character, Integer> entry : count.entrySet()) {
                    buckets.get(entry.getValue()).add(entry.getKey());
                }

                StringBuilder res = new StringBuilder();
                for (int i = s.length(); i > 0; i--) {
                    for (char c : buckets.get(i)) {
                        for (int j = 0; j < i; j++) {
                            res.append(c);
                        }
                    }
                }

                return res.toString();
            }
        }
    }


    /**
     * 解法 3 · 排序
     * To sort characters by frequency, we first need to know how often each character appears. Once we have the frequencies, we can sort the entire string using a custom comparator that prioritizes higher frequencies. Characters with the same frequency are sorted alphabetically for consistency.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-characters-by-frequency.md
     */
    public static class Method3 {
        public static class Solution {
            public String frequencySort(String s) {
                int[] count = new int[123];
                for (char c : s.toCharArray()) {
                    // count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[c]++;
                }

                Character[] chars = new Character[s.length()];
                for (int i = 0; i < s.length(); i++) {
                    chars[i] = s.charAt(i);
                }

                Arrays.sort(chars, (a, b) -> {
                    if (count[b] == count[a]) {
                        return a - b;
                    }
                    return count[b] - count[a];
                });

                StringBuilder result = new StringBuilder();
                for (char c : chars) {
                    result.append(c);
                }

                return result.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(451, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":451,\"name\":\"frequencySort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"tree\"],\"expected\":\"eert\"},{\"inputs\":[\"cccaaa\"],\"expected\":\"aaaccc\"},{\"inputs\":[\"Aabb\"],\"expected\":\"bbAa\"}]}";
}
