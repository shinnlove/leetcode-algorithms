package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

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
 * LeetCode 1671 · 得到山形数组的最少删除次数 / Minimum Number of Removals to Make Mountain Array · Hard
 * 配套笔记  ../LT_1671_动态规划_得到山形数组的最少删除次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,1]] → 0
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1829
 * https://leetcode.cn/problems/minimum-number-of-removals-to-make-mountain-array/
 * 动态规划、动态规划、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1671.Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1671.%20Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array
 */
public class LT1671MinimumNumberOfRemovalsToMakeMountainArray {
    public int minimumMountainRemovals(int[] nums) {
        return new Method1.Solution().minimumMountainRemovals(nums);
    }

    public int minimumMountainRemovalsV2(int[] nums) {
        return new Method2.Solution().minimumMountainRemovals(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 山形数组在峰两侧严格升降。删最少元素等于留下最长山形子序列。 $n ≤ 1000$，可对每个峰算左侧 LIS 与右侧 LDS。 $left[i]$、 $right[i]$ 分别为以 $i$ 结尾的最长上升、以 $i$ 开头的最长下降；峰须满足两者都大于 $1$。 最少删除为 $n-max(left[i]+right[i]-1)$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1671.Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumMountainRemovals(int[] nums) {
                int n = nums.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, 1);
                Arrays.fill(right, 1);
                for (int i = 1; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (nums[i] > nums[j]) {
                            left[i] = Math.max(left[i], left[j] + 1);
                        }
                    }
                }
                for (int i = n - 2; i >= 0; --i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (nums[i] > nums[j]) {
                            right[i] = Math.max(right[i], right[j] + 1);
                        }
                    }
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (left[i] > 1 && right[i] > 1) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, left[i] + right[i] - 1);
                    }
                }
                return n - ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划、二分查找
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1671.%20Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int minimumMountainRemovals(int[] nums) {
            int[] l = lengthOfLIS(nums);
            int[] r = reversed(lengthOfLIS(reversed(nums)));
            int maxMountainSeq = 0;

            for (int i = 0; i < nums.length; ++i)
              if (l[i] > 1 && r[i] > 1)
                // 1. maxMountainSeq 是滚动维护的历史最大值。新候选 l[i] + r[i] - 1 不能改进时保留原值。
                maxMountainSeq = Math.max(maxMountainSeq, l[i] + r[i] - 1);

            return nums.length - maxMountainSeq;
          }

          // Similar to 300. Longest Increasing Subsequence
          private int[] lengthOfLIS(int[] nums) {
            // tails[i] := the minimum tail of all the increasing subsequences with
            // length i + 1
            List<Integer> tails = new ArrayList<>();
            // dp[i] := the length of LIS ending in nums[i]
            int[] dp = new int[nums.length];
            for (int i = 0; i < nums.length; ++i) {
              final int num = nums[i];
              if (tails.isEmpty() || num > tails.get(tails.size() - 1))
                tails.add(num);
              else
                tails.set(firstGreaterEqual(tails, num), num);
              dp[i] = tails.size();
            }
            return dp;
          }

          private int firstGreaterEqual(List<Integer> arr, int target) {
            final int i = Collections.binarySearch(arr, target);
            return i < 0 ? -i - 1 : i;
          }

          private int[] reversed(int[] nums) {
            int[] arr = nums.clone();
            int l = 0;
            // 2. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int r = nums.length - 1;
            while (l < r)
              swap(arr, l++, r--);
            return arr;
          }

          private void swap(int[] arr, int i, int j) {
            final int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、动态规划、哈希集合
     * 按操作计，时间 O(L+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1671_minimum_number_of_removals_to_make_mountain_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minimumMountainRemovals(int[] nums) {
                int n = nums.length;
                // lbs -> longest bitomic subsequence
                int lbs = 0;
                int[] dp = new int[n];
                // dp[i] -> lis end at index i, dp2[i] -> lds end at index i
                int[] dp2 = new int[n];
                List<Integer> lis = new ArrayList<>();
                // calculate longest increasing subsequence
                for (int i = 0; i < n - 1; i++) {
                    if (lis.isEmpty() || lis.get(lis.size() - 1) < nums[i]) {
                        // 1. 样例 1 中，观察本行执行后 lis 的变化（节选）  [1] → [1,3]。
                        lis.add(nums[i]);
                    } else {
                        int idx = Collections.binarySearch(lis, nums[i]);
                        if (idx < 0) {
                            lis.set(-idx - 1, nums[i]);
                        }
                    }
                    dp[i] = lis.size();
                }
                lis = new ArrayList<>();
                // calculate longest decreasing subsequence
                for (int i = n - 1; i >= 1; i--) {
                    if (lis.isEmpty() || lis.get(lis.size() - 1) < nums[i]) {
                        lis.add(nums[i]);
                    } else {
                        int idx = Collections.binarySearch(lis, nums[i]);
                        if (idx < 0) {
                            lis.set(-idx - 1, nums[i]);
                        }
                    }
                    dp2[i] = lis.size();
                    if (dp[i] > 1 && dp2[i] > 1) {
                        // 2. lbs 是滚动维护的历史最大值。新候选 dp[i] + dp2[i] - 1 不能改进时保留原值。
                        lbs = Math.max(lbs, dp[i] + dp2[i] - 1);
                    }
                }
                return n - lbs;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1671, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1671,\"name\":\"minimumMountainRemovals\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1]],\"expected\":0},{\"inputs\":[[2,1,1,5,6,2,3,1]],\"expected\":3}]}";
}
