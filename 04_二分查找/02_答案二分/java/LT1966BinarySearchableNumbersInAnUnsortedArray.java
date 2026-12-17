package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
import java.util.Deque;
import java.util.LinkedList;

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
 * LeetCode 1966 · 未排序数组中的可被二分查找的数 / Binary Searchable Numbers in an Unsorted Array · Medium
 * 配套笔记  ../LT_1966_二分查找_未排序数组中的可被二分查找的数.md
 * 手算样例 1（参数列表 → 参考结果）  [[7]] → 1
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1740
 * https://leetcode.cn/problems/binary-searchable-numbers-in-an-unsorted-array/
 * 维护前缀最大值和后缀最小值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1966.Binary%20Searchable%20Numbers%20in%20an%20Unsorted%20Array/README.md
 */
public class LT1966BinarySearchableNumbersInAnUnsortedArray {
    public int binarySearchableNumbers(int[] nums) {
        return new Method1.Solution().binarySearchableNumbers(nums);
    }

    /**
     * 解法 1 · 维护前缀最大值和后缀最小值
     * 二分每次丢弃中点一侧。一个值能被搜到，必须大于左侧所有值且小于右侧所有值，否则错误的一半可能被丢掉。 从左维护前缀最大，从右维护后缀最小，两遍标记不满足者，最后统计仍合法的个数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1966.Binary%20Searchable%20Numbers%20in%20an%20Unsorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int binarySearchableNumbers(int[] nums) {
                int n = nums.length;
                int[] ok = new int[n];
                Arrays.fill(ok, 1);
                int mx = -1000000, mi = 1000000;
                for (int i = 0; i < n; ++i) {
                    if (nums[i] < mx) {
                        ok[i] = 0;
                    }
                    // 1. mx 是滚动维护的历史最大值。新候选 nums[i] 不能改进时保留原值。
                    mx = Math.max(mx, nums[i]);
                }
                int ans = 0;
                for (int i = n - 1; i >= 0; --i) {
                    if (nums[i] > mi) {
                        ok[i] = 0;
                    }
                    // 2. mi 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
                    mi = Math.min(mi, nums[i]);
                    ans += ok[i];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 二分查找
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1966.%20Binary%20Searchable%20Numbers%20in%20an%20Unsorted%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int binarySearchableNumbers(int[] nums) {
            final int n = nums.length;
            int ans = 0;
            // prefixMaxs[i] := Math.max(nums[0..i))
            int[] prefixMaxs = new int[n];
            // suffixMins[i] := Math.min(nums[i + 1..n))
            int[] suffixMins = new int[n];

            // Fill in `prefixMaxs`.
            prefixMaxs[0] = Integer.MIN_VALUE;
            for (int i = 1; i < n; ++i)
              prefixMaxs[i] = Math.max(prefixMaxs[i - 1], nums[i - 1]);

            // Fill in `suffixMins`.
            suffixMins[n - 1] = Integer.MAX_VALUE;
            for (int i = n - 2; i >= 0; --i)
              suffixMins[i] = Math.min(suffixMins[i + 1], nums[i + 1]);

            for (int i = 0; i < n; ++i)
              if (prefixMaxs[i] < nums[i] && nums[i] < suffixMins[i])
                ++ans;

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、单调栈
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1966.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Using monotonic stack:
         * 1. we only add the ones that are greater than those already on the stack onto the stack.
         * 2. if the existing ones on the stack are greater than the current one,
         * pop them off because they won't be found based on binary search, as a smaller element is on their right side.
         */
        public int binarySearchableNumbers(int[] nums) {
            Deque<Integer> stack = new LinkedList<>();
            // 1. 给 maxLeft 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int maxLeft = Integer.MIN_VALUE;
            for (int num : nums) {
                while (!stack.isEmpty() && stack.peekLast() > num) {
                    stack.pollLast();
                }
                if (num >= maxLeft) {
                    stack.addLast(num);
                }
                // 2. maxLeft 是滚动维护的历史最大值。新候选 num 不能改进时保留原值。
                maxLeft = Math.max(maxLeft, num);
            }
            return stack.size();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1966, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1966,\"name\":\"binarySearchableNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7]],\"expected\":1},{\"inputs\":[[-1,5,2]],\"expected\":1}]}";
}
