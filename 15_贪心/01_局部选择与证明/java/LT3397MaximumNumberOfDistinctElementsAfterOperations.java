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
 * LeetCode 3397 · 执行操作后不同元素的最大数量 / Maximum Number of Distinct Elements After Operations · Medium
 * 配套笔记  ../LT_3397_贪心_执行操作后不同元素的最大数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,3,4],2] → 6
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #759
 * https://leetcode.cn/problems/maximum-number-of-distinct-elements-after-operations/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3397.Maximum%20Number%20of%20Distinct%20Elements%20After%20Operations/README.md
 */
public class LT3397MaximumNumberOfDistinctElementsAfterOperations {
    public int maxDistinctElements(int[] nums, int k) {
        return new Method1.Solution().maxDistinctElements(nums, k);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 每个 $x$ 可变成 $[x-k,x+k]$ 内任一整数，求最多能得到多少个不同值。 $n ≤ 10^5$，排序后从左往右贪心占最小还能用的整数。 已用最大值记为 $pre$。当前 $x$ 取 $min(x+k,max(x-k,pre+1))$，若仍大于 $pre$ 则占用并计数。 先占较小值给后面更大的区间留下空位，因此必须先排序。 我们不妨对数组 $nums$ 排序，然后从左到右考虑每个元素 $x$。 对于第一个元素，我们可以贪心地将其变为 $x - k$，这样可以使得 $x$ 尽可能小，给后续的元素留下更多的空间。我们用变量 $pre$ 当前使用到的元素的最大值，初始化为负无穷大。 对于后续的元素 $x$，我们可以贪心地将其变为 $min(x + k, max(x - k, pre + 1))$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3397.Maximum%20Number%20of%20Distinct%20Elements%20After%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDistinctElements(int[] nums, int k) {
                // 每个 x 可变成 [x-k,x+k] 内任一整数，求最多能得到多少个不同值。 n \le 10^5，排序后从左往右贪心占最小还能用的整数。 已用最大值记为 pre。当前 x 取 \min(x+k,\max(x-k,pre+1))，若仍大于 pre 则占用并计数。 先占较小值给后面更大的区间留下空位，因此必须先排序。
                // 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(nums);
                int n = nums.length;
                int ans = 0, pre = Integer.MIN_VALUE;
                for (int x : nums) {
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  -1 → 0 → 1 → 2。
                    int cur = Math.min(x + k, Math.max(x - k, pre + 1));
                    if (cur > pre) {
                        ++ans;
                        pre = cur;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3397, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3397,\"name\":\"maxDistinctElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,3,3,4],2],\"expected\":6},{\"inputs\":[[4,4,4,4],1],\"expected\":3}]}";
}
