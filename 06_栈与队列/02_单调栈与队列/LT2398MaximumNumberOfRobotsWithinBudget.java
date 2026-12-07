package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 2398 · 预算内的最多机器人数目 / Maximum Number of Robots Within Budget · Hard
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1858
 * https://leetcode.cn/problems/maximum-number-of-robots-within-budget/
 * 双指针 + 单调队列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2398.Maximum%20Number%20of%20Robots%20Within%20Budget/README.md
 */
public class LT2398MaximumNumberOfRobotsWithinBudget {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        return new Method1.Solution().maximumRobots(chargeTimes, runningCosts, budget);
    }

    /**
     * 解法 1 · 双指针 + 单调队列
     * 连续一段机器人的花费是窗口最大充电时间加上长度乘运行费用和。 $n ≤ 5 × 10^4$，枚举窗口并求最大会超时。费用随窗口变长而增加，左端只需右移。 右指针扩张时用单调队列维护充电时间最大值，并用和 $s$ 维护运行费用。超预算则弹出过期下标并右移左端。窗口长度的最大值即答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是题目中机器人的数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2398.Maximum%20Number%20of%20Robots%20Within%20Budget/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
                Deque<Integer> q = new ArrayDeque<>();
                int n = chargeTimes.length;
                int ans = 0;
                long s = 0;
                for (int l = 0, r = 0; r < n; ++r) {
                    s += runningCosts[r];
                    while (!q.isEmpty() && chargeTimes[q.peekLast()] <= chargeTimes[r]) {
                        q.pollLast();
                    }
                    q.offerLast(r);
                    while (!q.isEmpty() && (r - l + 1) * s + chargeTimes[q.peekFirst()] > budget) {
                        if (q.peekFirst() == l) {
                            q.pollFirst();
                        }
                        s -= runningCosts[l++];
                    }
                    ans = Math.max(ans, r - l + 1);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2398, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2398,\"name\":\"maximumRobots\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,1,3,4],[2,1,3,4,5],25],\"expected\":3},{\"inputs\":[[11,12,19],[10,8,7],19],\"expected\":0}]}";
}
