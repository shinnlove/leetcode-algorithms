package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 3369 · 设计数组统计跟踪器 / Design an Array Statistics Tracker  · Hard
 * 配套笔记  ../LT_3369_数据结构设计_设计数组统计跟踪器.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1859
 * https://leetcode.cn/problems/design-an-array-statistics-tracker/
 * 队列 + 哈希表 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3369.Design%20an%20Array%20Statistics%20Tracker/README.md
 */
public class LT3369DesignAnArrayStatisticsTracker {
    /**
     * 解法 1 · 队列 + 哈希表 + 有序集合
     * 需支持入队、删最早元素，以及 $O(log n)$ 查询均值、中位数与众数。操作次数至 $10^5$。 队列保序，总和 $s$ 支撑均值；有序表 $sl$ 按下标取中位数；另一有序表按 $(-cnt,value)$ 取众数。 更新频率时先删旧对再插新对，保证众数集合与计数一致。
     * 在 addNumber 方法中，我们将数字添加到队列 q 中，将数字添加到有序集合 sl 中，然后先将数字及其出现次数从有序集合 sl2 中删除，再更新数字的出现次数，最后将数字及其出现次数添加到有序集合 sl2 中，并更新所有数字的和。时间复杂度为 O(log n)。 在 removeFirstAddedNumber 方法中，我们从队列 q 中删除最早添加的数字，从有序集合 sl 中删除数字，然后先将数字及其出现次数从有序集合 sl2 中删除，再更新数字的出现次数，最后将数字及其出现次数添加到有序集合 sl2 中，并更新所有数字的和。时间复杂度为 O(log n)。 在 getMean 方法中，我们返回所有数字的和除以数字的数量，时间复杂度为 O(1)。 在 getMedian 方法中，我们返回有序集合 sl 中的第 len(q) / 2 个数字，时间复杂度为 O(1) 或 O(log n)。 在 getMode 方法中，我们返回有序集合 sl2 中的第一个数字，时间复杂度 O(…
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3369.Design%20an%20Array%20Statistics%20Tracker/README.md
     */
    public static class Method1 {
        public static class MedianFinder {
            private final PriorityQueue<Integer> small = new PriorityQueue<>(Comparator.reverseOrder());
            private final PriorityQueue<Integer> large = new PriorityQueue<>();
            private final Map<Integer, Integer> delayed = new HashMap<>();
            private int smallSize;
            private int largeSize;

            public void addNum(int num) {
                if (small.isEmpty() || num <= small.peek()) {
                    // 1. 样例 1 中，观察本行执行后 small 的变化（节选）  [4] → [4,4] → [4,2] → [4,2,3]。
                    small.offer(num);
                    ++smallSize;
                } else {
                    large.offer(num);
                    ++largeSize;
                }
                rebalance();
            }

            public Integer findMedian() {
                return smallSize == largeSize ? large.peek() : small.peek();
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

        public static class StatisticsTracker {
            private final Deque<Integer> q = new ArrayDeque<>();
            private long s;
            private final Map<Integer, Integer> cnt = new HashMap<>();
            private final MedianFinder medianFinder = new MedianFinder();
            private final TreeSet<int[]> ts
                = new TreeSet<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : b[1] - a[1]);

            public StatisticsTracker() {
            }

            public void addNumber(int number) {
                q.offerLast(number);
                s += number;
                // 3. 查 cnt 时，键 number 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                ts.remove(new int[] {number, cnt.getOrDefault(number, 0)});
                cnt.merge(number, 1, Integer::sum);
                medianFinder.addNum(number);
                ts.add(new int[] {number, cnt.get(number)});
            }

            public void removeFirstAddedNumber() {
                int number = q.pollFirst();
                s -= number;
                ts.remove(new int[] {number, cnt.get(number)});
                cnt.merge(number, -1, Integer::sum);
                medianFinder.removeNum(number);
                ts.add(new int[] {number, cnt.get(number)});
            }

            public int getMean() {
                return (int) (s / q.size());
            }

            public int getMedian() {
                return medianFinder.findMedian();
            }

            public int getMode() {
                return ts.first()[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3369, new Class<?>[]{Method1.StatisticsTracker.class}, CASES);
    }

    private static final String CASES = "{\"id\":3369,\"name\":\"StatisticsTracker\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"StatisticsTracker\",\"addNumber\",\"addNumber\",\"addNumber\",\"addNumber\",\"getMean\",\"getMedian\",\"getMode\",\"removeFirstAddedNumber\",\"getMode\"],[[],[4],[4],[2],[3],[],[],[],[],[]]],\"expected\":[null,null,null,null,null,3,4,4,null,2]},{\"inputs\":[[\"StatisticsTracker\",\"addNumber\",\"addNumber\",\"getMean\",\"removeFirstAddedNumber\",\"addNumber\",\"addNumber\",\"removeFirstAddedNumber\",\"getMedian\",\"addNumber\",\"getMode\"],[[],[9],[5],[],[],[5],[6],[],[],[8],[]]],\"expected\":[null,null,null,7,null,null,null,null,6,null,5]}]}";
}
