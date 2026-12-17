package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2411 · 按位或最大的最小子数组长度 / Smallest Subarrays With Maximum Bitwise OR · Medium
 * 配套笔记  ../LT_2411_滑动窗口_按位或最大的最小子数组长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,2,1,3]] → [3,3,2,2,1]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #814
 * https://leetcode.cn/problems/smallest-subarrays-with-maximum-bitwise-or/
 * 逆序遍历、LogTrick
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2411.Smallest%20Subarrays%20With%20Maximum%20Bitwise%20OR/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/87/c/README.md
 */
public class LT2411SmallestSubarraysWithMaximumBitwiseOr {
    public int[] smallestSubarrays(int[] nums) {
        return new Method1.Solution().smallestSubarrays(nums);
    }

    public int[] smallestSubarraysV2(int[] nums) {
        return new Method2.Solution().smallestSubarrays(nums);
    }

    /**
     * 解法 1 · 逆序遍历
     * 对每个起点 $i$ 向右扫描求最短使 OR 最大的子数组，最坏 $O(n^2)$， $n ≤ 10^5$ 不可行。从 $i$ 出发的最大 OR 由「每一位最靠左的 $1$」决定，这些位置只会出现在 $i$ 右侧。 倒序扫描，用长度 $32$ 的数组记下每位最近一次出现 $1$ 的下标。若当前位已是 $1$ 则更新该下标；否则该位必须延伸到更右侧的记录，子数组长度取这些延伸的最大值。 要找到每个以 $i$ 作为起始位置的最短子数组，满足或运算结果最大，那么必须让这个结果的 $1$ 尽可能多。 我们用一个 $32$ 位大小的数组 $f$ 来记录每一位 $1$ 最早出现的位置。 逆序遍历数组 $nums[i]$，对于 $nums[i]$ 数字中的第 $j$ 位，如果为 $1$，那么 $f[j]$ 就是 $i$。否则如果 $f[j]$ 不为 $-1$，说明右侧找到了满足第 $j$ 位为 $1$ 的数字，更新长度。
     * 时间复杂度 O(n log m)。其中 n 为数组 nums 的长度，而 m 为数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2411.Smallest%20Subarrays%20With%20Maximum%20Bitwise%20OR/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] smallestSubarrays(int[] nums) {
                // 对每个起点 i 向右扫描求最短使 OR 最大的子数组，最坏 O(n^2)， n \le 10^5 不可行。从 i 出发的最大 OR 由「每一位最靠左的 1」决定，这些位置只会出现在 i 右侧。 倒序扫描，用长度 32 的数组记下每位最近一次出现 1 的下标。若当前位已是 1 则更新该下标；否则该位必须延伸到更右侧的记录，子数组长度取这些延伸的最大值。
                int n = nums.length;
                int[] ans = new int[n];
                int[] f = new int[32];
                Arrays.fill(f, -1);
                for (int i = n - 1; i >= 0; --i) {
                    int t = 1;
                    for (int j = 0; j < 32; ++j) {
                        if (((nums[i] >> j) & 1) == 1) {
                            f[j] = i;
                        } else if (f[j] != -1) {
                            // t 是滚动维护的历史最大值。新候选 f[j] - i + 1 不能改进时保留原值。
                            t = Math.max(t, f[j] - i + 1);
                        }
                    }
                    ans[i] = t;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · LogTrick
     * 详细讲解：LogTrick 入门教程。
     * 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)≤ 10^9。由于 10^9<2^{30}，二进制数对应集合的大小不会超过 30，因此在或运算下，每个数字至多可以增大 30 次（从空集增大到有 30 个元素）。总体上看，二重循环的总循环次数等于每个数字可以增大的次数之和，即 O(nlog U)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/87/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] smallestSubarrays(int[] nums) {
                int n = nums.length;
                int[] ans = new int[n];
                for (int i = 0; i < n; i++) { // 计算右端点为 i 的子数组的或值
                    int x = nums[i];
                    ans[i] = 1; // 子数组的长度至少是 1
                    // 循环直到 nums[j] 无法增大，其左侧元素也无法增大
                    for (int j = i - 1; j >= 0 && (nums[j] | x) != nums[j]; j--) {
                        nums[j] |= x; // nums[j] 增大，现在 nums[j] = 原数组 nums[j] 到 nums[i] 的或值
                        ans[j] = i - j + 1; // nums[j] 最后一次增大时的子数组长度就是答案
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 位掩码
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2411_smallest_subarrays_with_maximum_bitwise_or/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] smallestSubarrays(int[] nums) {
                int[] res = new int[nums.length];
                int[] bitPosition = new int[30];
                for (int i = nums.length - 1; i >= 0; i--) {
                    res[i] = 1;
                    for (int j = 0; j < 30; j++) {
                        if ((nums[i] & (1 << j)) > 0) {
                            bitPosition[j] = i;
                        }
                        res[i] = Math.max(res[i], bitPosition[j] - i + 1);
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2411, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2411,\"name\":\"smallestSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,2,1,3]],\"expected\":[3,3,2,2,1]},{\"inputs\":[[1,2]],\"expected\":[2,1]}]}";
}
