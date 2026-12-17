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
 * LeetCode 960 · 删列造序 III / Delete Columns to Make Sorted III · Hard
 * 配套笔记  ../LT_0960_动态规划_删列造序_III.md
 * 手算样例 1（参数列表 → 参考结果）  [["babca","bbazb"]] → 3
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1748
 * https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0960.Delete%20Columns%20to%20Make%20Sorted%20III/README.md
 */
public class LT0960DeleteColumnsToMakeSortedIii {
    public int minDeletionSize(String[] strs) {
        return new Method1.Solution().minDeletionSize(strs);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 可删任意列，使留下的列对每一行都非降，求最少删除。等价于在列下标上求最长“对所有行都非降”的子序列，删除数为 $n$ 减该长度。 $f[i]$ 以第 $i$ 列结尾，枚举 $j<i$ 且所有行 $s[j]≤ s[i]$ 时转移。
     * 时间复杂度 O(n^2m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 strs 每个字符串的长度和数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0960.Delete%20Columns%20to%20Make%20Sorted%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDeletionSize(String[] strs) {
                int n = strs[0].length();
                int[] f = new int[n];
                Arrays.fill(f, 1);
                for (int i = 1; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        boolean ok = true;
                        for (String s : strs) {
                            if (s.charAt(j) > s.charAt(i)) {
                                ok = false;
                                break;
                            }
                        }
                        if (ok) {
                            // 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.max(f[i], f[j] + 1);
                        }
                    }
                }
                return n - Arrays.stream(f).max().getAsInt();
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 考虑最多保留多少列。 如果 $n>1$ 呢？能不能用同样的套路（枚举选哪个）解决？学习一下 300 题，动手试一试吧！ 定义 $f[i]$ 表示每个子序列都以 $i$ 列结尾时，最多保留的列数。 枚举子序列的倒数第二列是 $j$。如果对于每一行，$j$ 列的字母都不超过 $i$ 列的字母，那么和 300 题一样，用 $f[j] + 1$ 更新 $f[i]$ 的最大值。（代码先用 $f[j]$ 更新 $f[i]$ 的最大值，循环结束后再加一。） 注意 $i$ 列也可以单独形成一个长为 $1$ 的子序列。 答案为 $m - max(f)$。其中 $m$ 是 $strs[i]$ 的长度。
     * 时间复杂度：O(nm^2)，其中 n 是 strs 的长度，m 是 strs[i] 的长度。 空间复杂度：O(m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/115/d/960.md
     */
    public static class Method2 {
        public static class Solution {
            public int minDeletionSize(String[] strs) {
                int m = strs[0].length();
                int[] f = new int[m];
                int maxF = 0;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < i; j++) {
                        // 如果 f[j] <= f[i]，就不用跑 O(n) 的 lessEq 了
                        if (f[j] > f[i] && lessEq(strs, j, i)) {
                            f[i] = f[j];
                        }
                    }
                    f[i]++;
                    // maxF 是滚动维护的历史最大值。新候选 f[i] 不能改进时保留原值。
                    maxF = Math.max(maxF, f[i]);
                }
                return m - maxF;
            }

            // 对于每一行，j 列的字母都 <= i 列的字母？
            private boolean lessEq(String[] strs, int j, int i) {
                for (String s : strs) {
                    if (s.charAt(j) > s.charAt(i)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(960, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":960,\"name\":\"minDeletionSize\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"babca\",\"bbazb\"]],\"expected\":3},{\"inputs\":[[\"edcba\"]],\"expected\":4},{\"inputs\":[[\"ghi\",\"def\",\"abc\"]],\"expected\":0}]}";
}
