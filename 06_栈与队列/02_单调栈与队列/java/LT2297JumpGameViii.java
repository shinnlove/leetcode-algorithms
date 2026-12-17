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
 * LeetCode 2297 · 跳跃游戏 VIII / Jump Game VIII · Medium
 * 配套笔记  ../LT_2297_栈与队列_跳跃游戏_VIII.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,4,4,1],[3,7,6,4,2]] → 8
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1720
 * https://leetcode.cn/problems/jump-game-viii/
 * 单调栈 + 动态规划、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2297.Jump%20Game%20VIII/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2297.%20Jump%20Game%20IX
 */
public class LT2297JumpGameViii {
    public long minCost(int[] nums, int[] costs) {
        return new Method1.Solution().minCost(nums, costs);
    }

    public long minCostV2(int[] nums, int[] costs) {
        return new Method2.Solution().minCost(nums, costs);
    }

    /**
     * 解法 1 · 单调栈 + 动态规划
     * 从 $i$ 只能跳到「下一个 $≥ nums[i]$」或「下一个 $< nums[i]$」的位置，求到达终点的最小花费。 $n$ 较大时不能对每个 $i$ 向右扫描。这两个后继正是单调栈能在线性时间内求出的。 从右往左分别维护严格递增、非严格递减的栈，得到邻接表 $g[i]$。再按 $i$ 从小到大松弛 $f[j] = min(f[j], f[i]+costs[j])$。边数 $O(n)$，最短路即一遍 DP。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2297.Jump%20Game%20VIII/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minCost(int[] nums, int[] costs) {
                int n = nums.length;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = n - 1; i >= 0; --i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] < nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        g[i].add(stk.peek());
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [4] → [3] → [2,3] → [1,2,3]。
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        g[i].add(stk.peek());
                    }
                    stk.push(i);
                }
                long[] f = new long[n];
                Arrays.fill(f, 1L << 60);
                f[0] = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j : g[i]) {
                        // 3. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[j] = Math.min(f[j], f[i] + costs[j]);
                    }
                }
                return f[n - 1];
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2297.%20Jump%20Game%20IX
     */
    public static class Method2 {
        public static class Solution {
          public long minCost(int[] nums, int[] costs) {
            final int n = nums.length;
            // dp[i] := the minimum cost to jump to i
            long[] dp = new long[n];
            Deque<Integer> maxStack = new ArrayDeque<>();
            Deque<Integer> minStack = new ArrayDeque<>();

            Arrays.fill(dp, Long.MAX_VALUE);
            dp[0] = 0;

            for (int i = 0; i < n; ++i) {
              while (!maxStack.isEmpty() && nums[i] >= nums[maxStack.peek()])
                // 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i] = Math.min(dp[i], dp[maxStack.pop()] + costs[i]);
              while (!minStack.isEmpty() && nums[i] < nums[minStack.peek()])
                dp[i] = Math.min(dp[i], dp[minStack.pop()] + costs[i]);
              // 2. 样例 1 中，观察本行执行后 maxStack 的变化（节选）  [0] → [1,0] → [2] → [3]。
              maxStack.push(i);
              minStack.push(i);
            }

            return dp[n - 1];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2297, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2297,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,4,4,1],[3,7,6,4,2]],\"expected\":8},{\"inputs\":[[0,1,2],[1,1,1]],\"expected\":2}]}";
}
