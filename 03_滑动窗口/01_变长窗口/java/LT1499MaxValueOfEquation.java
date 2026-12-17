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
 * LeetCode 1499 · 满足不等式的最大值 / Max Value of Equation · Hard
 * 配套笔记  ../LT_1499_滑动窗口_满足不等式的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,0],[5,10],[6,-10]],1] → 4
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1916
 * https://leetcode.cn/problems/max-value-of-equation/
 * 优先队列（大根堆）、单调队列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
 */
public class LT1499MaxValueOfEquation {
    public int findMaxValueOfEquation(int[][] points, int k) {
        return new Method1.Solution().findMaxValueOfEquation(points, k);
    }

    public int findMaxValueOfEquationV2(int[][] points, int k) {
        return new Method2.Solution().findMaxValueOfEquation(points, k);
    }

    /**
     * 解法 1 · 优先队列（大根堆）
     * $x$ 严格递增， $n≤ 10^5$，枚举点对不可行。 $y_i+y_j+|x_i-x_j|=(y_i-x_i)+(x_j+y_j)$，对当前 $j$ 只需窗口 $x_j-x_i≤ k$ 内最大的 $y_i-x_i$。 堆中存 $(x_i-y_i,x_i)$（最小堆即最大 $y-x$），弹出过期点后与当前 $x+y$ 相加。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMaxValueOfEquation(int[][] points, int k) {
                int ans = -(1 << 30);
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                for (var p : points) {
                    int x = p[0], y = p[1];
                    while (!pq.isEmpty() && x - pq.peek()[1] > k) {
                        pq.poll();
                    }
                    if (!pq.isEmpty()) {
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, x + y + pq.peek()[0]);
                    }
                    pq.offer(new int[] {y - x, x});
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 单调队列
     * 方法一每次操作 $O(log n)$。窗口内 $y-x$ 的最大值可用单调递减双端队列在摊还 $O(1)$ 内维护：过期弹队首，队尾不优于当前的弹出后再入队。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMaxValueOfEquation(int[][] points, int k) {
                int ans = -(1 << 30);
                Deque<int[]> q = new ArrayDeque<>();
                for (var p : points) {
                    int x = p[0], y = p[1];
                    while (!q.isEmpty() && x - q.peekFirst()[0] > k) {
                        q.pollFirst();
                    }
                    if (!q.isEmpty()) {
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, x + y + q.peekFirst()[1] - q.peekFirst()[0]);
                    }
                    while (!q.isEmpty() && y - x >= q.peekLast()[1] - q.peekLast()[0]) {
                        q.pollLast();
                    }
                    q.offerLast(p);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 堆
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1499.%20Max%20Value%20of%20Equation
     */
    public static class Method3 {
        public static class Solution {
          public int findMaxValueOfEquation(int[][] points, int k) {
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MIN_VALUE;
            Deque<Pair<Integer, Integer>> maxQ = new ArrayDeque<>(); // (y - x, x)

            for (int[] point : points) {
              final int x = point[0];
              final int y = point[1];
              // Remove the invalid points, xj - xi > k
              while (!maxQ.isEmpty() && x - maxQ.peekFirst().getValue() > k)
                maxQ.pollFirst();
              if (!maxQ.isEmpty())
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, x + y + maxQ.peekFirst().getKey());
              // Remove the points that contribute less value and have a bigger x.
              while (!maxQ.isEmpty() && y - x >= maxQ.peekLast().getKey())
                maxQ.pollLast();
              maxQ.offerLast(new Pair<>(y - x, x));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1499, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1499,\"name\":\"findMaxValueOfEquation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[2,0],[5,10],[6,-10]],1],\"expected\":4},{\"inputs\":[[[0,0],[3,0],[9,2]],3],\"expected\":3}]}";
}
