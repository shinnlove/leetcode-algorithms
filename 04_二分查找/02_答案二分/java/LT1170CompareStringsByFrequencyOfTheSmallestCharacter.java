package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
import java.util.Arrays;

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
 * LeetCode 1170 · 比较字符串最小字母出现频次 / Compare Strings by Frequency of the Smallest Character · Medium
 * 配套笔记  ../LT_1170_二分查找_比较字符串最小字母出现频次.md
 * 手算样例 1（参数列表 → 参考结果）  [["cbd"],["zaaaz"]] → [1]
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1788
 * https://leetcode.cn/problems/compare-strings-by-frequency-of-the-smallest-character/
 * 排序 + 二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1170.Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character
 */
public class LT1170CompareStringsByFrequencyOfTheSmallestCharacter {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        return new Method1.Solution().numSmallerByFrequency(queries, words);
    }

    public int[] numSmallerByFrequencyV2(String[] queries, String[] words) {
        return new Method2.Solution().numSmallerByFrequency(queries, words);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 每个查询要数 $words$ 中 $f$ 值严格更大的个数。对每个查询扫描全部 $words$ 为 $O(qn)$。先把每个 $f(w)$ 算出并排序，查询时二分第一个大于 $f(q)$ 的位置，右侧长度即为答案。 $f$ 只依赖最小字母的次数，对短串线性可求。
     * 时间复杂度 O((n + q)M)，空间复杂度 O(n)。其中 n 和 q 分别是数组 words 和 queries 的长度，而 M 是字符串的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1170.Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] numSmallerByFrequency(String[] queries, String[] words) {
                int n = words.length;
                int[] nums = new int[n];
                for (int i = 0; i < n; ++i) {
                    nums[i] = f(words[i]);
                }
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int x = f(queries[i]);
                    int l = 0, r = n;
                    while (l < r) {
                        // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        int mid = (l + r) >> 1;
                        if (nums[mid] > x) {
                            // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }
                    ans[i] = n - l;
                }
                return ans;
            }

            private int f(String s) {
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    ++cnt[s.charAt(i) - 'a'];
                }
                for (int x : cnt) {
                    if (x > 0) {
                        return x;
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character
     */
    public static class Method2 {
        public static class Solution {
          public int[] numSmallerByFrequency(String[] queries, String[] words) {
            int[] ans = new int[queries.length];
            int[] wordsFreq = new int[words.length];

            for (int i = 0; i < words.length; ++i)
              wordsFreq[i] = f(words[i]);
            // 1. 先使 wordsFreq 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(wordsFreq);

            for (int i = 0; i < queries.length; ++i) {
              final int freq = f(queries[i]);
              ans[i] = words.length - firstGreater(wordsFreq, 0, wordsFreq.length, freq);
            }

            return ans;
          }

          private int f(final String word) {
            int count = 0;
            char currentChar = 'z' + 1;

            for (final char c : word.toCharArray())
              if (c < currentChar) {
                // 2. 样例 1 中，观察本行执行后 currentChar 的变化（节选）  z → a → c → b。
                currentChar = c;
                count = 1;
              } else if (c == currentChar) {
                ++count;
              }

            return count;
          }

          private int firstGreater(int[] nums, int l, int r, int value) {
            while (l < r) {
              final int m = (l + r) / 2;
              if (nums[m] > value)
                r = m;
              else
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }
            return l;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、排序
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1170.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Use binary search when finding counts
         * Time: O(n^logn) where m is the size of queries and n is the size of words
         * Space: O(max(m, n) where m is the size of queries and n is the size of words)
         */
        public int[] numSmallerByFrequency(String[] queries, String[] words) {
            int[] queriesMinFrequecies = new int[queries.length];
            for (int i = 0; i < queries.length; i++) {
                queriesMinFrequecies[i] = computeLowestFrequency(queries[i]);
            }

            int[] wordsMinFrequecies = new int[words.length];
            for (int i = 0; i < words.length; i++) {
                wordsMinFrequecies[i] = computeLowestFrequency(words[i]);
            }
            // 1. 先使 wordsMinFrequecies 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(wordsMinFrequecies);

            int[] result = new int[queries.length];
            for (int i = 0; i < result.length; i++) {
                result[i] = binarySearch(wordsMinFrequecies, queriesMinFrequecies[i]);
            }
            return result;
        }

        private int binarySearch(int[] nums, int target) {
            int left = 0;
            // 2. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int right = nums.length - 1;
            while (left <= right) {
                // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                int mid = (left + right) / 2;
                if (nums[mid] <= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return nums.length - left;
        }

        private int computeLowestFrequency(String string) {
            char[] str = string.toCharArray();
            Arrays.sort(str);
            // 4. 样例 1 中，观察本行执行后 sortedString 的变化（节选）  "bcd" → "aaazz"。
            String sortedString = new String(str);
            int frequency = 1;
            for (int i = 1; i < sortedString.length(); i++) {
                if (sortedString.charAt(i) == sortedString.charAt(0)) {
                    frequency++;
                } else {
                    break;
                }
            }
            return frequency;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1170, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1170,\"name\":\"numSmallerByFrequency\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"cbd\"],[\"zaaaz\"]],\"expected\":[1]},{\"inputs\":[[\"bbb\",\"cc\"],[\"a\",\"aa\",\"aaa\",\"aaaa\"]],\"expected\":[1,2]}]}";
}
