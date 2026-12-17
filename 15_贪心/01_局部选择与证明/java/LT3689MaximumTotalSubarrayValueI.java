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
 * LeetCode 3689 · 最大子数组总值 I / Maximum Total Subarray Value I · Medium
 * 配套笔记  ../LT_3689_贪心_最大子数组总值_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2],2] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #909
 * https://leetcode.cn/problems/maximum-total-subarray-value-i/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3689.Maximum%20Total%20Subarray%20Value%20I/README.md
 */
public class LT3689MaximumTotalSubarrayValueI {
    public long maxTotalValue(int[] nums, int k) {
        return new Method1.Solution().maxTotalValue(nums, k);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 子数组值为段内最大值减最小值。选 $k$ 个子数组（可重叠）使值和最大。任意子数组的值不超过全局 $max-min$，而包含全局最值的那段恰好取到该上界。 因此每次都选「覆盖全局最大与最小」的子数组， $k$ 次贡献均为 $max-min$。 答案为 $k·(max(nums)-min(nums))$。 我们可以发现，子数组的值只与全局的最大值和最小值有关。因此，我们只需要找到全局的最大值和最小值，然后用它们的差乘以 $k$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3689.Maximum%20Total%20Subarray%20Value%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxTotalValue(int[] nums, int k) {
                // 子数组值为段内最大值减最小值。选 k 个子数组（可重叠）使值和最大。任意子数组的值不超过全局 \max-\min，而包含全局最值的那段恰好取到该上界。 因此每次都选「覆盖全局最大与最小」的子数组， k 次贡献均为 \max-\min。 答案为 k\cdot(\max(nums)-\min(nums))。
                int mx = 0, mn = 1 << 30;
                for (int x : nums) {
                    // mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                    mn = Math.min(mn, x);
                }
                return 1L * k * (mx - mn);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3689_maximum_total_subarray_value_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maxTotalValue(int[] num, int k) {
                // 1. 给 mxv 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int mxv = Integer.MIN_VALUE;
                int mnv = Integer.MAX_VALUE;
                for (int val : num) {
                    // 2. mxv 是滚动维护的历史最大值。新候选 val 不能改进时保留原值。
                    mxv = Math.max(mxv, val);
                    mnv = Math.min(mnv, val);
                }
                return (long) (mxv - mnv) * k;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3689, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3689,\"name\":\"maxTotalValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2],2],\"expected\":4},{\"inputs\":[[4,2,5,1],3],\"expected\":12}]}";
}
