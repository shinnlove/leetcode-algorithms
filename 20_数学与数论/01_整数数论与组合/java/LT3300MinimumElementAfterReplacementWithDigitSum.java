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
 * LeetCode 3300 · 替换为数位和以后的最小元素 / Minimum Element After Replacement With Digit Sum · Easy
 * 配套笔记  ../LT_3300_数学与数论_替换为数位和以后的最小元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,12,13,14]] → 1
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1361
 * https://leetcode.cn/problems/minimum-element-after-replacement-with-digit-sum/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3300.Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum/README.md
 */
public class LT3300MinimumElementAfterReplacementWithDigitSum {
    public int minElement(int[] nums) {
        return new Method1.Solution().minElement(nums);
    }

    /**
     * 解法 1 · 模拟
     * 题目要求对每个元素取数位和后再求最小值。 $n ≤ 100$ 且 $M ≤ 10^4$，逐个数拆位的代价仅为 $O(log M)$，整体可行。 数位和只依赖该数本身，元素之间没有耦合，因此不必排序或建表。遍历时维护当前最小值即可。 为此对每个 $x$ 累加各位数字，再对所有结果取 $min$。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3300.Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minElement(int[] nums) {
                int ans = 100;
                for (int x : nums) {
                    int y = 0;
                    for (; x > 0; x /= 10) {
                        y += x % 10;
                    }
                    // ans 是滚动维护的历史最小值。新候选 y 不能改进时保留原值。
                    ans = Math.min(ans, y);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3300.%20Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int minElement(int[] nums) {
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;
            for (final int num : nums)
              // 2. ans 是滚动维护的历史最小值。新候选 getDigitSum(num) 不能改进时保留原值。
              ans = Math.min(ans, getDigitSum(num));
            return ans;
          }

          private int getDigitSum(int num) {
            int digitSum = 0;
            while (num > 0) {
              // 3. 样例 1 中，观察本行执行后 digitSum 的变化（节选）  0 → 1 → 2 → 3。
              digitSum += num % 10;
              num /= 10;
            }
            return digitSum;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3300, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3300,\"name\":\"minElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,12,13,14]],\"expected\":1},{\"inputs\":[[1,2,3,4]],\"expected\":1},{\"inputs\":[[999,19,199]],\"expected\":10}]}";
}
