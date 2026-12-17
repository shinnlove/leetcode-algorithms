package com.shinnlove.springall.algorithm.leetcode.string_17.matching;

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
 * LeetCode 1408 · 数组中的字符串匹配 / String Matching in an Array · Easy
 * 配套笔记  ../LT_1408_字符串专项_数组中的字符串匹配.md
 * 手算样例 1（参数列表 → 参考结果）  [["mass","as","hero","superhero"]] → ["as","hero"]
 * 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
 * 17_字符串专项 / 04_模式匹配 · 全局 #827
 * https://leetcode.cn/problems/string-matching-in-an-array/
 * 暴力枚举、排序、Knuth-Morris-Pratt (KMP) Algorithm
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1408.String%20Matching%20in%20an%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/string-matching-in-an-array.md
 */
public class LT1408StringMatchingInAnArray {
    public List<String> stringMatching(String[] words) {
        return new Method1.Solution().stringMatching(words);
    }

    public List<String> stringMatchingV2(String[] words) {
        return new Method2.Solution().stringMatching(words);
    }

    public List<String> stringMatchingV3(String[] words) {
        return new Method3.Solution().stringMatching(words);
    }

    /**
     * 解法 1 · 暴力枚举
     * $n≤ 100$ 且每个词长度不超过 $30$，对每个词检查它是否出现在其余某个词中，时间约为 $O(n^2L^2)$，约束下可以接受。 不必构造字典树或 KMP：词互不相同，直接双重枚举并用子串判定即可收集答案。 我们直接枚举所有的字符串 $words[i]$，判断其是否为其他字符串的子串，如果是，将其加入答案。
     * 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为字符串数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1408.String%20Matching%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> stringMatching(String[] words) {
                List<String> ans = new ArrayList<>();
                int n = words.length;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i != j && words[j].contains(words[i])) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["as"] → ["as","hero"]。
                            ans.add(words[i]);
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * A shorter word can only be a substring of a longer word, never the other way around. By sorting words by length, we only need to check each word against longer words that come after it. This gives a minor optimization by reducing unnecessary comparisons, though the worst-case complexity remains the same.
     * 时间: O(n ^ 2 * m ^ 2) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/string-matching-in-an-array.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> stringMatching(String[] words) {
                List<String> res = new ArrayList<>();
                // 1. 直接重排 words 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(words, Comparator.comparingInt(String::length));

                for (int i = 0; i < words.length; i++) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < words.length; j++) {
                        if (words[j].contains(words[i])) {
                            // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  ["as"] → ["as","hero"]。
                            res.add(words[i]);
                            break;
                        }
                    }
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · Knuth-Morris-Pratt (KMP) Algorithm
     * Instead of using the built-in substring search, we can use the KMP algorithm which preprocesses the pattern to enable efficient matching. KMP builds a "longest proper prefix which is also suffix" (LPS) array that allows us to skip characters during mismatches rather than starting over. This improves substring matching to linear time in the combined length of the strings.
     * 时间: O(n ^ 2 * m) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/string-matching-in-an-array.md
     */
    public static class Method3 {
        public static class Solution {
            public List<String> stringMatching(String[] words) {
                List<String> res = new ArrayList<>();
                // 1. 直接重排 words 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(words, Comparator.comparingInt(String::length));

                for (int i = 0; i < words.length; i++) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < words.length; j++) {
                        if (kmp(words[j], words[i]) != -1) {
                            // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  ["as"] → ["as","hero"]。
                            res.add(words[i]);
                            break;
                        }
                    }
                }

                return res;
            }

            private int kmp(String word1, String word2) {
                int[] lps = new int[word2.length()];
                int prevLPS = 0, i = 1;

                while (i < word2.length()) {
                    if (word2.charAt(i) == word2.charAt(prevLPS)) {
                        lps[i] = prevLPS + 1;
                        prevLPS++;
                        i++;
                    } else if (prevLPS == 0) {
                        lps[i] = 0;
                        i++;
                    } else {
                        prevLPS = lps[prevLPS - 1];
                    }
                }

                i = 0;
                int j = 0;
                while (i < word1.length()) {
                    if (word1.charAt(i) == word2.charAt(j)) {
                        i++;
                        j++;
                    } else {
                        if (j == 0) {
                            i++;
                        } else {
                            j = lps[j - 1];
                        }
                    }

                    if (j == word2.length()) {
                        return i - word2.length();
                    }
                }

                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1408, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1408,\"name\":\"stringMatching\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"mass\",\"as\",\"hero\",\"superhero\"]],\"expected\":[\"as\",\"hero\"]},{\"inputs\":[[\"leetcode\",\"et\",\"code\"]],\"expected\":[\"et\",\"code\"]},{\"inputs\":[[\"blue\",\"green\",\"bu\"]],\"expected\":[]}]}";
}
