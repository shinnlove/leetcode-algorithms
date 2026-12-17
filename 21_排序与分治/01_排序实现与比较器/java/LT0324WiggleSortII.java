package com.shinnlove.springall.algorithm.leetcode.sorting_21.sort;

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
 * LeetCode 324 · 摆动排序 II / Wiggle Sort II · Medium
 * 配套笔记  ../LT_0324_排序与分治_摆动排序_II.md
 * 排序：排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,1,1,6,4]] → [1,6,1,5,1,4]
 * 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
 * 21_排序与分治 / 01_排序实现与比较器 · 全局 #799
 * https://leetcode.cn/problems/wiggle-sort-ii/
 * 排序、桶排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
 */
public class LT0324WiggleSortII {
    public void wiggleSort(int[] nums) {
        new Method1.Solution().wiggleSort(nums);
    }

    public void wiggleSortV2(int[] nums) {
        new Method2.Solution().wiggleSort(nums);
    }

    /**
     * 解法 1 · 排序
     * 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
     * 排序版时间O(n log n)、辅助空间O(n)；桶版值域上界U，时间O(n+U)、辅助空间O(U)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void wiggleSort(int[] nums) {
                // 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
                int[] arr = nums.clone();
                // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                int n = nums.length;
                int i = (n - 1) >> 1, j = n - 1;
                for (int k = 0; k < n; ++k) {
                    if (k % 2 == 0) {
                        nums[k] = arr[i--];
                    } else {
                        nums[k] = arr[j--];
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 桶排序
     * 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
     * 排序版时间O(n log n)、辅助空间O(n)；桶版值域上界U，时间O(n+U)、辅助空间O(U)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public void wiggleSort(int[] nums) {
                // 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
                int[] bucket = new int[5001];
                for (int v : nums) {
                    // 1. bucket 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++bucket[v];
                }
                int n = nums.length;
                int j = 5000;
                for (int i = 1; i < n; i += 2) {
                    while (bucket[j] == 0) {
                        --j;
                    }
                    nums[i] = j;
                    // 2. bucket 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    --bucket[j];
                }
                for (int i = 0; i < n; i += 2) {
                    while (bucket[j] == 0) {
                        --j;
                    }
                    nums[i] = j;
                    --bucket[j];
                }
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n) \to O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/324.%20Wiggle%20Sort%20II
     */
    public static class Method3 {
        public static class Solution {
          public void wiggleSort(int[] nums) {
            final int n = nums.length;
            final int median = findKthLargest(nums, (n + 1) / 2);
            for (int i = 0, j = 0, k = n - 1; i <= k;)
              if (nums[A(i, n)] > median)
                swap(nums, A(i++, n), A(j++, n));
              else if (nums[A(i, n)] < median)
                swap(nums, A(i, n), A(k--, n));
              else
                ++i;
          }

          private int A(int i, int n) {
            return (1 + 2 * i) % (n | 1);
          }

          // Same as 215. Kth Largest Element in an Array
          private int findKthLargest(int[] nums, int k) {
            return quickSelect(nums, 0, nums.length - 1, k);
          }

          private int quickSelect(int[] nums, int l, int r, int k) {
            final int pivot = nums[r];

            int nextSwapped = l;
            for (int i = l; i < r; ++i)
              // 边界自测  令 nums[i] 恰好等于 pivot，仍会进入这一分支。若改变比较符号，最小反例是什么？
              if (nums[i] >= pivot)
                swap(nums, nextSwapped++, i);
            swap(nums, nextSwapped, r);

            final int count = nextSwapped - l + 1; // the number of `nums` >= pivot
            if (count == k)
              return nums[nextSwapped];
            if (count > k)
              return quickSelect(nums, l, nextSwapped - 1, k);
            return quickSelect(nums, nextSwapped + 1, r, k - count);
          }

          private void swap(int[] nums, int i, int j) {
            final int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(324, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":324,\"name\":\"wiggleSort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,1,1,6,4]],\"expected\":[1,6,1,5,1,4]},{\"inputs\":[[1,3,2,2,3,1]],\"expected\":[2,3,1,3,1,2]}]}";
}
