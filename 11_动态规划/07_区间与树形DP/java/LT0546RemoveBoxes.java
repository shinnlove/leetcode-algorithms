package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;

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
 * LeetCode 546 · 移除盒子 / Remove Boxes · Hard
 * 配套笔记  ../LT_0546_动态规划_移除盒子.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,2,2,3,4,3,1]] → 23
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #1002
 * https://leetcode.cn/problems/remove-boxes/
 * 记忆化搜索、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0546.Remove%20Boxes/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/546.%20Remove%20Boxes
 */
public class LT0546RemoveBoxes {
    public int removeBoxes(int[] boxes) {
        return new Method1.Solution().removeBoxes(boxes);
    }

    public int removeBoxesV2(int[] boxes) {
        return new Method2.Solution().removeBoxes(boxes);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 每次消除一段连续同色，得分为长度平方，消除顺序影响后续拼接。区间 DP 的状态还要带上右侧已经连着的同色个数，否则无法表达「先消中间再与右边合并」。 $dfs(i,j,k)$ 表示区间 $[i,j]$ 且 $boxes[j]$ 右侧已有 $k$ 个同色。先把 $j$ 左侧连续同色收进 $k$，再选择直接消掉 $j$ 或找到更左的同色 $h$ 先清开中间再与 $j$ 合并。记忆化避免重复区间。 设计递归函数 `dfs(i, j, k)` 表示当前处理的区间为 `[i, j]`，且该区间的右边有 `k` 个与 `boxes[j]` 相同的元素，返回该区间的最大积分。答案即为 `dfs(0, n - 1, 0)`。 对于 `dfs(i, j, k)`，我们可以直接删除 `boxes[j]` 和其右边的 `k` 个元素，所得积分为 `dfs(i, j - 1, 0) + (k + 1) * (k + 1)`。
     * 时间复杂度 O(n^4)，空间复杂度 O(n^3)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0546.Remove%20Boxes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][][] f;
            private int[] b;

            public int removeBoxes(int[] boxes) {
                // 每次消除一段连续同色，得分为长度平方，消除顺序影响后续拼接。区间 DP 的状态还要带上右侧已经连着的同色个数，否则无法表达「先消中间再与右边合并」。 dfs(i,j,k) 表示区间 [i,j] 且 boxes[j] 右侧已有 k 个同色。先把 j 左侧连续同色收进 k，再选择直接消掉 j 或找到更左的同色 h 先清开中间再与 j 合并。记忆化避免重复区间。
                b = boxes;
                int n = b.length;
                f = new int[n][n][n];
                return dfs(0, n - 1, 0);
            }

            private int dfs(int i, int j, int k) {
                if (i > j) {
                    return 0;
                }
                while (i < j && b[j] == b[j - 1]) {
                    --j;
                    ++k;
                }
                if (f[i][j][k] > 0) {
                    // 1. 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 11 → 12。
                int ans = dfs(i, j - 1, 0) + (k + 1) * (k + 1);
                for (int h = i; h < j; ++h) {
                    if (b[h] == b[j]) {
                        // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, dfs(h + 1, j - 1, 0) + dfs(i, h, k + 1));
                    }
                }
                f[i][j][k] = ans;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 时间 O(n^4)，空间 O(n^3)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/546.%20Remove%20Boxes
     */
    public static class Method2 {
        public static class Solution {
          public int removeBoxes(int[] boxes) {
            final int n = boxes.length;
            int[][][] mem = new int[n][n][n];
            return removeBoxes(boxes, 0, n - 1, 0, mem);
          }

          // Returns the maximum score of boxes[i..j] if k boxes are equal to boxes[j]
          private int removeBoxes(int[] boxes, int i, int j, int k, int[][][] mem) {
            if (i > j)
              return 0;
            if (mem[i][j][k] > 0)
              // 1. 需要交出的状态是 mem[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[i][j][k];

            // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  8 → 7 → 6 → 5。
            int r = j;
            int sameBoxes = k + 1;
            while (r > 0 && boxes[r - 1] == boxes[r]) {
              --r;
              ++sameBoxes;
            }
            mem[i][j][k] = removeBoxes(boxes, i, r - 1, 0, mem) + sameBoxes * sameBoxes;

            for (int p = i; p < r; ++p)
              if (boxes[p] == boxes[r])
                mem[i][j][k] = Math.max(mem[i][j][k], removeBoxes(boxes, i, p, sameBoxes, mem) +
                                                          removeBoxes(boxes, p + 1, r - 1, 0, mem));

            return mem[i][j][k];
          }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0546_remove_boxes/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private Integer[][][] dp;

            public int removeBoxes(int[] boxes) {
                int n = boxes.length;
                dp = new Integer[n][n][n + 1];
                return helper(boxes, 0, n - 1, 0);
            }

            private int helper(int[] boxes, int left, int right, int count) {
                // 1. 边界自测  令 left 恰好等于 right，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (left > right) {
                    return 0;
                }
                if (dp[left][right][count] != null) {
                    return dp[left][right][count];
                }
                // 2. 样例 1 中，观察本行执行后 leftDash 的变化（节选）  0 → 1 → 2 → 5。
                int leftDash = left;
                int countDash = count;
                while (leftDash < right && boxes[leftDash] == boxes[leftDash + 1]) {
                    leftDash++;
                    countDash++;
                }
                int ans;
                ans = helper(boxes, leftDash + 1, right, 0) + (countDash + 1) * (countDash + 1);
                for (int i = leftDash + 1; i <= right; i++) {
                    if (boxes[i] == boxes[leftDash]) {
                        int temp =
                                helper(boxes, leftDash + 1, i - 1, 0)
                                        + helper(boxes, i, right, countDash + 1);
                        ans = Math.max(temp, ans);
                    }
                }
                dp[left][right][count] = ans;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(546, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":546,\"name\":\"removeBoxes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,2,2,3,4,3,1]],\"expected\":23},{\"inputs\":[[1,1,1]],\"expected\":9},{\"inputs\":[[1]],\"expected\":1}]}";
}
