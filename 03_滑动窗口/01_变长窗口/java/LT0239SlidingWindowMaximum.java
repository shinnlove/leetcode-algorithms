package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 239 · 滑动窗口最大值 / Sliding Window Maximum · Hard
 * 配套笔记  ../LT_0239_滑动窗口_滑动窗口最大值.md
 * 窗口向右移动时删除过期下标，队尾淘汰不可能再成为最大值的元素。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,-1,-3,5,3,6,7],3] → [3,3,5,5,6,7]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #79
 * https://leetcode.cn/problems/sliding-window-maximum/
 * 优先队列（大根堆）、单调队列、线段树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0239.Sliding%20Window%20Maximum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-maximum.md
 */
public class LT0239SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        return new Method1.Solution().maxSlidingWindow(nums, k);
    }

    public int[] maxSlidingWindowV2(int[] nums, int k) {
        return new Method2.Solution().maxSlidingWindow(nums, k);
    }

    public int[] maxSlidingWindowV3(int[] nums, int k) {
        return new Method3.Solution().maxSlidingWindow(nums, k);
    }

    /**
     * 解法 1 · 优先队列（大根堆）
     * 每个窗口内再扫一遍求最大，总时间为 $O(nk)$。大根堆可在对数时间内给出当前最大，过期下标在堆顶时再弹出。 先放入前 $k-1$ 个，随后每纳入一个新元素并清理过期堆顶，堆顶即为该窗口最大值。 我们可以使用优先队列（大根堆）来维护滑动窗口中的最大值。 先将前 $k-1$ 个元素加入优先队列，接下来从第 $k$ 个元素开始，将新元素加入优先队列，同时判断堆顶元素是否滑出窗口，如果滑出窗口则将堆顶元素弹出。然后我们将堆顶元素加入结果数组。
     * 最坏时间 O(n log n)，辅助空间 O(n)。仅删除过期堆顶，严格递增时较小的过期元素会留在堆中。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0239.Sliding%20Window%20Maximum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxSlidingWindow(int[] nums, int k) {
                // 每个窗口内再扫一遍求最大，总时间为 O(nk)。大根堆可在对数时间内给出当前最大，过期下标在堆顶时再弹出。 先放入前 k-1 个，随后每纳入一个新元素并清理过期堆顶，堆顶即为该窗口最大值。
                PriorityQueue<int[]> q
                    = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : b[0] - a[0]);
                int n = nums.length;
                for (int i = 0; i < k - 1; ++i) {
                    q.offer(new int[] {nums[i], i});
                }
                int[] ans = new int[n - k + 1];
                for (int i = k - 1, j = 0; i < n; ++i) {
                    q.offer(new int[] {nums[i], i});
                    while (q.peek()[1] <= i - k) {
                        q.poll();
                    }
                    ans[j++] = q.peek()[0];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 单调队列
     * 堆中会残留过期元素，最坏仍带对数。窗口最大值只关心队头到队尾递减的候选。 单调队列存下标：队头滑出则弹出，队尾不大于当前值则弹出，队头即为窗口最大，线性完成。 求滑动窗口的最大值，一种常见的方法是使用单调队列。 我们可以维护一个从队头到队尾单调递减的队列 $q$，队列中存储的是元素的下标。遍历数组 $nums$，对于当前元素 $nums[i]$，我们首先判断队头元素是否滑出窗口，如果滑出窗口则将队头元素弹出。然后我们将当前元素 $nums[i]$ 从队尾开始依次与队尾元素比较，如果队尾元素小于等于当前元素，则将队尾元素弹出，直到队尾元素大于当前元素或者队列为空。然后将当前元素的下标加入队列。此时队列的队头元素即为当前滑动窗口的最大值，注意，我们将队头元素加入结果数组的时机是当下标 $i$ 大于等于 $k-1$ 时。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0239.Sliding%20Window%20Maximum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] maxSlidingWindow(int[] nums, int k) {
                // 堆中会残留过期元素，最坏仍带对数。窗口最大值只关心队头到队尾递减的候选。 单调队列存下标：队头滑出则弹出，队尾不大于当前值则弹出，队头即为窗口最大，线性完成。
                int n = nums.length;
                int[] ans = new int[n - k + 1];
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (!q.isEmpty() && i - q.peekFirst() >= k) {
                        q.pollFirst();
                    }
                    while (!q.isEmpty() && nums[q.peekLast()] <= nums[i]) {
                        q.pollLast();
                    }
                    q.offerLast(i);
                    if (i >= k - 1) {
                        ans[i - k + 1] = nums[q.peekFirst()];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 线段树
     * The brute-force solution recomputes the maximum for every window by scanning all `k` elements each time, which is slow. A Segment Tree helps us answer “what is the maximum in this range?” much faster after some preprocessing. Think of the segment tree as a special structure built on top of the array where: - Each node stores the maximum of a segment (range) of the array. - The root stores the maximum of the whole array. - I…
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-maximum.md
     */
    public static class Method3 {
        public static class SegmentTree {
            int n;
            int[] tree;

            SegmentTree(int N, int[] A) {
                this.n = N;
                while (Integer.bitCount(n) != 1) {
                    n++;
                }
                build(N, A);
            }

            void build(int N, int[] A) {
                tree = new int[2 * n];
                Arrays.fill(tree, Integer.MIN_VALUE);
                for (int i = 0; i < N; i++) {
                    tree[n + i] = A[i];
                }
                for (int i = n - 1; i > 0; --i) {
                    tree[i] = Math.max(tree[i << 1], tree[i << 1 | 1]);
                }
            }

            int query(int l, int r) {
                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MIN_VALUE;
                for (l += n, r += n + 1; l < r; l >>= 1, r >>= 1) {
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    if ((l & 1) == 1) res = Math.max(res, tree[l++]);
                    if ((r & 1) == 1) res = Math.max(res, tree[--r]);
                }
                return res;
            }
        }

        public static class Solution {
            public int[] maxSlidingWindow(int[] nums, int k) {
                int n = nums.length;
                SegmentTree segTree = new SegmentTree(n, nums);
                int[] output = new int[n - k + 1];
                for (int i = 0; i <= n - k; i++) {
                    output[i] = segTree.query(i, i + k - 1);
                }
                return output;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(239, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":239,\"name\":\"maxSlidingWindow\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,-1,-3,5,3,6,7],3],\"expected\":[3,3,5,5,6,7]},{\"inputs\":[[1],1],\"expected\":[1]},{\"inputs\":[[5,-5,-5],1],\"expected\":[5,-5,-5]},{\"inputs\":[[-5,-1,3],3],\"expected\":[3]},{\"inputs\":[[5,-3,2],2],\"expected\":[5,2]},{\"inputs\":[[0,0,-1,-5],1],\"expected\":[0,0,-1,-5]},{\"inputs\":[[3,-3,3,4,-1],2],\"expected\":[3,3,4,4]},{\"inputs\":[[5,-5,1,4,-3,1],1],\"expected\":[5,-5,1,4,-3,1]},{\"inputs\":[[4,-1,-3,-3,0],3],\"expected\":[4,-1,0]},{\"inputs\":[[-1],1],\"expected\":[-1]},{\"inputs\":[[5,-5,5,1,3,4],1],\"expected\":[5,-5,5,1,3,4]},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0],7],\"expected\":[5,5,5]},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5],3],\"expected\":[5,2,2,2,1,1,5]},{\"inputs\":[[2,-4,1,0,-4,-4,3],3],\"expected\":[2,1,1,0,3]},{\"inputs\":[[3,-5,-2,3,-4,0,2],6],\"expected\":[3,3]},{\"inputs\":[[3,3,5,2,2,-5,-2],6],\"expected\":[5,5]},{\"inputs\":[[-3,5],2],\"expected\":[5]},{\"inputs\":[[5,1,-2,5,-1,-1],2],\"expected\":[5,1,5,5,-1]},{\"inputs\":[[1,5,5,2,-4,1,-3],6],\"expected\":[5,5]},{\"inputs\":[[1,4,5,5],3],\"expected\":[5,5]},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1],2],\"expected\":[4,4,4,4,2,2,1,-1]},{\"inputs\":[[1,3,4,4,-1,2],5],\"expected\":[4,4]},{\"inputs\":[[4,0,0,3],1],\"expected\":[4,0,0,3]},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3],8],\"expected\":[3,3]},{\"inputs\":[[-2,4,3,-2,1,4],5],\"expected\":[4,4]},{\"inputs\":[[1,0,-3,-4,1,-5,2],1],\"expected\":[1,0,-3,-4,1,-5,2]},{\"inputs\":[[3,-4,5,-5,5],4],\"expected\":[5,5]},{\"inputs\":[[-1,-4,-4,-5,3],5],\"expected\":[3]},{\"inputs\":[[-3,1,1,0],3],\"expected\":[1,1]},{\"inputs\":[[4,0],1],\"expected\":[4,0]},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3],8],\"expected\":[4,4]},{\"inputs\":[[-3,5,-5,-5,-4,5],3],\"expected\":[5,5,-4,5]},{\"inputs\":[[-4,2,1,-2,4],1],\"expected\":[-4,2,1,-2,4]},{\"inputs\":[[1,1,0,3,3,4,-5],6],\"expected\":[4,4]}]}";
}
