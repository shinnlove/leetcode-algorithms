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
 * LeetCode 84 · 柱状图中最大的矩形 / Largest Rectangle in Histogram · Hard
 * 配套笔记  ../LT_0084_栈与队列_柱状图中最大的矩形.md
 * 单调栈确定每根柱子能扩展的范围。
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,5,6,2,3]] → 10
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #88
 * https://leetcode.cn/problems/largest-rectangle-in-histogram/
 * 单调栈、分治 (线段树)、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0084.Largest%20Rectangle%20in%20Histogram/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-rectangle-in-histogram.md
 */
public class LT0084LargestRectangleInHistogram {
    public int largestRectangleArea(int[] heights) {
        return new Method1.Solution().largestRectangleArea(heights);
    }

    public int largestRectangleAreaV2(int[] heights) {
        return new Method2.Solution().largestRectangleArea(heights);
    }

    public int largestRectangleAreaV3(int[] heights) {
        return new Method3.Solution().largestRectangleArea(heights);
    }

    /**
     * 解法 1 · 单调栈
     * 若枚举左右边界 $[l, r]$，高度取区间最小值，面积为 $(r - l + 1) × min$，时间复杂度为 $O(n^2)$。 $n ≤ 10^5$，无法通过。 可以改换枚举对象：以第 $i$ 根柱作为矩形的最矮柱，宽度就是它向左右延伸到第一根更矮柱之间的距离。求每个位置「左右两侧最近的更小值」，适合用单调栈：栈中下标对应的高度单调递增，遇到更矮的柱便弹出，同时得到被弹柱的右边界，栈顶即为左边界。每根柱入栈、出栈各一次，线性即可扫完。 我们可以枚举每根柱子的高度 $h$ 作为矩形的高度，利用单调栈，向左右两边找第一个高度小于 $h$ 的下标 $left_i$, $right_i$。那么此时矩形面积为 $h × (right_i-left_i-1)$，求最大值即可。 单调栈常见模型：找出每个数左/右边离它最近的且比它大/小的数。模板：
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 heights 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0084.Largest%20Rectangle%20in%20Histogram/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestRectangleArea(int[] heights) {
                // 若枚举左右边界 [l, r]，高度取区间最小值，面积为 (r - l + 1) \times \min，时间复杂度为 O(n^2)。 n \le 10^5，无法通过。 可以改换枚举对象：以第 i 根柱作为矩形的最矮柱，宽度就是它向左右延伸到第一根更矮柱之间的距离。求每个位置「左右两侧最近的更小值」，适合用单调栈：栈中下标对应的高度单调递增，遇到更矮的柱便弹出，同时得到被弹柱的右边界，栈顶即为左边界。每根柱入栈、出栈各一次，线性即可扫完。
                int res = 0, n = heights.length;
                Deque<Integer> stk = new ArrayDeque<>();
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(right, n);
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && heights[stk.peek()] >= heights[i]) {
                        right[stk.pop()] = i;
                    }
                    left[i] = stk.isEmpty() ? -1 : stk.peek();
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1] → [2,1] → [3,2,1]。
                    stk.push(i);
                }
                for (int i = 0; i < n; ++i) {
                    res = Math.max(res, heights[i] * (right[i] - left[i] - 1));
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 分治 (线段树)
     * A large rectangle in the histogram must have some bar as its shortest bar. If we know the index of the minimum height bar in any range, then: - The largest rectangle that uses that bar as the limiting height spans the entire range. - Anything larger must lie entirely on the left or entirely on the right of that bar. So we can solve the problem with a divide and conquer idea: 1. In a given range `[L, R]`, find the index of t…
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-rectangle-in-histogram.md
     */
    public static class Method2 {
        public static class MinIdx_Segtree {
            int n;
            final int INF = (int) 1e9;
            int[] A, tree;

            public MinIdx_Segtree(int N, int[] heights) {
                this.n = N;
                this.A = heights;
                while (Integer.bitCount(n) != 1) {
                    // 样例 1 中，观察本行执行后 A 的变化（节选）  [2,1,5,6,2,3,0] → [2,1,5,6,2,3,1000000000,0]。
                    A = java.util.Arrays.copyOf(A, n + 1);
                    A[n] = INF;
                    n++;
                }
                tree = new int[2 * n];
                build();
            }

            public void build() {
                for (int i = 0; i < n; i++) {
                    tree[n + i] = i;
                }
                for (int j = n - 1; j >= 1; j--) {
                    int a = tree[j << 1];
                    int b = tree[(j << 1) + 1];
                    if (A[a] <= A[b]) {
                        tree[j] = a;
                    } else {
                        tree[j] = b;
                    }
                }
            }

            public void update(int i, int val) {
                A[i] = val;
                for (int j = (n + i) >> 1; j >= 1; j >>= 1) {
                    int a = tree[j << 1];
                    int b = tree[(j << 1) + 1];
                    if (A[a] <= A[b]) {
                        tree[j] = a;
                    } else {
                        tree[j] = b;
                    }
                }
            }

