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
 * LeetCode 3120 · 统计特殊字母的数量 I / Count the Number of Special Characters I · Easy
 * 配套笔记  ../LT_3120_数组与哈希_统计特殊字母的数量_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["aaAbcBC"] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #998
 * https://leetcode.cn/problems/count-the-number-of-special-characters-i/
 * 哈希表或数组、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3120.Count%20the%20Number%20of%20Special%20Characters%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3120.%20Count%20the%20Number%20of%20Special%20Characters%20I
 */
public class LT3120CountTheNumberOfSpecialCharactersI {
    public int numberOfSpecialChars(String word) {
        return new Method1.Solution().numberOfSpecialChars(word);
    }

    public int numberOfSpecialCharsV2(String word) {
        return new Method2.Solution().numberOfSpecialChars(word);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 特殊字母指同一字母的大小写均出现过。若对每个字母再扫一遍原串，重复访问达 $O(n|\Sigma|)$。 只需知道每个字符是否出现，集合一次扫描即可回答全部 $26$ 对查询。 因此先把 $word$ 放入集合，再枚举 `a`/`A` 至 `z`/`Z`，大小写同时存在则计数加一。
     * 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 word 的长度；而 ／\Sigma／ 为字符集大小，本题中 ／\Sigma／ ≤ 128。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3120.Count%20the%20Number%20of%20Special%20Characters%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfSpecialChars(String word) {
                boolean[] s = new boolean['z' + 1];
                for (int i = 0; i < word.length(); ++i) {
                    s[word.charAt(i)] = true;
                }
                int ans = 0;
                for (int i = 0; i < 26; ++i) {
                    if (s['a' + i] && s['A' + i]) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3120.%20Count%20the%20Number%20of%20Special%20Characters%20I
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfSpecialChars(String word) {
            int ans = 0;
            boolean[] lower = new boolean[26];
            boolean[] upper = new boolean[26];

            for (final char c : word.toCharArray())
              if (Character.isLowerCase(c))
                lower[c - 'a'] = true;
              else
                upper[c - 'A'] = true;

            for (int i = 0; i < 26; ++i)
              if (lower[i] && upper[i])
                ++ans;

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3120, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3120,\"name\":\"numberOfSpecialChars\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaAbcBC\"],\"expected\":3},{\"inputs\":[\"abc\"],\"expected\":0},{\"inputs\":[\"abBCab\"],\"expected\":1}]}";
}
