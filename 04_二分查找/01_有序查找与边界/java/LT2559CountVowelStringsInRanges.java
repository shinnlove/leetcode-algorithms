package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2559 · 统计范围内的元音字符串数 / Count Vowel Strings in Ranges · Medium
 * 配套笔记  ../LT_2559_二分查找_统计范围内的元音字符串数.md
 * 手算样例 1（参数列表 → 参考结果）  [["aba","bcb","ece","aa","e"],[[0,2],[1,4],[1,1]]] → [2,3,0]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1208
 * https://leetcode.cn/problems/count-vowel-strings-in-ranges/
 * 预处理 + 二分查找、前缀和、前缀和 + Bitmask
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-vowel-strings-in-ranges.md
 */
public class LT2559CountVowelStringsInRanges {
    public int[] vowelStrings(String[] words, int[][] queries) {
        return new Method1.Solution().vowelStrings(words, queries);
    }

    public int[] vowelStringsV2(String[] words, int[][] queries) {
        return new Method2.Solution().vowelStrings(words, queries);
    }

    public int[] vowelStringsV3(String[] words, int[][] queries) {
        return new Method3.Solution().vowelStrings(words, queries);
    }

    /**
     * 解法 1 · 预处理 + 二分查找
     * 若干区间查询：有多少单词首尾都是元音。每次现场判断区间内每个单词， $q$ 与 $n$ 达 $10^5$ 时过慢。 预处理出所有满足条件的下标，有序存放。一次查询变成“有多少下标落在 $[l,r]$”，两次二分之差即可。
     * 时间复杂度 O(n + m log n)，空间复杂度 O(n)。其中 n 和 m 分别是数组 words 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> nums = new ArrayList<>();

            public int[] vowelStrings(String[] words, int[][] queries) {
                Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
                for (int i = 0; i < words.length; ++i) {
                    char a = words[i].charAt(0), b = words[i].charAt(words[i].length() - 1);
                    if (vowels.contains(a) && vowels.contains(b)) {
                        // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [0] → [0,2] → [0,2,3] → [0,2,3,4]。
                        nums.add(i);
                    }
                }
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int l = queries[i][0], r = queries[i][1];
                    ans[i] = search(r + 1) - search(l);
                }
                return ans;
            }

            private int search(int x) {
                int l = 0, r = nums.size();
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums.get(mid) >= x) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 方法一每次查询仍需对数开销。把是否为元音串写成 $0/1$ 前缀和后，区间计数就是 $s[r+1]-s[l]$，单次 $O(1)$。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 words 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] vowelStrings(String[] words, int[][] queries) {
                Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
                int n = words.length;
                int[] s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    char a = words[i].charAt(0), b = words[i].charAt(words[i].length() - 1);
                    s[i + 1] = s[i] + (vowels.contains(a) && vowels.contains(b) ? 1 : 0);
                }
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → 1。
                    int l = queries[i][0], r = queries[i][1];
                    ans[i] = s[r + 1] - s[l];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 前缀和 + Bitmask
     * Instead of using a hash set to check vowels, we can use a bitmask. Since there are only 5 vowels and 26 letters, we can represent which characters are vowels using a single integer where bit `i` is set if the character at position `i` (`'a' + i`) is a vowel. Checking if a character is a vowel becomes a simple bitwise AND operation.
     * 时间: O(n + m) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-vowel-strings-in-ranges.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] vowelStrings(String[] words, int[][] queries) {
                int vowels = 0;
                for (char c : "aeiou".toCharArray()) {
                    // 样例 1 中，观察本行执行后 vowels 的变化（节选）  1 → 17 → 273 → 16657。
                    vowels |= 1 << (c - 'a');
                }

                int[] prefix = new int[words.length + 1];
                for (int i = 0; i < words.length; i++) {
                    int f = words[i].charAt(0) - 'a';
                    int l = words[i].charAt(words[i].length() - 1) - 'a';
                    int isVowel = ((1 << f) & vowels) != 0 && ((1 << l) & vowels) != 0 ? 1 : 0;
                    prefix[i + 1] = prefix[i] + isVowel;
                }

                int[] res = new int[queries.length];
                for (int i = 0; i < queries.length; i++) {
                    int l = queries[i][0], r = queries[i][1];
                    res[i] = prefix[r + 1] - prefix[l];
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2559, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2559,\"name\":\"vowelStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"aba\",\"bcb\",\"ece\",\"aa\",\"e\"],[[0,2],[1,4],[1,1]]],\"expected\":[2,3,0]},{\"inputs\":[[\"a\",\"e\",\"i\"],[[0,2],[0,1],[2,2]]],\"expected\":[3,2,1]}]}";
}