            public int query(int ql, int qh) {
                return query(1, 0, n - 1, ql, qh);
            }

            public int query(int node, int l, int h, int ql, int qh) {
                if (ql > h || qh < l) return INF;
                if (l >= ql && h <= qh) return tree[node];
                int a = query(node << 1, l, (l + h) >> 1, ql, qh);
                int b = query((node << 1) + 1, ((l + h) >> 1) + 1, h, ql, qh);
                if (a == INF) return b;
                if (b == INF) return a;
                return A[a] <= A[b] ? a : b;
            }
        }

        public static class Solution {
            public int getMaxArea(int[] heights, int l, int r, MinIdx_Segtree st) {
                if (l > r) return 0;
                if (l == r) return heights[l];

                int minIdx = st.query(l, r);
                return Math.max(Math.max(getMaxArea(heights, l, minIdx - 1, st),
                                        getMaxArea(heights, minIdx + 1, r, st)),
                                (r - l + 1) * heights[minIdx]);
            }

            public int largestRectangleArea(int[] heights) {
                int n = heights.length;
                MinIdx_Segtree st = new MinIdx_Segtree(n, heights);
                return getMaxArea(heights, 0, n - 1, st);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * For every bar, we try to treat it as the shortest bar in the rectangle. To find how wide this rectangle can extend, we look left and right until we hit a bar shorter than the current one. The width between these two boundaries gives the largest rectangle where this bar is the limiting height. We repeat this for every bar and keep track of the maximum rectangle found.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-rectangle-in-histogram.md
     */
    public static class Method3 {
        public static class Solution {
            public int largestRectangleArea(int[] heights) {
                int n = heights.length;
                int maxArea = 0;

                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 height 的变化（节选）  2 → 1 → 5 → 6。
                    int height = heights[i];

                    int rightMost = i + 1;
                    while (rightMost < n && heights[rightMost] >= height) {
                        rightMost++;
                    }

                    int leftMost = i;
                    while (leftMost >= 0 && heights[leftMost] >= height) {
                        leftMost--;
                    }

                    rightMost--;
                    leftMost++;
                    maxArea = Math.max(maxArea, height * (rightMost - leftMost + 1));
                }
                return maxArea;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(84, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":84,\"name\":\"largestRectangleArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,5,6,2,3]],\"expected\":10},{\"inputs\":[[2,4]],\"expected\":4},{\"inputs\":[[6,9,3]],\"expected\":12},{\"inputs\":[[8,6,3]],\"expected\":12},{\"inputs\":[[5,8,5]],\"expected\":15},{\"inputs\":[[3,3,3,8]],\"expected\":12},{\"inputs\":[[2,5,5,5,8]],\"expected\":20},{\"inputs\":[[2,8,4,8,9,9]],\"expected\":24},{\"inputs\":[[5,7,5,4,4]],\"expected\":20},{\"inputs\":[[5]],\"expected\":5},{\"inputs\":[[3,0,4,6,1,7]],\"expected\":8},{\"inputs\":[[6,7,9,0,5,1,1,4,9]],\"expected\":18},{\"inputs\":[[8,8,3,2,2,0,7,6,9]],\"expected\":18},{\"inputs\":[[2,7,0,1,5,9,6]],\"expected\":15},{\"inputs\":[[4,5,7,9,4,1,3]],\"expected\":20},{\"inputs\":[[4,7,1,6,2,9,2]],\"expected\":9},{\"inputs\":[[2,0]],\"expected\":2},{\"inputs\":[[8,6,8,7,0,7]],\"expected\":24},{\"inputs\":[[8,1,6,0,8,9,8]],\"expected\":24},{\"inputs\":[[2,4,0,7]],\"expected\":7},{\"inputs\":[[9,7,3,2,4,5,4,5,8]],\"expected\":20},{\"inputs\":[[6,9,3,9,9,6]],\"expected\":18},{\"inputs\":[[8,5,8,1]],\"expected\":15},{\"inputs\":[[4,7,4,4,4,7,3,7,5]],\"expected\":27},{\"inputs\":[[6,6,7,6,3,8]],\"expected\":24},{\"inputs\":[[9,2,1,2,9,0,7]],\"expected\":9},{\"inputs\":[[7,9,3,0,3]],\"expected\":14},{\"inputs\":[[1,8,1,5,7]],\"expected\":10},{\"inputs\":[[4,7,2,5]],\"expected\":8},{\"inputs\":[[4,8]],\"expected\":8},{\"inputs\":[[5,2,5,6,3,7,6,0,5]],\"expected\":15},{\"inputs\":[[9,5,1,2,2,6]],\"expected\":10},{\"inputs\":[[4,8,6,9,7]],\"expected\":24},{\"inputs\":[[7,9,1,0,1,8,4]],\"expected\":14}]}";
}
