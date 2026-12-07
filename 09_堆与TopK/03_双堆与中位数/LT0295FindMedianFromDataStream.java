package com.shinnlove.springall.algorithm.leetcode.heap_09.median;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 295 · 数据流的中位数 / Find Median from Data Stream · Hard
 * 09_堆与TopK / 03_双堆与中位数 · 全局 #37
 * https://leetcode.cn/problems/find-median-from-data-stream/
 * 大小根堆（优先队列）、维护有序数组，插入时二分定位、追加写入，在查询时复制排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0295.Find%20Median%20from%20Data%20Stream/README.md
 * 本版依据题面条件独立编写
 */
public class LT0295FindMedianFromDataStream {
    /**
     * 解法 1 · 大小根堆（优先队列）
     * 动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。 新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 $1$；偶数个取两顶平均，奇数个取小根堆顶。 我们可以使用两个堆来维护所有的元素，一个小根堆 $minQ$ 和一个大根堆 $maxQ$，其中小根堆 $minQ$ 存储较大的一半，大根堆 $maxQ$ 存储较小的一半。
     * 调用 addNum 方法时，我们首先将元素加入到大根堆 maxQ，然后将 maxQ 的堆顶元素弹出并加入到小根堆 minQ。如果此时 minQ 的大小与 maxQ 的大小差值大于 1，我们就将 minQ 的堆顶元素弹出并加入到 maxQ。时间复杂度为 O(log n)。 调用 findMedian 方法时，如果 minQ 的大小等于 maxQ 的大小，说明元素的总数为偶数，我们就可以返回 minQ 的堆顶元素与 maxQ 的堆顶元素的平均值；否则，我们返回 minQ 的堆顶元素。时间复杂度为 O(1)。 空间复杂度 O(n)。其中 n 为元素的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0295.Find%20Median%20from%20Data%20Stream/README.md
     */
    public static class Method1 {
        public static class MedianFinder {
            private PriorityQueue<Integer> minQ = new PriorityQueue<>();
            private PriorityQueue<Integer> maxQ = new PriorityQueue<>(Collections.reverseOrder());

            public MedianFinder() {
            }

            public void addNum(int num) {
                // 动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。 新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 1；偶数个取两顶平均，奇数个取小根堆顶。
                maxQ.offer(num);
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                minQ.offer(maxQ.poll());
                if (minQ.size() - maxQ.size() > 1) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    maxQ.offer(minQ.poll());
                }
            }

            public double findMedian() {
                return minQ.size() == maxQ.size() ? (minQ.peek() + maxQ.peek()) / 2.0 : minQ.peek();
            }
        }
    }

    /**
     * 解法 2 · 维护有序数组，插入时二分定位
     * 中位数只依赖中间两个位置。有序数组把代价放在插入时的移动上，适合查询远多于写入的场景。
     * 插入 O(n)，查询 O(1)，空间 O(n)。
     * 本版依据题面条件独立编写
     */
    public static class Method2 {
        public static class MedianFinder {
            private final List<Integer> a=new ArrayList<>();
            public void addNum(int n){int i=Collections.binarySearch(a,n);a.add(i<0?-1-i:i,n);}
            public double findMedian(){int n=a.size();return ((long)a.get((n-1)/2)+a.get(n/2))/2.0;}
        }
    }

    /**
     * 解法 3 · 追加写入，在查询时复制排序
     * 持续写入只在尾部追加。在查询发生时生成时间点快照，排序后读取中间值。适合大量写、很少查的对照场景。
     * 插入均摊 O(1)，查询 O(n log n)，查询临时空间 O(n)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class MedianFinder {
            private final List<Integer> values=new ArrayList<>();
            public void addNum(int n){values.add(n);}
            public double findMedian(){List<Integer> s=new ArrayList<>(values);Collections.sort(s);int n=s.size();return ((long)s.get((n-1)/2)+s.get(n/2))/2.0;}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(295, new Class<?>[]{Method1.MedianFinder.class, Method2.MedianFinder.class, Method3.MedianFinder.class}, CASES);
    }

    private static final String CASES = "{\"id\":295,\"name\":\"MedianFinder\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MedianFinder\",\"addNum\",\"addNum\",\"findMedian\",\"addNum\",\"findMedian\"],[[],[1],[2],[],[3],[]]],\"expected\":[null,null,null,1.5,null,2.0]}]}";
}
