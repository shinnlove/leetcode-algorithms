package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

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
 * LeetCode 2025 · 分割数组的最多方案数 / Maximum Number of Ways to Partition an Array · Hard
 * 配套笔记  ../LT_2025_前后缀与差分_分割数组的最多方案数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,-1,2],3] → 1
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1987
 * https://leetcode.cn/problems/maximum-number-of-ways-to-partition-an-array/
 * 前缀和 + 哈希表、哈希计数、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2025.Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2025.%20Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array
 */
public class LT2025MaximumNumberOfWaysToPartitionAnArray {
    public int waysToPartition(int[] nums, int k) {
        return new Method1.Solution().waysToPartition(nums, k);
    }

    public int waysToPartitionV2(int[] nums, int k) {
        return new Method2.Solution().waysToPartition(nums, k);
    }

    /**
     * 解法 1 · 前缀和 + 哈希表
     * 分割要求左右和相等，即某个前缀等于总和一半。 $n ≤ 10^5$，至多改一个位置为 $k$，不能对每个改法再扫一遍前缀。 不改时，若总和为偶数，答案是前缀恰为半和的个数（不含末尾）。改 $nums[i]$ 为 $k$ 时，左侧前缀不变、右侧每个前缀加 $d=k-nums[i]$，合法切分分别对应两个不同的目标前缀。 用 $left$、 $right$ 维护当前下标两侧的前缀计数，从左扫到右即可在线性时间内取最大值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2025.Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int waysToPartition(int[] nums, int k) {
                int n = nums.length;
                long[] s = new long[n];
                s[0] = nums[0];
                Map<Long, Integer> right = new HashMap<>();
                for (int i = 0; i < n - 1; ++i) {
                    // 1. right 用 s[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    right.merge(s[i], 1, Integer::sum);
                    s[i + 1] = s[i] + nums[i + 1];
                }
                int ans = 0;
                if (s[n - 1] % 2 == 0) {
                    // 2. 查 right 时，键 s[n - 1] / 2 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans = right.getOrDefault(s[n - 1] / 2, 0);
                }
                Map<Long, Integer> left = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    // 3. 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 4 → 1。
                    int d = k - nums[i];
                    if ((s[n - 1] + d) % 2 == 0) {
                        // 4. 查 left 时，键 (s[n - 1] + d) / 2 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        int t = left.getOrDefault((s[n - 1] + d) / 2, 0)
                            + right.getOrDefault((s[n - 1] - d) / 2, 0);
                        ans = Math.max(ans, t);
                    }
                    left.merge(s[i], 1, Integer::sum);
                    right.merge(s[i], -1, Integer::sum);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2025.%20Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int waysToPartition(int[] nums, int k) {
            final int n = nums.length;
            final long sum = Arrays.stream(nums).asLongStream().sum();
            long prefix = 0;
            // count of sum(A[0..k)) - sum(A[k..n)) for k in [0..i)
            Map<Long, Integer> l = new HashMap<>();
            // count of sum(A[0..k)) - sum(A[k..n)) for k in [i..n)
            Map<Long, Integer> r = new HashMap<>();

            for (int pivot = 1; pivot < n; ++pivot) {
              // 1. 样例 1 中，观察本行执行后 prefix 的变化（节选）  2 → 1。
              prefix += nums[pivot - 1];
              final long suffix = sum - prefix;
              // 2. r 用 prefix - suffix 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              r.merge(prefix - suffix, 1, Integer::sum);
            }

            // 3. 查 r 时，键 0L 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
            int ans = r.getOrDefault(0L, 0);
            prefix = 0;

            for (final int num : nums) {
              final long change = (long) k - num;
              // 4. 查 l 时，键 change 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              ans = Math.max(ans, l.getOrDefault(change, 0) + r.getOrDefault(-change, 0));
              prefix += num;
              final long suffix = sum - prefix;
              final long diff = prefix - suffix;
              r.merge(diff, -1, Integer::sum);
              l.merge(diff, 1, Integer::sum);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、哈希表
     * 按操作计，时间 O(L+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2025_maximum_number_of_ways_to_partition_an_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int waysToPartition(int[] nums, int k) {
                int n = nums.length;
                long[] ps = new long[n];
                ps[0] = nums[0];
                for (int i = 1; i < n; i++) {
                    ps[i] = ps[i - 1] + nums[i];
                }
                Map<Long, ArrayList<Integer>> partDiffs = new HashMap<>();
                int maxWays = 0;
                for (int i = 1; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 partL 的变化（节选）  2 → 1。
                    long partL = ps[i - 1];
                    long partR = ps[n - 1] - partL;
                    long partDiff = partR - partL;
                    if (partDiff == 0) {
                        maxWays++;
                    }
                    ArrayList<Integer> idxSet =
                            // 2. 只有第一次遇到键 partDiff 才创建并写入 partDiffs，后续操作都复用同一份值。
                            partDiffs.computeIfAbsent(partDiff, k1 -> new ArrayList<>());
                    idxSet.add(i);
                }
                for (int j = 0; j < n; j++) {
                    int ways = 0;
                    long newDiff = (long) k - nums[j];
                    ArrayList<Integer> leftList = partDiffs.get(newDiff);
                    if (leftList != null) {
                        int i = upperBound(leftList, j);
                        ways += leftList.size() - i;
                    }
                    ArrayList<Integer> rightList = partDiffs.get(-newDiff);
                    if (rightList != null) {
                        int i = upperBound(rightList, j);
                        ways += i;
                    }
                    maxWays = Math.max(ways, maxWays);
                }
                return maxWays;
            }

            private int upperBound(List<Integer> arr, int val) {
                int ans = -1;
                int n = arr.size();
                int l = 0;
                int r = n;
                while (l <= r) {
                    int mid = l + (r - l) / 2;
                    if (mid == n) {
                        return n;
                    }
                    if (arr.get(mid) > val) {
                        ans = mid;
                        r = mid - 1;
                    } else {
                        l = mid + 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2025, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2025,\"name\":\"waysToPartition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,-1,2],3],\"expected\":1},{\"inputs\":[[0,0,0],1],\"expected\":2},{\"inputs\":[[22,4,-25,-20,-15,15,-16,7,19,-10,0,-13,-14],-33],\"expected\":4}]}";
}
