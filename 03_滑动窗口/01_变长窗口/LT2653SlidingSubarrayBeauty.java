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
 * LeetCode 2653 · 滑动子数组的美丽值 / Sliding Subarray Beauty · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1375
 * https://leetcode.cn/problems/sliding-subarray-beauty/
 * 滑动窗口、双优先队列（大小根堆） + 延迟删除、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2653.Sliding%20Subarray%20Beauty/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2653.%20Sliding%20Subarray%20Beauty
 */
public class LT2653SlidingSubarrayBeauty {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        return new Method1.Solution().getSubarrayBeauty(nums, k, x);
    }

    public int[] getSubarrayBeautyV2(int[] nums, int k, int x) {
        return new Method2.Solution().getSubarrayBeauty(nums, k, x);
    }

    public int[] getSubarrayBeautyV3(int[] nums, int k, int x) {
        return new Method3.Solution().getSubarrayBeauty(nums, k, x);
    }

    /**
     * 解法 1 · 滑动窗口
     * 窗口第 $x$ 小若为负则输出该值，否则 $0$。值域仅 $[-50,50]$，不必对每个窗口排序。 $n ≤ 10^5$ 时 $O(nk log k)$ 偏紧。 用长度 $101$ 的计数数组维护窗口，查询时从负数一侧累加计数，首次达到 $x$ 即第 $x$ 小；若全非负则返回 $0$。
     * 时间复杂度 O(50n)，空间复杂度 O(100)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2653.Sliding%20Subarray%20Beauty/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] getSubarrayBeauty(int[] nums, int k, int x) {
                int n = nums.length;
                int[] cnt = new int[101];
                for (int i = 0; i < k; ++i) {
                    ++cnt[nums[i] + 50];
                }
                int[] ans = new int[n - k + 1];
                ans[0] = f(cnt, x);
                for (int i = k, j = 1; i < n; ++i) {
                    ++cnt[nums[i] + 50];
                    --cnt[nums[i - k] + 50];
                    ans[j++] = f(cnt, x);
                }
                return ans;
            }

            private int f(int[] cnt, int x) {
                int s = 0;
                for (int i = 0; i < 50; ++i) {
                    s += cnt[i];
                    if (s >= x) {
                        return i - 50;
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 双优先队列（大小根堆） + 延迟删除
     * 方法一依赖狭小值域。对偶堆把较小的 $x$ 个数放在大根堆一侧，堆顶即候选美丽值，再以延迟删除处理滑出窗口的元素。 值域更大时仍可 $O(n log k)$ 维护第 $x$ 小，本题作为对计数法的结构替换。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2653.Sliding%20Subarray%20Beauty/README.md
     */
    public static class Method2 {
        public static class MedianFinder {
            private PriorityQueue<Integer> small = new PriorityQueue<>(Comparator.reverseOrder());
            private PriorityQueue<Integer> large = new PriorityQueue<>();
            private Map<Integer, Integer> delayed = new HashMap<>();
            private int smallSize;
            private int largeSize;
            private int x;

            public MedianFinder(int x) {
                this.x = x;
            }

            public void addNum(int num) {
                if (smallSize < x || num <= small.peek()) {
                    small.offer(num);
                    ++smallSize;
                } else {
                    large.offer(num);
                    ++largeSize;
                }
                rebalance();
            }

            public int find() {
                return smallSize == x ? small.peek() : 0;
            }

            public void removeNum(int num) {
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
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    pq.poll();
                }
            }

            private void rebalance() {
                if (smallSize > x) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    large.offer(small.poll());
                    --smallSize;
                    ++largeSize;
                    prune(small);
                } else if (smallSize < x && largeSize > 0) {
                    small.offer(large.poll());
                    --largeSize;
                    ++smallSize;
                    prune(large);
                }
            }
        }

        public static class Solution {
            public int[] getSubarrayBeauty(int[] nums, int k, int x) {
                MedianFinder finder = new MedianFinder(x);
                for (int i = 0; i < k; ++i) {
                    if (nums[i] < 0) {
                        finder.addNum(nums[i]);
                    }
                }
                int n = nums.length;
                int[] ans = new int[n - k + 1];
                ans[0] = finder.find();
                for (int i = k; i < n; ++i) {
                    if (nums[i] < 0) {
                        finder.addNum(nums[i]);
                    }
                    if (nums[i - k] < 0) {
                        finder.removeNum(nums[i - k]);
                    }
                    ans[i - k + 1] = finder.find();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 前缀和
     * 完整实现位于本题的 Java 文件。返回处 `return 0` 给出了这一版最终取值的位置。
     * 时间 O(50n) = O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2653.%20Sliding%20Subarray%20Beauty
     */
    public static class Method3 {
        public static class Solution {
          public int[] getSubarrayBeauty(int[] nums, int k, int x) {
            int[] ans = new int[nums.length - k + 1];
            int[] count = new int[50]; // count[i] := the frequency of (i + 50)

            for (int i = 0; i < nums.length; ++i) {
              if (nums[i] < 0)
                ++count[nums[i] + 50];
              if (i - k >= 0 && nums[i - k] < 0)
                --count[nums[i - k] + 50];
              if (i + 1 >= k)
                ans[i - k + 1] = getXthSmallestNum(count, x);
            }

            return ans;
          }

          private int getXthSmallestNum(int[] count, int x) {
            int prefix = 0;
            for (int i = 0; i < 50; ++i) {
              prefix += count[i];
              if (prefix >= x)
                return i - 50;
            }
            return 0;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2653, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2653,\"name\":\"getSubarrayBeauty\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-1,-3,-2,3],3,2],\"expected\":[-1,-2,-2]},{\"inputs\":[[-1,-2,-3,-4,-5],2,2],\"expected\":[-1,-2,-3,-4]},{\"inputs\":[[-3,1,2,-3,0,-3],2,1],\"expected\":[-3,0,-3,-3,-3]}]}";
}
