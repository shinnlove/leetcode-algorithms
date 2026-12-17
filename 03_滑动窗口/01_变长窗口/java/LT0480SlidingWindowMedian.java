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
 * LeetCode 480 · 滑动窗口中位数 / Sliding Window Median · Hard
 * 配套笔记  ../LT_0480_滑动窗口_滑动窗口中位数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,-1,-3,5,3,6,7],3] → [1.0,-1.0,-1.0,3.0,5.0,6.0]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #524
 * https://leetcode.cn/problems/sliding-window-median/
 * 双优先队列（大小根堆） + 延迟删除、有序集合、枚举所有候选 (排序)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-median.md
 */
public class LT0480SlidingWindowMedian {
    public double[] medianSlidingWindow(int[] nums, int k) {
        return new Method1.Solution().medianSlidingWindow(nums, k);
    }

    public double[] medianSlidingWindowV2(int[] nums, int k) {
        return new Method2.Solution().medianSlidingWindow(nums, k);
    }

    public double[] medianSlidingWindowV3(int[] nums, int k) {
        return new Method3.Solution().medianSlidingWindow(nums, k);
    }

    /**
     * 解法 1 · 双优先队列（大小根堆） + 延迟删除
     * 滑动窗口中位数。每次排序窗口是 $O(nk log k)$。堆可以维护中位数，但堆不能任意删除离开窗口的元素。 对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小。 延迟删除把「任意删」变成堆顶弹出；有效大小用计数维护，堆顶始终是当前中位数的候选。 我们可以使用两个优先队列（大小根堆）维护当前窗口中的元素，其中一个优先队列存储当前窗口中较小的一半元素，另一个优先队列存储当前窗口中较大的一半元素。这样，当前窗口的中位数就是两个优先队列的堆顶元素的平均值或其中的一个。 我们设计一个类 $MedianFinder$，用于维护当前窗口中的元素。该类包含以下方法： - `add_num(num)`：将 $num$ 加入当前窗口中。 - `find_median()`：返回当前窗口中元素的中位数。 - `remove_num(num)`：将 $num$ 从当前窗口中移除。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
     */
    public static class Method1 {
        public static class MedianFinder {
            private PriorityQueue<Integer> small = new PriorityQueue<>(Comparator.reverseOrder());
            private PriorityQueue<Integer> large = new PriorityQueue<>();
            private Map<Integer, Integer> delayed = new HashMap<>();
            private int smallSize;
            private int largeSize;
            private int k;

            public MedianFinder(int k) {
                this.k = k;
            }

            public void addNum(int num) {
                // 滑动窗口中位数。每次排序窗口是 O(nk \log k)。堆可以维护中位数，但堆不能任意删除离开窗口的元素。 对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小。 延迟删除把「任意删」变成堆顶弹出；有效大小用计数维护，堆顶始终是当前中位数的候选。
                if (small.isEmpty() || num <= small.peek()) {
                    // 1. 样例 1 中，观察本行执行后 small 的变化（节选）  [1] → [1,-1] → [1,-1,-3]。
                    small.offer(num);
                    ++smallSize;
                } else {
                    large.offer(num);
                    ++largeSize;
                }
                rebalance();
            }

            public double findMedian() {
                return (k & 1) == 1 ? small.peek() : ((double) small.peek() + large.peek()) / 2;
            }

            public void removeNum(int num) {
                // 2. delayed 用 num 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                delayed.merge(num, 1, Integer::sum);
                if (num <= small.peek()) {
                    --smallSize;
                    if (num == small.peek()) {
                        prune(small);
                    }
                } else {
                    --largeSize;
                    if (num == large.peek()) {
                        prune(large);
                    }
                }
                rebalance();
            }

            private void prune(PriorityQueue<Integer> pq) {
                while (!pq.isEmpty() && delayed.containsKey(pq.peek())) {
                    if (delayed.merge(pq.peek(), -1, Integer::sum) == 0) {
                        delayed.remove(pq.peek());
                    }
                    pq.poll();
                }
            }

            private void rebalance() {
                if (smallSize > largeSize + 1) {
                    large.offer(small.poll());
                    --smallSize;
                    ++largeSize;
                    prune(small);
                } else if (smallSize < largeSize) {
                    small.offer(large.poll());
                    --largeSize;
                    ++smallSize;
                    prune(large);
                }
            }
        }

