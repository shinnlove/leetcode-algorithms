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
 * LeetCode 2006 · 差的绝对值为 K 的数对数目 / Count Number of Pairs With Absolute Difference K · Easy
 * 配套笔记  ../LT_2006_数组与哈希_差的绝对值为_K_的数对数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1],1] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1340
 * https://leetcode.cn/problems/count-number-of-pairs-with-absolute-difference-k/
 * 暴力枚举、哈希表或数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2006.Count%20Number%20of%20Pairs%20With%20Absolute%20Difference%20K/README.md
 */
public class LT2006CountNumberOfPairsWithAbsoluteDifferenceK {
    public int countKDifference(int[] nums, int k) {
        return new Method1.Solution().countKDifference(nums, k);
    }

    public int countKDifferenceV2(int[] nums, int k) {
        return new Method2.Solution().countKDifference(nums, k);
    }

    /**
     * 解法 1 · 暴力枚举
     * $n ≤ 200$，枚举全部 $i<j$ 并判断绝对值是否为 $k$，次数约 $2 × 10^4$，约束允许。值域与 $k$ 都很小，这一方法不依赖额外结构。 双重循环直接对应题目定义，实现与正确性都直观。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2006.Count%20Number%20of%20Pairs%20With%20Absolute%20Difference%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countKDifference(int[] nums, int k) {
                int ans = 0;
                for (int i = 0, n = nums.length; i < n; ++i) {
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (Math.abs(nums[i] - nums[j]) == k) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表或数组
     * 方法一对每个数对都扫描一次，虽能通过，但仍是平方。注意到只需统计差值恰为 $k$ 的个数，对当前 $x$，此前出现的 $x-k$ 与 $x+k$ 均可配对。 为此边遍历边用计数器累加，再写入 $x$，避免重复计数且只需线性时间。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2006.Count%20Number%20of%20Pairs%20With%20Absolute%20Difference%20K/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countKDifference(int[] nums, int k) {
                int ans = 0;
                int[] cnt = new int[110];
                for (int num : nums) {
                    if (num >= k) {
                        // 1. 本轮对 ans 的贡献是 cnt[num - k]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += cnt[num - k];
                    }
                    if (num + k <= 100) {
                        // 2. 本轮对 ans 的贡献是 cnt[num + k]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += cnt[num + k];
                    }
                    // 3. cnt 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[num];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2006, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2006,\"name\":\"countKDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,1],1],\"expected\":4},{\"inputs\":[[1,3],3],\"expected\":0},{\"inputs\":[[3,2,1,5,4],2],\"expected\":3}]}";
}
