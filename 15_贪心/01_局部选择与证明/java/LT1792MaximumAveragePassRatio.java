package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 1792 · 最大平均通过率 / Maximum Average Pass Ratio · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #595
 * https://leetcode.cn/problems/maximum-average-pass-ratio/
 * 优先队列（增量大根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1792.Maximum%20Average%20Pass%20Ratio/README.md
 */
public class LT1792MaximumAveragePassRatio {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        return new Method1.Solution().maxAverageRatio(classes, extraStudents);
    }

    /**
     * 解法 1 · 优先队列（增量大根堆）
     * 每个额外通过生只能进一个班，班级平均通过率的总和（再除以班数）要最大。增量 $\frac{a+1}{b+1}-\frac{a}{b}$ 随人数增加而递减，应每次把人分给当前增量最大的班。 用增量的相反数作小根堆（或直接按增量建堆）。分配一名学生后更新该班人数并重新入堆，最后求各班通过率均值。 假设一个班级当前的通过率为 $\frac{a}{b}$，那么如果我们将一个聪明的学生安排到此班级，那么班级的通过率就会变为 $\frac{a+1}{b+1}$。我们可以发现，通过率的增量为 $\frac{a+1}{b+1} - \frac{a}{b}$。 我们维护一个大根堆，堆中存储的是每个班级的通过率增量。 进行 `extraStudents` 次操作，每次从堆顶取出一个班级，将这个班级的人数和通过人数都加 $1$，然后将这个班级的通过率增量重新计算并放回堆中。重复这个过程，直到将所有的学生都分配完毕。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为班级数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1792.Maximum%20Average%20Pass%20Ratio/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double maxAverageRatio(int[][] classes, int extraStudents) {
                // 每个额外通过生只能进一个班，班级平均通过率的总和（再除以班数）要最大。增量 \frac{a+1}{b+1}-\frac{a}{b} 随人数增加而递减，应每次把人分给当前增量最大的班。 用增量的相反数作小根堆（或直接按增量建堆）。分配一名学生后更新该班人数并重新入堆，最后求各班通过率均值。
                PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> {
                    double x = (a[0] + 1) / (a[1] + 1) - a[0] / a[1];
                    double y = (b[0] + 1) / (b[1] + 1) - b[0] / b[1];
                    return Double.compare(y, x);
                });
                for (int[] e : classes) {
                    pq.offer(new double[] {e[0], e[1]});
                }
                while (extraStudents-- > 0) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    double[] e = pq.poll();
                    double a = e[0] + 1, b = e[1] + 1;
                    pq.offer(new double[] {a, b});
                }
                double ans = 0;
                while (!pq.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    double[] e = pq.poll();
                    ans += e[0] / e[1];
                }
                return ans / classes.length;
            }
        }
    }


    /**
     * 解法 2 · 堆
     * 代码使用显式栈、递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 C++/Java: O(／classes／ + ／extraStudents／ log ／classes／), Python: O((／classes／ + ／extraStudents／) log ／classes／)，空间 O(／classes／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1792.%20Maximum%20Average%20Pass%20Ratio
     */
    public static class Method2 {
        public static class Solution {
          public double maxAverageRatio(int[][] classes, int extraStudents) {
            // (extra pass ratio, pass, total)
            PriorityQueue<T> maxHeap =
                new PriorityQueue<>((a, b) -> Double.compare(b.extraPassRatio, a.extraPassRatio));

            for (int[] c : classes) {
              final int pass = c[0];
              final int total = c[1];
              maxHeap.offer(new T(getExtraPassRatio(pass, total), pass, total));
            }

            for (int i = 0; i < extraStudents; ++i) {
              final int pass = maxHeap.peek().pass;
              // 取出当前优先级最高的候选，后续更新可能产生新的候选。
              final int total = maxHeap.poll().total;
              maxHeap.offer(new T(getExtraPassRatio(pass + 1, total + 1), pass + 1, total + 1));
            }

            double ratioSum = 0;

            while (!maxHeap.isEmpty())
              ratioSum += maxHeap.peek().pass / (double) maxHeap.poll().total;

            return ratioSum / classes.length;
          }

          // Returns the extra pass ratio if a brilliant student joins.
          private double getExtraPassRatio(int pass, int total) {
            return (pass + 1) / (double) (total + 1) - pass / (double) total;
          }

          private record T(double extraPassRatio, int pass, int total){};
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 代码使用递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1792_maximum_average_pass_ratio/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            // O(m*logn+n*logn)
            // PriorityQueue
            public double maxAverageRatio(int[][] classes, int extraStudents) {
                PriorityQueue<double[]> heap =
                        new PriorityQueue<>((o1, o2) -> Double.compare(o2[0], o1[0]));
                for (int[] clas : classes) {
                    double delta = profit(clas[0], clas[1]);
                    heap.offer(new double[] {delta, clas[0], clas[1]});
                }
                while (extraStudents >= 1) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    double[] temp = heap.poll();
                    double pass = temp[1] + 1;
                    double total = temp[2] + 1;
                    double delta = profit(pass, total);
                    heap.offer(new double[] {delta, pass, total});
                    extraStudents--;
                }
                double average = 0d;
                while (!heap.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    double[] temp = heap.poll();
                    average += temp[1] / temp[2];
                }
                return average / classes.length;
            }

            // O(1)
            private double profit(double a, double b) {
                return (a + 1) / (b + 1) - a / b;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1792, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1792,\"name\":\"maxAverageRatio\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,5],[2,2]],2],\"expected\":0.78333},{\"inputs\":[[[2,4],[3,9],[4,5],[2,10]],4],\"expected\":0.53485}]}";
}
