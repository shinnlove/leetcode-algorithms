package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 1608 · 特殊数组的特征值 / Special Array With X Elements Greater Than or Equal X · Easy
 * 配套笔记  ../LT_1608_二分查找_特殊数组的特征值.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5]] → 2
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #843
 * https://leetcode.cn/problems/special-array-with-x-elements-greater-than-or-equal-x/
 * 暴力枚举、排序 + 二分查找、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1608.Special%20Array%20With%20X%20Elements%20Greater%20Than%20or%20Equal%20X/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/special-array-with-x-elements-greater-than-or-equal-x.md
 */
public class LT1608SpecialArrayWithXElementsGreaterThanOrEqualX {
    public int specialArray(int[] nums) {
        return new Method1.Solution().specialArray(nums);
    }

    public int specialArrayV2(int[] nums) {
        return new Method2.Solution().specialArray(nums);
    }

    public int specialArrayV3(int[] nums) {
        return new Method3.Solution().specialArray(nums);
    }

    /**
     * 解法 1 · 暴力枚举
     * 特数 $x$ 只能落在 $[1,n]$，而 $n ≤ 100$，对每个候选 $x$ 扫描数组统计 $≥ x$ 的个数即可在 $O(n^2)$ 内判定。 若不存在这样的 $x$，按题意返回 $-1$。 实现上直接枚举 $x$，用一次线性计数比较是否等于 $x$。 我们在 $[1..n]$ 范围内枚举 $x$，然后统计数组中大于等于 $x$ 的元素个数，记为 $cnt$。若存在 $cnt$ 与 $x$ 相等，直接返回 $x$。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1608.Special%20Array%20With%20X%20Elements%20Greater%20Than%20or%20Equal%20X/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int specialArray(int[] nums) {
                for (int x = 1; x <= nums.length; ++x) {
                    int cnt = 0;
                    for (int v : nums) {
                        // 边界自测  令 v 恰好等于 x，仍会进入这一分支。若改变比较符号，最小反例是什么？
                        if (v >= x) {
                            ++cnt;
                        }
                    }
                    if (cnt == x) {
                        return x;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 二分查找
     * 方法一对每个 $x$ 都整表扫描。排序之后， $≥ x$ 的个数等于 $n$ 减去第一个不小于 $x$ 的下标，可用二分在 $O(log n)$ 内求得。 总复杂度降为 $O(n log n)$，在 $n$ 更大时更稳妥，本题规模下两者均可通过。 我们也可以先对 `nums` 进行排序。 接下来同样枚举 $x$，利用二分查找，找到 `nums` 中第一个大于等于 $x$ 的元素，快速统计出 `nums` 中大于等于 $x$ 的元素个数。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1608.Special%20Array%20With%20X%20Elements%20Greater%20Than%20or%20Equal%20X/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int specialArray(int[] nums) {
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int n = nums.length;
                for (int x = 1; x <= n; ++x) {
                    int left = 0, right = n;
                    while (left < right) {
                        // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        int mid = (left + right) >> 1;
                        if (nums[mid] >= x) {
                            // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    int cnt = n - left;
                    if (cnt == x) {
                        return x;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · 二分查找
     * Instead of checking every value linearly, we can use binary search on the answer. The key observation is that as `x` increases, the count of elements greater than or equal to `x` decreases (or stays the same). This monotonic property allows us to binary search for the special value. If the count is less than `mid`, we need a smaller `x`. If the count is greater than `mid`, we need a larger `x`.
     * 时间: O(n log n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/special-array-with-x-elements-greater-than-or-equal-x.md
     */
    public static class Method3 {
        public static class Solution {
            public int specialArray(int[] nums) {
                int l = 1, r = nums.length;
                while (l <= r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) / 2;
                    int cnt = 0;
                    for (int num : nums) {
                        if (num >= mid) cnt++;
                    }

                    if (cnt == mid) return mid;

                    if (cnt < mid) {
                        r = mid - 1;
                    } else {
                        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1608, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1608,\"name\":\"specialArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5]],\"expected\":2},{\"inputs\":[[0,0]],\"expected\":-1},{\"inputs\":[[0,4,3,0,4]],\"expected\":3}]}";
}
