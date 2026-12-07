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
 * LeetCode 2544 · 交替数字和 / Alternating Digit Sum · Easy
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1531
 * https://leetcode.cn/problems/alternating-digit-sum/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2544.Alternating%20Digit%20Sum/README.md
 */
public class LT2544AlternatingDigitSum {
    public int alternateDigitSum(int n) {
        return new Method1.Solution().alternateDigitSum(n);
    }

    /**
     * 解法 1 · 模拟
     * 从最高位起正负交替求和。位数很少，转成十进制字符串后按下标奇偶加权即可。
     * 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为给定数字。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2544.Alternating%20Digit%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int alternateDigitSum(int n) {
                int ans = 0, sign = 1;
                for (char c : String.valueOf(n).toCharArray()) {
                    int x = c - '0';
                    ans += sign * x;
                    sign *= -1;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 乘除取位实现
     * 代码使用乘除取位。与首解相比，省去字符排序键。 完整实现位于本题的 Java 文件。返回处 `return result` 给出了这一版最终取值的位置。
     * 处理 d 个十进制位需 O(d) 时间，转字符串时 O(d) 空间、数值取位时 O(1)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2544.java
     */
    public static class Method2 {
        public static class Solution {
        public int alternateDigitSum(int n) {
            int result = 0;
            int original = n;
            int digits = 0;
            while (n != 0) {
                n /= 10;
                digits++;
            }
            boolean plus = digits % 2 != 0;
            while (original != 0) {
                int lastDigit = original % 10;
                if (plus) {
                    result += lastDigit;
                } else {
                    result -= lastDigit;
                }
                plus = !plus;
                original /= 10;
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2544, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2544,\"name\":\"alternateDigitSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[521],\"expected\":4},{\"inputs\":[111],\"expected\":1},{\"inputs\":[886996],\"expected\":0}]}";
}
