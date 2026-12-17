package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;
import java.util.Deque;
import java.util.ArrayDeque;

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
 * LeetCode 1696 · 跳跃游戏 VI / Jump Game VI · Medium
 * 配套笔记  ../LT_1696_栈与队列_跳跃游戏_VI.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,-1,-2,4,-7,3],2] → 7
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1405
 * https://leetcode.cn/problems/jump-game-vi/
 * 动态规划 + 单调队列优化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1696.Jump%20Game%20VI/README.md
 */
public class LT1696JumpGameVi {
    public int maxResult(int[] nums, int k) {
        return new Method1.Solution().maxResult(nums, k);
    }

    /**
     * 解法 1 · 动态规划 + 单调队列优化
     * 从 $i$ 可跳到 $(i,i+k]$，得分累加落地值，求到终点的最大得分。朴素 $f[i]=nums[i]+max_{i-k ≤ j < i} f[j]$ 是 $O(nk)$， $n$ 达 $10^5$。 窗口最大值用单调递减队列存下标： $f[q[0]]$ 即最优前驱，队尾弹出不优的 $f$，队首丢掉滑出窗口的下标。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1696.Jump%20Game%20VI/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxResult(int[] nums, int k) {
                int n = nums.length;
                int[] f = new int[n];
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(0);
                for (int i = 0; i < n; ++i) {
                    if (i - q.peekFirst() > k) {
                        q.pollFirst();
                    }
                    f[i] = nums[i] + f[q.peekFirst()];
                    // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!q.isEmpty() && f[q.peekLast()] <= f[i]) {
                        q.pollLast();
                    }
                    q.offerLast(i);
                }
                return f[n - 1];
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索、动态规划
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1696.%20Jump%20Game%20VI
     */
    public static class Method2 {
        public static class Solution {
          public int maxResult(int[] nums, int k) {
            // Stores dp[i] within the bounds.
            Deque<Integer> maxQ = new ArrayDeque<>(List.of(0));
            // dp[i] := the maximum score to consider nums[0..i]
            int[] dp = new int[nums.length];
            dp[0] = nums[0];

            for (int i = 1; i < nums.length; ++i) {
              // Pop the index if it's out-of-bounds.
              if (maxQ.peekFirst() + k < i)
                maxQ.pollFirst();
              dp[i] = dp[maxQ.peekFirst()] + nums[i];
              // Pop indices that won't be chosen in the future.
              while (!maxQ.isEmpty() && dp[maxQ.peekLast()] <= dp[i])
                maxQ.pollLast();
              maxQ.offerLast(i);
            }

            return dp[nums.length - 1];
          }
        }
    }


    /**
     * 解法 3 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1696_jump_game_vi/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxResult(int[] nums, int k) {
                Deque<int[]> deque = new ArrayDeque<>();
                deque.offer(new int[] {0, nums[0]});
                for (int i = 1; i < nums.length; i++) {
                    // 样例 1 中，观察本行执行后 max 的变化（节选）  1 → 1 → 0 → 4。
                    int max = deque.peek()[1];
                    int[] next = new int[] {i, max + nums[i]};
                    while (!deque.isEmpty() && deque.peekLast()[1] <= next[1]) {
                        // PURGE FROM THE END
                        deque.pollLast();
                    }
                    deque.offer(next);
                    if (deque.peekFirst()[0] <= i - k) {
                        // PURGE FROM THE HEAD
                        deque.pollFirst();
                    }
                }
                return deque.peekLast()[1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1696, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1696,\"name\":\"maxResult\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-1,-2,4,-7,3],2],\"expected\":7},{\"inputs\":[[10,-5,-2,4,0,3],3],\"expected\":17},{\"inputs\":[[1,-5,-20,4,-1,3,-6,-3],2],\"expected\":0}]}";
}
