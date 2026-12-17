package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 2579 · 统计染色格子数 / Count Total Number of Colored Cells · Medium
 * 配套笔记  ../LT_2579_数学与数论_统计染色格子数.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → 1
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1155
 * https://leetcode.cn/problems/count-total-number-of-colored-cells/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2579.Count%20Total%20Number%20of%20Colored%20Cells/README.md
 */
public class LT2579CountTotalNumberOfColoredCells {
    public long coloredCells(int n) {
        return new Method1.Solution().coloredCells(n);
    }

    /**
     * 解法 1 · 数学
     * 第 $1$ 分钟涂一格，之后每分钟在已涂格子的四邻新涂一圈。模拟 $n$ 分钟在 $n≤ 10^5$ 时格子数量平方增长，不必落盘。 第 $n$ 分钟的图形是菱形，十字方向各有 $n$ 格，面积为 $1+4(1+2+…+(n-1))=2n(n-1)+1$。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2579.Count%20Total%20Number%20of%20Colored%20Cells/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long coloredCells(int n) {
                return 2L * n * (n - 1) + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2579, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2579,\"name\":\"coloredCells\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":1},{\"inputs\":[2],\"expected\":5}]}";
}
