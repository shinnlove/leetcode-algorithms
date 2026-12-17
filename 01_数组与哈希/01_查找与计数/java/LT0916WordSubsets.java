package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 916 · 单词子集 / Word Subsets · Medium
 * 配套笔记  ../LT_0916_数组与哈希_单词子集.md
 * 手算样例 1（参数列表 → 参考结果）  [["amazon","apple","facebook","google","leetcode"],["e","o"]] → ["facebook","google","leetcode"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #748
 * https://leetcode.cn/problems/word-subsets/
 * 计数、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0916.Word%20Subsets/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-subsets.md
 */
public class LT0916WordSubsets {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        return new Method1.Solution().wordSubsets(words1, words2);
    }

    public String[] wordSubsetsV2(String[] words1, String[] words2) {
        return new Method2.Solution().wordSubsets(words1, words2);
    }

    /**
     * 解法 1 · 计数
     * $a$ 要覆盖 $words2$ 中每一个词的字母需求。对每个 $a$ 逐个检查每个 $b$ 仍可，但 $b$ 之间的约束可以合并：每个字母取 $words2$ 中的最大需求，得到一份总约束 $cnt$，再对 $a$ 做一次计数比较即可。 遍历 $words2$ 中的每个单词 `b`，统计每个字母出现的最大次数，记为 $cnt$。 然后遍历 `words1` 中的每个单词 `a`，统计每个字母出现的次数，记为 `t`。如果 $cnt$ 中的每个字母的出现次数都不大于 `t` 中的出现次数，则 `a` 是通用单词，将其加入答案。
     * 时间复杂度 O(L)。其中 L 为 words1 和 words2 中所有单词的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0916.Word%20Subsets/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> wordSubsets(String[] words1, String[] words2) {
                // a 要覆盖 words2 中每一个词的字母需求。对每个 a 逐个检查每个 b 仍可，但 b 之间的约束可以合并：每个字母取 words2 中的最大需求，得到一份总约束 cnt，再对 a 做一次计数比较即可。
                int[] cnt = new int[26];
                for (String b : words2) {
                    int[] t = new int[26];
                    for (int i = 0; i < b.length(); ++i) {
                        // 1. t 以 b.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        t[b.charAt(i) - 'a']++;
                    }
                    for (int i = 0; i < 26; ++i) {
                        cnt[i] = Math.max(cnt[i], t[i]);
                    }
                }
                List<String> ans = new ArrayList<>();
                for (String a : words1) {
                    int[] t = new int[26];
                    for (int i = 0; i < a.length(); ++i) {
                        // 2. t 以 a.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        t[a.charAt(i) - 'a']++;
                    }
                    boolean ok = true;
                    for (int i = 0; i < 26; ++i) {
                        if (cnt[i] > t[i]) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["facebook"] → ["facebook","google"] → ["facebook","google","leetcode"]。
                        ans.add(a);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A word from `words1` is "universal" if every word in `words2` is a subset of it. For a word to be a subset of another, every character must appear at least as many times in the target word. The straightforward approach is to check each word in `words1` against all words in `words2`, comparing character frequencies to determine if all `words2` words are subsets of `words1`.
     * 时间: O(N * n + N * M * m) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-subsets.md
     */
    public static class Method2 {
        public static class Solution {
            public String[] wordSubsets(String[] words1, String[] words2) {
                List<String> res = new ArrayList<>();

                for (String w1 : words1) {
                    int[] count1 = new int[26];
                    for (char c : w1.toCharArray()) count1[c - 'a']++;

                    boolean isSubset = true;
                    for (String w2 : words2) {
                        int[] count2 = new int[26];
                        for (char c : w2.toCharArray()) count2[c - 'a']++;

                        for (int i = 0; i < 26; i++) {
                            if (count2[i] > count1[i]) {
                                isSubset = false;
                                break;
                            }
                        }

                        if (!isSubset) break;
                    }

                    if (isSubset) res.add(w1);
                }

                return res.toArray(new String[0]);
            }
        }
    }


    /**
     * 解法 3 · 哈希计数
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/916.%20Word%20Subsets
     */
    public static class Method3 {
        public static class Solution {
          public List<String> wordSubsets(String[] A, String[] B) {
            List<String> ans = new ArrayList<>();
            int[] countB = new int[26];

            for (final String b : B) {
              int[] temp = counter(b);
              for (int i = 0; i < 26; ++i)
                countB[i] = Math.max(countB[i], temp[i]);
            }

            for (final String a : A)
              if (isUniversal(counter(a), countB))
                ans.add(a);

            return ans;
          }

          private int[] counter(final String s) {
            int[] count = new int[26];
            for (char c : s.toCharArray())
              // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[c - 'a'];
            return count;
          }

          private boolean isUniversal(int[] countA, int[] countB) {
            for (int i = 0; i < 26; ++i)
              if (countA[i] < countB[i])
                return false;
            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(916, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":916,\"name\":\"wordSubsets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"amazon\",\"apple\",\"facebook\",\"google\",\"leetcode\"],[\"e\",\"o\"]],\"expected\":[\"facebook\",\"google\",\"leetcode\"]},{\"inputs\":[[\"amazon\",\"apple\",\"facebook\",\"google\",\"leetcode\"],[\"lc\",\"eo\"]],\"expected\":[\"leetcode\"]},{\"inputs\":[[\"acaac\",\"cccbb\",\"aacbb\",\"caacc\",\"bcbbb\"],[\"c\",\"cc\",\"b\"]],\"expected\":[\"cccbb\"]}]}";
}
