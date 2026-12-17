package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2405 · 子字符串的最优划分 / Optimal Partition of String · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1219
 * https://leetcode.cn/problems/optimal-partition-of-string/
 * 贪心、贪心 (哈希集合)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2405.Optimal%20Partition%20of%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/optimal-partition-of-string.md
 */
public class LT2405OptimalPartitionOfString {
    public int partitionString(String s) {
        return new Method1.Solution().partitionString(s);
    }

    public int partitionStringV2(String s) {
        return new Method2.Solution().partitionString(s);
    }

    /**
     * 解法 1 · 贪心
     * 划分方案随段数指数增长， $n ≤ 10^5$ 无法枚举。题目要求每段字符互异且份数最少，等价于每段尽量长：当前段再纳入某字符会重复时才切开。 小写字母仅 $26$ 个，用一个整数 $mask$ 的各位记录本段已出现字母。遇冲突则份数加一并清空 $mask$，再纳入当前字符。一遍扫描即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2405.Optimal%20Partition%20of%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int partitionString(String s) {
                int ans = 1, mask = 0;
                for (int i = 0; i < s.length(); ++i) {
                    int x = s.charAt(i) - 'a';
                    if ((mask >> x & 1) == 1) {
                        ++ans;
                        mask = 0;
                    }
                    mask |= 1 << x;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 贪心 (哈希集合)
     * To minimize the number of substrings, we want each substring to be as long as possible while containing only unique characters. A greedy approach works perfectly here: extend the current substring until we encounter a duplicate character, then start a new substring. We use a hash set to track characters in the current substring. When we see a character already in the set, we've found a duplicate, so we increment our count a…
     * 时间: O(n) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/optimal-partition-of-string.md
     */
    public static class Method2 {
        public static class Solution {
            public int partitionString(String s) {
                Set<Character> curSet = new HashSet<>();
                int res = 1;
                for (char c : s.toCharArray()) {
                    if (curSet.contains(c)) {
                        res++;
                        curSet.clear();
                    }
                    curSet.add(c);
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 贪心 (Array)
     * Instead of using a set and clearing it on each partition, we can track the last index where each character appeared. A character causes a conflict only if its last occurrence is within the current partition (at or after the start index). This approach avoids the overhead of clearing the set and uses constant extra space since we only need to track `26` lowercase letters.
     * 时间: O(n) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/optimal-partition-of-string.md
     */
    public static class Method3 {
        public static class Solution {
            public int partitionString(String s) {
                int[] lastIdx = new int[26];
                Arrays.fill(lastIdx, -1);
                int res = 1, start = 0;
                for (int i = 0; i < s.length(); i++) {
                    int j = s.charAt(i) - 'a';
                    if (lastIdx[j] >= start) {
                        start = i;
                        res++;
                    }
                    lastIdx[j] = i;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2405, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2405,\"name\":\"partitionString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abacaba\"],\"expected\":4},{\"inputs\":[\"ssssss\"],\"expected\":6}]}";
}
