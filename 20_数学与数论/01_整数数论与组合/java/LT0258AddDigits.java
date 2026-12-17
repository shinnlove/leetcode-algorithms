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
 * LeetCode 258 · 各位相加 / Add Digits · Easy
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #318
 * https://leetcode.cn/problems/add-digits/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0258.Add%20Digits/README.md
 */
public class LT0258AddDigits {
    public int addDigits(int num) {
        return new Method1.Solution().addDigits(num);
    }

    /**
     * 解法 1 · 十进制数字根
     * 反复求各位和最终得到一位数，即数根。对非负整数有闭式： $num=0$ 时为 $0$，否则为 $(num-1)\bmod 9+1$。
     * 题面固定字长模型下时间 O(1)，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0258.Add%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int addDigits(int num) {
                return (num - 1) % 9 + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(258, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":258,\"name\":\"addDigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[38],\"expected\":2},{\"inputs\":[0],\"expected\":0}]}";
}
