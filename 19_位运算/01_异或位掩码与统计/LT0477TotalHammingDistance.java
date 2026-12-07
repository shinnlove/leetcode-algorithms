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
 * LeetCode 477 · 汉明距离总和 / Total Hamming Distance · Medium
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1972
 * https://leetcode.cn/problems/total-hamming-distance/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0477.Total%20Hamming%20Distance/README.md
 */
public class LT0477TotalHammingDistance {
    public int totalHammingDistance(int[] nums) {
        return new Method1.Solution().totalHammingDistance(nums);
    }

    /**
     * 解法 1 · 位运算
     * 所有数对的汉明距离之和。两两异或再计数是 $O(n^2)$。某一位上的贡献互相独立。 对第 $i$ 位，统计 $1$ 的个数 $a$，则 $0$ 的个数为 $n-a$，该位贡献 $a(n-a)$。累加 $32$ 位。 按位拆开后，每对数在该位上是否不同被计数一次，不必枚举数对。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组的长度和数组中的元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0477.Total%20Hamming%20Distance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int totalHammingDistance(int[] nums) {
                int ans = 0, n = nums.length;
                for (int i = 0; i < 32; ++i) {
                    int a = 0;
                    for (int x : nums) {
                        a += (x >> i & 1);
                    }
                    int b = n - a;
                    ans += a * b;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 位掩码
     * 完整实现位于本题的 Java 文件。返回处 `return r` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_477.java
     */
    public static class Method2 {
        public static class Solution {
        public int totalHammingDistance(int[] nums) {
            int r = 0;
            for (int i = 0; i < 32; i++) {
                int one = 0;
                int zero = 0;
                int bit = 1 << i;
                for (int n : nums) {
                    if ((n & bit) != 0) {
                        one++;
                    } else {
                        zero++;
                    }
                }
                r += one * zero;
            }
            return r;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(477, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":477,\"name\":\"totalHammingDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,14,2]],\"expected\":6},{\"inputs\":[[4,14,4]],\"expected\":4}]}";
}
