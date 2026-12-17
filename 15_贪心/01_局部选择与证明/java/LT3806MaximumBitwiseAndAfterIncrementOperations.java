package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Arrays;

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
 * LeetCode 3806 · 增加操作后最大按位与的结果 / Maximum Bitwise AND After Increment Operations · Hard
 * 15_贪心 / 01_局部选择与证明 · 全局 #1893
 * https://leetcode.cn/problems/maximum-bitwise-and-after-increment-operations/
 * 试填法 + 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3806.Maximum%20Bitwise%20AND%20After%20Increment%20Operations/README.md
 */
public class LT3806MaximumBitwiseAndAfterIncrementOperations {
    public int maximumAND(int[] nums, int k, int m) {
        return new Method1.Solution().maximumAND(nums, k, m);
    }

    /**
     * 解法 1 · 试填法 + 位运算
     * 至多 $k$ 次加一后，任选 $m$ 个数使其按位与最大。 $n ≤ 5 × 10^4$，不能枚举子集。 按位与越大，通常要求更高位为 $1$。从高位到低位试填：假设答案已含更高位，再问当前位能否也取 $1$。 将一个数抬到不低于目标值 $target$，只需修到 $target$ 中第一个冲突位及以下，代价由低位掩码差给出。 对每个试填目标算出全体代价，取最小的 $m$ 个之和与 $k$ 比较，能放下则保留该位。试填法保证高位优先。
     * 时间复杂度 O(n log n log M)，空间复杂度 O(n)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3806.Maximum%20Bitwise%20AND%20After%20Increment%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumAND(int[] nums, int k, int m) {
                int max = 0;
                for (int x : nums) {
                    max = Math.max(max, x);
                }
                max += k;

                int mx = 32 - Integer.numberOfLeadingZeros(max);
                int n = nums.length;

                int ans = 0;
                int[] cost = new int[n];

                for (int bit = mx - 1; bit >= 0; bit--) {
                    int target = ans | (1 << bit);
                    for (int i = 0; i < n; i++) {
                        int x = nums[i];
                        int diff = target & ~x;
                        int j = diff == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(diff);
                        int mask = (1 << j) - 1;
                        cost[i] = (target & mask) - (x & mask);
                    }
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    Arrays.sort(cost);
                    long sum = 0;
                    for (int i = 0; i < m; i++) {
                        sum += cost[i];
                    }
                    if (sum <= k) {
                        ans = target;
                    }
                }

                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3801_3900/s3806_maximum_bitwise_and_after_increment_operations/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maximumAND(int[] a, int b, int c) {
                long e = 0;
                int f = a.length;
                long[] g = new long[f];
                for (int h = 30; h >= 0; --h) {
                    long i = e | (1L << h);
                    for (int j = 0; j < f; ++j) {
                        long k = a[j];
                        long l = i & ~k;
                        if (l == 0) {
                            g[j] = 0;
                        } else {
                            int n = 63 - Long.numberOfLeadingZeros(l);
                            while (((k >> n) & 1) == 1) {
                                n++;
                            }
                            long o = (1L << n) - 1;
                            g[j] = ((k & ~o) | (1L << n) | (i & o)) - k;
                        }
                    }
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    Arrays.sort(g);
                    long p = 0;
                    for (int q = 0; q < c; ++q) {
                        p += g[q];
                    }
                    if (p <= b) {
                        e = i;
                    }
                }
                return (int) e;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3806, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3806,\"name\":\"maximumAND\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,2],8,2],\"expected\":6},{\"inputs\":[[1,2,8,4],7,3],\"expected\":4},{\"inputs\":[[1,1],3,2],\"expected\":2}]}";
}
