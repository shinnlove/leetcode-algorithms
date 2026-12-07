package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 953 · 验证外星语词典 / Verifying an Alien Dictionary · Easy
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #580
 * https://leetcode.cn/problems/verifying-an-alien-dictionary/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0953.Verifying%20an%20Alien%20Dictionary/README.md
 */
public class LT0953VerifyingAnAlienDictionary {
    public boolean isAlienSorted(String[] words, String order) {
        return new Method1.Solution().isAlienSorted(words, order);
    }

    /**
     * 解法 1 · 按外星字母顺序比较
     * 按外星字母序判断单词是否非降。逐对比较相邻词当然可以，按位扫描也能一次判定：第 $i$ 位的外星序必须非降，且较短词在该位视为更小。若某一列所有相邻位都严格上升，则后续列不必再看。
     * 设 L 为所有单词总长度。按自定义序比较相邻词 O(L)；若实际实现排序，保守上界 O(N log N·最大词长)。辅助最多 O(L+字母表大小)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0953.Verifying%20an%20Alien%20Dictionary/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isAlienSorted(String[] words, String order) {
                int[] m = new int[26];
                for (int i = 0; i < 26; ++i) {
                    m[order.charAt(i) - 'a'] = i;
                }
                for (int i = 0; i < 20; ++i) {
                    int prev = -1;
                    boolean valid = true;
                    for (String x : words) {
                        int curr = i >= x.length() ? -1 : m[x.charAt(i) - 'a'];
                        if (prev > curr) {
                            return false;
                        }
                        if (prev == curr) {
                            valid = false;
                        }
                        prev = curr;
                    }
                    if (valid) {
                        break;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * If the words are sorted according to the alien dictionary order, they should remain in the same order after sorting. The key insight is that we can create a mapping from each character to its position in the alien alphabet, then use this mapping to define a custom comparator for sorting.
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/verifying-an-alien-dictionary.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isAlienSorted(String[] words, String order) {
                int[] orderIndex = new int[26];
                for (int i = 0; i < order.length(); i++)
                    orderIndex[order.charAt(i) - 'a'] = i;

                Comparator<String> compare = (w1, w2) -> {
                    for (int i = 0; i < Math.min(w1.length(), w2.length()); i++) {
                        if (w1.charAt(i) != w2.charAt(i))
                            return orderIndex[w1.charAt(i) - 'a'] - orderIndex[w2.charAt(i) - 'a'];
                    }
                    return w1.length() - w2.length();
                };

                String[] sortedWords = words.clone();
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(sortedWords, compare);
                return Arrays.equals(words, sortedWords);
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 代码使用递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/953.%20Verifying%20an%20Alien%20Dictionary
     */
    public static class Method3 {
        public static class Solution {
          public boolean isAlienSorted(String[] words, String order) {
            char[] map = new char[26]; // e.g. order = "bca" -> map = ['c', 'a', 'b']

            for (int i = 0; i < 26; ++i)
              map[order.charAt(i) - 'a'] = (char) (i + 'a');

            for (int i = 0; i + 1 < words.length; ++i)
              if (bigger(words[i], words[i + 1], map))
                return false;

            return true;
          }

          private boolean bigger(final String s1, final String s2, final char[] map) {
            for (int i = 0; i < s1.length() && i < s2.length(); ++i)
              if (s1.charAt(i) != s2.charAt(i))
                return map[s1.charAt(i) - 'a'] > map[s2.charAt(i) - 'a'];
            return s1.length() > s2.length();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(953, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":953,\"name\":\"isAlienSorted\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"hello\",\"leetcode\"],\"hlabcdefgijkmnopqrstuvwxyz\"],\"expected\":true},{\"inputs\":[[\"word\",\"world\",\"row\"],\"worldabcefghijkmnpqstuvxyz\"],\"expected\":false},{\"inputs\":[[\"apple\",\"app\"],\"abcdefghijklmnopqrstuvwxyz\"],\"expected\":false}]}";
}
