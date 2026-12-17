package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 674 · 最长连续递增序列 / Longest Continuous Increasing Subsequence · Easy
 * 配套笔记  ../LT_0674_数组与哈希_最长连续递增序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,5,4,7]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #760
 * https://leetcode.cn/problems/longest-continuous-increasing-subsequence/
 * 一次遍历、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
 */
public class LT0674LongestContinuousIncreasingSubsequence {
    public int findLengthOfLCIS(int[] nums) {
        return new Method1.Solution().findLengthOfLCIS(nums);
    }

    public int findLengthOfLCISV2(int[] nums) {
        return new Method2.Solution().findLengthOfLCIS(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 连续递增子数组必须相邻，不必做一般 LIS。一次扫描即可。 用 $cnt$ 记当前段长度，相邻递增则加一并更新答案，否则重置为 $1$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLengthOfLCIS(int[] nums) {
                int ans = 1;
                for (int i = 1, cnt = 1; i < nums.length; ++i) {
                    if (nums[i - 1] < nums[i]) {
                        // ans 是滚动维护的历史最大值。新候选 ++cnt 不能改进时保留原值。
                        ans = Math.max(ans, ++cnt);
                    } else {
                        cnt = 1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 计数扫描与双指针等价：外指针停在段首，内指针滑到段尾，长度 $j-i$，再把外指针跳到 $j$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findLengthOfLCIS(int[] nums) {
                int ans = 1;
                int n = nums.length;
                for (int i = 0; i < n;) {
                    int j = i + 1;
                    while (j < n && nums[j - 1] < nums[j]) {
                        ++j;
                    }
                    // ans 是滚动维护的历史最大值。新候选 j - i 不能改进时保留原值。
                    ans = Math.max(ans, j - i);
                    i = j;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/13-Dynamic-Programming-1/13-5-LIS/0674-longest-continuous-increasing-subsequence/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            // 最长且「连续」递增的子序列，关键字：连续，其实就是连续子数组的意思
            // 方法一：动态规划

            public int findLengthOfLCIS(int[] nums) {
                int len = nums.length;
                if (len == 0) {
                    return 0;
                }
                // dp[i]：以 nums[i] 结尾的最长连续递增的子序列的长度
                int[] dp = new int[len];
                // 初始化
                dp[0] = 1;
                // 递推开始
                int res = 1;
                for (int i = 1; i < len; i++) {
                    if (nums[i - 1] < nums[i]) {
                        dp[i] = dp[i - 1] + 1;
                    } else {
                        dp[i] = 1;
                    }
                    // 在遍历的过程中记录最大值
                    res = Math.max(res, dp[i]);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(674, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":674,\"name\":\"findLengthOfLCIS\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5,4,7]],\"expected\":3},{\"inputs\":[[2,2,2,2,2]],\"expected\":1}]}";
}
