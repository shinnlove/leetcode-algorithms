package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2841 · 几乎唯一子数组的最大和 / Maximum Sum of Almost Unique Subarray · Medium
 * 配套笔记  ../LT_2841_滑动窗口_几乎唯一子数组的最大和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,6,7,3,1,7],3,4] → 18
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1723
 * https://leetcode.cn/problems/maximum-sum-of-almost-unique-subarray/
 * 滑动窗口 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2841.Maximum%20Sum%20of%20Almost%20Unique%20Subarray/README.md
 */
public class LT2841MaximumSumOfAlmostUniqueSubarray {
    public long maxSum(List<Integer> nums, int m, int k) {
        return new Method1.Solution().maxSum(nums, m, k);
    }

    /**
     * 解法 1 · 滑动窗口 + 哈希表
     * 长度为 $k$ 且不同元素不少于 $m$ 的子数组中，要求和最大。固定长度适合滑动窗口：用哈希表维护窗口内频次与元素和，种类数达到 $m$ 时更新答案。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2841.Maximum%20Sum%20of%20Almost%20Unique%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxSum(List<Integer> nums, int m, int k) {
                Map<Integer, Integer> cnt = new HashMap<>();
                int n = nums.size();
                long s = 0;
                for (int i = 0; i < k; ++i) {
                    // 1. cnt 用 nums.get(i) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(nums.get(i), 1, Integer::sum);
                    s += nums.get(i);
                }
                long ans = cnt.size() >= m ? s : 0;
                for (int i = k; i < n; ++i) {
                    cnt.merge(nums.get(i), 1, Integer::sum);
                    if (cnt.merge(nums.get(i - k), -1, Integer::sum) == 0) {
                        // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  {1:1,3:1,6:1,7:1} → {1:1,3:1,7:2}。
                        cnt.remove(nums.get(i - k));
                    }
                    s += nums.get(i) - nums.get(i - k);
                    if (cnt.size() >= m) {
                        // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, s);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2841, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2841,\"name\":\"maxSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,6,7,3,1,7],3,4],\"expected\":18},{\"inputs\":[[5,9,9,2,4,5,4],1,3],\"expected\":23},{\"inputs\":[[1,2,1,2,1,2,1],3,3],\"expected\":0}]}";
}
