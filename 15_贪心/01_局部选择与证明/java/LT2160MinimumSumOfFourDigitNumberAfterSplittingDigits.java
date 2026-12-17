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
 * LeetCode 2160 · 拆分数位后四位数字的最小和 / Minimum Sum of Four Digit Number After Splitting Digits · Easy
 * 15_贪心 / 01_局部选择与证明 · 全局 #1856
 * https://leetcode.cn/problems/minimum-sum-of-four-digit-number-after-splitting-digits/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2160.Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits/README.md
 */
public class LT2160MinimumSumOfFourDigitNumberAfterSplittingDigits {
    public int minimumSum(int num) {
        return new Method1.Solution().minimumSum(num);
    }

    /**
     * 解法 1 · 排序
     * 四位数字拆成两个整数，要求和最小。前导零允许。枚举所有拆分方式数量很少，但更直接的是让两个数都尽量小，即较小的两个数字做十位。 取出四位排序后，十位取最小的两个，个位取剩下两个。 和为 $10(a+b)+c+d$。
     * 题面固定字长模型下时间 O(1)，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2160.Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumSum(int num) {
                int[] nums = new int[4];
                for (int i = 0; num != 0; ++i) {
                    nums[i] = num % 10;
                    num /= 10;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                return 10 * (nums[0] + nums[1]) + nums[2] + nums[3];
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 代码使用字符排序键。与首解相比，省去乘除取位。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2160.%20Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits
     */
    public static class Method2 {
        public static class Solution {
          public int minimumSum(int num) {
            char[] chars = String.valueOf(num).toCharArray();
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(chars);
            return (chars[0] - '0') * 10 + (chars[2] - '0') + (chars[1] - '0') * 10 + (chars[3] - '0');
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2160, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2160,\"name\":\"minimumSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2932],\"expected\":52},{\"inputs\":[4009],\"expected\":13}]}";
}
