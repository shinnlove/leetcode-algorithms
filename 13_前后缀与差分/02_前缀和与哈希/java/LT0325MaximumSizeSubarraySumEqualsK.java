package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;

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
 * LeetCode 325 · 和等于 k 的最长子数组长度 / Maximum Size Subarray Sum Equals k · Medium
 * 配套笔记  ../LT_0325_前后缀与差分_和等于_k_的最长子数组长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,-1,5,-2,3],3] → 4
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #585
 * https://leetcode.cn/problems/maximum-size-subarray-sum-equals-k/
 * 哈希表 + 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0325.Maximum%20Size%20Subarray%20Sum%20Equals%20k/README.md
 */
public class LT0325MaximumSizeSubarraySumEqualsK {
    public int maxSubArrayLen(int[] nums, int k) {
        return new Method1.Solution().maxSubArrayLen(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和
     * 最长子数组和为 $k$。枚举左右端点为 $O(n^2)$。子数组和写成前缀差 $s_i-s_j=k$，即查找最早的 $s_j=s_i-k$。 哈希表记下每个前缀和首次出现的下标（含 $0\mapsto -1$）。扫到 $s$ 时若 $s-k$ 已出现，用 $i-j$ 更新最长；仅在 $s$ 未见过时写入，以保留最左端点。 我们可以用一个哈希表 $d$ 记录数组 $nums$ 中每个前缀和第一次出现的下标，初始时 $d[0] = -1$。另外定义一个变量 $s$ 记录前缀和。 接下来，遍历数组 $nums$，对于当前遍历到的数字 $nums[i]$，我们更新前缀和 $s = s + nums[i]$，如果 $s-k$ 在哈希表 $d$ 中存在，不妨记 $j = d[s - k]$，那么以 $nums[i]$ 结尾的符合条件的子数组的长度为 $i - j$，我们使用一个变量 $ans$ 来维护最长的符合条件的子数组的长度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0325.Maximum%20Size%20Subarray%20Sum%20Equals%20k/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSubArrayLen(int[] nums, int k) {
                // 最长子数组和为 k。枚举左右端点为 O(n^2)。子数组和写成前缀差 s_i-s_j=k，即查找最早的 s_j=s_i-k。 哈希表记下每个前缀和首次出现的下标（含 0\mapsto -1）。扫到 s 时若 s-k 已出现，用 i-j 更新最长；仅在 s 未见过时写入，以保留最左端点。
                Map<Long, Integer> d = new HashMap<>();
                d.put(0L, -1);
                int ans = 0;
                long s = 0;
                for (int i = 0; i < nums.length; ++i) {
                    // 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[i];
                    ans = Math.max(ans, i - d.getOrDefault(s - k, i));
                    d.putIfAbsent(s, i);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/325.%20Maximum%20Size%20Subarray%20Sum%20Equals%20k
     */
    public static class Method2 {
        public static class Solution {
          public int maxSubArrayLen(int[] nums, int k) {
            int ans = 0;
            int prefix = 0;
            Map<Integer, Integer> prefixToIndex = new HashMap<>();
            prefixToIndex.put(0, -1);

            for (int i = 0; i < nums.length; ++i) {
              // 1. 样例 1 中，观察本行执行后 prefix 的变化（节选）  1 → 0 → 5 → 3。
              prefix += nums[i];
              final int target = prefix - k;
              if (prefixToIndex.containsKey(target))
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, i - prefixToIndex.get(target));
              prefixToIndex.putIfAbsent(prefix, i);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(325, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":325,\"name\":\"maxSubArrayLen\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-1,5,-2,3],3],\"expected\":4},{\"inputs\":[[-2,-1,2,1],1],\"expected\":2},{\"inputs\":[[-1,3,1,-1,6,-1,4,-4,8,-1,5,7,0],7],\"expected\":8},{\"inputs\":[[-4,-1,-2,-5,-8,-1,-5,5],8],\"expected\":0},{\"inputs\":[[2,-2],-3],\"expected\":0},{\"inputs\":[[-4,3,-1,-4,-5,0,-5,-6,-8,-6,-4,8,-5],-6],\"expected\":4},{\"inputs\":[[-5,-7],-8],\"expected\":0},{\"inputs\":[[-5,1,-5,-6,-1,8,7,5,-4,6,5,-7,4],-5],\"expected\":1},{\"inputs\":[[0,4,-7,-5,8],-8],\"expected\":4},{\"inputs\":[[5,-4,8,-5,5,6,6,6,1,-8,-8,3],-5],\"expected\":2},{\"inputs\":[[3,8,1,-7,3,-6,-6,-8,-6,-7,7],8],\"expected\":5},{\"inputs\":[[7,3,-6,1,5,-1,3,5,4,-4,1,2,-8,0],3],\"expected\":8},{\"inputs\":[[-2,8,-4],2],\"expected\":3},{\"inputs\":[[0,-3,8],-7],\"expected\":0},{\"inputs\":[[-7,4],5],\"expected\":0},{\"inputs\":[[8,8,2,-4],-8],\"expected\":0},{\"inputs\":[[-8,-6,6,-2,6,6],-8],\"expected\":3},{\"inputs\":[[-2,8,-5,6,-1,0],-6],\"expected\":0},{\"inputs\":[[2,3,-6],-5],\"expected\":0},{\"inputs\":[[6,-5],-2],\"expected\":0},{\"inputs\":[[-3,7,4,-7,6,-4,-4],-4],\"expected\":1},{\"inputs\":[[-3,-4,-3,4,-4],-1],\"expected\":0},{\"inputs\":[[1,-1,-2,-1,-6,0,-2,5,-5,0,-1,-7],7],\"expected\":0},{\"inputs\":[[7,2],3],\"expected\":0},{\"inputs\":[[5,8,5,5,4,5,-3],-3],\"expected\":1},{\"inputs\":[[-6,-2,3,-8,3,2,0,0,-3],-3],\"expected\":7},{\"inputs\":[[-7,-8,-1],-5],\"expected\":0},{\"inputs\":[[-7,-8,-5,-4,6,0,1,0,-3],-3],\"expected\":4},{\"inputs\":[[1,8,6],-1],\"expected\":0},{\"inputs\":[[8,1,8,2,-7,-6,3,6,-1,-1],3],\"expected\":3},{\"inputs\":[[-8,7],-3],\"expected\":0},{\"inputs\":[[-2,3,-6,-1,-6,8,-8,-8,2,-5,-8,-1,-5,0,7],-2],\"expected\":5},{\"inputs\":[[-2,1,3,-2,-2,5],-5],\"expected\":0},{\"inputs\":[[7,-6,-6,-2,-7,1,6,1,3,-7,5,0,-6,5],4],\"expected\":5},{\"inputs\":[[5,6,-7,3,-5,1,-7,8,5,4,3,6,-2],2],\"expected\":8},{\"inputs\":[[1,8,-2,6,6,4,-2,-7,-5,4,5,-5],-1],\"expected\":6},{\"inputs\":[[1,-8,-5,-3,-5,-6,7,-7,3,6,-5],4],\"expected\":5},{\"inputs\":[[0,-4,-6,-8,8,4,4,3],-2],\"expected\":7},{\"inputs\":[[2,5,6,0,2],-8],\"expected\":0},{\"inputs\":[[-8,6,-6,4,7,-6,-5,-8,2,0,3,-7,7,-6,8],3],\"expected\":5},{\"inputs\":[[-8,4,6,2,1,2,-6,8,-1,-2,8,-5,3,-8],-4],\"expected\":5},{\"inputs\":[[-2,-7,2,-4,-3,5,4,-1,-5,8,4,-6],6],\"expected\":8}]}";
}
