package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 3876 · 构造奇偶一致的数组 II / Construct Uniform Parity Array II · Medium
 * 配套笔记  ../LT_3876_数学与数论_构造奇偶一致的数组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,7]] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1368
 * https://leetcode.cn/problems/construct-uniform-parity-array-ii/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3876.Construct%20Uniform%20Parity%20Array%20II/README.md
 */
public class LT3876ConstructUniformParityArrayIi {
    public boolean uniformArray(int[] nums1) {
        return new Method1.Solution().uniformArray(nums1);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 与 I 类似，但差必须为正。全同奇偶仍可直接复制。 若要得到全奇，须用更大的相反奇偶元去减。最小奇数若小于某个偶数，则该偶数无法变成正的奇数差，也不能保持偶数而使全体变奇。 因此当存在偶数小于最小奇数时失败，否则可构造。 无奇数则已全偶，直接成功。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums1 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3876.Construct%20Uniform%20Parity%20Array%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean uniformArray(int[] nums1) {
                // 1. 给 inf 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                final int inf = Integer.MAX_VALUE;
                int mn = inf;
                for (int x : nums1) {
                    if (x % 2 == 1) {
                        // 2. mn 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                        mn = Math.min(mn, x);
                    }
                }
                for (int x : nums1) {
                    if (x % 2 == 0 && mn != inf && x < mn) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3876, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3876,\"name\":\"uniformArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,7]],\"expected\":true},{\"inputs\":[[2,3]],\"expected\":false},{\"inputs\":[[4,6]],\"expected\":true}]}";
}
