package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 1340 · 跳跃游戏 V / Jump Game V · Hard
 * 配套笔记  ../LT_1340_动态规划_跳跃游戏_V.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,4,14,6,8,13,9,7,10,6,12],2] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1729
 * https://leetcode.cn/problems/jump-game-v/
 * 记忆化搜索、排序 + 动态规划、动态规划、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1340.Jump%20Game%20V/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1340.%20Jump%20Game%20V
 */
public class LT1340JumpGameV {
    public int maxJumps(int[] arr, int d) {
        return new Method1.Solution().maxJumps(arr, d);
    }

    public int maxJumpsV2(int[] arr, int d) {
        return new Method2.Solution().maxJumps(arr, d);
    }

    public int maxJumpsV3(int[] arr, int d) {
        return new Method3.Solution().maxJumps(arr, d);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 从 $i$ 只能跳到距离不超过 $d$、严格更矮、且中间没有更高柱的位置，求从任意起点能访问的最多下标。 $n ≤ 1000$，记忆化 $dfs(i)$：向左右扫描直到越界、超距或遇到不低于自己的柱，递归取最大访问数再加一。每个起点取最大。
     * 时间复杂度 O(nd)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1340.Jump%20Game%20V/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int d;
            private int[] arr;
            private Integer[] f;

            public int maxJumps(int[] arr, int d) {
                n = arr.length;
                this.d = d;
                this.arr = arr;
                f = new Integer[n];
                int ans = 1;
                for (int i = 0; i < n; ++i) {
                    // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, dfs(i));
                }
                return ans;
            }

            private int dfs(int i) {
                if (f[i] != null) {
                    // 2. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i];
                }
                int ans = 1;
                for (int j = i - 1; j >= 0; --j) {
                    if (i - j > d || arr[j] >= arr[i]) {
                        break;
                    }
                    ans = Math.max(ans, 1 + dfs(j));
                }
                // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < n; ++j) {
                    if (j - i > d || arr[j] >= arr[i]) {
                        break;
                    }
                    // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 3 → 2。
                    ans = Math.max(ans, 1 + dfs(j));
                }
                return f[i] = ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 动态规划
     * 方法一已经按柱高从低到高填好同一张 $f$。下面的转移与那张表是同一定义。
     * 时间复杂度 O(n log n + nd)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1340.Jump%20Game%20V/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxJumps(int[] arr, int d) {
                int n = arr.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                Arrays.sort(idx, (i, j) -> arr[i] - arr[j]);
                int[] f = new int[n];
                Arrays.fill(f, 1);
                int ans = 0;
                for (int i : idx) {
                    for (int j = i - 1; j >= 0; --j) {
                        if (i - j > d || arr[j] >= arr[i]) {
                            break;
                        }
                        // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i] = Math.max(f[i], 1 + f[j]);
                    }
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (j - i > d || arr[j] >= arr[i]) {
                            break;
                        }
                        f[i] = Math.max(f[i], 1 + f[j]);
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 动态规划、栈
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1340.%20Jump%20Game%20V
     */
    public static class Method3 {
        public static class Solution {
          public int maxJumps(int[] arr, int d) {
            final int n = arr.length;
            // dp[i] := the maximum jumps starting from arr[i]
            int[] dp = new int[n];
            // a dcreasing stack that stores indices
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 0; i <= n; ++i) {
              while (!stack.isEmpty() && (i == n || arr[stack.peek()] < arr[i])) {
                List<Integer> indices = new ArrayList<>(List.of(stack.pop()));
                while (!stack.isEmpty() && arr[stack.peek()] == arr[indices.get(0)])
                  indices.add(stack.pop());
                for (final int j : indices) {
                  if (i < n && i - j <= d)
                    // Can jump from i to j.
                    // 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                  if (!stack.isEmpty() && j - stack.peek() <= d)
                    // Can jump from stack.peek() to j
                    dp[stack.peek()] = Math.max(dp[stack.peek()], dp[j] + 1);
                }
              }
              // 2. 样例 1 中，观察本行执行后 stack 的变化（节选）  [0] → [1,0] → [2] → [3,2]。
              stack.push(i);
            }

            return Arrays.stream(dp).max().getAsInt() + 1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1340, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1340,\"name\":\"maxJumps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,4,14,6,8,13,9,7,10,6,12],2],\"expected\":4},{\"inputs\":[[3,3,3,3,3],3],\"expected\":1},{\"inputs\":[[7,6,5,4,3,2,1],1],\"expected\":7},{\"inputs\":[[7,1,7,1,7,1],2],\"expected\":2},{\"inputs\":[[66],1],\"expected\":1}]}";
}
