package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.PriorityQueue;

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
 * LeetCode 668 · 乘法表中第k小的数 / Kth Smallest Number in Multiplication Table · Hard
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1287
 * https://leetcode.cn/problems/kth-smallest-number-in-multiplication-table/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0668.Kth%20Smallest%20Number%20in%20Multiplication%20Table/README.md
 */
public class LT0668KthSmallestNumberInMultiplicationTable {
    public int findKthNumber(int m, int n, int k) {
        return new Method1.Solution().findKthNumber(m, n, k);
    }

    /**
     * 解法 1 · 二分查找
     * $m× n$ 乘法表中第 $k$ 小。表最大 $3· 10^4$ 边，物化排序不可行。 对值 $x$ 二分：第 $i$ 行不超过 $x$ 的个数为 $min(⌊ x/i⌋, n)$。累加后与 $k$ 比较，找最小满足 $cnt≥ k$ 的 $x$。
     * m×n 的乘法表。二分 1…mn，一轮按行计数 O(m)，总 O(m log(mn+1))，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0668.Kth%20Smallest%20Number%20in%20Multiplication%20Table/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findKthNumber(int m, int n, int k) {
                int left = 1, right = m * n;
                while (left < right) {
                    int mid = (left + right) >>> 1;
                    int cnt = 0;
                    for (int i = 1; i <= m; ++i) {
                        cnt += Math.min(mid / i, n);
                    }
                    if (cnt >= k) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_668.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * This brute force approach resulted in
         * TLE on Leetcode and
         * OOM error by _668test.test3() when running in my localhost:
         * java.lang.OutOfMemoryError: Java heap space
         * at java.util.Arrays.copyOf(Arrays.java:3210)
         * at java.util.Arrays.copyOf(Arrays.java:3181)
         * at java.util.PriorityQueue.grow(PriorityQueue.java:300)
         * at java.util.PriorityQueue.offer(PriorityQueue.java:339)
         */
        public int findKthNumber(int m, int n, int k) {
            PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> a - b);
            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    minHeap.offer(i * j);
                }
            }
            while (k-- > 1) {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                minHeap.poll();
            }
            return minHeap.peek();
        }

        }
    }

    /**
     * 解法 3 · 优先队列
     * 完整实现位于本题的 Java 文件。返回处 `return count` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_668.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * reference: https://discuss.leetcode.com/topic/101132/java-solution-binary-search
         */
        public int findKthNumber(int m, int n, int k) {
            int low = 1;
            int high = m * n + 1;
            while (low < high) {
                int mid = low + (high - low) / 2;
                int c = count(mid, m, n);
                if (c >= k) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }
            return high;
        }

        int count(int v, int m, int n) {
            int count = 0;
            for (int i = 1; i <= m; i++) {
                int temp = Math.min(v / i, n);
                count += temp;
            }
            return count;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(668, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":668,\"name\":\"findKthNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,3,5],\"expected\":3},{\"inputs\":[2,3,6],\"expected\":6}]}";
}
