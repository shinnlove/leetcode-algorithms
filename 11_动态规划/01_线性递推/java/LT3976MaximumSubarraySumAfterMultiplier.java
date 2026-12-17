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
 * LeetCode 3976 · 乘以系数后最大子数组和 / Maximum Subarray Sum After Multiplier · Medium
 * 配套笔记  ../LT_3976_动态规划_乘以系数后最大子数组和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,-2,3,4,-5],2] → 14
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1548
 * https://leetcode.cn/problems/maximum-subarray-sum-after-multiplier/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3976.Maximum%20Subarray%20Sum%20After%20Multiplier/README.md
 */
public class LT3976MaximumSubarraySumAfterMultiplier {
    public long maxSubarraySum(int[] nums, int k) {
        return new Method1.Solution().maxSubarraySum(nums, k);
    }

    /**
     * 解法 1 · 动态规划
     * 子数组至多选一段连续位置乘 $k$ 或整除 $k$，也可全程不操作。 $n≤ 10^5$，需在线性时间内同时决策「尚未操作 / 正在乘 / 正在除 / 已经结束操作」。 $f[i][j]$ 表示以 $i$ 结尾、处于状态 $j$ 的最大和。四种状态之间按「开始乘或除、继续、结束」转移，每步也可从 $0$ 重新开段。答案为所有状态的最大。 滚动后空间可降为常数，时间 $O(n)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3976.Maximum%20Subarray%20Sum%20After%20Multiplier/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxSubarraySum(int[] nums, int k) {
                int n = nums.length;
                long inf = Long.MIN_VALUE / 4;

                long[][] f = new long[n + 1][4];

                for (int i = 0; i <= n; i++) {
                    Arrays.fill(f[i], inf);
                }

                f[0][0] = 0;
                long ans = inf;

                for (int i = 1; i <= n; i++) {
                    long x = nums[i - 1];

                    // 1. 写入 f[i][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][0] = Math.max(f[i - 1][0], 0) + x;
                    f[i][1] = Math.max(Math.max(f[i - 1][0], f[i - 1][1]), 0) + x * k;
                    // 2. 写入 f[i][2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][2] = Math.max(Math.max(f[i - 1][0], f[i - 1][2]), 0) + (x / k);
                    f[i][3] = Math.max(Math.max(f[i - 1][1], f[i - 1][2]), f[i - 1][3]) + x;

                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, Math.max(Math.max(f[i][0], f[i][1]), Math.max(f[i][2], f[i][3])));
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3976, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3976,\"name\":\"maxSubarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-2,3,4,-5],2],\"expected\":14},{\"inputs\":[[-5,-4,-3],2],\"expected\":-1}]}";
}
