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
     * 完整实现位于本题的 Java 文件。返回处 `return decToBinary(answer)` 给出了这一版最终取值的位置。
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
                        answer++;
                    }
                }

                return answer;
            }

            public int minBitFlips(int start, int goal) {
                int answer = start ^ goal;
                return decToBinary(answer);
            }
        }
    }


    /**
     * 解法 3 · 正则匹配实现
     * 代码使用正则匹配。与首解相比，省去位集合、数位或集合异或。 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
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
