package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 561 · 数组拆分 / Array Partition · Easy
 * 配套笔记  ../LT_0561_贪心_数组拆分.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,3,2]] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #605
 * https://leetcode.cn/problems/array-partition/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0561.Array%20Partition/README.md
 */
public class LT0561ArrayPartition {
    public int arrayPairSum(int[] nums) {
        return new Method1.Solution().arrayPairSum(nums);
    }

    /**
     * 解法 1 · 排序
     * 两两配对后取每对较小值之和，要让这个和最大。较小值被浪费的是较大的那个数，因此应让较大值尽量小——即与接近的数配对。 排序后相邻两项组成一对， $a_1+a_3+…$ 即为最优。证明上，任何交叉配对都可以调整成相邻配对且不变更差。 对于一个数对 $(a, b)$，我们不妨设 $a ≤ b$，那么 $min(a, b) = a$。为了使得总和尽可能大，我们取的 $b$ 应该与 $a$ 尽可能接近，这样可以保留更大的数。 因此，我们可以对数组 $nums$ 进行排序，然后将相邻的两个数分为一组，取每组的第一个数相加即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0561.Array%20Partition/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int arrayPairSum(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int ans = 0;
                for (int i = 0; i < nums.length; i += 2) {
                    // 2. 本轮对 ans 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += nums[i];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(561, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":561,\"name\":\"arrayPairSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,2]],\"expected\":4},{\"inputs\":[[6,2,6,5,1,2]],\"expected\":9}]}";
}
