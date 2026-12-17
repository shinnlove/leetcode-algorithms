package com.shinnlove.springall.algorithm.leetcode.math_20.combinatorics;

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
 * LeetCode 2928 · 给小朋友们分糖果 I / Distribute Candies Among Children I · Easy
 * 配套笔记  ../LT_2928_数学与数论_给小朋友们分糖果_I.md
 * 手算样例 1（参数列表 → 参考结果）  [5,2] → 3
 * 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
 * 20_数学与数论 / 03_组合计数与模运算 · 全局 #1965
 * https://leetcode.cn/problems/distribute-candies-among-children-i/
 * 组合数学 + 容斥原理
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2928.Distribute%20Candies%20Among%20Children%20I/README.md
 */
public class LT2928DistributeCandiesAmongChildrenI {
    public int distributeCandies(int n, int limit) {
        return new Method1.Solution().distributeCandies(n, limit);
    }

    /**
     * 解法 1 · 组合数学 + 容斥原理
     * 与 III 相同的三点分配，仅 $n,limit ≤ 50$。三重枚举可行，但隔板加容斥仍是闭式： $C_{n+2}^{2}$ 减去三个「某人超过 $limit$」的情形，再加回两人同时越界。 $n>3· limit$ 时无解。约束很小，公式与较大数据版本共用，避免两套逻辑。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2928.Distribute%20Candies%20Among%20Children%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int distributeCandies(int n, int limit) {
                if (n > 3 * limit) {
                    return 0;
                }
                long ans = comb2(n + 2);
                // 边界自测  令 n 恰好等于 limit，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n > limit) {
                    ans -= 3 * comb2(n - limit + 1);
                }
                if (n - 2 >= 2 * limit) {
                    ans += 3 * comb2(n - 2 * limit);
                }
                return (int) ans;
            }

            private long comb2(int n) {
                return 1L * n * (n - 1) / 2;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2928, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2928,\"name\":\"distributeCandies\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,2],\"expected\":3},{\"inputs\":[3,3],\"expected\":10}]}";
}