        public static class Solution {
            public double[] medianSlidingWindow(int[] nums, int k) {
                MedianFinder finder = new MedianFinder(k);
                for (int i = 0; i < k; ++i) {
                    finder.addNum(nums[i]);
                }
                int n = nums.length;
                double[] ans = new double[n - k + 1];
                ans[0] = finder.findMedian();
                for (int i = k; i < n; ++i) {
                    finder.addNum(nums[i]);
                    finder.removeNum(nums[i - k]);
                    ans[i - k + 1] = finder.findMedian();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 有序集合
     * 方法一的延迟删除实现较长。有序集合支持 $O(log k)$ 插入删除。左边集合存较小一半，右边存较大一半，每次先入右再把最小移到左并平衡。窗口满后读两端，再删滑出的值。 代码更短，代价是需要有序表结构。 我们可以用两个有序集合来维护当前窗口中的元素，其中有序集合 $l$ 存储当前窗口中较小的一半元素，有序集合 $r$ 存储当前窗口中较大的一半元素。 遍历数组 $nums$，对于每个元素 $x$，我们将其加入有序集合 $r$，然后将有序集合 $r$ 的最小值加入有序集合 $l$。如果有序集合 $l$ 的大小比有序集合 $r$ 的大小大于 $1$，我们将有序集合 $l$ 的最大值加入有序集合 $r$。 如果当前窗口元素总数为 $k$，大小为奇数，则有序集合 $l$ 的最大值就是中位数；如果当前窗口的大小为偶数，则有序集合 $l$ 的最大值和有序集合 $r$ 的最小值的平均值就是中位数。然后，我们将窗口的最左边元素移除，继续遍历数组。
     * 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
     */
    public static class Method2 {
        public static class Solution {
            public double[] medianSlidingWindow(int[] nums, int k) {
                // 方法一的延迟删除实现较长。有序集合支持 O(\log k) 插入删除。左边集合存较小一半，右边存较大一半，每次先入右再把最小移到左并平衡。窗口满后读两端，再删滑出的值。 代码更短，代价是需要有序表结构。
                TreeMap<Integer, Integer> l = new TreeMap<>();
                TreeMap<Integer, Integer> r = new TreeMap<>();
                int n = nums.length;
                double[] ans = new double[n - k + 1];
                int lSize = 0, rSize = 0;
                for (int i = 0; i < n; ++i) {
                    // 1. r 用 nums[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    r.merge(nums[i], 1, Integer::sum);
                    int x = r.firstKey();
                    if (r.merge(x, -1, Integer::sum) == 0) {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  {} → {} → {3:1} → {3:1}。
                        r.remove(x);
                    }
                    // 3. l 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    l.merge(x, 1, Integer::sum);
                    ++lSize;
                    while (lSize - rSize > 1) {
                        x = l.lastKey();
                        if (l.merge(x, -1, Integer::sum) == 0) {
                            l.remove(x);
                        }
                        // 4. r 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        r.merge(x, 1, Integer::sum);
                        --lSize;
                        ++rSize;
                    }
                    int j = i - k + 1;
                    if (j >= 0) {
                        ans[j] = k % 2 == 1 ? l.lastKey() : ((double) l.lastKey() + r.firstKey()) / 2;
                        if (l.containsKey(nums[j])) {
                            if (l.merge(nums[j], -1, Integer::sum) == 0) {
                                l.remove(nums[j]);
                            }
                            --lSize;
                        } else {
                            if (r.merge(nums[j], -1, Integer::sum) == 0) {
                                r.remove(nums[j]);
                            }
                            --rSize;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选 (排序)
     * The simplest way to find the median of a window is to extract the elements, sort them, and pick the middle value(s). For each position of the sliding window, we create a copy of the current k elements, sort them, and compute the median based on whether k is odd or even.
     * 时间: O(n * klog k) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-median.md
     */
    public static class Method3 {
        public static class Solution {
            public double[] medianSlidingWindow(int[] nums, int k) {
                int n = nums.length - k + 1;
                double[] res = new double[n];
                for (int i = 0; i < n; i++) {
                    int[] tmp = Arrays.copyOfRange(nums, i, i + k);
                    // 直接重排 tmp 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(tmp);
                    if (k % 2 == 1) {
                        res[i] = tmp[k / 2];
                    } else {
                        res[i] = (tmp[k / 2] + 0L + tmp[(k - 1) / 2]) / 2.0;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(480, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":480,\"name\":\"medianSlidingWindow\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,-1,-3,5,3,6,7],3],\"expected\":[1.0,-1.0,-1.0,3.0,5.0,6.0]},{\"inputs\":[[1,2,3,4,2,3,1,4,2],3],\"expected\":[2.0,3.0,3.0,3.0,2.0,3.0,2.0]}]}";
}
