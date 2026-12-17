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
 * LeetCode 3021 · Alice 和 Bob 玩鲜花游戏 / Alice and Bob Playing Flower Game · Medium
 * 配套笔记  ../LT_3021_数学与数论_Alice_和_Bob_玩鲜花游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [3,2] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1760
 * https://leetcode.cn/problems/alice-and-bob-playing-flower-game/
 * 数学、数学（优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md
 */
public class LT3021AliceAndBobPlayingFlowerGame {
    public long flowerGame(int n, int m) {
        return new Method1.Solution().flowerGame(n, m);
    }

    public long flowerGameV2(int n, int m) {
        return new Method2.Solution().flowerGame(n, m);
    }

    /**
     * 解法 1 · 数学
     * 每步从某一行摘一朵，先手在 $x+y$ 为奇数时获胜。 $n,m ≤ 10^5$，枚举格子不可行。 奇数对偶数、偶数对奇数各构成合法对。两侧奇数个数为 $⌈ n/2 ⌉$ 等，乘积相加即得。 因此用整除直接计算四类奇偶个数再交叉相乘。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long flowerGame(int n, int m) {
                long a1 = (n + 1) / 2;
                long b1 = (m + 1) / 2;
                long a2 = n / 2;
                long b2 = m / 2;
                return a1 * b2 + a2 * b1;
            }
        }
    }

    /**
     * 解法 2 · 数学（优化）
     * 方法一的交叉乘积按 $n,m$ 的奇偶展开后，四种情形均可写成 $⌊ nm/2 ⌋$。 因此不必再分奇偶，一次整除乘法即可。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long flowerGame(int n, int m) {
                return ((long) n * m) / 2;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3021, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3021,\"name\":\"flowerGame\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,2],\"expected\":3},{\"inputs\":[1,1],\"expected\":0}]}";
}
