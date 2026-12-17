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
 * LeetCode 1295 · 统计位数为偶数的数字 / Find Numbers with Even Number of Digits · Easy
 * 配套笔记  ../LT_1295_数学与数论_统计位数为偶数的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [[12,345,2,6,7896]] → 2
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #500
 * https://leetcode.cn/problems/find-numbers-with-even-number-of-digits/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1295.Find%20Numbers%20with%20Even%20Number%20of%20Digits/README.md
 */
public class LT1295FindNumbersWithEvenNumberOfDigits {
    public int findNumbers(int[] nums) {
        return new Method1.Solution().findNumbers(nums);
    }

    /**
     * 解法 1 · 模拟
     * $n ≤ 500$，把每个数转成十进制字符串看长度奇偶即可。位数也可反复除 $10$ 得到，字符串写法更短。
     * 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1295.Find%20Numbers%20with%20Even%20Number%20of%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findNumbers(int[] nums) {
                int ans = 0;
                for (int x : nums) {
                    if (String.valueOf(x).length() % 2 == 0) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1295, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1295,\"name\":\"findNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[12,345,2,6,7896]],\"expected\":2},{\"inputs\":[[555,901,482,1771]],\"expected\":1}]}";
}
