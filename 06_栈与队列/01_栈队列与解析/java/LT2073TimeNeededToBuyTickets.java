package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 2073 · 买票需要的时间 / Time Needed to Buy Tickets · Easy
 * 配套笔记  ../LT_2073_栈与队列_买票需要的时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,2],2] → 6
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #754
 * https://leetcode.cn/problems/time-needed-to-buy-tickets/
 * 一次遍历、Queue
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2073.Time%20Needed%20to%20Buy%20Tickets/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-buy-tickets.md
 */
public class LT2073TimeNeededToBuyTickets {
    public int timeRequiredToBuy(int[] tickets, int k) {
        return new Method1.Solution().timeRequiredToBuy(tickets, k);
    }

    public int timeRequiredToBuyV2(int[] tickets, int k) {
        return new Method2.Solution().timeRequiredToBuy(tickets, k);
    }

    /**
     * 解法 1 · 一次遍历
     * 队列循环购票，直接模拟最坏 $O(\sum tickets)$。观察第 $k$ 人买完时：其前面的人至多买 $tickets[k]$ 张，后面的人至多买 $tickets[k]-1$ 张。 对每个人取上述上界与自身需求的较小值再求和，一次遍历即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为队伍的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2073.Time%20Needed%20to%20Buy%20Tickets/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int timeRequiredToBuy(int[] tickets, int k) {
                int ans = 0;
                for (int i = 0; i < tickets.length; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 4 → 6。
                    ans += Math.min(tickets[i], i <= k ? tickets[k] : tickets[k] - 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Queue
     * We can simulate the ticket buying process exactly as described. People stand in a queue, and each person buys one ticket at a time before going to the back of the line. We continue this process until the person at position `k` has bought all their tickets. Using a queue data structure naturally models this behavior. We track each person's index and decrement their remaining tickets each time they reach the front. When someo…
     * 时间: O(n * m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-buy-tickets.md
     */
    public static class Method2 {
        public static class Solution {
            public int timeRequiredToBuy(int[] tickets, int k) {
                int n = tickets.length;
                Queue<Integer> queue = new LinkedList<>();

                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 queue 的变化（节选）  [0] → [0,1] → [0,1,2]。
                    queue.add(i);
                }

                int time = 0;
                while (!queue.isEmpty()) {
                    time++;
                    int cur = queue.poll();
                    tickets[cur]--;
                    if (tickets[cur] == 0) {
                        if (cur == k) {
                            return time;
                        }
                    } else {
                        queue.add(cur);
                    }
                }
                return time;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2073, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2073,\"name\":\"timeRequiredToBuy\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,2],2],\"expected\":6},{\"inputs\":[[5,1,1,1],0],\"expected\":8}]}";
}
