package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 410 · 分割数组的最大值 / Split Array Largest Sum · Hard
 * 配套笔记  ../LT_0410_二分查找_分割数组的最大值.md
 * 固定分段数，最小化最大段和。
 * 手算样例 1（参数列表 → 参考结果）  [[7,2,5,10,8],2] → 18
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #277
 * https://leetcode.cn/problems/split-array-largest-sum/
 * 二分查找、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0410.Split%20Array%20Largest%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-largest-sum.md
 */
public class LT0410SplitArrayLargestSum {
    public int splitArray(int[] nums, int k) {
        return new Method1.Solution().splitArray(nums, k);
    }

    public int splitArrayV2(int[] nums, int k) {
        return new Method2.Solution().splitArray(nums, k);
    }

    public int splitArrayV3(int[] nums, int k) {
        return new Method3.Solution().splitArray(nums, k);
    }

    /**
     * 解法 1 · 二分查找
     * 枚举全部分割点组合，段数与长度都会爆炸。观察到：子数组和的上限越大，所需段数越少，可行性关于上限单调。 对上限 $mid$ 二分，贪心从左累加，超过 $mid$ 就新开一段，判断段数是否不超过 $k$。左界为 $max(nums)$，右界为总和。 二分找最小可行上限，把组合搜索换成线性校验。 我们注意到，当子数组的和的最大值越大，子数组的个数越少，当存在一个满足条件的子数组和的最大值时，那么比这个最大值更大的子数组和的最大值一定也满足条件。也就是说，我们可以对子数组和的最大值进行二分查找，找到满足条件的最小值。
     * 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 n 和 m 分别是数组的长度和数组所有元素的和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0410.Split%20Array%20Largest%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int splitArray(int[] nums, int k) {
                // 枚举全部分割点组合，段数与长度都会爆炸。观察到：子数组和的上限越大，所需段数越少，可行性关于上限单调。 对上限 mid 二分，贪心从左累加，超过 mid 就新开一段，判断段数是否不超过 k。左界为 \max(nums)，右界为总和。 二分找最小可行上限，把组合搜索换成线性校验。
                int left = 0, right = 0;
                for (int x : nums) {
                    // 1. left 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    left = Math.max(left, x);
                    right += x;
                }
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (check(nums, mid, k)) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }

            private boolean check(int[] nums, int mx, int k) {
                int s = 1 << 30, cnt = 0;
                for (int x : nums) {
                    // 4. 样例 1 中，观察本行执行后 s 的变化（节选）  1073741831 → 9 → 14 → 24。
                    s += x;
                    if (s > mx) {
                        ++cnt;
                        s = x;
                    }
                }
                return cnt <= k;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We want to split the array into k subarrays and minimize the maximum sum among them. Using recursion, we try every possible way to form the first subarray, then recursively solve for the remaining elements with k-1 subarrays. For each split point, we track the maximum sum between the current subarray and the best result from the recursive call, then take the minimum across all choices.
     * 时间: O(n * 2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-largest-sum.md
     */
    public static class Method2 {
        public static class Solution {
            public int splitArray(int[] nums, int k) {
                int n = nums.length;

                return dfs(nums, 0, k, n);
            }

            private int dfs(int[] nums, int i, int m, int n) {
                if (i == n) {
                    return m == 0 ? 0 : Integer.MAX_VALUE;
                }
                if (m == 0) {
                    return Integer.MAX_VALUE;
                }

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                int curSum = 0;
                for (int j = i; j <= n - m; j++) {
                    // 2. 样例 1 中，观察本行执行后 curSum 的变化（节选）  7 → 2 → 7 → 17。
                    curSum += nums[j];
                    res = Math.min(res, Math.max(curSum, dfs(nums, j + 1, m - 1, n)));
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems since we may compute `dfs(i, m)` multiple times with the same parameters. By caching results in a memoization table, we avoid redundant computation. The state is defined by the current index and remaining subarrays to form.
     * 时间: O(k * n ^ 2) 空间: O(k * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-largest-sum.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int splitArray(int[] nums, int k) {
                int n = nums.length;
                dp = new int[n][k + 1];
                for (int[] it : dp) {
                    Arrays.fill(it, -1);
                }
                return dfs(nums, 0, k, n);
            }

            private int dfs(int[] nums, int i, int m, int n) {
                if (i == n) {
                    return m == 0 ? 0 : Integer.MAX_VALUE;
                }
                if (m == 0) {
                    return Integer.MAX_VALUE;
                }
                if (dp[i][m] != -1) {
                    return dp[i][m];
                }

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                int curSum = 0;
                for (int j = i; j <= n - m; j++) {
                    // 2. 样例 1 中，观察本行执行后 curSum 的变化（节选）  7 → 2 → 7 → 17。
                    curSum += nums[j];
                    res = Math.min(res, Math.max(curSum, dfs(nums, j + 1, m - 1, n)));
                }

                return dp[i][m] = res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(410, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":410,\"name\":\"splitArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,2,5,10,8],2],\"expected\":18},{\"inputs\":[[1,2,3,4,5],2],\"expected\":9}]}";
}
