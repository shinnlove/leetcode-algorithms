package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 2945 · 找到最大非递减数组的长度 / Find Maximum Non-decreasing Array Length · Hard
 * 配套笔记  ../LT_2945_二分查找_找到最大非递减数组的长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,2]] → 1
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1126
 * https://leetcode.cn/problems/find-maximum-non-decreasing-array-length/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2945.Find%20Maximum%20Non-decreasing%20Array%20Length/README.md
 */
public class LT2945FindMaximumNonDecreasingArrayLength {
    public int findMaximumLength(int[] nums) {
        return new Method1.Solution().findMaximumLength(nums);
    }

    /**
     * 解法 1 · 前缀和与二分更新最后一段
     * 每次把一段相邻元素合并为它们的和，最终数组须非递减，求最多段数。 $n ≤ 10^5$，不能枚举所有分割。设 $f[i]$ 为前 $i$ 个元素的最多段数，且最后一段之和应尽量小以便后续衔接；记该最后一段的起点相关信息于 $pre$。 前缀和 $s$ 上，下一段之和至少为上一段之和，故用二分查找最小的 $j$ 满足 $s[j]-s[i] ≥ s[i]-s[pre[i]]$，并允许 $pre$ 取前缀最大以继承更优起点。一次扫描加二分得到 $f[n]$。
     * 有前缀和、动态规划及二分定位，每个下标一次 O(log n) 查找，总 O(n log n)，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2945.Find%20Maximum%20Non-decreasing%20Array%20Length/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMaximumLength(int[] nums) {
                int n = nums.length;
                long[] s = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                int[] f = new int[n + 1];
                int[] pre = new int[n + 2];
                for (int i = 1; i <= n; ++i) {
                    pre[i] = Math.max(pre[i], pre[i - 1]);
                    f[i] = f[pre[i]] + 1;
                    int j = Arrays.binarySearch(s, s[i] * 2 - s[pre[i]]);
                    pre[j < 0 ? -j - 1 : j] = i;
                }
                return f[n];
            }
        }
    }


    /**
     * 解法 2 · 前后缀、计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2945_find_maximum_non_decreasing_array_length/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findMaximumLength(int[] nums) {
                int n = nums.length;
                int[] que = new int[n + 1];
                int write = 0;
                int read = 0;
                long[] prefixSum = new long[n + 1];
                long[] sums = new long[n + 1];
                int[] count = new int[n + 1];
                for (int i = 1; i <= n; i++) {
                    prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
                    while (read < write && prefixSum[i] >= sums[read + 1]) {
                        read++;
                    }
                    int j = que[read];
                    // 1. 样例 1 中，观察本行执行后 subarraySum 的变化（节选）  5 → 7 → 9。
                    long subarraySum = prefixSum[i] - prefixSum[j];
                    count[i] = count[j] + 1;
                    long sum = prefixSum[i] + subarraySum;
                    // 2. 边界自测  令 sum 恰好等于 sums[write]，仍会进入循环体。若改变比较符号，最小反例是什么？
                    while (sum <= sums[write]) {
                        write--;
                    }
                    que[++write] = i;
                    sums[write] = sum;
                }
                return count[n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2945, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2945,\"name\":\"findMaximumLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,2]],\"expected\":1},{\"inputs\":[[1,2,3,4]],\"expected\":4},{\"inputs\":[[4,3,2,6]],\"expected\":3}]}";
}
