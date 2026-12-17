package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 857 · 雇佣 K 名工人的最低成本 / Minimum Cost to Hire K Workers · Hard
 * 配套笔记  ../LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,20,5],[70,50,30],2] → 105.0
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #882
 * https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/
 * 贪心 + 优先队列（大根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md
 */
public class LT0857MinimumCostToHireKWorkers {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        return new Method1.Solution().mincostToHireWorkers(quality, wage, k);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（大根堆）
     * 工资须按同一比率发放且每人不少于期望，选 $k$ 人使总工资最小。比率由团中 $wage/quality$ 的最大值决定。 $n≤ 10^4$，枚举子集不可行。 按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 $k$。每次恰好 $k$ 人时用「当前比率 $×$ 质量之和」更新答案。 我们假设选取了某一个工资组，总工作质量为 $tot$，总支付金额为 `c`。每个工人的工作质量为 $q_i$，工资为 $w_i$。那么，对于此工资组的每个工人，均满足 $c× \frac{q_i}{tot} ≥ w_i$。即 $c≥ tot× \frac{w_i}{q_i}$。 在总工作质量 $tot$ 固定的情况下，支付的金额取决于权重 $\frac{w_i}{q_i}$ 的最大值。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是工人数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
                // 工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。 按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k。每次恰好 k 人时用「当前比率 \times 质量之和」更新答案。
                int n = quality.length;
                Pair<Double, Integer>[] t = new Pair[n];
                for (int i = 0; i < n; ++i) {
                    t[i] = new Pair<>((double) wage[i] / quality[i], quality[i]);
                }
                Arrays.sort(t, (a, b) -> Double.compare(a.getKey(), b.getKey()));
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
                double ans = 1e18;
                int tot = 0;
                for (Pair<Double,Integer> e : t) {
                    // 1. 本轮对 tot 的贡献是 e.getValue()。手推时保留累加前后的两个值，检查是否多算了一次。
                    tot += e.getValue();
                    pq.offer(e.getValue());
                    if (pq.size() == k) {
                        // 2. ans 是滚动维护的历史最小值。新候选 tot * e.getKey() 不能改进时保留原值。
                        ans = Math.min(ans, tot * e.getKey());
                        tot -= pq.poll();
                    }
                }
                return ans;
            }
        }

        public static class Pair<K,V> {
            private final K key; private final V value;
            public Pair(K key,V value) { this.key=key;this.value=value; }
            public K getKey() { return key; }
            public V getValue() { return value; }
            public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
            public int hashCode() { return Objects.hash(key,value); }
        }
    }


    /**
     * 解法 2 · 贪心 + Max-堆
     * Every worker has a minimum wage expectation. If we pay workers proportionally to their quality, the worker with the highest wage-to-quality ratio sets the "rate" for the group. Total cost equals `rate * total_quality`. To minimize cost with a fixed rate, we want workers with the smallest quality values. We sort workers by their rate, then use a max-heap to maintain the k workers with lowest quality seen so far.
     * 时间: O(n * (log n + log k)) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-hire-k-workers.md
     */
    public static class Method2 {
        public static class Solution {
            public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
                int n = quality.length;
                double res = Double.MAX_VALUE;
                double totalQuality = 0;

                double[][] workers = new double[n][2];
                for (int i = 0; i < n; i++) {
                    workers[i] = new double[]{
                        (double) wage[i] / quality[i], (double) quality[i]
                    };
                }

                Arrays.sort(workers, Comparator.comparingDouble(a -> a[0]));
                PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

                for (double[] worker : workers) {
                    // 1. 样例 1 中，观察本行执行后 ratio 的变化（节选）  2.5 → 6.0 → 7.0。
                    double ratio = worker[0];
                    int q = (int) worker[1];

                    maxHeap.add(q);
                    totalQuality += q;

                    if (maxHeap.size() > k) {
                        totalQuality -= maxHeap.poll();
                    }

                    if (maxHeap.size() == k) {
                        // 2. res 是滚动维护的历史最小值。新候选 totalQuality * ratio 不能改进时保留原值。
                        res = Math.min(res, totalQuality * ratio);
                    }
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · 堆、排序
     * 时间 O(sort) + nlog k)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/857.%20Minimum%20Cost%20to%20Hire%20K%20Workers
     */
    public static class Method3 {
        public static class Solution {
          public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
            double ans = Double.MAX_VALUE;
            int qualitySum = 0;
            // (wagePerQuality, quality) sorted by wagePerQuality
            Pair<Double, Integer>[] workers = new Pair[quality.length];
            Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

            for (int i = 0; i < quality.length; ++i)
              workers[i] = new Pair<>((double) wage[i] / quality[i], quality[i]);

            // 1. 直接重排 workers 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(workers, Comparator.comparingDouble(Pair::getKey));

            for (Pair<Double, Integer> worker : workers) {
              final double wagePerQuality = worker.getKey();
              final int q = worker.getValue();
              // 2. 样例 1 中，观察本行执行后 maxHeap 的变化（节选）  [20] → [20,5] → [20,5,10]。
              maxHeap.offer(q);
              qualitySum += q;
              if (maxHeap.size() > k)
                qualitySum -= maxHeap.poll();
              if (maxHeap.size() == k)
                // 3. ans 是滚动维护的历史最小值。新候选 qualitySum * wagePerQuality 不能改进时保留原值。
                ans = Math.min(ans, qualitySum * wagePerQuality);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(857, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":857,\"name\":\"mincostToHireWorkers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,20,5],[70,50,30],2],\"expected\":105.0},{\"inputs\":[[3,1,10,10,1],[4,8,2,2,7],3],\"expected\":30.66667}]}";
}
