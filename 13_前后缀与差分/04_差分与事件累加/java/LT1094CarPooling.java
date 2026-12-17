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
 * 学习笔记：../LT_1094_前后缀与差分_拼车.md
 * LeetCode 1094 · 拼车 / Car Pooling · Medium
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #367
 * https://leetcode.cn/problems/car-pooling/
 * 差分数组、小顶堆、扫描线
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
     * 每趟车程只影响上车和下车两个地点的净变化。累加变化量后得到驶离各站时的车内人数。
     * 时间 O(n + D)，空间 O(D)，D 为数组长度，至多 1001。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean carPooling(int[][] trips, int capacity) {

                // 1. 站点编号可从 0 开始，末站也要能写入下车事件。
                int[] d = new int[1001];
                for (int[] trip : trips) {
                    int x = trip[0], f = trip[1], t = trip[2];
                    // 2. 从 f 到 t 前一段均占座。累计同站的多笔变化，直接赋值会覆盖前一笔。
                    d[f] += x;
                    d[t] -= x;
                }
                // 3. s 是处理完本站所有上下车后的人数。满座仍合法，只有严格超过容量才失败。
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
     * 解法 2 · 小顶堆
     * 按上车位置处理行程。堆顶是最先到达的下车位置，每次上车前先释放所有到站或过站的座位。
     * 时间 O(n log n)，空间 O(n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean carPooling(int[][] trips, int capacity) {
                // 1. 将行程按上车站从小到大排序，才能确定哪些乘客已经离开。
                Arrays.sort(trips, Comparator.comparingInt(a -> a[1]));

                PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0])); // [end, numPassengers]
                int curPass = 0;

                for (int[] trip : trips) {
                    int numPass = trip[0], start = trip[1], end = trip[2];

                    // 2. 同站换乘可以复用座位。用循环处理所有已经到站的行程，不能只弹一次。
                    while (!minHeap.isEmpty() && minHeap.peek()[0] <= start) {
                        curPass -= minHeap.poll()[1];
                    }

                    // 3. 加上这一批乘客后检查容量。随后把他们的下车站和人数一起入堆。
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
     * 解法 3 · 扫描线
     * 保留每个位置的上车和下车事件。位置相同时负数排在正数前面，保证先下车再上车。
     * 时间 O(n log n)，空间 O(n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean carPooling(int[][] trips, int capacity) {
                // 1. 每次乘车拆为起点的正事件和终点的负事件，共 2n 项。
                List<int[]> points = new ArrayList<>();
                for (int[] trip : trips) {
                    int passengers = trip[0], start = trip[1], end = trip[2];
                    points.add(new int[]{start, passengers});
                    points.add(new int[]{end, -passengers});
                }

                // 2. 先比位置，再比变化量。这样同一站先下后上，避免人数暂时虚高。
                points.sort((a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

                int curPass = 0;
                // 3. 两个相邻事件之间人数不变，跳过所有无事件的站点。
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
