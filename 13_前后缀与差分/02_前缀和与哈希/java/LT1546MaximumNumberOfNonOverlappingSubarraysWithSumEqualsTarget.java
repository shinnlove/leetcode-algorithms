package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 1546 · 和为目标值且不重叠的非空子数组的最大数目 / Maximum Number of Non-Overlapping Subarrays With Sum Equals Target · Medium
 * 配套笔记  ../LT_1546_前后缀与差分_和为目标值且不重叠的非空子数组的最大数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1,1,1],2] → 2
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1791
 * https://leetcode.cn/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/
 * 贪心 + 前缀和 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1546.Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target/README.md
 */
public class LT1546MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget {
    public int maxNonOverlapping(int[] nums, int target) {
        return new Method1.Solution().maxNonOverlapping(nums, target);
    }

    /**
     * 解法 1 · 贪心 + 前缀和 + 哈希表
     * 选出尽量多段互不重叠、和为 $target$ 的子数组。 $n≤ 10^5$，区间 DP 不可行。若两段相交，留下更靠左结束的那段不会减少后续可选数量。 从左到右用前缀和哈希表找最早结束的和为 $target$ 的段，计入答案后从下一段重新开始。贪心保证每段都尽量短、尽早结束，从而给后面留下更多空间。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1546.Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxNonOverlapping(int[] nums, int target) {
                int ans = 0, n = nums.length;
                for (int i = 0; i < n; ++i) {
                    Set<Integer> vis = new HashSet<>();
                    int s = 0;
                    vis.add(0);
                    while (i < n) {
                        // 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += nums[i];
                        if (vis.contains(s - target)) {
                            ++ans;
                            break;
                        }
                        ++i;
                        vis.add(s);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1546.%20Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target
     */
    public static class Method2 {
        public static class Solution {
          public static int maxNonOverlapping(int[] nums, int target) {
            // Ending the subarray ASAP always has a better result.
            int ans = 0;
            int prefix = 0;
            Set<Integer> prefixes = new HashSet<>(Arrays.asList(0));

            // Greedily find the subarrays that equal to the target.
            for (int num : nums) {
              // 样例 1 中，观察本行执行后 prefix 的变化（节选）  1 → 2 → 1 → 2。
              prefix += num;
              // Check if there is a subarray ends in here and equals to the target.
              if (prefixes.contains(prefix - target)) {
                // Find one and discard all the prefixes that have been used.
                ans++;
                prefix = 0;
                prefixes = new HashSet<>(Arrays.asList(0));
              } else {
                prefixes.add(prefix);
              }
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_target/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxNonOverlapping(int[] nums, int target) {
                int culSum = 0;
                int res = 0;
                Map<Integer, Integer> map = new HashMap<>();
                map.put(0, 0);
                for (int num : nums) {
                    // 1. 样例 1 中，观察本行执行后 culSum 的变化（节选）  1 → 2 → 3 → 4。
                    culSum += num;
                    if (map.containsKey(culSum - target)) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, map.get(culSum - target) + 1);
                    }
                    map.put(culSum, res);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1546, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1546,\"name\":\"maxNonOverlapping\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,1,1],2],\"expected\":2},{\"inputs\":[[-1,3,5,1,4,2,-9],6],\"expected\":2},{\"inputs\":[[-2,6,6,3,5,4,1,2,8],10],\"expected\":3},{\"inputs\":[[0,0,0],0],\"expected\":3}]}";
}
