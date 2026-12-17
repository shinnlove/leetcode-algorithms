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
 * LeetCode 2214 · 通关游戏所需的最低生命值 / Minimum Health to Beat Game · Medium
 * 配套笔记  ../LT_2214_贪心_通关游戏所需的最低生命值.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,7,4,3],4] → 13
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1820
 * https://leetcode.cn/problems/minimum-health-to-beat-game/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2214.Minimum%20Health%20to%20Beat%20Game/README.md
 */
public class LT2214MinimumHealthToBeatGame {
    public long minimumHealth(int[] damage, int armor) {
        return new Method1.Solution().minimumHealth(damage, armor);
    }

    /**
     * 解法 1 · 贪心
     * 按顺序承受全部伤害，生命必须在每一回合后仍为正；护甲只能用在一回合，把该回合伤害变为 $max(0, d-armor)$。若枚举护甲用在哪一回合，需要 $O(n)$ 次前缀比较， $n$ 可以接受，但结论可以一次求出。 不使用护甲时，所需生命为全部伤害之和再加 $1$。护甲能减免的量不超过自身耐久，也不超过该回合伤害，因此减免上限是 $min(max(damage), armor)$。把它用在伤害最大的那一回合，即可少准备这么多生命。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 damage 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2214.Minimum%20Health%20to%20Beat%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minimumHealth(int[] damage, int armor) {
                long s = 0;
                int mx = damage[0];
                for (int v : damage) {
                    // 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += v;
                    mx = Math.max(mx, v);
                }
                return s - Math.min(mx, armor) + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2214, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2214,\"name\":\"minimumHealth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,7,4,3],4],\"expected\":13},{\"inputs\":[[2,5,3,4],7],\"expected\":10},{\"inputs\":[[3,3,3],0],\"expected\":10}]}";
}
