package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 3633 · 最早完成陆地和水上游乐设施的时间 I / Earliest Finish Time for Land and Water Rides I · Easy
 * 配套笔记  ../LT_3633_二分查找_最早完成陆地和水上游乐设施的时间_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,8],[4,1],[6],[3]] → 9
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #742
 * https://leetcode.cn/problems/earliest-finish-time-for-land-and-water-rides-i/
 * 枚举 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3633.Earliest%20Finish%20Time%20for%20Land%20and%20Water%20Rides%20I/README.md
 */
public class LT3633EarliestFinishTimeForLandAndWaterRidesI {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        return new Method1.Solution().earliestFinishTime(landStartTime, landDuration, waterStartTime, waterDuration);
    }

    /**
     * 解法 1 · 枚举 + 贪心
     * 须各玩一项陆地与水上设施，顺序可互换。两项都枚举则为平方级；注意到先玩的那一类只需其中结束最早的一项。 第一类的最早结束时刻 $minEnd=min(s+d)$。第二类在 $max(s,minEnd)+d$ 结束，再取最小。 对「陆后水」与「水后陆」各算一次，取较小值。每侧线性扫描一次即可。 我们可以考虑两种游乐设施的顺序，先玩陆地游乐设施再玩水上游乐设施，或者先玩水上游乐设施再玩陆地游乐设施。 对于每种顺序，我们先计算出第一种游乐设施的最早结束时间 $minEnd$，然后枚举第二种游乐设施，计算出第二种游乐设施的最早结束时间 $max(minEnd, startTime) + duration$，其中 $startTime$ 是第二种游乐设施的开始时间。我们取所有可能的最早结束时间的最小值作为答案。 最后，我们返回两种顺序的答案中的最小值。
     * 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别是陆地游乐设施和水上游乐设施的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3633.Earliest%20Finish%20Time%20for%20Land%20and%20Water%20Rides%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int earliestFinishTime(
                int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
                int x = calc(landStartTime, landDuration, waterStartTime, waterDuration);
                int y = calc(waterStartTime, waterDuration, landStartTime, landDuration);
                return Math.min(x, y);
            }

            private int calc(int[] a1, int[] t1, int[] a2, int[] t2) {
                // 1. 给 minEnd 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int minEnd = Integer.MAX_VALUE;
                for (int i = 0; i < a1.length; ++i) {
                    // 2. minEnd 是滚动维护的历史最小值。新候选 a1[i] + t1[i] 不能改进时保留原值。
                    minEnd = Math.min(minEnd, a1[i] + t1[i]);
                }
                // 3. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                for (int i = 0; i < a2.length; ++i) {
                    // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  9 → 13 → 10。
                    ans = Math.min(ans, Math.max(minEnd, a2[i]) + t2[i]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3633, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3633,\"name\":\"earliestFinishTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,8],[4,1],[6],[3]],\"expected\":9},{\"inputs\":[[5],[3],[1],[10]],\"expected\":14}]}";
}
