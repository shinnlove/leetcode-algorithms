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
 * LeetCode 3732 · 一次替换后的三元素最大乘积 / Maximum Product of Three Elements After One Replacement · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1878
 * https://leetcode.cn/problems/maximum-product-of-three-elements-after-one-replacement/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3732.Maximum%20Product%20of%20Three%20Elements%20After%20One%20Replacement/README.md
 */
public class LT3732MaximumProductOfThreeElementsAfterOneReplacement {
    public long maxProduct(int[] nums) {
        return new Method1.Solution().maxProduct(nums);
    }

    /**
     * 解法 1 · 排序
     * 必须改恰好一个元素，替换值可取到 $\pm 10^5$。乘积最大只可能来自「两个最小负数再乘 $10^5$」「两个最大正数再乘 $10^5$」或「最小与最大再乘 $-10^5$」。排序后这四个端点即可比较。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3732.Maximum%20Product%20of%20Three%20Elements%20After%20One%20Replacement/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxProduct(int[] nums) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                int n = nums.length;
                long a = nums[0], b = nums[1];
                long c = nums[n - 2], d = nums[n - 1];
                final int x = 100000;
                return Math.max(Math.max(a * b * x, c * d * x), -a * d * x);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return 100000L * a * b` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3732_maximum_product_of_three_elements_after_one_replacement/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maxProduct(int[] nums) {
                long a = 0;
                long b = 0;
                for (int x : nums) {
                    long ax = Math.abs(x);
                    if (ax >= a) {
                        b = a;
                        a = ax;
                    } else if (ax > b) {
                        b = ax;
                    }
                }
                return 100000L * a * b;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3732, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3732,\"name\":\"maxProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-5,7,0]],\"expected\":3500000},{\"inputs\":[[-4,-2,-1,-3]],\"expected\":1200000},{\"inputs\":[[0,10,0]],\"expected\":0}]}";
}
