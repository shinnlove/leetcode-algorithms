package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 2463 · 最小移动总距离 / Minimum Total Distance Traveled · Hard
 * 配套笔记  ../LT_2463_动态规划_最小移动总距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,4,6],[[2,2],[6,2]]] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1895
 * https://leetcode.cn/problems/minimum-total-distance-traveled/
 * 记忆化搜索、记忆化、动态规划、排序、递推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2463.Minimum%20Total%20Distance%20Traveled/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2463.%20Minimum%20Total%20Distance%20Traveled
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/318/d/README.md
 */
public class LT2463MinimumTotalDistanceTraveled {
    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
        return new Method1.Solution().minimumTotalDistance(robot, factory);
    }

    public long minimumTotalDistanceV2(List<Integer> robot, int[][] factory) {
        return new Method2.Solution().minimumTotalDistance(robot, factory);
    }

    public long minimumTotalDistanceV3(List<Integer> robot, int[][] factory) {
        return new Method3.Solution().minimumTotalDistance(robot, factory);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 机器人与工厂各至多 $100$，需把机器人分配到工厂且不超容量。排序后相邻机器人应分给相邻工厂，否则交叉只会更差。 令 $dfs(i,j)$ 为从第 $i$ 个机器人、第 $j$ 个工厂起的最小路程：跳过该厂，或让该厂修连续 $0..limit$ 个机器人。记忆化后状态 $O(mn)$，转移乘上容量。
     * 时间复杂度 O(m^2n)，空间复杂度 O(mn)。其中 m 和 n 分别为机器人数量和工厂数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2463.Minimum%20Total%20Distance%20Traveled/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Long[][] f;
            private List<Integer> robot;
            private int[][] factory;

            public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
                Collections.sort(robot);
                Arrays.sort(factory, (a, b) -> a[0] - b[0]);
                this.robot = robot;
                this.factory = factory;
                f = new Long[robot.size()][factory.length];
                return dfs(0, 0);
            }

            private long dfs(int i, int j) {
                if (i == robot.size()) {
                    return 0;
                }
                if (j == factory.length) {
                    return Long.MAX_VALUE / 1000;
                }
                if (f[i][j] != null) {
                    // 1. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                long ans = dfs(i, j + 1);
                long t = 0;
                for (int k = 0; k < factory[j][1]; ++k) {
                    if (i + k == robot.size()) {
                        break;
                    }
                    t += Math.abs(robot.get(i + k) - factory[j][0]);
                    // 2. ans 是滚动维护的历史最小值。新候选 t + dfs(i + k + 1, j + 1) 不能改进时保留原值。
                    ans = Math.min(ans, t + dfs(i + k + 1, j + 1));
                }
                f[i][j] = ans;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、排序
     * 时间 O(／robot／^2／factory／)，空间 O(／robot／^2／factory／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2463.%20Minimum%20Total%20Distance%20Traveled
     */
    public static class Method2 {
        public static class Solution {
          public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
            Collections.sort(robot);
            Arrays.sort(factory, Comparator.comparingInt(a -> a[0]));
            long[][][] mem = new long[robot.size()][factory.length][robot.size()];
            return minimumTotalDistance(robot, factory, 0, 0, 0, mem);
          }

          private long minimumTotalDistance(List<Integer> robot, int[][] factory, int i, int j, int k,
                                            long[][][] mem) {
            if (i == robot.size())
              return 0;
            if (j == factory.length)
              return Long.MAX_VALUE;
            if (mem[i][j][k] > 0)
              // 需要交出的状态是 mem[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[i][j][k];
            final long skipFactory = minimumTotalDistance(robot, factory, i, j + 1, 0, mem);
            final int position = factory[j][0];
            final int limit = factory[j][1];
            final long useFactory = limit > k ? minimumTotalDistance(robot, factory, i + 1, j, k + 1, mem) +
                                                    Math.abs(robot.get(i) - position)
                                              : Long.MAX_VALUE / 2;
            return mem[i][j][k] = Math.min(skipFactory, useFactory);
          }
        }
    }

    /**
     * 解法 3 · 递推
     * - 时间复杂度：$O(nm^2)$，其中 $n$ 为 $factory$ 的长度，$m$ 为 $robot$ 的长度。 - 空间复杂度：$O(nm)$。 根据方法一，排序后，定义 $f[i][j]$ 表示前 $i$ 个工厂修复前 $j$ 个机器人的最小移动总距离。 枚举第 $i$ 个工厂修了 $k$ 个机器人，则有 $$ f[i][j] = min\limits_{k=0}^{min(j, limit[i])} f[i-1][j-k] + \sum_{p=j-k+1}^{j} |robot[p]-position[i]| $$ 代码实现时，第一个维度可以像 01 背包那样优化掉。
     * 时间复杂度：O(nm^2)，其中 n 为 factory 的长度，m 为 robot 的长度。 空间复杂度：O(m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/318/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
                Arrays.sort(factory, (a, b) -> a[0] - b[0]);
                Integer[] r = robot.toArray(Integer[]::new);
                // 1. 直接重排 r 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(r);
                int m = r.length;

                long[] f = new long[m + 1];
                Arrays.fill(f, Long.MAX_VALUE / 2);
                f[0] = 0;
                for (int[] fa : factory) {
                    for (int j = m; j > 0; j--) {
                        long cost = 0;
                        for (int k = 1; k <= Math.min(j, fa[1]); k++) {
                            cost += Math.abs(r[j - k] - fa[0]);
                            // 2. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[j] = Math.min(f[j], f[j - k] + cost);
                        }
                    }
                }
                // 3. 需要交出的状态是 f[m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2463, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2463,\"name\":\"minimumTotalDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,4,6],[[2,2],[6,2]]],\"expected\":4},{\"inputs\":[[1,-1],[[-2,1],[2,1]]],\"expected\":2}]}";
}
