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
 * LeetCode 583 · 两个字符串的删除操作 / Delete Operation for Two Strings · Medium
 * 配套笔记  ../LT_0583_动态规划_两个字符串的删除操作.md
 * 手算样例 1（参数列表 → 参考结果）  ["sea","eat"] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #757
 * https://leetcode.cn/problems/delete-operation-for-two-strings/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0583.Delete%20Operation%20for%20Two%20Strings/README.md
 */
public class LT0583DeleteOperationForTwoStrings {
    public int minDistance(String word1, String word2) {
        return new Method1.Solution().minDistance(word1, word2);
    }

    /**
     * 解法 1 · 动态规划
     * 只能删字符，使两串相等的最少步数，等于两串长度之和减去两倍最长公共子序列。直接求 LCS 或按删除转移均可。 $f[i][j]$ 为让前缀 $word1[:i]$ 与 $word2[:j]$ 相同的最少删除。字符相等则继承 $f[i-1][j-1]$，否则删一侧并加一。边界是删光另一串的长度。 $f[m][n]$ 即答案。 我们定义 $f[i][j]$ 表示使得字符串 $word1$ 的前 $i$ 个字符和字符串 $word2$ 的前 $j$ 个字符相同的最小删除步数。那么答案为 $f[m][n]$，其中 $m$ 和 $n$ 分别是字符串 $word1$ 和 $word2$ 的长度。 初始时，如果 $j = 0$，那么 $f[i][0] = i$；如果 $i = 0$，那么 $f[0][j] = j$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 word1 和 word2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0583.Delete%20Operation%20for%20Two%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDistance(String word1, String word2) {
                // 只能删字符，使两串相等的最少步数，等于两串长度之和减去两倍最长公共子序列。直接求 LCS 或按删除转移均可。 f[i][j] 为让前缀 word1[:i] 与 word2[:j] 相同的最少删除。字符相等则继承 f[i-1][j-1]，否则删一侧并加一。边界是删光另一串的长度。 f[m][n] 即答案。
                int m = word1.length(), n = word2.length();
                int[][] f = new int[m + 1][n + 1];
                for (int i = 0; i <= m; ++i) {
                    f[i][0] = i;
                }
                for (int j = 0; j <= n; ++j) {
                    f[0][j] = j;
                }
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        char a = word1.charAt(i - 1);
                        char b = word2.charAt(j - 1);
                        if (a == b) {
                            f[i][j] = f[i - 1][j - 1];
                        } else {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i - 1][j], f[i][j - 1]) + 1;
                        }
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(583, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":583,\"name\":\"minDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"sea\",\"eat\"],\"expected\":2},{\"inputs\":[\"leetcode\",\"etco\"],\"expected\":4}]}";
}
