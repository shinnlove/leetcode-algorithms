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
 * LeetCode 53 · 最大子数组和 / Maximum Subarray · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #35
 * https://leetcode.cn/problems/maximum-subarray/
 * Kadane 维护以当前位置结尾的最佳和、分治合并跨中点区间、枚举区间并累计区间和
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/53.%20Maximum%20Subarray
 */
public class LT0053MaximumSubarray {
    public int maxSubArray(int[] nums) {
        return new Method1.Solution().maxSubArray(nums);
    }

    public int maxSubArrayV2(int[] nums) {
        return new Method2.Solution().maxSubArray(nums);
    }

    public int maxSubArrayV3(int[] nums) {
        return new Method3.Solution().maxSubArray(nums);
    }

    /**
     * 解法 1 · Kadane 维护以当前位置结尾的最佳和
     * We want the maximum sum of a contiguous subarray. Kadane’s Algorithm is based on one simple observation: - if the running sum becomes negative, keeping it will only reduce the sum of any future subarray So whenever the current sum drops below zero, we reset it and start a new subarray from the next element. As we scan the array once, we keep track of: - the best subarray sum ending at the current position - the best subarra…
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSubArray(int[] nums) {
                int maxSub = nums[0], curSum = 0;
                for (int num : nums) {
                    if (curSum < 0) {
                        curSum = 0;
                    }
                    curSum += num;
                    maxSub = Math.max(maxSub, curSum);
                }
                return maxSub;
            }
        }
    }

    /**
     * 解法 2 · 分治合并跨中点区间
     * 完整实现位于本题的 Java 文件。返回处 `return Arrays.stream(dp).max().getAsInt()` 给出了这一版最终取值的位置。
     * 时间 O(nlog n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/53.%20Maximum%20Subarray
     */
    public static class Method2 {
        public static class Solution {
          public int maxSubArray(int[] nums) {
            // dp[i] := the maximum sum subarray ending in i
            int[] dp = new int[nums.length];

            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[0] = nums[0];
            for (int i = 1; i < nums.length; ++i)
              dp[i] = Math.max(nums[i], dp[i - 1] + nums[i]);

            return Arrays.stream(dp).max().getAsInt();
          }
        }
    }

    /**
     * 解法 3 · 枚举区间并累计区间和
     * This problem asks us to find the maximum sum of any contiguous subarray. The most straightforward way to think about this is: - try every possible subarray - calculate its sum - keep track of the maximum sum we see A subarray is defined by a start index `i` and an end index `j`. By fixing `i` and expanding `j` to the right, we can compute the sum of all subarrays that start at `i`. This approach is easy to understand and wo…
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxSubArray(int[] nums) {
                int n = nums.length, res = nums[0];
                for (int i = 0; i < n; i++) {
                    int cur = 0;
                    for (int j = i; j < n; j++) {
                        cur += nums[j];
                        res = Math.max(res, cur);
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(53, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":53,\"name\":\"maxSubArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-2,1,-3,4,-1,2,1,-5,4]],\"expected\":6},{\"inputs\":[[1]],\"expected\":1},{\"inputs\":[[5,4,-1,7,8]],\"expected\":23},{\"inputs\":[[5,-5,-5]],\"expected\":5},{\"inputs\":[[-5,-1,3]],\"expected\":3},{\"inputs\":[[5,-3,2]],\"expected\":5},{\"inputs\":[[0,0,-1,-5]],\"expected\":0},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":7},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":5},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":4},{\"inputs\":[[-1]],\"expected\":-1},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":13},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":5},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":5},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":3},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":3},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":15},{\"inputs\":[[-3,5]],\"expected\":5},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":9},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":13},{\"inputs\":[[1,4,5,5]],\"expected\":15},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":18},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":13},{\"inputs\":[[4,0,0,3]],\"expected\":7},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":3},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":10},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":2},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":5},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":3},{\"inputs\":[[-3,1,1,0]],\"expected\":2},{\"inputs\":[[4,0]],\"expected\":4},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":17},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":5},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":5},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":12}]}";
}
