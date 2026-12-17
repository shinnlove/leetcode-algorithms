package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 321 · 拼接最大数 / Create Maximum Number · Hard
 * 配套笔记  ../LT_0321_栈与队列_拼接最大数.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,6,5],[9,1,2,5,8,3],5] → [9,8,6,5,3]
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1298
 * https://leetcode.cn/problems/create-maximum-number/
 * 枚举 + 单调栈、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0321.Create%20Maximum%20Number/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/321.%20Create%20Maximum%20Number
 */
public class LT0321CreateMaximumNumber {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        return new Method1.Solution().maxNumber(nums1, nums2, k);
    }

    public int[] maxNumberV2(int[] nums1, int[] nums2, int k) {
        return new Method2.Solution().maxNumber(nums1, nums2, k);
    }

    /**
     * 解法 1 · 枚举 + 单调栈
     * 要从两数组按相对顺序各取若干位，拼成长度为 $k$ 的最大数。单一单调栈只能处理一个数组。 枚举从 $nums1$ 取 $x$ 位（可行范围内），两数组分别用单调栈抽长度为 $x$ 与 $k-x$ 的最大子序列，再按字典序归并。比较所有 $x$ 的合并结果取最大。归并时相等前缀须递归看后面，以免局部贪心出错。
     * 时间复杂度 O(k(m + n + k^2))，空间复杂度 O(k)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0321.Create%20Maximum%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxNumber(int[] nums1, int[] nums2, int k) {
                int m = nums1.length, n = nums2.length;
                int l = Math.max(0, k - n), r = Math.min(k, m);
                int[] ans = new int[k];
                for (int x = l; x <= r; ++x) {
                    int[] arr1 = f(nums1, x);
                    int[] arr2 = f(nums2, k - x);
                    int[] arr = merge(arr1, arr2);
                    if (compare(arr, ans, 0, 0)) {
                        ans = arr;
                    }
                }
                return ans;
            }

            private int[] f(int[] nums, int k) {
                int n = nums.length;
                int[] stk = new int[k];
                int top = -1;
                // 1. 样例 1 中，观察本行执行后 remain 的变化（节选）  4 → 1 → 3 → 2。
                int remain = n - k;
                for (int x : nums) {
                    // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (top >= 0 && stk[top] < x && remain > 0) {
                        --top;
                        --remain;
                    }
                    if (top + 1 < k) {
                        stk[++top] = x;
                    } else {
                        --remain;
                    }
                }
                return stk;
            }

            private int[] merge(int[] nums1, int[] nums2) {
                int m = nums1.length, n = nums2.length;
                int i = 0, j = 0;
                int[] ans = new int[m + n];
                for (int k = 0; k < m + n; ++k) {
                    if (compare(nums1, nums2, i, j)) {
                        ans[k] = nums1[i++];
                    } else {
                        ans[k] = nums2[j++];
                    }
                }
                return ans;
            }

            private boolean compare(int[] nums1, int[] nums2, int i, int j) {
                if (i >= nums1.length) {
                    return false;
                }
                if (j >= nums2.length) {
                    return true;
                }
                if (nums1[i] > nums2[j]) {
                    return true;
                }
                if (nums1[i] < nums2[j]) {
                    return false;
                }
                return compare(nums1, nums2, i + 1, j + 1);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(k(m + n)^2)，空间 O(m + n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/321.%20Create%20Maximum%20Number
     */
    public static class Method2 {
        public static class Solution {
          public int[] maxNumber(int[] nums1, int[] nums2, int k) {
            int[] ans = new int[k];

            for (int k1 = 0; k1 <= k; ++k1) {
              final int k2 = k - k1;
              if (k1 > nums1.length || k2 > nums2.length)
                continue;
              int[] candidate = merge(maxArray(nums1, k1), maxArray(nums2, k2));
              if (greater(candidate, 0, ans, 0))
                ans = candidate;
            }
            return ans;
          }

          private int[] maxArray(int[] nums, int k) {
            List<Integer> res = new ArrayList<>();
            // 样例 1 中，观察本行执行后 toPop 的变化（节选）  4 → 1 → 3 → 2。
            int toPop = nums.length - k;
            for (final int num : nums) {
              while (!res.isEmpty() && res.get(res.size() - 1) < num && toPop > 0) {
                res.remove(res.size() - 1);
                --toPop;
              }
              res.add(num);
            }
            return res.subList(0, k).stream().mapToInt(Integer::intValue).toArray();
          }

          // Merges nums1 and nums2.
          private int[] merge(int[] nums1, int[] nums2) {
            int[] res = new int[nums1.length + nums2.length];
            for (int i = 0, j = 0, k = 0; k < res.length; ++k)
              res[k] = greater(nums1, i, nums2, j) ? nums1[i++] : nums2[j++];
            return res;
          }

          // Returns true if nums1[i..n) > nums2[j..n).
          private boolean greater(int[] nums1, int i, int[] nums2, int j) {
            while (i < nums1.length && j < nums2.length && nums1[i] == nums2[j]) {
              ++i;
              ++j;
            }
            return j == nums2.length || (i < nums1.length && nums1[i] > nums2[j]);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(321, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":321,\"name\":\"maxNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,6,5],[9,1,2,5,8,3],5],\"expected\":[9,8,6,5,3]},{\"inputs\":[[6,7],[6,0,4],5],\"expected\":[6,7,6,0,4]},{\"inputs\":[[3,9],[8,9],3],\"expected\":[9,8,9]}]}";
}
