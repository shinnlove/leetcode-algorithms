package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 2320 · 统计放置房子的方式数 / Count Number of Ways to Place Houses · Medium
 * 配套笔记  ../LT_2320_动态规划_统计放置房子的方式数.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1934
 * https://leetcode.cn/problems/count-number-of-ways-to-place-houses/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2320.Count%20Number%20of%20Ways%20to%20Place%20Houses/README.md
 */
public class LT2320CountNumberOfWaysToPlaceHouses {
    public int countHousePlacements(int n) {
        return new Method1.Solution().countHousePlacements(n);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 街道两侧独立，每侧相邻地块不能同时盖房。 $n ≤ 10^4$，一侧方案数平方即答案。一侧若按位置搜索，状态可压缩为「上一块是否已建」。 令 $f[i]$、 $g[i]$ 分别表示前 $i+1$ 块中最后一块建或不建的方案。建则上一块必须空，不建则上一块任意。两侧相乘取模。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为街道的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2320.Count%20Number%20of%20Ways%20to%20Place%20Houses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countHousePlacements(int n) {
                final int mod = (int) 1e9 + 7;
                int[] f = new int[n];
                int[] g = new int[n];
                f[0] = 1;
                g[0] = 1;
                for (int i = 1; i < n; ++i) {
                    f[i] = g[i - 1];
                    g[i] = (f[i - 1] + g[i - 1]) % mod;
                }
                long v = (f[n - 1] + g[n - 1]) % mod;
                return (int) (v * v % mod);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2320, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2320,\"name\":\"countHousePlacements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":4},{\"inputs\":[2],\"expected\":9}]}";
}
