package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 2410 · 运动员和训练师的最大匹配数 / Maximum Matching of Players With Trainers · Medium
 * 配套笔记  ../LT_2410_双指针_运动员和训练师的最大匹配数.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,7,9],[8,2,5,8]] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #847
 * https://leetcode.cn/problems/maximum-matching-of-players-with-trainers/
 * 贪心 + 双指针、贪心 + 双指针（遍历训练师）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2410.Maximum%20Matching%20of%20Players%20With%20Trainers/README.md
 */
public class LT2410MaximumMatchingOfPlayersWithTrainers {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        return new Method1.Solution().matchPlayersAndTrainers(players, trainers);
    }

    public int matchPlayersAndTrainersV2(int[] players, int[] trainers) {
        return new Method2.Solution().matchPlayersAndTrainers(players, trainers);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * $n,m ≤ 10^5$，两两尝试配对会超时。训练师若能匹配更弱的运动员，也就能匹配更强的运动员，所以应把刚好够用的训练师分给当前最弱的运动员。 两边按能力升序排列后，从弱到强处理运动员，训练师指针只向前走：能力不足的跳过，遇到第一个够用的就配上一对。总时间由排序决定。 把运动员和训练师都按能力从小到大排序。指针 $i$ 和 $j$ 分别指向当前考虑到的运动员和训练师。 从最弱的运动员开始匹配。训练师能力低于这名运动员时，将 $j$ 右移，直到能力足够，或训练师已经用完。训练师用完后，后面的运动员只会更强，匹配结束，答案就是已经配上的人数 $i$。否则当前这一对可以匹配，两个指针各前进一步。所有运动员都匹配成功时，返回运动员人数。
     * 时间复杂度 O(m log m + n log n)，空间复杂度 O(max(log m, log n))。其中 m 和 n 分别为运动员和训练师的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2410.Maximum%20Matching%20of%20Players%20With%20Trainers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int matchPlayersAndTrainers(int[] players, int[] trainers) {
                // n,m \le 10^5，两两尝试配对会超时。训练师若能匹配更弱的运动员，也就能匹配更强的运动员，所以应把刚好够用的训练师分给当前最弱的运动员。 两边按能力升序排列后，从弱到强处理运动员，训练师指针只向前走：能力不足的跳过，遇到第一个够用的就配上一对。总时间由排序决定。
                // 1. 先把 players 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(players);
                // 2. 先把 trainers 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(trainers);
                int m = players.length, n = trainers.length;
                for (int i = 0, j = 0; i < m; ++i, ++j) {
                    while (j < n && trainers[j] < players[i]) {
                        ++j;
                    }
                    if (j == n) {
                        return i;
                    }
                }
                return m;
            }
        }
    }

    /**
     * 解法 2 · 贪心 + 双指针（遍历训练师）
     * 方法一在处理每名运动员时，还要用内层循环跳过能力不足的训练师，训练师用完则提前返回。改成遍历训练师之后，这两步都可以省去。 两边按能力升序排列，从弱到强查看训练师，指针停在最弱的未匹配运动员上。训练师能力不足时，剩余运动员只会更强，直接跳过。能力足够就完成匹配，指针前进一步。指针最终的位置就是匹配数，复杂度与方法一相同。 同样先把运动员和训练师按能力从小到大排序。指针 $j$ 指向尚未匹配的最弱运动员，初始为 $0$。 从弱到强查看每名训练师。若仍有运动员未匹配，且该运动员的能力不超过这名训练师，就配成一对，并将 $j$ 加一。否则这名训练师无法匹配剩下的任何运动员，直接跳过。遍历结束后， $j$ 就是最大匹配数。
     * 时间复杂度 O(m log m + n log n)，空间复杂度 O(max(log m, log n))。其中 m 和 n 分别为运动员和训练师的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2410.Maximum%20Matching%20of%20Players%20With%20Trainers/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int matchPlayersAndTrainers(int[] players, int[] trainers) {
                // 方法一在处理每名运动员时，还要用内层循环跳过能力不足的训练师，训练师用完则提前返回。改成遍历训练师之后，这两步都可以省去。 两边按能力升序排列，从弱到强查看训练师，指针停在最弱的未匹配运动员上。训练师能力不足时，剩余运动员只会更强，直接跳过。能力足够就完成匹配，指针前进一步。指针最终的位置就是匹配数，复杂度与方法一相同。
                // 1. 先把 players 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(players);
                // 2. 先把 trainers 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(trainers);
                int j = 0, m = players.length;
                for (int t : trainers) {
                    if (j < m && players[j] <= t) {
                        ++j;
                    }
                }
                return j;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2410, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2410,\"name\":\"matchPlayersAndTrainers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,7,9],[8,2,5,8]],\"expected\":2},{\"inputs\":[[1,1,1],[10]],\"expected\":1}]}";
}
