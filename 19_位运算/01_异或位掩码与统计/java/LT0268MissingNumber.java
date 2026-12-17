package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 268 · 丢失的数字 / Missing Number · Easy
 * 配套笔记  ../LT_0268_位运算_丢失的数字.md
 * 0..n 中只缺一个，可异或抵消。
 * 手算样例 1（参数列表 → 参考结果）  [[3,0,1]] → 2
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #262
 * https://leetcode.cn/problems/missing-number/
 * 位运算、数学、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0268.Missing%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/missing-number.md
 */
public class LT0268MissingNumber {
    public int missingNumber(int[] nums) {
        return new Method1.Solution().missingNumber(nums);
    }

    public int missingNumberV2(int[] nums) {
        return new Method2.Solution().missingNumber(nums);
    }

    public int missingNumberV3(int[] nums) {
        return new Method3.Solution().missingNumber(nums);
    }

    /**
     * 解法 1 · 位运算
     * $[0,n]$ 中缺一个数。把下标 $1..n$ 与数组元素全部异或，成对抵消后剩下缺失值。 异或运算的性质： - 任何数和 $0$ 做异或运算，结果仍然是原来的数，即 $x \oplus 0 = x$； - 任何数和其自身做异或运算，结果是 $0$，即 $x \oplus x = 0$； 因此，我们可以遍历数组，将数字 $[0,..n]$ 与数组中的元素进行异或运算，最后的结果就是缺失的数字。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0268.Missing%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int missingNumber(int[] nums) {
                int n = nums.length;
                int ans = n;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 2。
                    ans ^= (i ^ nums[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 异或不依赖加法。也可用高斯求和： $n(n+1)/2$ 减去数组之和即缺失数。 我们也可以用数学求解。求出 $[0,..n]$ 的和，减去数组中所有数的和，就得到了缺失的数字。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0268.Missing%20Number/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int missingNumber(int[] nums) {
                int n = nums.length;
                int ans = n;
                for (int i = 0; i < n; ++i) {
                    // 本轮对 ans 的贡献是 i - nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += i - nums[i];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * We are given an array containing `n` distinct numbers taken from the range `[0, n]`. Exactly one number is missing, and we need to find it. A simple way to reason about this is: - If the array were complete and sorted, the number at index `i` should be exactly `i` - As soon as this condition breaks, that index represents the missing number Sorting the array puts the numbers in order, making this comparison straightforward a…
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/missing-number.md
     */
    public static class Method3 {
        public static class Solution {
            public int missingNumber(int[] nums) {
                int n = nums.length;
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int i = 0; i < n; i++) {
                    if (nums[i] != i) {
                        return i;
                    }
                }
                return n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(268, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":268,\"name\":\"missingNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,0,1]],\"expected\":2},{\"inputs\":[[0,1]],\"expected\":2},{\"inputs\":[[9,6,4,2,3,5,7,0,1]],\"expected\":8}]}";
}
