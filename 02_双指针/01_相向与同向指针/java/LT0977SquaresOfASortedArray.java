package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 977 · 有序数组的平方 / Squares of a Sorted Array · Easy
 * 配套笔记  ../LT_0977_双指针_有序数组的平方.md
 * 平方最大值只会来自两个端点。
 * 手算样例 1（参数列表 → 参考结果）  [[-4,-1,0,3,10]] → [0,1,9,16,100]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #259
 * https://leetcode.cn/problems/squares-of-a-sorted-array/
 * 双指针、排序、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0977.Squares%20of%20a%20Sorted%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/squares-of-a-sorted-array.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/977.%20Squares%20of%20a%20Sorted%20Array
 */
public class LT0977SquaresOfASortedArray {
    public int[] sortedSquares(int[] nums) {
        return new Method1.Solution().sortedSquares(nums);
    }

    public int[] sortedSquaresV2(int[] nums) {
        return new Method2.Solution().sortedSquares(nums);
    }

    public int[] sortedSquaresV3(int[] nums) {
        return new Method3.Solution().sortedSquares(nums);
    }

    /**
     * 解法 1 · 双指针
     * 有序数组含负数，平方后应重新有序。逐个平方再排序为 $O(n log n)$。平方后两端较大、中间较小，左右指针取平方较大者从后往前填（或先写入再反转），线性完成。 由于数组 $nums$ 已经按照非递减顺序排好序，所以数组中负数的平方值是递减的，正数的平方值是递增的。我们可以使用双指针，分别指向数组的两端，每次比较两个指针指向的元素的平方值，将较大的平方值放入结果数组的末尾。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0977.Squares%20of%20a%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sortedSquares(int[] nums) {
                int n = nums.length;
                int[] ans = new int[n];
                for (int i = 0, j = n - 1, k = n - 1; i <= j; --k) {
                    int a = nums[i] * nums[i];
                    int b = nums[j] * nums[j];
                    // 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a > b) {
                        ans[k] = a;
                        ++i;
                    } else {
                        ans[k] = b;
                        --j;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * The straightforward approach is to square each element first and then sort the result. While the original array is sorted, squaring can change the order since negative numbers become positive. For example, `[-4, -1, 0, 3]` becomes `[16, 1, 0, 9]` after squaring, which needs to be sorted to `[0, 1, 9, 16]`.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/squares-of-a-sorted-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] sortedSquares(int[] nums) {
                for (int i = 0; i < nums.length; i++) {
                    nums[i] *= nums[i];
                }
                // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                return nums;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/977.%20Squares%20of%20a%20Sorted%20Array
     */
    public static class Method3 {
        public static class Solution {
          public int[] sortedSquares(int[] nums) {
            final int n = nums.length;
            int[] ans = new int[n];
            int i = n - 1;

            for (int l = 0, r = n - 1; l <= r;)
              if (Math.abs(nums[l]) > Math.abs(nums[r]))
                ans[i--] = nums[l] * nums[l++];
              else
                ans[i--] = nums[r] * nums[r--];

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(977, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":977,\"name\":\"sortedSquares\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-4,-1,0,3,10]],\"expected\":[0,1,9,16,100]},{\"inputs\":[[-7,-3,2,3,11]],\"expected\":[4,9,9,49,121]},{\"inputs\":[[-5,-5,5]],\"expected\":[25,25,25]},{\"inputs\":[[-5,-1,3]],\"expected\":[1,9,25]},{\"inputs\":[[-3,2,5]],\"expected\":[4,9,25]},{\"inputs\":[[-5,-1,0,0]],\"expected\":[0,0,1,25]},{\"inputs\":[[-3,-1,3,3,4]],\"expected\":[1,9,9,9,16]},{\"inputs\":[[-5,-3,1,1,4,5]],\"expected\":[1,1,9,16,25,25]},{\"inputs\":[[-3,-3,-1,0,4]],\"expected\":[0,1,9,9,16]},{\"inputs\":[[-1]],\"expected\":[1]},{\"inputs\":[[-5,1,3,4,5,5]],\"expected\":[1,9,16,25,25,25]},{\"inputs\":[[-5,-4,-4,-3,0,0,4,5,5]],\"expected\":[0,0,9,16,16,16,25,25,25]},{\"inputs\":[[-4,-3,-2,-1,0,1,2,5,5]],\"expected\":[0,1,1,4,4,9,16,25,25]},{\"inputs\":[[-4,-4,-4,0,1,2,3]],\"expected\":[0,1,4,9,16,16,16]},{\"inputs\":[[-5,-4,-2,0,2,3,3]],\"expected\":[0,4,4,9,9,16,25]},{\"inputs\":[[-5,-2,2,2,3,3,5]],\"expected\":[4,4,4,9,9,25,25]},{\"inputs\":[[-3,5]],\"expected\":[9,25]},{\"inputs\":[[-2,-1,-1,1,5,5]],\"expected\":[1,1,1,4,25,25]},{\"inputs\":[[-4,-3,1,1,2,5,5]],\"expected\":[1,1,4,9,16,25,25]},{\"inputs\":[[1,4,5,5]],\"expected\":[1,16,25,25]},{\"inputs\":[[-4,-1,0,1,2,3,4,4,4]],\"expected\":[0,1,1,4,9,16,16,16,16]},{\"inputs\":[[-1,1,2,3,4,4]],\"expected\":[1,1,4,9,16,16]},{\"inputs\":[[0,0,3,4]],\"expected\":[0,0,9,16]},{\"inputs\":[[-4,-3,-3,-2,-1,-1,0,1,3]],\"expected\":[0,1,1,1,4,9,9,9,16]},{\"inputs\":[[-2,-2,1,3,4,4]],\"expected\":[1,4,4,9,16,16]},{\"inputs\":[[-5,-4,-3,0,1,1,2]],\"expected\":[0,1,1,4,9,16,25]},{\"inputs\":[[-5,-4,3,5,5]],\"expected\":[9,16,25,25,25]},{\"inputs\":[[-5,-4,-4,-1,3]],\"expected\":[1,9,16,16,25]},{\"inputs\":[[-3,0,1,1]],\"expected\":[0,1,1,9]},{\"inputs\":[[0,4]],\"expected\":[0,16]},{\"inputs\":[[-2,-1,0,0,3,4,4,4,4]],\"expected\":[0,0,1,4,9,16,16,16,16]},{\"inputs\":[[-5,-5,-4,-3,5,5]],\"expected\":[9,16,25,25,25,25]},{\"inputs\":[[-4,-2,1,2,4]],\"expected\":[1,4,4,16,16]},{\"inputs\":[[-5,0,1,1,3,3,4]],\"expected\":[0,1,1,9,9,16,25]}]}";
}
