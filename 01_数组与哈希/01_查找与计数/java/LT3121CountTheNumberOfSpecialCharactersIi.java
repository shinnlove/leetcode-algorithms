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
 * LeetCode 3121 · 统计特殊字母的数量 II / Count the Number of Special Characters II · Medium
 * 配套笔记  ../LT_3121_数组与哈希_统计特殊字母的数量_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["aaAbcBC"] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1275
 * https://leetcode.cn/problems/count-the-number-of-special-characters-ii/
 * 哈希表或数组、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3121.Count%20the%20Number%20of%20Special%20Characters%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3121.%20Count%20the%20Number%20of%20Special%20Characters%20II
 */
public class LT3121CountTheNumberOfSpecialCharactersIi {
    public int numberOfSpecialChars(String word) {
        return new Method1.Solution().numberOfSpecialChars(word);
    }

    public int numberOfSpecialCharsV2(String word) {
        return new Method2.Solution().numberOfSpecialChars(word);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 先从 first[j] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 本题还要求全部小写出现都在该字母首次大写之前。只判断存在性会把后出现的小写误算进去。 每个字母只需比较「最后一次小写」与「第一次大写」的下标。一次遍历即可记下这两个位置。 为此维护 $first$ 与 $last$，再枚举 $26$ 对字母，当 $last[a]$ 存在、 $first[A]$ 存在且前者更左时计入答案。
     * 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 word 的长度；而 ／\Sigma／ 为字符集大小，本题中 ／\Sigma／ ≤ 128。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3121.Count%20the%20Number%20of%20Special%20Characters%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfSpecialChars(String word) {
                int[] first = new int['z' + 1];
                int[] last = new int['z' + 1];
                for (int i = 1; i <= word.length(); ++i) {
                    int j = word.charAt(i - 1);
                    if (first[j] == 0) {
                        first[j] = i;
                    }
                    last[j] = i;
                }
                int ans = 0;
                for (int i = 0; i < 26; ++i) {
                    int a = 'a' + i;
                    int b = 'A' + i;
                    if (last[a] > 0 && last[a] < first[b]) {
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
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3121.%20Count%20the%20Number%20of%20Special%20Characters%20II
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfSpecialChars(String word) {
            int ans = 0;
            boolean[] lower = new boolean[26];
            boolean[] upper = new boolean[26];

            for (final char c : word.toCharArray())
              if (Character.isLowerCase(c))
                lower[c - 'a'] = !upper[c - 'a'];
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
        ExampleRunner.run(3121, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3121,\"name\":\"numberOfSpecialChars\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaAbcBC\"],\"expected\":3},{\"inputs\":[\"abc\"],\"expected\":0},{\"inputs\":[\"AbBCab\"],\"expected\":0}]}";
}
