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
 * LeetCode 2534 · 通过门的时间 / Time Taken to Cross the Door · Hard
 * 配套笔记  ../LT_2534_栈与队列_通过门的时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,1,2,4],[0,1,0,0,1]] → [0,3,1,2,4]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1281
 * https://leetcode.cn/problems/time-taken-to-cross-the-door/
 * 队列 + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2534.Time%20Taken%20to%20Cross%20the%20Door/README.md
 */
public class LT2534TimeTakenToCrossTheDoor {
    public int[] timeTaken(int[] arrival, int[] state) {
        return new Method1.Solution().timeTaken(arrival, state);
    }

    /**
     * 解法 1 · 队列 + 模拟
     * 每秒门只让一人通过；两侧都有人时沿用上一秒的方向，空闲后默认先出。按到达时间模拟即可， $n≤ 10^5$ 时需避免每秒空转过久，但到达时间与 $n$ 同阶，逐秒处理仍是线性。 用两个队列分别收进入与离开的请求。时钟 $t$ 前进时把已到达者入队；两队皆非空则弹出门当前方向 $st$ 的队首，仅一队非空则改 $st$ 为该方向，皆空则把门重置为离开。每人的通过时刻写入答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示数组 arrival 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2534.Time%20Taken%20to%20Cross%20the%20Door/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] timeTaken(int[] arrival, int[] state) {
                Deque<Integer>[] q = new Deque[2];
                Arrays.setAll(q, i -> new ArrayDeque<>());
                int n = arrival.length;
                int t = 0, i = 0, st = 1;
                int[] ans = new int[n];
                while (i < n || !q[0].isEmpty() || !q[1].isEmpty()) {
                    while (i < n && arrival[i] <= t) {
                        q[state[i]].add(i++);
                    }
                    if (!q[0].isEmpty() && !q[1].isEmpty()) {
                        ans[q[st].poll()] = t;
                    } else if (!q[0].isEmpty() || !q[1].isEmpty()) {
                        // 样例 1 中，观察本行执行后 st 的变化（节选）  0 → 1 → 1。
                        st = q[0].isEmpty() ? 1 : 0;
                        ans[q[st].poll()] = t;
                    } else {
                        st = 1;
                    }
                    ++t;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2534, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2534,\"name\":\"timeTaken\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,1,2,4],[0,1,0,0,1]],\"expected\":[0,3,1,2,4]},{\"inputs\":[[0,0,0],[1,0,1]],\"expected\":[0,2,1]}]}";
}
