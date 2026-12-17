package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 532 · 数组中的 k-diff 数对 / K-diff Pairs in an Array · Medium
 * 配套笔记  ../LT_0532_二分查找_数组中的_k-diff_数对.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,4,1,5],2] → 2
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1044
 * https://leetcode.cn/problems/k-diff-pairs-in-an-array/
 * 哈希表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array
 */
public class LT0532KDiffPairsInAnArray {
    public int findPairs(int[] nums, int k) {
        return new Method1.Solution().findPairs(nums, k);
    }

    public int findPairsV2(int[] nums, int k) {
        return new Method2.Solution().findPairs(nums, k);
    }

    /**
     * 解法 1 · 哈希表
     * 统计满足 $|a-b|=k$ 的不同数对（值不同，与下标无关）。枚举所有下标对是 $O(n^2)$。 一边遍历一边把已见过的值放入集合：若 $x-k$ 或 $x+k$ 已出现，则把较小元加入答案集合，避免同一数对重复计数。 $k$ 固定，查找是期望常数。 由于 $k$ 是一个定值，我们可以用一个哈希表 $ans$ 记录数对的较小值，就能够确定较大的值。最后返回 $ans$ 的大小作为答案。 遍历数组 $nums$，当前遍历到的数 $x$，我们用哈希表 $vis$ 记录此前遍历到的所有数字。若 $x-k$ 在 $vis$ 中，则将 $x-k$ 添加至 $ans$；若 $x+k$ 在 $vis$ 中，则将 $x$ 添加至 $ans$。然后我们将 $x$ 添加至 $vis$。继续遍历数组 $nums$ 直至遍历结束。 最后返回 $ans$ 的大小作为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findPairs(int[] nums, int k) {
                // 统计满足 |a-b|=k 的不同数对（值不同，与下标无关）。枚举所有下标对是 O(n^2)。 一边遍历一边把已见过的值放入集合：若 x-k 或 x+k 已出现，则把较小元加入答案集合，避免同一数对重复计数。 k 固定，查找是期望常数。
                Set<Integer> ans = new HashSet<>();
                Set<Integer> vis = new HashSet<>();
                for (int x : nums) {
                    if (vis.contains(x - k)) {
                        ans.add(x - k);
                    }
                    if (vis.contains(x + k)) {
                        ans.add(x);
                    }
                    // 样例 1 中，观察本行执行后 vis 的变化（节选）  [3] → [1,3] → [1,3,4] → [1,3,4]。
                    vis.add(x);
                }
                return ans.size();
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int findPairs(int[] nums, int k) {
            int ans = 0;
            Map<Integer, Integer> numToIndex = new HashMap<>();

            for (int i = 0; i < nums.length; ++i)
              numToIndex.put(nums[i], i);

            for (int i = 0; i < nums.length; ++i) {
              final int target = nums[i] + k;
              if (numToIndex.containsKey(target) && numToIndex.get(target) != i) {
                ++ans;
                // 样例 1 中，观察本行执行后 numToIndex 的变化（节选）  {1:3,3:0,4:2} → {1:3,4:2}。
                numToIndex.remove(target);
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(532, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":532,\"name\":\"findPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,4,1,5],2],\"expected\":2},{\"inputs\":[[1,2,3,4,5],1],\"expected\":4},{\"inputs\":[[1,3,1,5,4],0],\"expected\":1}]}";
}
