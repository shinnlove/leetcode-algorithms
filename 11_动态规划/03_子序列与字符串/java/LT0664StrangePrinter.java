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
 * LeetCode 664 · 奇怪的打印机 / Strange Printer · Hard
 * 配套笔记  ../LT_0664_动态规划_奇怪的打印机.md
 * 手算样例 1（参数列表 → 参考结果）  ["aaabbb"] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1705
 * https://leetcode.cn/problems/strange-printer/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0664.Strange%20Printer/README.md
 */
public class LT0664StrangePrinter {
    public int strangePrinter(String s) {
        return new Method1.Solution().strangePrinter(s);
    }

    /**
     * 解法 1 · 动态规划
     * 打印机一次可把一段连续位置打成同一字符，求最少次数。长度为 $n≤ 100$，区间划分适合 DP。 $f[i][j]$ 为打完 $s[i..j]$ 的最少次数。两端同色则可并入上一次印刷，否则枚举切点。按区间长度递推保证子区间已算出。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0664.Strange%20Printer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int strangePrinter(String s) {
                final int inf = 1 << 30;
                int n = s.length();
                int[][] f = new int[n][n];
                for (var g : f) {
                    Arrays.fill(g, inf);
                }
                for (int i = n - 1; i >= 0; --i) {
                    f[i][i] = 1;
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (s.charAt(i) == s.charAt(j)) {
                            f[i][j] = f[i][j - 1];
                        } else {
                            for (int k = i; k < j; ++k) {
                                // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                f[i][j] = Math.min(f[i][j], f[i][k] + f[k + 1][j]);
                            }
                        }
                    }
                }
                // 3. 需要交出的状态是 f[0][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(664, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":664,\"name\":\"strangePrinter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaabbb\"],\"expected\":2},{\"inputs\":[\"aba\"],\"expected\":2}]}";
}
