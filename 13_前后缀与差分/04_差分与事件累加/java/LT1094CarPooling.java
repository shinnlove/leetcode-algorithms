package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 1094 · 拼车 / Car Pooling · Medium
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #367
 * https://leetcode.cn/problems/car-pooling/
 * 差分数组、Min-堆、Line Sweep - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
 */
public class LT1094CarPooling {
    public boolean carPooling(int[][] trips, int capacity) {
        return new Method1.Solution().carPooling(trips, capacity);
    }

    public boolean carPoolingV2(int[][] trips, int capacity) {
        return new Method2.Solution().carPooling(trips, capacity);
    }

    public boolean carPoolingV3(int[][] trips, int capacity) {
        return new Method3.Solution().carPooling(trips, capacity);
    }

    /**
     * 解法 1 · 差分数组
     * 每个行程在 $[from,to)$ 上增加乘客，判断全程是否都不超过容量。站点坐标 $≤ 1000$，适合差分数组而不是按时间排序扫描。 在起点加人数、终点减人数，再对差分数组求前缀和，检查每个位置是否 $≤ capacity$。 数组开到最大终点即可，空位点前缀不变。 我们可以利用差分数组的思想，将每个行程的乘客数加到起点，减去终点，最后我们只需要判断差分数组的前缀和是否都不大于车的最大载客量即可。
     * 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 是行程数，而 M 是行程中最大的终点，本题中 M ≤ 1000。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean carPooling(int[][] trips, int capacity) {
                // 每个行程在 [from,to) 上增加乘客，判断全程是否都不超过容量。站点坐标 \le 1000，适合差分数组而不是按时间排序扫描。 在起点加人数、终点减人数，再对差分数组求前缀和，检查每个位置是否 \le capacity。 数组开到最大终点即可，空位点前缀不变。
                int[] d = new int[1001];
                for (int[] trip : trips) {
                    int x = trip[0], f = trip[1], t = trip[2];
                    d[f] += x;
                    d[t] -= x;
                }
                int s = 0;
                for (int x : d) {
                    s += x;
                    if (s > capacity) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · Min-堆
     * When we process trips in order of pickup time, we only care about trips whose passengers are still in the car. A min-heap ordered by drop-off time lets us efficiently remove all trips whose passengers have already been dropped off before the current pickup. This way, we maintain a running count of current passengers.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean carPooling(int[][] trips, int capacity) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(trips, Comparator.comparingInt(a -> a[1]));

                PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0])); // [end, numPassengers]
                int curPass = 0;

                for (int[] trip : trips) {
                    int numPass = trip[0], start = trip[1], end = trip[2];

                    while (!minHeap.isEmpty() && minHeap.peek()[0] <= start) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        curPass -= minHeap.poll()[1];
                    }

                    curPass += numPass;
                    if (curPass > capacity) {
                        return false;
                    }

                    minHeap.offer(new int[]{end, numPass});
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · Line Sweep - I
     * Think of each trip as two events: passengers getting on at the start and passengers getting off at the end. By treating pickups as positive changes and drop-offs as negative changes, we can process all events in sorted order. At any point, if the cumulative passenger count exceeds capacity, the answer is false.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean carPooling(int[][] trips, int capacity) {
                List<int[]> points = new ArrayList<>();
                for (int[] trip : trips) {
                    int passengers = trip[0], start = trip[1], end = trip[2];
                    points.add(new int[]{start, passengers});
                    points.add(new int[]{end, -passengers});
                }

                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                points.sort((a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

                int curPass = 0;
                for (int[] point : points) {
                    curPass += point[1];
                    if (curPass > capacity) {
                        return false;
                    }
                }

                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1094, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1094,\"name\":\"carPooling\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1,5],[3,3,7]],4],\"expected\":false},{\"inputs\":[[[2,1,5],[3,3,7]],5],\"expected\":true},{\"inputs\":[[[2,1,5],[3,5,7]],3],\"expected\":true}]}";
}
