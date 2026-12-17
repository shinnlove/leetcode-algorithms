package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1239 · 串联字符串的最大长度 / Maximum Length of a Concatenated String with Unique Characters · Medium
 * 配套笔记  ../LT_1239_回溯_串联字符串的最大长度.md
 * 手算样例 1（参数列表 → 参考结果）  [["un","iq","ue"]] → 4
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #778
 * https://leetcode.cn/problems/maximum-length-of-a-concatenated-string-with-unique-characters/
 * 状态压缩 + 位运算、回溯 (哈希集合)、回溯 (Boolean Array)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1239.Maximum%20Length%20of%20a%20Concatenated%20String%20with%20Unique%20Characters/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-a-concatenated-string-with-unique-characters.md
 */
public class LT1239MaximumLengthOfAConcatenatedStringWithUniqueCharacters {
    public int maxLength(List<String> arr) {
        return new Method1.Solution().maxLength(arr);
    }

    public int maxLengthV2(String[] arr) {
        return new Method2.Solution().maxLength(arr);
    }

    public int maxLengthV3(String[] arr) {
        return new Method3.Solution().maxLength(arr);
    }

    /**
     * 解法 1 · 状态压缩 + 位运算
     * 拼接子序列中字符不得重复， $arr$ 长度不超过 $16$，子集 $2^{16}$ 可枚举。字母仅 $26$ 个，一个整数的比特即可表示已用字符。 从空掩码出发，对每个自身无重复的串，与已有掩码按位与为零才合并。答案为所有可达掩码的比特数最大值。位运算把集合运算变成常数时间的与、或。 由于题目要求子序列的字符不能重复，字符都是小写字母，因此，我们可以用一个长度为 $26$ 的二进制整数来表示一个子序列，其中第 $i$ 位为 $1$ 表示子序列中含有滴 $i$ 个字符，为 $0$ 表示不含有第 $i$ 个字符。 我们可以用一个数组 $s$ 来存储所有满足条件的子序列的状态，初始时 $s$ 中只有一个元素 $0$。
     * 时间复杂度 O(2^n + L)，空间复杂度 O(2^n)。其中 n 是字符串数组的长度，而 L 是字符串数组中所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1239.Maximum%20Length%20of%20a%20Concatenated%20String%20with%20Unique%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxLength(List<String> arr) {
                // 拼接子序列中字符不得重复， arr 长度不超过 16，子集 2^{16} 可枚举。字母仅 26 个，一个整数的比特即可表示已用字符。 从空掩码出发，对每个自身无重复的串，与已有掩码按位与为零才合并。答案为所有可达掩码的比特数最大值。位运算把集合运算变成常数时间的与、或。
                List<Integer> s = new ArrayList<>();
                s.add(0);
                int ans = 0;
                for (String t : arr) {
                    int x = 0;
                    for (char c : t.toCharArray()) {
                        int b = c - 'a';
                        if ((x >> b & 1) == 1) {
                            x = 0;
                            break;
                        }
                        x |= 1 << b;
                    }
                    if (x > 0) {
                        for (int i = s.size() - 1; i >= 0; --i) {
                            int y = s.get(i);
                            if ((x & y) == 0) {
                                s.add(x | y);
                                // ans 是滚动维护的历史最大值。新候选 Integer.bitCount(x | y) 不能改进时保留原值。
                                ans = Math.max(ans, Integer.bitCount(x | y));
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 回溯 (哈希集合)
     * We want to find the longest concatenation of strings where all characters are unique. Since we need to try different combinations of strings, backtracking is a natural fit. For each string, we have two choices: include it (if it doesn't conflict with already chosen characters) or skip it. A hash set helps us efficiently check for character conflicts between the current selection and the next candidate string.
     * 时间: O(m * 2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-a-concatenated-string-with-unique-characters.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxLength(String[] arr) {
                Set<Character> charSet = new HashSet<>();
                return backtrack(0, arr, charSet);
            }

            private boolean overlap(Set<Character> charSet, String s) {
                Set<Character> prev = new HashSet<>();
                for (char c : s.toCharArray()) {
                    if (charSet.contains(c) || prev.contains(c)) {
                        return true;
                    }
                    // 样例 1 中，观察本行执行后 prev 的变化（节选）  [u] → [u,n] → [i] → [q,i]。
                    prev.add(c);
                }
                return false;
            }

            private int backtrack(int i, String[] arr, Set<Character> charSet) {
                if (i == arr.length) {
                    return charSet.size();
                }

                int res = 0;
                if (!overlap(charSet, arr[i])) {
                    for (char c : arr[i].toCharArray()) {
                        charSet.add(c);
                    }
                    res = backtrack(i + 1, arr, charSet);
                    for (char c : arr[i].toCharArray()) {
                        charSet.remove(c);
                    }
                }

                return Math.max(res, backtrack(i + 1, arr, charSet));
            }
        }
    }

    /**
     * 解法 3 · 回溯 (Boolean Array)
     * Since we only deal with lowercase letters, we can replace the hash set with a fixed-size boolean array of length `26`. This provides faster lookups and updates while reducing memory overhead. The overlap check simultaneously marks characters as used, and if a conflict is found, we undo the partial marking before returning.
     * 时间: O(m * 2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-a-concatenated-string-with-unique-characters.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxLength(String[] arr) {
                boolean[] charSet = new boolean[26];
                return backtrack(0, arr, charSet);
            }

            private int getIdx(char c) {
                return c - 'a';
            }

            private boolean overlap(boolean[] charSet, String s) {
                for (int i = 0; i < s.length(); i++) {
                    int c = getIdx(s.charAt(i));
                    if (charSet[c]) {
                        for (int j = 0; j < i; j++) {
                            charSet[getIdx(s.charAt(j))] = false;
                        }
                        return true;
                    }
                    charSet[c] = true;
                }
                return false;
            }

            private int backtrack(int i, String[] arr, boolean[] charSet) {
                if (i == arr.length) {
                    return 0;
                }

                int res = 0;
                if (!overlap(charSet, arr[i])) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  2 → 4 → 2 → 4。
                    res = arr[i].length() + backtrack(i + 1, arr, charSet);
                    for (char c : arr[i].toCharArray()) {
                        charSet[getIdx(c)] = false;
                    }
                }
                return Math.max(res, backtrack(i + 1, arr, charSet));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1239, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1239,\"name\":\"maxLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"un\",\"iq\",\"ue\"]],\"expected\":4},{\"inputs\":[[\"cha\",\"r\",\"act\",\"ers\"]],\"expected\":6},{\"inputs\":[[\"abcdefghijklmnopqrstuvwxyz\"]],\"expected\":26}]}";
}
