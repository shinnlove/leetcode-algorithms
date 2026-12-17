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
 * LeetCode 3366 · 最小数组和 / Minimum Array Sum · Medium
 * 配套笔记  ../LT_3366_动态规划_最小数组和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,8,3,19,3],3,1,1] → 23
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1441
 * https://leetcode.cn/problems/minimum-array-sum/
 * 动态规划、自顶向下、自底向上
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3366.Minimum%20Array%20Sum/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3366.%20Minimum%20Array%20Sum
 */
public class LT3366MinimumArraySum {
    public int minArraySum(int[] nums, int d, int op1, int op2) {
        return new Method1.Solution().minArraySum(nums, d, op1, op2);
    }

    public int minArraySumV2(int[] nums, int k, int op1, int op2) {
        return new Method2.Solution().minArraySum(nums, k, op1, op2);
    }

    public int minArraySumV3(int[] nums, int k, int op1, int op2) {
        return new Method3.Solution().minArraySum(nums, k, op1, op2);
    }

    /**
     * 解法 1 · 动态规划
     * 对每个数可使用「除二向上取整」与「减 $d$」两种操作，次数分别不超过 $op1,op2$，求最小数组和。 $n ≤ 100$，三维 DP 可行。 $f[i][j][k]$ 为处理前 $i$ 个数、用了 $j$ 次操作一与 $k$ 次操作二的最小和。单个数还可两种操作连用，顺序不同结果不同，需都枚举。 答案为最后一层所有 $(j,k)$ 的最小值。
     * 时间复杂度 O(n op1 op2)，空间复杂度 O(n op1 op2)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3366.Minimum%20Array%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minArraySum(int[] nums, int d, int op1, int op2) {
                int n = nums.length;
                int[][][] f = new int[n + 1][op1 + 1][op2 + 1];
                final int inf = 1 << 29;
                for (var g : f) {
                    for (var h : g) {
                        Arrays.fill(h, inf);
                    }
                }
                f[0][0][0] = 0;
                for (int i = 1; i <= n; ++i) {
                    int x = nums[i - 1];
                    for (int j = 0; j <= op1; ++j) {
                        for (int k = 0; k <= op2; ++k) {
                            f[i][j][k] = f[i - 1][j][k] + x;
                            if (j > 0) {
                                // 1. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j - 1][k] + (x + 1) / 2);
                            }
                            if (k > 0 && x >= d) {
                                f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j][k - 1] + (x - d));
                            }
                            if (j > 0 && k > 0) {
                                int y = (x + 1) / 2;
                                if (y >= d) {
                                    f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j - 1][k - 1] + (y - d));
                                }
                                if (x >= d) {
                                    f[i][j][k]
                                        = Math.min(f[i][j][k], f[i - 1][j - 1][k - 1] + (x - d + 1) / 2);
                                }
                            }
                        }
                    }
                }
                // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = inf;
                for (int j = 0; j <= op1; ++j) {
                    for (int k = 0; k <= op2; ++k) {
                        // 3. ans 是滚动维护的历史最小值。新候选 f[n][j][k] 不能改进时保留原值。
                        ans = Math.min(ans, f[n][j][k]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 自顶向下
     * 时间 O(k · op1 · op2)，空间 O(k · op1 · op2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3366.%20Minimum%20Array%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int minArraySum(int[] nums, int k, int op1, int op2) {
            final int n = nums.length;
            // dp[i][j][k] := the minimum sum of nums[i..n - 1] with j operations of op1
            // and k operations of op2
            int[][][] dp = new int[n + 1][op1 + 1][op2 + 1];

            Arrays.stream(dp).forEach(
                A -> Arrays.stream(A).forEach(B -> Arrays.fill(B, Integer.MAX_VALUE)));

            // Base case: When index reaches the end of the array, the result is 0.
            for (int i = 0; i <= op1; ++i)
              for (int j = 0; j <= op2; ++j)
                dp[n][i][j] = 0;

            for (int i = n - 1; i >= 0; --i)
              for (int o1 = 0; o1 <= op1; ++o1)
                for (int o2 = 0; o2 <= op2; ++o2) {
                  // 1. 样例 1 中，观察本行执行后 sum 的变化（节选）  3 → 3 → 3 → 3。
                  int sum = nums[i] + dp[i + 1][o1][o2];
                  if (o1 > 0)
                    sum = Math.min(sum, (nums[i] + 1) / 2 + dp[i + 1][o1 - 1][o2]);
                  if (o2 > 0 && nums[i] >= k)
                    sum = Math.min(sum, nums[i] - k + dp[i + 1][o1][o2 - 1]);
                  if (o1 > 0 && o2 > 0) {
                    if ((nums[i] + 1) / 2 >= k)
                      sum = Math.min(sum, (nums[i] + 1) / 2 - k + dp[i + 1][o1 - 1][o2 - 1]);
                    if (nums[i] >= k)
                      sum = Math.min(sum, (nums[i] - k + 1) / 2 + dp[i + 1][o1 - 1][o2 - 1]);
                  }
                  dp[i][o1][o2] = sum;
                }

            // 2. 需要交出的状态是 dp[0][op1][op2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[0][op1][op2];
          }
        }
    }

    /**
     * 解法 3 · 自底向上
     * 时间 O(k · op1 · op2)，空间 O(k · op1 · op2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3366.%20Minimum%20Array%20Sum
     */
    public static class Method3 {
        public static class Solution {
          public int minArraySum(int[] nums, int k, int op1, int op2) {
            Integer[][][] mem = new Integer[nums.length][op1 + 1][op2 + 1];
            return minArraySum(nums, 0, op1, op2, k, mem);
          }

          // Returns the minimum sum of nums[i..n - 1] with `op1` operations of op1 and
          // `op2` operations of op2.
          private int minArraySum(int[] nums, int i, int op1, int op2, int k, Integer[][][] mem) {
            if (i == nums.length)
              return 0;
            if (mem[i][op1][op2] != null)
              // 需要交出的状态是 mem[i][op1][op2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[i][op1][op2];
            int res = nums[i] + minArraySum(nums, i + 1, op1, op2, k, mem);
            if (op1 > 0)
              res = Math.min(res, (nums[i] + 1) / 2 + minArraySum(nums, i + 1, op1 - 1, op2, k, mem));
            if (op2 > 0 && nums[i] >= k)
              res = Math.min(res, nums[i] - k + minArraySum(nums, i + 1, op1, op2 - 1, k, mem));
            if (op1 > 0 && op2 > 0) {
              if ((nums[i] + 1) / 2 >= k)
                res = Math.min(res,
                               (nums[i] + 1) / 2 - k + minArraySum(nums, i + 1, op1 - 1, op2 - 1, k, mem));
              if (nums[i] >= k)
                res = Math.min(res,
                               (nums[i] - k + 1) / 2 + minArraySum(nums, i + 1, op1 - 1, op2 - 1, k, mem));
            }
            return mem[i][op1][op2] = res;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3366, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3366,\"name\":\"minArraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,8,3,19,3],3,1,1],\"expected\":23},{\"inputs\":[[2,4,3],3,2,1],\"expected\":3}]}";
}
