package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.Arrays;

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
 * LeetCode 718 · 最长重复子数组 / Maximum Length of Repeated Subarray · Medium
 * 配套笔记  ../LT_0718_动态规划_最长重复子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,1],[3,2,1,4,7]] → 3
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1196
 * https://leetcode.cn/problems/maximum-length-of-repeated-subarray/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0718.Maximum%20Length%20of%20Repeated%20Subarray/README.md
 */
public class LT0718MaximumLengthOfRepeatedSubarray {
    public int findLength(int[] nums1, int[] nums2) {
        return new Method1.Solution().findLength(nums1, nums2);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 求两个数组的最长公共连续子数组。长度均为 $1000$，枚举起点再匹配最坏 $O(n^3)$，不能接受；公共子序列的 DP 也不要求连续。 连续意味着只有在两端字符相等时，长度才能由「去掉末元后的公共后缀」加一得到，否则这段后缀长度为 $0$。 令 $f[i][j]$ 为以 $nums1[i-1]$、 $nums2[j-1]$ 结尾的公共后缀长，相等则 $f[i-1][j-1]+1$，否则为 $0$。遍历取全局最大。时间 $O(mn)$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0718.Maximum%20Length%20of%20Repeated%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLength(int[] nums1, int[] nums2) {
                int m = nums1.length;
                int n = nums2.length;
                int[][] f = new int[m + 1][n + 1];
                int ans = 0;
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (nums1[i - 1] == nums2[j - 1]) {
                            f[i][j] = f[i - 1][j - 1] + 1;
                            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, f[i][j]);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 2D 动态规划
     * 推演 dp[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/718.%20Maximum%20Length%20of%20Repeated%20Subarray
     */
    public static class Method2 {
        public static class Solution {
          public int findLength(int[] nums1, int[] nums2) {
            final int m = nums1.length;
            final int n = nums2.length;
            int ans = 0;
            int[] dp = new int[n + 1];

            for (int i = m - 1; i >= 0; --i)
              for (int j = 0; j < n; ++j) { // The order is important.
                dp[j] = nums1[i] == nums2[j] ? dp[j + 1] + 1 : 0;
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, dp[j]);
              }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_718.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * This brute force idea results in TLE.
         */
        public int findLength(int[] nums1, int[] nums2) {
            int[] shorter = nums1.length < nums2.length ? nums1 : nums2;
            int[] longer = nums1.length < nums2.length ? nums2 : nums1;
            int maxLen = 0;
            for (int i = 0; i < shorter.length - 1; i++) {
                for (int j = shorter.length; j >= 0 && j > i && j - i > maxLen; j--) {
                    int[] candidate = Arrays.copyOfRange(shorter, i, j);
                    if (candidate.length > maxLen && isSubarray(candidate, longer)) {
                        maxLen = candidate.length;
                    }
                }
            }
            return maxLen;
        }

        private boolean isSubarray(int[] candidate, int[] array) {
            for (int i = 0; i <= array.length - candidate.length; i++) {
                if (Arrays.equals(candidate, Arrays.copyOfRange(array, i, i + candidate.length))) {
                    return true;
                }
            }
            return false;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(718, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":718,\"name\":\"findLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2,1],[3,2,1,4,7]],\"expected\":3},{\"inputs\":[[0,0,0,0,0],[0,0,0,0,0]],\"expected\":5}]}";
}
