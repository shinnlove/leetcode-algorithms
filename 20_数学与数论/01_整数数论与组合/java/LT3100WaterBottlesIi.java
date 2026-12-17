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
 * LeetCode 3100 · 换水问题 II / Water Bottles II · Medium
 * 配套笔记  ../LT_3100_数学与数论_换水问题_II.md
 * 手算样例 1（参数列表 → 参考结果）  [13,6] → 15
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1335
 * https://leetcode.cn/problems/water-bottles-ii/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3100.Water%20Bottles%20II/README.md
 */
public class LT3100WaterBottlesIi {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        return new Method1.Solution().maxBottlesDrunk(numBottles, numExchange);
    }

    /**
     * 解法 1 · 模拟
     * 兑换阈值每次成功后都会加一，若试图用闭式公式一次算出总瓶数，需处理空瓶与递增阈值之间的二次关系，推导并不轻松。 $n$ 与 $numExchange$ 至多为 $100$，按规则逐步兑换的循环次数与 $\sqrt{n}$ 同阶，足以在时限内完成。 注意到满瓶可先全部喝掉，此后能否继续只取决于当前空瓶数是否不少于阈值。每换一瓶便喝掉它，空瓶净减 $numExchange-1$，阈值同时加一。 因此先把 $numBottles$ 计入答案，再在空瓶不少于当前阈值时减去阈值、阈值加一、答案与空瓶各加一。循环结束时的累计瓶数即为最多能喝到的数量。
     * 时间复杂度 O(√{n})，空间复杂度 O(1)。其中 n 是初始的满水瓶数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3100.Water%20Bottles%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxBottlesDrunk(int numBottles, int numExchange) {
                int ans = numBottles;
                // 边界自测  令 numBottles 恰好等于 numExchange，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (numBottles >= numExchange) {
                    numBottles -= numExchange;
                    ++numExchange;
                    ++ans;
                    ++numBottles;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3100, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3100,\"name\":\"maxBottlesDrunk\",\"systemdesign\":false,\"examples\":[{\"inputs\":[13,6],\"expected\":15},{\"inputs\":[10,3],\"expected\":13}]}";
}
