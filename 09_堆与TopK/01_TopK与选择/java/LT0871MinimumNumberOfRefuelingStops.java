package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 871 · 最低加油次数 / Minimum Number of Refueling Stops · Hard
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1094
 * https://leetcode.cn/problems/minimum-number-of-refueling-stops/
 * 贪心 + 优先队列（大根堆）、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0871.Minimum%20Number%20of%20Refueling%20Stops/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops
 */
public class LT0871MinimumNumberOfRefuelingStops {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        return new Method1.Solution().minRefuelStops(target, startFuel, stations);
    }

    public int minRefuelStopsV2(int target, int startFuel, int[][] stations) {
        return new Method2.Solution().minRefuelStops(target, startFuel, stations);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（大根堆）
     * 在加油站选择加油使到达终点的次数最少。 $target$ 很大而站数 $≤ 500$，枚举加油子集可行但偏慢。关键是：走到下一站时若油不够，应补加「已经路过且油量最大」的站。 按位置扫描，把经过的油量放入大根堆；油箱为负就从堆中取出最大油量。堆空仍为负则不可达。终点当作最后一个站。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示加油站的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0871.Minimum%20Number%20of%20Refueling%20Stops/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minRefuelStops(int target, int startFuel, int[][] stations) {
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
                int n = stations.length;
                int ans = 0, pre = 0;
                for (int i = 0; i <= n; ++i) {
                    int pos = i < n ? stations[i][0] : target;
                    int dist = pos - pre;
                    startFuel -= dist;
                    while (startFuel < 0 && !pq.isEmpty()) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        startFuel += pq.poll();
                        ++ans;
                    }
                    if (startFuel < 0) {
                        return -1;
                    }
                    if (i < n) {
                        pq.offer(stations[i][1]);
                        pre = stations[i][0];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 完整实现位于本题的 Java 文件。返回处 `return -1` 给出了这一版最终取值的位置。
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops
     */
    public static class Method2 {
        public static class Solution {
          public int minRefuelStops(int target, int startFuel, int[][] stations) {
            // dp[i] := the farthest position we can reach with i refuels
            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            long dp[] = new long[stations.length + 1];
            dp[0] = startFuel;

            for (int i = 0; i < stations.length; ++i)
              for (int j = i + 1; j > 0; --j)
                if (dp[j - 1] >= stations[i][0])
                  dp[j] = Math.max(dp[j], dp[j - 1] + stations[i][1]);

            for (int i = 0; i < dp.length; ++i)
              if (dp[i] >= target)
                return i;

            return -1;
          }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops
     */
    public static class Method3 {
        public static class Solution {
          public int minRefuelStops(int target, int startFuel, int[][] stations) {
            int ans = 0;
            int i = 0; // stations' index
            int curr = startFuel;
            Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

            while (curr < target) {
              // Add all the reachable stops to maxHeap
              while (i < stations.length && curr >= stations[i][0])
                maxHeap.offer(stations[i++][1]);
              if (maxHeap.isEmpty()) // Can't be refueled.
                return -1;
              // 取出当前优先级最高的候选，后续更新可能产生新的候选。
              curr += maxHeap.poll(); // Pop out the largest gas.
              ++ans;                  // Then, refuel once.
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(871, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":871,\"name\":\"minRefuelStops\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,1,[]],\"expected\":0},{\"inputs\":[100,1,[[10,100]]],\"expected\":-1},{\"inputs\":[100,10,[[10,60],[20,30],[30,30],[60,40]]],\"expected\":2}]}";
}
