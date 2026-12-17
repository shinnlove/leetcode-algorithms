package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;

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
 * LeetCode 1066 · 校园自行车分配 II / Campus Bikes II · Medium
 * 11_动态规划 / 12_状态压缩 · 全局 #1785
 * https://leetcode.cn/problems/campus-bikes-ii/
 * 状态压缩动态规划、记忆化、动态规划、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1066.Campus%20Bikes%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1066.%20Campus%20Bikes%20II
 */
public class LT1066CampusBikesIi {
    public int assignBikes(int[][] workers, int[][] bikes) {
        return new Method1.Solution().assignBikes(workers, bikes);
    }

    public int assignBikesV2(int[][] workers, int[][] bikes) {
        return new Method2.Solution().assignBikes(workers, bikes);
    }

    /**
     * 解法 1 · 状态压缩动态规划
     * 工人与自行车至多 $10$ 个，全排列分配为 $m!\,P(m,n)$，偏大。已分配的自行车集合可用 $m$ 位掩码表示，状态数 $n· 2^m$ 可接受。 $f[i][j]$ 为前 $i$ 个工人使用集合 $j$ 的最小总距离。枚举 $j$ 中为 $1$ 的第 $k$ 辆车，从 $f[i-1][j\oplus 2^k]$ 加上这对曼哈顿距离转移。 答案为第 $n$ 行的最小值。
     * 时间复杂度 O(nm 2^m)，空间复杂度 O(n 2^m)。其中 n 和 m 分别是工人和自行车的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1066.Campus%20Bikes%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int assignBikes(int[][] workers, int[][] bikes) {
                int n = workers.length;
                int m = bikes.length;
                int[][] f = new int[n + 1][1 << m];
                for (var g : f) {
                    Arrays.fill(g, 1 << 30);
                }
                f[0][0] = 0;
                for (int i = 1; i <= n; ++i) {
                    for (int j = 0; j < 1 << m; ++j) {
                        for (int k = 0; k < m; ++k) {
                            if ((j >> k & 1) == 1) {
                                int d = Math.abs(workers[i - 1][0] - bikes[k][0])
                                    + Math.abs(workers[i - 1][1] - bikes[k][1]);
                                f[i][j] = Math.min(f[i][j], f[i - 1][j ^ (1 << k)] + d);
                            }
                        }
                    }
                }
                return Arrays.stream(f[n]).min().getAsInt();
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、位运算
     * 完整实现位于本题的 Java 文件。返回处 `return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1])` 给出了这一版最终取值的位置。
     * 时间 O(m · 2^m)，空间 O(2^m)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1066.%20Campus%20Bikes%20II
     */
    public static class Method2 {
        public static class Solution {
          public int assignBikes(int[][] workers, int[][] bikes) {
            int[] mem = new int[1 << bikes.length];
            Arrays.fill(mem, Integer.MAX_VALUE);
            return assignBikes(workers, bikes, 0, 0, mem);
          }

          // Returns the minimum Manhattan distances to assign bikes to
          // workers[workerIndex..n), where `used` is the bitmask of the used bikes.
          private int assignBikes(int[][] workers, int[][] bikes, int workerIndex, int used, int[] mem) {
            if (workerIndex == workers.length)
              return 0;
            if (mem[used] != Integer.MAX_VALUE)
              return mem[used];

            for (int bikeIndex = 0; bikeIndex < bikes.length; bikeIndex++)
              if ((used >> bikeIndex & 1) == 0)
                mem[used] = Math.min(mem[used], dist(workers[workerIndex], bikes[bikeIndex]) +
                                                    assignBikes(workers, bikes, workerIndex + 1,
                                                                used | (1 << bikeIndex), mem));

            return mem[used];
          }

          private int dist(int[] p1, int[] p2) {
            return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
          }
        }
    }


    /**
     * 解法 3 · 回溯
     * 完整实现位于本题的 Java 文件。返回处 `return Math.abs(worker[0] - bike[0]) + Math.abs(worker[1] - bike[1])` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1066.java
     */
    public static class Method3 {
        public static class Solution {
        int minSum = Integer.MAX_VALUE;

        public int assignBikes(int[][] workers, int[][] bikes) {
            backtracking(workers, bikes, 0, new boolean[bikes.length], 0);
            return minSum;
        }

        private void backtracking(
                int[][] workers,
                int[][] bikes,
                int workersIndex,
                boolean[] bikesAssigned,
                int currentSum) {
            if (workersIndex >= workers.length) {
                minSum = Math.min(minSum, currentSum);
                return;
            }

            if (currentSum > minSum) {
                return;
            }

            for (int j = 0; j < bikes.length; j++) {
                if (!bikesAssigned[j]) {
                    bikesAssigned[j] = true;
                    backtracking(
                            workers,
                            bikes,
                            workersIndex + 1,
                            bikesAssigned,
                            currentSum + dist(workers[workersIndex], bikes[j]));
                    bikesAssigned[j] = false;
                }
            }
        }

        private int dist(int[] worker, int[] bike) {
            return Math.abs(worker[0] - bike[0]) + Math.abs(worker[1] - bike[1]);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1066, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1066,\"name\":\"assignBikes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0],[2,1]],[[1,2],[3,3]]],\"expected\":6},{\"inputs\":[[[0,0],[1,1],[2,0]],[[1,0],[2,2],[2,1]]],\"expected\":4},{\"inputs\":[[[0,0],[1,0],[2,0],[3,0],[4,0]],[[0,999],[1,999],[2,999],[3,999],[4,999]]],\"expected\":4995}]}";
}
