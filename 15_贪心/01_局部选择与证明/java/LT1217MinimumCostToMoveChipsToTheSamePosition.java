package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1217 · 玩筹码 / Minimum Cost to Move Chips to The Same Position · Easy
 * 配套笔记  ../LT_1217_贪心_玩筹码.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1321
 * https://leetcode.cn/problems/minimum-cost-to-move-chips-to-the-same-position/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1217.Minimum%20Cost%20to%20Move%20Chips%20to%20The%20Same%20Position/README.md
 */
public class LT1217MinimumCostToMoveChipsToTheSamePosition {
    public int minCostToMoveChips(int[] position) {
        return new Method1.Solution().minCostToMoveChips(position);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 移动 $2$ 步代价为 $0$，故所有偶数位互通、所有奇数位互通，且互迁代价为 $0$。真正要付费的只有奇偶之间的一步移动，代价为 $1$。 因此只需把所有筹码先免费聚到某个偶数位和某个奇数位，再把较少的一堆移到另一堆。答案即奇数个数与偶数个数的较小者。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为芯片的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1217.Minimum%20Cost%20to%20Move%20Chips%20to%20The%20Same%20Position/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCostToMoveChips(int[] position) {
                int a = 0;
                for (int p : position) {
                    a += p % 2;
                }
                int b = position.length - a;
                return Math.min(a, b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1217, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1217,\"name\":\"minCostToMoveChips\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":1},{\"inputs\":[[2,2,2,3,3]],\"expected\":2},{\"inputs\":[[1,1000000000]],\"expected\":1}]}";
}
