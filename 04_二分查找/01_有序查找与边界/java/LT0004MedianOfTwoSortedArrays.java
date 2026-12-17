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
 * LeetCode 4 · 寻找两个正序数组的中位数 / Median of Two Sorted Arrays · Hard
 * 配套笔记  ../LT_0004_二分查找_寻找两个正序数组的中位数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3],[2]] → 2.0
 * 自测  偶数个元素时要取中间两个数的平均数。一侧数组为空时也要保持这一约定。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #32
 * https://leetcode.cn/problems/median-of-two-sorted-arrays/
 * 分治、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0004.Median%20of%20Two%20Sorted%20Arrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/median-of-two-sorted-arrays.md
 */
public class LT0004MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return new Method1.Solution().findMedianSortedArrays(nums1, nums2);
    }

    public double findMedianSortedArraysV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().findMedianSortedArrays(nums1, nums2);
    }

    public double findMedianSortedArraysV3(int[] nums1, int[] nums2) {
        return new Method3.Solution().findMedianSortedArrays(nums1, nums2);
    }

    /**
     * 解法 1 · 分治
     * 若将两个有序数组合并后再取中位数，时间复杂度为 $O(m+n)$。在 $m,n ≤ 10^3$ 的范围内可以接受，但题目要求 $O(log(m+n))$，因此不能线性扫描。 注意到中位数只取决于合并后正中间的一两个位置，比它更小的元素只需知道个数，而不必真正列出。两数组均有序，比较各自第 $≤ft⌊ k/2 \right⌋$ 个数，即可判断其中一侧的前一半不可能是第 $k$ 小，从而一次排除一半候选。 因此我们在剩余区间上求第 $k$ 小，而不构造合并数组。将中位数统一为第 $≤ft⌊ (m+n+1)/2 \right⌋$ 与第 $≤ft⌊ (m+n+2)/2 \right⌋$ 个数的平均，奇数与偶数长度可以共用同一套逻辑。若某一侧不足 $≤ft⌊ k/2 \right⌋$ 个元素，则将该侧视为 $+\infty$，只会排除另一侧。
     * 题目要求算法的时间复杂度为 O(log (m + n))，因此不能直接遍历两个数组，而是需要使用二分查找的方法。 时间复杂度 O(log(m + n))，空间复杂度 O(log(m + n))。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0004.Median%20of%20Two%20Sorted%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[] nums1;
            private int[] nums2;

            public double findMedianSortedArrays(int[] nums1, int[] nums2) {
                // 若将两个有序数组合并后再取中位数，时间复杂度为 O(m+n)。在 m,n \le 10^3 的范围内可以接受，但题目要求 O(\log(m+n))，因此不能线性扫描。 注意到中位数只取决于合并后正中间的一两个位置，比它更小的元素只需知道个数，而不必真正列出。两数组均有序，比较各自第 \left\lfloor k/2 \right\rfloor 个数，即可判断其中一侧的前一半不可能是第 k 小，从而一次排除一半候选。 因此我们在剩余区间上求第 k 小，而不构造合并数组。
                m = nums1.length;
                n = nums2.length;
                this.nums1 = nums1;
                this.nums2 = nums2;
                int a = f(0, 0, (m + n + 1) / 2);
                int b = f(0, 0, (m + n + 2) / 2);
                return (a + b) / 2.0;
            }

            private int f(int i, int j, int k) {
                // 边界自测  令 i 恰好等于 m，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (i >= m) {
                    return nums2[j + k - 1];
                }
                if (j >= n) {
                    return nums1[i + k - 1];
                }
                if (k == 1) {
                    return Math.min(nums1[i], nums2[j]);
                }
                int p = k / 2;
                int x = i + p - 1 < m ? nums1[i + p - 1] : 1 << 30;
                int y = j + p - 1 < n ? nums2[j + p - 1] : 1 << 30;
                return x < y ? f(i + p, j, k - p) : f(i, j + p, k - p);
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * Since both arrays are already sorted, we don't need to fully merge them or sort again. We can simulate the merge process using two pointers—just like in merge sort—but only advance until we reach the middle of the combined array. Because the median depends only on the middle elements, we do not need to process the entire merged array. We simply track the last one or two values seen while merging, and once we reach the halfw…
     * 时间: O(n + m) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/median-of-two-sorted-arrays.md
     */
    public static class Method2 {
        public static class Solution {
            public double findMedianSortedArrays(int[] nums1, int[] nums2) {
                int len1 = nums1.length, len2 = nums2.length;
                int i = 0, j = 0;
                int median1 = 0, median2 = 0;

                for (int count = 0; count < (len1 + len2) / 2 + 1; count++) {
                    // 样例 1 中，观察本行执行后 median2 的变化（节选）  0 → 1。
                    median2 = median1;
                    if (i < len1 && j < len2) {
                        if (nums1[i] > nums2[j]) {
                            median1 = nums2[j];
                            j++;
                        } else {
                            median1 = nums1[i];
                            i++;
                        }
                    } else if (i < len1) {
                        median1 = nums1[i];
                        i++;
                    } else {
                        median1 = nums2[j];
                        j++;
                    }
                }

                if ((len1 + len2) % 2 == 1) {
                    return (double) median1;
                } else {
                    return (median1 + median2) / 2.0;
                }
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest way to find the median of two sorted arrays is to combine them into one array and then sort it. Once everything is merged and sorted, finding the median becomes straightforward: - If the total number of elements is odd → the middle element is the median. - If even → the median is the average of the two middle elements. This method is easy to understand but does not take advantage of the fact that the input arra…
     * 时间: O((n + m)log (n + m)) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/median-of-two-sorted-arrays.md
     */
    public static class Method3 {
        public static class Solution {
            public double findMedianSortedArrays(int[] nums1, int[] nums2) {
                int len1 = nums1.length, len2 = nums2.length;
                int[] merged = new int[len1 + len2];
                System.arraycopy(nums1, 0, merged, 0, len1);
                System.arraycopy(nums2, 0, merged, len1, len2);
                // 先使 merged 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(merged);

                int totalLen = merged.length;
                if (totalLen % 2 == 0) {
                    return (merged[totalLen / 2 - 1] + merged[totalLen / 2]) / 2.0;
                } else {
                    return merged[totalLen / 2];
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(4, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":4,\"name\":\"findMedianSortedArrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3],[2]],\"expected\":2.0},{\"inputs\":[[1,2],[3,4]],\"expected\":2.5},{\"inputs\":[[1,2],[3,4]],\"expected\":2.5}]}";
}
