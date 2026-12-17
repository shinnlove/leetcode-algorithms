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
 * LeetCode 2220 · 转换数字的最少位翻转次数 / Minimum Bit Flips to Convert Number · Easy
 * 配套笔记  ../LT_2220_位运算_转换数字的最少位翻转次数.md
 * 手算样例 1（参数列表 → 参考结果）  [10,7] → 3
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1496
 * https://leetcode.cn/problems/minimum-bit-flips-to-convert-number/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2220.Minimum%20Bit%20Flips%20to%20Convert%20Number/README.md
 */
public class LT2220MinimumBitFlipsToConvertNumber {
    public int minBitFlips(int start, int goal) {
        return new Method1.Solution().minBitFlips(start, goal);
    }

    /**
     * 解法 1 · 位运算
     * 一次翻转改变 $start$ 的某一比特，要使它变成 $goal$。两个整数至多约 $30$ 位，枚举翻转集合可以，但每位独立：只有 $start$ 与 $goal$ 不同的位才需要翻。 异或 $start \oplus goal$ 恰在这些位上为 $1$，统计二进制中 $1$ 的个数即为最少翻转次数。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目中整数的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2220.Minimum%20Bit%20Flips%20to%20Convert%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minBitFlips(int start, int goal) {
                return Integer.bitCount(start ^ goal);
            }
        }
    }


    /**
     * 解法 2 · 位异或
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2220_minimum_bit_flips_to_convert_number/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int decToBinary(int n) {
                int[] binaryNum = new int[32];
                int i = 0;
                while (n > 0) {
                    binaryNum[i] = n % 2;
                    n = n / 2;
                    i++;
                }

                int answer = 0;
                for (int j = i - 1; j >= 0; j--) {
                    if (binaryNum[j] == 1) {
                        // 1. 样例 1 中，观察本行执行后 answer 的变化（节选）  1 → 2 → 3。
                        answer++;
                    }
                }

                return answer;
            }

            public int minBitFlips(int start, int goal) {
                // 2. 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                int answer = start ^ goal;
                return decToBinary(answer);
            }
        }
    }


    /**
     * 解法 3 · 正则匹配实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2220.java
     */
    public static class Method3 {
        public static class Solution {
        public int minBitFlips(int start, int goal) {
            String sBin = Integer.toBinaryString(start);
            String s = String.format("%32s", sBin).replaceAll(" ", "0");
            String gBin = Integer.toBinaryString(goal);
            String g = String.format("%32s", gBin).replaceAll(" ", "0");
            int ans = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) != g.charAt(i)) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
                    ans++;
                }
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2220, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2220,\"name\":\"minBitFlips\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,7],\"expected\":3},{\"inputs\":[3,4],\"expected\":3}]}";
}
