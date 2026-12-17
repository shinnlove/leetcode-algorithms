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
 * 配套笔记  ../LT_0871_堆与TopK_最低加油次数.md
 * 手算样例 1（参数列表 → 参考结果）  [1,1,[]] → 0
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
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
                        startFuel += pq.poll();
                        ++ans;
                    }
                    // 边界自测  令 startFuel 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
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
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops
     */
    public static class Method2 {
        public static class Solution {
          public int minRefuelStops(int target, int startFuel, int[][] stations) {
            // dp[i] := the farthest position we can reach with i refuels
            long dp[] = new long[stations.length + 1];
            dp[0] = startFuel;

            for (int i = 0; i < stations.length; ++i)
              for (int j = i + 1; j > 0; --j)
                if (dp[j - 1] >= stations[i][0])
                  // 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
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

            // 边界自测  令 curr 恰好等于 target，不会进入循环体。若改变比较符号，最小反例是什么？
            while (curr < target) {
              // Add all the reachable stops to maxHeap
              while (i < stations.length && curr >= stations[i][0])
                maxHeap.offer(stations[i++][1]);
              if (maxHeap.isEmpty()) // Can't be refueled.
                return -1;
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
