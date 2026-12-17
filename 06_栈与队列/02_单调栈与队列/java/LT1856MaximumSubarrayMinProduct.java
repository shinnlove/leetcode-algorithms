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
 * LeetCode 1856 · 子数组最小乘积的最大值 / Maximum Subarray Min-Product · Medium
 * 配套笔记  ../LT_1856_栈与队列_子数组最小乘积的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2]] → 14
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1351
 * https://leetcode.cn/problems/maximum-subarray-min-product/
 * 单调栈 + 前缀和、分治 (线段树)、Monotonic 栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1856.Maximum%20Subarray%20Min-Product/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray-min-product.md
 */
public class LT1856MaximumSubarrayMinProduct {
    public int maxSumMinProduct(int[] nums) {
        return new Method1.Solution().maxSumMinProduct(nums);
    }

    public int maxSumMinProductV2(int[] nums) {
        return new Method2.Solution().maxSumMinProduct(nums);
    }

    public int maxSumMinProductV3(int[] nums) {
        return new Method3.Solution().maxSumMinProduct(nums);
    }

    /**
     * 解法 1 · 单调栈 + 前缀和
     * 子数组的最小乘积是其最小值乘以区间和，求全局最大。枚举区间为 $O(n^2)$， $n≤ 10^5$ 无法通过。 每个位置作为最小值时，贡献区间是它向左到第一个更小元素、向右到第一个不更大的元素。单调栈求出左右边界，前缀和在 $O(1)$ 内得到区间和，枚举每个最小值取最大乘积。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1856.Maximum%20Subarray%20Min-Product/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSumMinProduct(int[] nums) {
                int n = nums.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, -1);
                Arrays.fill(right, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1,0] → [2,1,0] → [3,0]。
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && nums[stk.peek()] > nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        right[i] = stk.peek();
                    }
                    stk.push(i);
                }
                long[] s = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                long ans = 0;
                for (int i = 0; i < n; ++i) {
                    ans = Math.max(ans, nums[i] * (s[right[i]] - s[left[i] + 1]));
                }
                final int mod = (int) 1e9 + 7;
                return (int) (ans % mod);
            }
        }
    }

    /**
     * 解法 2 · 分治 (线段树)
     * The brute force divide and conquer spends O(n) time finding the minimum in each range, leading to O(n^2) worst case. We can optimize this using a segment tree that answers range minimum queries in O(log n). Combined with a prefix sum array for O(1) range sum queries, this reduces the overall complexity significantly.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray-min-product.md
     */
    public static class Method2 {
        public static class SegmentTree {
            private int n;
            private long[][] tree;

            public SegmentTree(int n, int[] nums) {
                this.n = n;
                while ((this.n & (this.n - 1)) != 0) {
                    this.n++;
                }
                build(n, nums);
            }

            private void build(int n, int[] nums) {
                tree = new long[2 * this.n][2];
                Arrays.fill(tree, new long[]{-1, Long.MAX_VALUE});
                for (int i = 0; i < n; i++) {
                    tree[this.n + i] = new long[]{i, nums[i]};
                }
                for (int i = this.n - 1; i > 0; i--) {
                    tree[i] = merge(tree[i << 1], tree[i << 1 | 1]);
                }
            }

            private long[] merge(long[] a, long[] b) {
                return a[1] < b[1] ? a : b;
            }

            public int query(int l, int r) {
                long[] res = new long[]{-1, Long.MAX_VALUE};
                // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  4 → 5 → 5 → 6。
                l += this.n;
                r += this.n + 1;
                // 2. 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (l < r) {
                    if ((l & 1) == 1) res = merge(res, tree[l++]);
                    if ((r & 1) == 1) res = merge(res, tree[--r]);
                    l >>= 1;
                    r >>= 1;
                }
                return (int) res[0];
            }
        }

        public static class Solution {
            public int maxSumMinProduct(int[] nums) {
                int MOD = 1_000_000_007;
                SegmentTree segTree = new SegmentTree(nums.length, nums);
                long[] prefixSum = new long[nums.length + 1];
                for (int i = 0; i < nums.length; i++) {
                    prefixSum[i + 1] = prefixSum[i] + nums[i];
                }

                return (int) (rec(0, nums.length - 1, nums, prefixSum, segTree) % MOD);
            }

            private long rec(int l, int r, int[] nums, long[] prefixSum, SegmentTree segTree) {
                if (l > r) return 0;
                int minIdx = segTree.query(l, r);
                long totalSum = prefixSum[r + 1] - prefixSum[l];
                long cur = totalSum * nums[minIdx];
                long left = rec(l, minIdx - 1, nums, prefixSum, segTree);
                long right = rec(minIdx + 1, r, nums, prefixSum, segTree);
                return Math.max(cur, Math.max(left, right));
            }
        }
    }

    /**
     * 解法 3 · Monotonic 栈
     * For each element, we want to find the maximum subarray where that element is the minimum. This means finding the nearest smaller elements on both sides. A monotonic stack efficiently computes these boundaries in linear time. With prefix sums for fast range sums, we can evaluate each element's contribution and find the global maximum.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray-min-product.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxSumMinProduct(int[] nums) {
                int n = nums.length;
                long[] prefixSum = new long[n + 1];
                for (int i = 0; i < n; i++) {
                    prefixSum[i + 1] = prefixSum[i] + nums[i];
                }

                int[] prevMin = new int[n];
                int[] nxtMin = new int[n];
                Arrays.fill(prevMin, -1);
                Arrays.fill(nxtMin, n);

                Stack<Integer> stack = new Stack<>();
                for (int i = 0; i < n; i++) {
                    while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                        stack.pop();
                    }
                    if (!stack.isEmpty()) {
                        prevMin[i] = stack.peek();
                    }
                    // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,3]。
                    stack.push(i);
                }

                stack.clear();
                for (int i = n - 1; i >= 0; i--) {
                    while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                        stack.pop();
                    }
                    if (!stack.isEmpty()) {
                        nxtMin[i] = stack.peek();
                    }
                    stack.push(i);
                }

                long res = 0;
                int MOD = 1_000_000_007;
                for (int i = 0; i < n; i++) {
                    int l = prevMin[i] + 1, r = nxtMin[i] - 1;
                    long totalSum = prefixSum[r + 1] - prefixSum[l];
                    // 2. res 是滚动维护的历史最大值。新候选 nums[i] * totalSum 不能改进时保留原值。
                    res = Math.max(res, nums[i] * totalSum);
                }

                return (int)(res % MOD);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1856, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1856,\"name\":\"maxSumMinProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2]],\"expected\":14},{\"inputs\":[[2,3,3,1,2]],\"expected\":18},{\"inputs\":[[3,1,5,6,4,2]],\"expected\":60}]}";
}
