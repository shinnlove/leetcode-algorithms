package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 712 · 两个字符串的最小ASCII删除和 / Minimum ASCII Delete Sum for Two Strings · Medium
 * 配套笔记  ../LT_0712_动态规划_两个字符串的最小ASCII删除和.md
 * 手算样例 1（参数列表 → 参考结果）  ["sea","eat"] → 231
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1691
 * https://leetcode.cn/problems/minimum-ascii-delete-sum-for-two-strings/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0712.Minimum%20ASCII%20Delete%20Sum%20for%20Two%20Strings/README.md
 */
public class LT0712MinimumAsciiDeleteSumForTwoStrings {
    public int minimumDeleteSum(String s1, String s2) {
        return new Method1.Solution().minimumDeleteSum(s1, s2);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 要使两串相等，只能删除字符，代价为被删字符的 ASCII 之和。长度至多 $1000$，若对每个对齐位置递归删除，子问题会大量重叠。 这与编辑距离同类：若末字符相同则不必删；否则必须删掉其中一侧的末字符，并累加其码值。空串对另一串的代价是该串全部码值之和。 令 $f[i][j]$ 为前缀 $s_1[:i]$ 与 $s_2[:j]$ 的最小删除和，按上述转移填表，答案为 $f[m][n]$。时间与空间均为 $O(mn)$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 s_1 和 s_2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0712.Minimum%20ASCII%20Delete%20Sum%20for%20Two%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumDeleteSum(String s1, String s2) {
                int m = s1.length(), n = s2.length();
                int[][] f = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    f[i][0] = f[i - 1][0] + s1.charAt(i - 1);
                }
                for (int j = 1; j <= n; ++j) {
                    f[0][j] = f[0][j - 1] + s2.charAt(j - 1);
                }
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                            f[i][j] = f[i - 1][j - 1];
                        } else {
                            f[i][j]
                                = Math.min(f[i - 1][j] + s1.charAt(i - 1), f[i][j - 1] + s2.charAt(j - 1));
                        }
                    }
                }
                // 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(712, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":712,\"name\":\"minimumDeleteSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"sea\",\"eat\"],\"expected\":231},{\"inputs\":[\"delete\",\"leet\"],\"expected\":403}]}";
}
