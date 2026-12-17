package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 3432 · 统计元素和差值为偶数的分区方案 / Count Partitions with Even Sum Difference · Easy
 * 配套笔记  ../LT_3432_前后缀与差分_统计元素和差值为偶数的分区方案.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,10,3,7,6]] → 4
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1650
 * https://leetcode.cn/problems/count-partitions-with-even-sum-difference/
 * 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3432.Count%20Partitions%20with%20Even%20Sum%20Difference/README.md
 */
public class LT3432CountPartitionsWithEvenSumDifference {
    public int countPartitions(int[] nums) {
        return new Method1.Solution().countPartitions(nums);
    }

    /**
     * 解法 1 · 前缀和
     * 统计使左右两段和之差为偶数的切分。差与两段和的奇偶完全由「总与左段是否同奇偶」决定，不必每次重算整段。 $l-r$ 为偶数当且仅当 $l$ 与 $r$ 同奇偶，也即 $2l$ 与总和同奇偶——实际上 $l-r=2l-total$，故只需 $l$ 与 $total/2$ 的整数差为偶数，等价于 $total$ 为偶数时任意切分都合法，但实现上直接维护 $l,r$ 更直观。 从左向右把元素从 $r$ 移到 $l$，对前 $n-1$ 个切点检查 $(l-r)\bmod 2=0$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3432.Count%20Partitions%20with%20Even%20Sum%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPartitions(int[] nums) {
                int l = 0, r = 0;
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 r 的变化（节选）  10 → 20 → 23 → 30。
                    r += x;
                }
                int ans = 0;
                for (int i = 0; i < nums.length - 1; ++i) {
                    l += nums[i];
                    r -= nums[i];
                    if ((l - r) % 2 == 0) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3432, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3432,\"name\":\"countPartitions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,10,3,7,6]],\"expected\":4},{\"inputs\":[[1,2,2]],\"expected\":0},{\"inputs\":[[2,4,6,8]],\"expected\":3}]}";
}
