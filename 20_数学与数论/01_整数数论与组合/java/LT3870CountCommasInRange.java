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
 * LeetCode 3870 · 统计范围内的逗号 / Count Commas in Range · Easy
 * 配套笔记  ../LT_3870_数学与数论_统计范围内的逗号.md
 * 手算样例 1（参数列表 → 参考结果）  [1002] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #880
 * https://leetcode.cn/problems/count-commas-in-range/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3870.Count%20Commas%20in%20Range/README.md
 */
public class LT3870CountCommasInRange {
    public int countCommas(int n) {
        return new Method1.Solution().countCommas(n);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 统计 $[1,n]$ 按千分位书写所用逗号数。 $n ≤ 10^5$，最多到六位数，每数至多一个逗号。 $1$ 到 $999$ 无逗号； $1000$ 到 $n$ 各恰一个。 因此答案为 $max(0,n-999)$。 常数时间，无需枚举。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3870.Count%20Commas%20in%20Range/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countCommas(int n) {
                return Math.max(0, n - 999);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3870, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3870,\"name\":\"countCommas\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1002],\"expected\":3},{\"inputs\":[998],\"expected\":0}]}";
}
