package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 1588 · 所有奇数长度子数组的和 / Sum of All Odd Length Subarrays · Easy
 * 配套笔记  ../LT_1588_动态规划_所有奇数长度子数组的和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,2,5,3]] → 58
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1751
 * https://leetcode.cn/problems/sum-of-all-odd-length-subarrays/
 * 动态规划、动态规划（空间优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1588.Sum%20of%20All%20Odd%20Length%20Subarrays/README.md
 */
public class LT1588SumOfAllOddLengthSubarrays {
    public int sumOddLengthSubarrays(int[] arr) {
        return new Method1.Solution().sumOddLengthSubarrays(arr);
    }

    public int sumOddLengthSubarraysV2(int[] arr) {
        return new Method2.Solution().sumOddLengthSubarrays(arr);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 求所有奇数长度子数组的元素和。 $n$ 通常不超过 $100$，三重循环可过，但会重复累加同一元素。以 $i$ 结尾的奇数长、偶数长子数组个数有闭式。 令 $f[i]$、 $g[i]$ 分别为以 $i$ 结尾的奇数长、偶数长子数组之和。奇数段由上一位置的偶数段接上 $arr[i]$ 得到，个数为 $i/2+1$；偶数段对称。答案累加全部 $f[i]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1588.Sum%20of%20All%20Odd%20Length%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumOddLengthSubarrays(int[] arr) {
                int n = arr.length;
                int[] f = new int[n];
                int[] g = new int[n];
                int ans = f[0] = arr[0];
                for (int i = 1; i < n; ++i) {
                    f[i] = g[i - 1] + arr[i] * (i / 2 + 1);
                    g[i] = f[i - 1] + arr[i] * ((i + 1) / 2);
                    // 本轮对 ans 的贡献是 f[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += f[i];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * 每个状态只读前一位的 $f,g$，两个滚动变量即可。时间仍线性，额外数组可以去掉。
     * 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1588.Sum%20of%20All%20Odd%20Length%20Subarrays/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int sumOddLengthSubarrays(int[] arr) {
                int ans = arr[0], f = arr[0], g = 0;
                for (int i = 1; i < arr.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 ff 的变化（节选）  4 → 9 → 16 → 28。
                    int ff = g + arr[i] * (i / 2 + 1);
                    int gg = f + arr[i] * ((i + 1) / 2);
                    f = ff;
                    g = gg;
                    // 2. 本轮对 ans 的贡献是 f。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += f;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1588, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1588,\"name\":\"sumOddLengthSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,2,5,3]],\"expected\":58},{\"inputs\":[[1,2]],\"expected\":3},{\"inputs\":[[10,11,12]],\"expected\":66}]}";
}
