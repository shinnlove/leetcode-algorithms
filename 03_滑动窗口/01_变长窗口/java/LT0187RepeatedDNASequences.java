package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 187 · 重复的DNA序列 / Repeated DNA Sequences · Medium
 * 配套笔记  ../LT_0187_滑动窗口_重复的DNA序列.md
 * 固定 10 字符窗口，记录重复编码。
 * 手算样例 1（参数列表 → 参考结果）  ["AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"] → ["AAAAACCCCC","CCCCCAAAAA"]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #445
 * https://leetcode.cn/problems/repeated-dna-sequences/
 * 哈希表、哈希集合、Rabin-Karp Algorithm (Double Hashing)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0187.Repeated%20DNA%20Sequences/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md
 */
public class LT0187RepeatedDNASequences {
    public List<String> findRepeatedDnaSequences(String s) {
        return new Method1.Solution().findRepeatedDnaSequences(s);
    }

    public List<String> findRepeatedDnaSequencesV2(String s) {
        return new Method2.Solution().findRepeatedDnaSequences(s);
    }

    public List<String> findRepeatedDnaSequencesV3(String s) {
        return new Method3.Solution().findRepeatedDnaSequences(s);
    }

    /**
     * 解法 1 · 哈希表
     * 长度为 $10$ 且出现至少两次的子串。 $n≤ 10^5$，枚举全部子串再两两比较不可行。滑过每个 $s[i..i+9]$，哈希表计数，第二次出现时写入答案，之后不再重复加入。 我们定义一个哈希表 $cnt$，用于存储所有长度为 $10$ 的子字符串出现的次数。 遍历字符串 $s$ 的所有长度为 $10$ 的子字符串，对于当前子字符串 $t$，我们更新其在哈希表中对应的计数。如果 $t$ 的计数为 $2$，我们就将它加入答案。 遍历结束后，返回答案数组即可。
     * 时间复杂度 O(10n)，空间复杂度 O(10n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0187.Repeated%20DNA%20Sequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> findRepeatedDnaSequences(String s) {
                // 长度为 10 且出现至少两次的子串。 n\le 10^5，枚举全部子串再两两比较不可行。滑过每个 s[i..i+9]，哈希表计数，第二次出现时写入答案，之后不再重复加入。
                Map<String, Integer> cnt = new HashMap<>();
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < s.length() - 10 + 1; ++i) {
                    String t = s.substring(i, i + 10);
                    // cnt 用 t 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    if (cnt.merge(t, 1, Integer::sum) == 2) {
                        ans.add(t);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * We need to find all 10-letter sequences that appear more than once. A hash set naturally tracks what we have seen before. As we slide a window of length 10 across the string with index `l`, we check if the current substring `cur` was already encountered. If so, it is a repeated sequence. Using two sets (one for `seen` sequences and one for `res` results) avoids adding duplicates to our answer.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> findRepeatedDnaSequences(String s) {
                Set<String> seen = new HashSet<>();
                Set<String> res = new HashSet<>();

                for (int l = 0; l < s.length() - 9; l++) {
                    // 样例 1 中，观察本行执行后 cur 的变化（节选）  "AAAAACCCCC" → "AAAACCCCCA" → "AAACCCCCAA" → "AACCCCCAAA"。
                    String cur = s.substring(l, l + 10);
                    if (seen.contains(cur)) {
                        res.add(cur);
                    }
                    seen.add(cur);
                }
                return new ArrayList<>(res);
            }
        }
    }

    /**
     * 解法 3 · Rabin-Karp Algorithm (Double Hashing)
     * Storing full 10-character strings as keys can be memory intensive. The Rabin-Karp algorithm computes a rolling hash for each window, allowing us to represent each sequence as a number instead. Double hashing (using two different hash bases) minimizes collision probability, making numeric comparisons reliable. As the window slides with index `i`, we efficiently update the hashes `hash1` and `hash2` by removing the contributi…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md
     */
    public static class Method3 {
        public static class Solution {
            public List<String> findRepeatedDnaSequences(String s) {
                int n = s.length();
                if (n < 10) return new ArrayList<>();

                Map<Long, Integer> cnt = new HashMap<>();
                List<String> res = new ArrayList<>();
                int base1 = 31, base2 = 37;
                long hash1 = 0, hash2 = 0, power1 = 1, power2 = 1;
                int MOD1 = 685683731, MOD2 = 768258391;

                for (int i = 0; i < 9; i++) {
                    // 1. 样例 1 中，观察本行执行后 power1 的变化（节选）  31 → 961 → 29791 → 923521。
                    power1 = (power1 * base1) % MOD1;
                    power2 = (power2 * base2) % MOD2;
                }

                for (int i = 0; i < n; i++) {
                    hash1 = (hash1 * base1 + s.charAt(i)) % MOD1;
                    hash2 = (hash2 * base2 + s.charAt(i)) % MOD2;

                    if (i >= 9) {
                        long key = (hash1 << 31) | hash2;
                        // 2. 查 cnt 时，键 key 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        cnt.put(key, cnt.getOrDefault(key, 0) + 1);
                        if (cnt.get(key) == 2) {
                            res.add(s.substring(i - 9, i + 1));
                        }

                        hash1 = (hash1 - power1 * s.charAt(i - 9) % MOD1 + MOD1) % MOD1;
                        hash2 = (hash2 - power2 * s.charAt(i - 9) % MOD2 + MOD2) % MOD2;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(187, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":187,\"name\":\"findRepeatedDnaSequences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT\"],\"expected\":[\"AAAAACCCCC\",\"CCCCCAAAAA\"]},{\"inputs\":[\"AAAAAAAAAAAAA\"],\"expected\":[\"AAAAAAAAAA\"]}]}";
}
