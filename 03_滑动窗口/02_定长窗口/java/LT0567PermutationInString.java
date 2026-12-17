package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;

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
 * LeetCode 567 · 字符串的排列 / Permutation in String · Medium
 * 配套笔记  ../LT_0567_滑动窗口_字符串的排列.md
 * 从返回全部位置改为只判断存在。
 * 手算样例 1（参数列表 → 参考结果）  ["ab","eidbaooo"] → true
 * 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
 * 03_滑动窗口 / 02_定长窗口 · 全局 #287
 * https://leetcode.cn/problems/permutation-in-string/
 * 滑动窗口、Hash Table、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0567.Permutation%20in%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-string.md
 */
public class LT0567PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        return new Method1.Solution().checkInclusion(s1, s2);
    }

    public boolean checkInclusionV2(String s1, String s2) {
        return new Method2.Solution().checkInclusion(s1, s2);
    }

    public boolean checkInclusionV3(String s1, String s2) {
        return new Method3.Solution().checkInclusion(s1, s2);
    }

    /**
     * 解法 1 · 滑动窗口
     * 判断 $s2$ 是否包含 $s1$ 的某个排列，即是否存在长度 $|s1|$ 的窗口与 $s1$ 字母计数相同。枚举窗口再排序比较偏慢。 滑动窗口维护与 $s1$ 的差额计数，并用 $need$ 记录尚有多少字符未对齐。右端纳入、左端滑出，当 $need=0$ 即找到排列。窗口长度固定，一次扫描完成。 我们用一个数组 $cnt$ 记录当前需要匹配的字符及其个数，用一个变量 $need$ 记录当前还需要匹配的字符种类数，初始时 $cnt$ 为字符串 $s1$ 中各字符出现次数，而 $need$ 为 $s1$ 中不同字符的个数。 然后我们遍历字符串 $s2$，对于每个字符，我们将其在 $cnt$ 中的对应值减一，如果减一后的值等于 $0$，说明当前字符在 $s1$ 中出现次数已经满足要求，我们将 $need$ 减一。
     * 时间复杂度 O(m + n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 s1 和 s2 的长度，而 \Sigma 是字符集，这道题中字符集为小写字母，所以空间复杂度是常数级别的。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0567.Permutation%20in%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkInclusion(String s1, String s2) {
                // 判断 s2 是否包含 s1 的某个排列，即是否存在长度 |s1| 的窗口与 s1 字母计数相同。枚举窗口再排序比较偏慢。 滑动窗口维护与 s1 的差额计数，并用 need 记录尚有多少字符未对齐。右端纳入、左端滑出，当 need=0 即找到排列。窗口长度固定，一次扫描完成。
                int need = 0;
                int[] cnt = new int[26];
                for (char c : s1.toCharArray()) {
                    if (++cnt[c - 'a'] == 1) {
                        ++need;
                    }
                }
                int m = s1.length(), n = s2.length();
                for (int i = 0; i < n; ++i) {
                    int c = s2.charAt(i) - 'a';
                    if (--cnt[c] == 0) {
                        --need;
                    }
                    // 边界自测  令 i 恰好等于 m，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (i >= m) {
                        c = s2.charAt(i - m) - 'a';
                        if (++cnt[c] == 1) {
                            ++need;
                        }
                    }
                    if (need == 0) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · Hash Table
     * We first count the characters in `s1`, since any valid substring in `s2` must match these exact frequencies. Then, for every starting point in `s2`, we build a frequency map as we extend the substring. If we ever exceed the needed count for a character, we stop early because the substring can no longer be a valid permutation. If all character counts match exactly, we have found a valid permutation. This method is much clean…
     * 时间: O(n * m) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-string.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean checkInclusion(String s1, String s2) {
                Map<Character, Integer> count1 = new HashMap<>();
                for (char c : s1.toCharArray()) {
                    // 1. 查 count1 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count1.put(c, count1.getOrDefault(c, 0) + 1);
                }

                int need = count1.size();
                for (int i = 0; i < s2.length(); i++) {
                    Map<Character, Integer> count2 = new HashMap<>();
                    int cur = 0;
                    for (int j = i; j < s2.length(); j++) {
                        char c = s2.charAt(j);
                        // 2. 查 count2 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        count2.put(c, count2.getOrDefault(c, 0) + 1);

                        if (count1.getOrDefault(c, 0) < count2.get(c)) {
                            break;
                        }

                        if (count1.getOrDefault(c, 0) == count2.get(c)) {
                            // 3. 样例 1 中，观察本行执行后 cur 的变化（节选）  1 → 2。
                            cur++;
                        }

                        if (cur == need) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The brute-force approach tries every possible substring of `s2` and checks whether it is a permutation of `s1`. To do this, we sort `s1` once, and then for each substring of `s2`, we sort it and compare. If the sorted substring matches the sorted `s1`, it means the substring contains exactly the same characters. This method is simple to understand but very slow because it examines all substrings and sorts each one.
     * 时间: O(n ^ 3 log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-string.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean checkInclusion(String s1, String s2) {
                char[] s1Arr = s1.toCharArray();
                // 1. 直接重排 s1Arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(s1Arr);
                String sortedS1 = new String(s1Arr);

                for (int i = 0; i < s2.length(); i++) {
                    for (int j = i; j < s2.length(); j++) {
                        char[] subStrArr = s2.substring(i, j + 1).toCharArray();
                        // 2. 直接重排 subStrArr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                        Arrays.sort(subStrArr);
                        String sortedSubStr = new String(subStrArr);

                        if (sortedSubStr.equals(sortedS1)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(567, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":567,\"name\":\"checkInclusion\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ab\",\"eidbaooo\"],\"expected\":true},{\"inputs\":[\"ab\",\"eidboaoo\"],\"expected\":false}]}";
}
