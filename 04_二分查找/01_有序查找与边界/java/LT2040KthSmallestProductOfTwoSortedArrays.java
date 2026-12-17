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
 * LeetCode 2040 · 两个有序数组的第 K 小乘积 / Kth Smallest Product of Two Sorted Arrays · Hard
 * 配套笔记  ../LT_2040_二分查找_两个有序数组的第_K_小乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5],[3,4],2] → 8
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1445
 * https://leetcode.cn/problems/kth-smallest-product-of-two-sorted-arrays/
 * 二分查找、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2040.Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
 */
public class LT2040KthSmallestProductOfTwoSortedArrays {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        return new Method1.Solution().kthSmallestProduct(nums1, nums2, k);
    }

    public long kthSmallestProductV2(int[] nums1, int[] nums2, long k) {
        return new Method2.Solution().kthSmallestProduct(nums1, nums2, k);
    }

    /**
     * 解法 1 · 二分查找
     * 两数组有序，乘积共可达 $2.5 × 10^9$ 个，不能物化。第 $k$ 小对阈值单调：乘积 $≤ p$ 的个数随 $p$ 不减。 在 $[-M,M]$ 上二分 $p$，计数时对 $nums1$ 的每个 $x$ 分类：正数则 $nums2[i] ≤ p/x$，负数则不等式反向，零则视 $p$ 是否非负。有序保证可用二分完成计数。 `bisect_left` 找到最小使计数 $≥ k$ 的 $p$。
     * 时间复杂度 O(m log n log M)。其中 m 和 n 分别为 nums1 和 nums2 的长度，而 M 为 nums1 和 nums2 中的最大值的绝对值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2040.Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums1;
            private int[] nums2;

            public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
                this.nums1 = nums1;
                this.nums2 = nums2;
                int m = nums1.length;
                int n = nums2.length;
                int a = Math.max(Math.abs(nums1[0]), Math.abs(nums1[m - 1]));
                int b = Math.max(Math.abs(nums2[0]), Math.abs(nums2[n - 1]));
                long r = (long) a * b;
                long l = (long) -a * b;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (l + r) >> 1;
                    if (count(mid) >= k) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }

            private long count(long p) {
                long cnt = 0;
                int n = nums2.length;
                for (int x : nums1) {
                    if (x > 0) {
                        int l = 0, r = n;
                        while (l < r) {
                            // 4. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 0 → 1 → 0。
                            int mid = (l + r) >> 1;
                            if ((long) x * nums2[mid] > p) {
                                r = mid;
                            } else {
                                l = mid + 1;
                            }
                        }
                        cnt += l;
                    } else if (x < 0) {
                        int l = 0, r = n;
                        while (l < r) {
                            int mid = (l + r) >> 1;
                            if ((long) x * nums2[mid] <= p) {
                                r = mid;
                            } else {
                                l = mid + 1;
                            }
                        }
                        cnt += n - l;
                    } else if (p >= 0) {
                        cnt += n;
                    }
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The most direct approach computes all possible products by multiplying each element in the first array with each element in the second. After generating all products, we sort them and return the k-th smallest. While simple, this requires `O(m * n)` space and time for generation, plus `O(m * n * log(m * n))` for sorting, making it impractical for large inputs.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
     */
    public static class Method2 {
        public static class Solution {
            public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
                int n = nums1.length, m = nums2.length;
                long[] prod = new long[n * m];
                int idx = 0;
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < m; j++) {
                        prod[idx++] = 1L * nums1[i] * nums2[j];
                    }
                }
                // 先使 prod 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(prod);
                return prod[(int)k - 1];
            }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针
     * 时间 O(／nums1／／nums2／ · log 10^10)，空间 O(／nums1／ + ／nums2／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2040.%20Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays
     */
    public static class Method3 {
        public static class Solution {
          public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
            List<Integer> A1 = new ArrayList<>();
            List<Integer> A2 = new ArrayList<>();
            List<Integer> B1 = new ArrayList<>();
            List<Integer> B2 = new ArrayList<>();

            seperate(nums1, A1, A2);
            seperate(nums2, B1, B2);

            final long negCount = A1.size() * B2.size() + A2.size() * B1.size();
            int sign = 1;

            if (k > negCount) {
              k -= negCount; //  Find the (k - negCount)-th positive.
            } else {
              k = negCount - k + 1; // Find the (negCount - k + 1)-th abs(negative).
              sign = -1;
              List<Integer> temp = B1;
              B1 = B2;
              B2 = temp;
            }

            long l = 0;
            long r = (long) 1e10;

            while (l < r) {
              final long m = (l + r) / 2;
              if (numProductNoGreaterThan(A1, B1, m) + numProductNoGreaterThan(A2, B2, m) >= k)
                r = m;
              else
                // 1. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return sign * l;
          }

          private void seperate(int[] arr, List<Integer> A1, List<Integer> A2) {
            for (final int a : arr)
              if (a < 0)
                A1.add(-a);
              else
                A2.add(a);
            Collections.reverse(A1); // Reverse to sort ascending
          }

          private long numProductNoGreaterThan(List<Integer> A, List<Integer> B, long m) {
            long count = 0;
            // 2. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int j = B.size() - 1;
            // For each a, find the first index j s.t. a * B[j] <= m
            // So numProductNoGreaterThan m for this row will be j + 1
            for (final long a : A) {
              while (j >= 0 && a * B.get(j) > m)
                --j;
              // 3. 本轮对 count 的贡献是 j + 1。手推时保留累加前后的两个值，检查是否多算了一次。
              count += j + 1;
            }
            return count;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2040, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2040,\"name\":\"kthSmallestProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5],[3,4],2],\"expected\":8},{\"inputs\":[[-4,-2,0,3],[2,4],6],\"expected\":0},{\"inputs\":[[-2,-1,0,1,2],[-3,-1,2,4,5],3],\"expected\":-6}]}";
}
