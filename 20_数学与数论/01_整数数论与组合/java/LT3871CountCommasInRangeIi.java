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
 * LeetCode 3871 · 统计范围内的逗号 II / Count Commas in Range II · Medium
 * 配套笔记  ../LT_3871_数学与数论_统计范围内的逗号_II.md
 * 手算样例 1（参数列表 → 参考结果）  [1002] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #960
 * https://leetcode.cn/problems/count-commas-in-range-ii/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3871.Count%20Commas%20in%20Range%20II/README.md
 */
public class LT3871CountCommasInRangeIi {
    public long countCommas(long n) {
        return new Method1.Solution().countCommas(n);
    }

    /**
     * 解法 1 · 数学
     * 同样统计千分位逗号，但 $n ≤ 10^{15}$，一个数可能有多个逗号。 每跨过一个 $10^{3t}$ 的门槛，其后每个数都多一个逗号。 从 $x=1000$ 起每次乘 $1000$，累加 $n-x+1$，直到 $x>n$。 迭代次数为 $O(log_{1000} n)$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3871.Count%20Commas%20in%20Range%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countCommas(long n) {
                long ans = 0;
                for (long x = 1000; x <= n; x *= 1000) {
                    // 本轮对 ans 的贡献是 n - x + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += n - x + 1;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3871, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3871,\"name\":\"countCommas\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1002],\"expected\":3},{\"inputs\":[998],\"expected\":0}]}";
}
