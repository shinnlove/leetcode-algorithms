package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2260 · 必须拿起的最小连续卡牌数 / Minimum Consecutive Cards to Pick Up · Medium
 * 配套笔记  ../LT_2260_滑动窗口_必须拿起的最小连续卡牌数.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,2,3,4,7]] → 4
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1741
 * https://leetcode.cn/problems/minimum-consecutive-cards-to-pick-up/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2260.Minimum%20Consecutive%20Cards%20to%20Pick%20Up/README.md
 */
public class LT2260MinimumConsecutiveCardsToPickUp {
    public int minimumCardPickup(int[] cards) {
        return new Method1.Solution().minimumCardPickup(cards);
    }

    /**
     * 解法 1 · 哈希表
     * 要拿起至少两张相同点数的连续段，长度尽量短。 $n ≤ 10^5$，枚举左右端再检查是否有重复过慢。最短段一定以某次「同一点数的相邻两次出现」为两端。 哈希表记下每个点数上次出现的下标，再次遇到时用 $i-last[x]+1$ 更新最短长度。没有重复则返回 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2260.Minimum%20Consecutive%20Cards%20to%20Pick%20Up/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumCardPickup(int[] cards) {
                Map<Integer, Integer> last = new HashMap<>();
                int n = cards.length;
                int ans = n + 1;
                for (int i = 0; i < n; ++i) {
                    if (last.containsKey(cards[i])) {
                        // 1. ans 是滚动维护的历史最小值。新候选 i - last.get(cards[i]) + 1 不能改进时保留原值。
                        ans = Math.min(ans, i - last.get(cards[i]) + 1);
                    }
                    // 2. 样例 1 中，观察本行执行后 last 的变化（节选）  {3:0} → {3:0,4:1} → {2:2,3:0,4:1} → {2:2,3:3,4:1}。
                    last.put(cards[i], i);
                }
                return ans > n ? -1 : ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2260, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2260,\"name\":\"minimumCardPickup\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,2,3,4,7]],\"expected\":4},{\"inputs\":[[1,0,5,3]],\"expected\":-1}]}";
}
