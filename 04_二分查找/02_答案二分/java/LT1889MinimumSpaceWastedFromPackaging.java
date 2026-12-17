package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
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
 * LeetCode 1889 · 装包裹的最小浪费空间 / Minimum Space Wasted From Packaging · Hard
 * 配套笔记  ../LT_1889_二分查找_装包裹的最小浪费空间.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5],[[4,8],[2,8]]] → 6
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1961
 * https://leetcode.cn/problems/minimum-space-wasted-from-packaging/
 * 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1889.Minimum%20Space%20Wasted%20From%20Packaging/README.md
 */
public class LT1889MinimumSpaceWastedFromPackaging {
    public int minWastedSpace(int[] packages, int[][] boxes) {
        return new Method1.Solution().minWastedSpace(packages, boxes);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 每个供应商提供一组箱子，箱子只能装不大于其尺寸的包裹且每个箱子至多一个包裹，求最小浪费空间。包裹与箱子都可达 $10^5$，对每个箱子扫描包裹不可行。 包裹排序后，对每个供应商的箱子也排序。用二分把能装进当前箱子、尚未装箱的包裹一次性切出，累加 $b×$ 个数。总空间减包裹总和即浪费，取各供应商的最小者。
     * 时间复杂度 O(n log n + l log l + l log n)，空间复杂度 O(log n + log l)。其中 n 是包裹的数量，而 l 是所有箱子的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1889.Minimum%20Space%20Wasted%20From%20Packaging/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minWastedSpace(int[] packages, int[][] boxes) {
                int n = packages.length;
                final long inf = 1L << 62;
                // 1. 先使 packages 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(packages);
                long ans = inf;
                for (var box : boxes) {
                    // 2. 先使 box 有序，后面的二分才能根据中点判断整侧元素。
                    Arrays.sort(box);
                    if (packages[n - 1] > box[box.length - 1]) {
                        continue;
                    }
                    long s = 0;
                    int i = 0;
                    for (int b : box) {
                        int j = search(packages, b, i);
                        s += 1L * (j - i) * b;
                        i = j;
                    }
                    // 3. ans 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
                    ans = Math.min(ans, s);
                }
                if (ans == inf) {
                    return -1;
                }
                long s = 0;
                for (int p : packages) {
                    s += p;
                }
                final int mod = (int) 1e9 + 7;
                return (int) ((ans - s) % mod);
            }

            private int search(int[] nums, int x, int l) {
                int r = nums.length;
                while (l < r) {
                    // 4. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 2 → 2 → 1。
                    int mid = (l + r) >> 1;
                    if (nums[mid] > x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }


    /**
     * 解法 2 · 前后缀、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1801_1900/s1889_minimum_space_wasted_from_packaging/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            private static final int MOD = 1_000_000_007;

            public int minWastedSpace(int[] packages, int[][] boxes) {
                int numPackages = packages.length;
                // 1. 先使 packages 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(packages);
                long[] preSum = new long[numPackages];
                preSum[0] = packages[0];
                for (int i = 1; i < packages.length; i++) {
                    preSum[i] = packages[i] + preSum[i - 1];
                }
                long ans = Long.MAX_VALUE;
                for (int[] box : boxes) {
                    // 2. 先使 box 有序，后面的二分才能根据中点判断整侧元素。
                    Arrays.sort(box);
                    // Box of required size not present
                    if (packages[numPackages - 1] > box[box.length - 1]) {
                        continue;
                    }
                    // Find the total space wasted
                    long totalWastedSpace = 0;
                    int prev = -1;
                    for (int j : box) {
                        if (prev == packages.length - 1) {
                            break;
                        }
                        if (j < packages[0] || j < packages[prev + 1]) {
                            continue;
                        }
                        // Find up to which package the current box can fit
                        int upper = findUpperBound(packages, j);
                        if (upper == -1) {
                            continue;
                        }
                        // The current box will be able to handle the packages from
                        // prev + 1 to the upper index
                        long totalSpace = ((long) upper - (long) prev) * j;
                        long packageSum = preSum[upper] - (prev >= 0 ? preSum[prev] : 0);
                        long spaceWastedCurr = totalSpace - packageSum;
                        totalWastedSpace += spaceWastedCurr;
                        prev = upper;
                    }
                    // 3. ans 是滚动维护的历史最小值。新候选 totalWastedSpace 不能改进时保留原值。
                    ans = Math.min(ans, totalWastedSpace);
                }
                return ans == Long.MAX_VALUE ? -1 : (int) (ans % MOD);
            }

            private int findUpperBound(int[] packages, int key) {
                int l = 0;
                int h = packages.length;
                while (l < h) {
                    int m = l + (h - l) / 2;
                    if (packages[m] <= key) {
                        // 4. 样例 1 中，观察本行执行后 l 的变化（节选）  2 → 2 → 3 → 1。
                        l = m + 1;
                    } else {
                        h = m;
                    }
                }
                return h - 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1889, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1889,\"name\":\"minWastedSpace\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5],[[4,8],[2,8]]],\"expected\":6},{\"inputs\":[[2,3,5],[[1,4],[2,3],[3,4]]],\"expected\":-1},{\"inputs\":[[3,5,8,10,11,12],[[12],[11,9],[10,5,14]]],\"expected\":9}]}";
}
