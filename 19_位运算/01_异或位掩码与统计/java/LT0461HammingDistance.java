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
 * LeetCode 461 · 汉明距离 / Hamming Distance · Easy
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #643
 * https://leetcode.cn/problems/hamming-distance/
 * 位运算、位异或
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0461.Hamming%20Distance/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/hamming-distance.cpp
 */
public class LT0461HammingDistance {
    public int hammingDistance(int x, int y) {
        return new Method1.Solution().hammingDistance(x, y);
    }

    public int hammingDistanceV2(int x, int y) {
        return new Method2.Solution().hammingDistance(x, y);
    }

    /**
     * 解法 1 · 位运算
     * 汉明距离是二进制不同位的个数。逐位比较需要循环 $32$ 次。 $x\oplus y$ 的 $1$ 位恰是不同位，对其做 $bit\_count$ 即可。 异或把比较收成一次字运算，再数 $1$ 的硬件指令或循环均可。 我们将 $x$ 和 $y$ 按位异或，得到的结果中的 $1$ 的个数就是汉明距离。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0461.Hamming%20Distance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int hammingDistance(int x, int y) {
                return Integer.bitCount(x ^ y);
            }
        }
    }

    /**
     * 解法 2 · 位异或
     * 完整实现位于本题的 Java 文件。返回处 `return count` 给出了这一版最终取值的位置。
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_461.java
     */
    public static class Method2 {
        public static class Solution {
        public int hammingDistance(int x, int y) {
            int n = x ^ y;
            int count = 0;
            while (n != 0) {
                count++;
                n &= (n - 1);
            }
            return count;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(461, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":461,\"name\":\"hammingDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,4],\"expected\":2},{\"inputs\":[3,1],\"expected\":1}]}";
}
