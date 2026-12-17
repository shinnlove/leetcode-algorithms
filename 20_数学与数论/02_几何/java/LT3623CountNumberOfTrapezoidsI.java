package com.shinnlove.springall.algorithm.leetcode.math_20.geometry;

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
 * LeetCode 3623 · 统计梯形的数目 I / Count Number of Trapezoids I · Medium
 * 配套笔记  ../LT_3623_数学与数论_统计梯形的数目_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0],[2,0],[3,0],[2,2],[3,2]]] → 3
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1268
 * https://leetcode.cn/problems/count-number-of-trapezoids-i/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3623.Count%20Number%20of%20Trapezoids%20I/README.md
 */
public class LT3623CountNumberOfTrapezoidsI {
    public int countTrapezoids(int[][] points) {
        return new Method1.Solution().countTrapezoids(points);
    }

    /**
     * 解法 1 · 枚举
     * 题目只统计两腰为水平边的梯形，因此一对水平边由同一 $y$ 上至少两点确定。 $n≤ 10^5$，枚举四点不可行。 按 $y$ 分组后，一组 $v$ 个点贡献 $\binom{v}{2}$ 条水平边。两条位于不同 $y$ 的水平边恰确定一个梯形。 扫描各组，用 $s$ 记录此前水平边总数，当前组贡献 $t$ 条边时累加 $s· t$，再把 $t$ 加入 $s$。对 $10^9+7$ 取模。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3623.Count%20Number%20of%20Trapezoids%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countTrapezoids(int[][] points) {
                final int mod = (int) 1e9 + 7;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (var p : points) {
                    // 1. cnt 用 p[1] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(p[1], 1, Integer::sum);
                }
                long ans = 0, s = 0;
                for (int v : cnt.values()) {
                    long t = 1L * v * (v - 1) / 2;
                    ans = (ans + s * t) % mod;
                    // 2. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += t;
                }
                return (int) ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3623, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3623,\"name\":\"countTrapezoids\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0],[2,0],[3,0],[2,2],[3,2]]],\"expected\":3},{\"inputs\":[[[0,0],[1,0],[0,1],[2,1]]],\"expected\":1}]}";
}
