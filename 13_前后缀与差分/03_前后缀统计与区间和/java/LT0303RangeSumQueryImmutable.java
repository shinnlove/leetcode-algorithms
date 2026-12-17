package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 303 · 区域和检索 - 数组不可变 / Range Sum Query - Immutable · Easy
 * 配套笔记  ../LT_0303_前后缀与差分_区域和检索_-_数组不可变.md
 * 静态一维区间和，用两个前缀相减。
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #279
 * https://leetcode.cn/problems/range-sum-query-immutable/
 * 前缀和、线段树、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0303.Range%20Sum%20Query%20-%20Immutable/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-immutable.md
 */
public class LT0303RangeSumQueryImmutable {
    /**
     * 解法 1 · 前缀和
     * 数组不变而区间求和多次。每次现场累加 $[left,right]$ 为 $O(n)$，询问一多则总代价过高。 前缀和把任意区间和写成两点差： $s[i]$ 表示前 $i$ 个元素之和，则 $sum(left,right)=s[right+1]-s[left]$。构造时一次扫描即可，此后每次询问 $O(1)$。数组只读，无需支持修改。 我们创建一个长度为 $n + 1$ 的前缀和数组 $s$，其中 $s[i]$ 表示前 $i$ 个元素的前缀和，即 $s[i] = \sum_{j=0}^{i-1} nums[j]$，那么索引 $[left, right]$ 之间的元素的和就可以表示为 $s[right + 1] - s[left]$。
     * 初始化前缀和数组 s 的时间复杂度为 O(n)，查询的时间复杂度为 O(1)。空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0303.Range%20Sum%20Query%20-%20Immutable/README.md
     */
    public static class Method1 {
        public static class NumArray {
            private int[] s;

            public NumArray(int[] nums) {
                int n = nums.length;
                s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
            }

            public int sumRange(int left, int right) {
                return s[right + 1] - s[left];
            }
        }
    }

    /**
     * 解法 2 · 线段树
     * A segment tree is a binary tree where each node stores the sum of a range of elements. The root contains the sum of the entire array, and each leaf contains a single element. While this is overkill for an immutable array (prefix sums are simpler and faster), segment trees become essential when updates are needed. For this immutable version, queries still run in logarithmic time.
     * 时间: O(log n) for each sumRange() query, O(n) for building the Segment Tree. 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-immutable.md
     */
    public static class Method2 {
        public static class SegmentTree {
            private int[] tree;
            private int n;

            public SegmentTree(int[] nums) {
                n = nums.length;
                tree = new int[2 * n];
                for (int i = 0; i < n; i++) {
                    tree[n + i] = nums[i];
                }
                for (int i = n - 1; i > 0; i--) {
                    tree[i] = tree[2 * i] + tree[2 * i + 1];
                }
            }

            public int query(int left, int right) {
                int sum = 0;
                // 1. 样例 1 中，观察本行执行后 left 的变化（节选）  6 → 8 → 6。
                left += n;
                right += n + 1;
                // 2. 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (left < right) {
                    if (left % 2 == 1) sum += tree[left++];
                    if (right % 2 == 1) sum += tree[--right];
                    left /= 2;
                    right /= 2;
                }
                return sum;
            }
        }

        public static class NumArray {
            private SegmentTree segTree;

            public NumArray(int[] nums) {
                segTree = new SegmentTree(nums);
            }

            public int sumRange(int left, int right) {
                return segTree.query(left, right);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest approach is to iterate through the array from `left` to `right` and add up all the elements. This works correctly but is inefficient when we need to answer many queries, since each query requires scanning through the entire range.
     * 时间: O(n) for each sumRange() query. 空间: O(1) since we only make a reference to the input array.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-immutable.md
     */
    public static class Method3 {
        public static class NumArray {
            private final int[] nums;

            public NumArray(int[] nums) {
                this.nums = nums;
            }

            public int sumRange(int left, int right) {
                int res = 0;
                for (int i = left; i <= right; i++) {
                    // 本轮对 res 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += nums[i];
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(303, new Class<?>[]{Method1.NumArray.class, Method2.NumArray.class, Method3.NumArray.class}, CASES);
    }

    private static final String CASES = "{\"id\":303,\"name\":\"NumArray\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"NumArray\",\"sumRange\",\"sumRange\",\"sumRange\"],[[[-2,0,3,-5,2,-1]],[0,2],[2,5],[0,5]]],\"expected\":[null,1,-1,-3]}]}";
}
