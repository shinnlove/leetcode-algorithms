package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 365 · 水壶问题 / Water and Jug Problem · Medium
 * 配套笔记  ../LT_0365_数学与数论_水壶问题.md
 * 手算样例 1（参数列表 → 参考结果）  [3,5,4] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #710
 * https://leetcode.cn/problems/water-and-jug-problem/
 * DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0365.Water%20and%20Jug%20Problem/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/365.%20Water%20and%20Jug%20Problem
 */
public class LT0365WaterAndJugProblem {
    public boolean canMeasureWater(int jug1Capacity, int jug2Capacity, int targetCapacity) {
        return new Method1.Solution().canMeasureWater(jug1Capacity, jug2Capacity, targetCapacity);
    }

    public boolean canMeasureWaterV2(int jug1Capacity, int jug2Capacity, int targetCapacity) {
        return new Method2.Solution().canMeasureWater(jug1Capacity, jug2Capacity, targetCapacity);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 两壶容量 $x,y$，问能否得到总量 $z$。贝祖定理给出 $z$ 为 $\gcd$ 的倍数即可，也可用状态搜索验证。状态数为 $O(xy)$，容量不大时可行。 $dfs(i,j)$ 表示两壶当前水量。已访问则失败；某一壶或总和为 $z$ 则成功。否则尝试加满、倒空、相互倾倒。从 $(0,0)$ 出发。 我们不妨记 $jug1Capacity$ 为 $x$, $jug2Capacity$ 为 $y$, $targetCapacity$ 为 $z$。 接下来，我们设计一个函数 $dfs(i, j)$，表示当前 $jug1$ 中有 $i$ 升水， $jug2$ 中有 $j$ 升水，是否可以得到 $z$ 升水。 函数 $dfs(i, j)$ 的执行过程如下： - 如果 $(i, j)$ 已经被访问过，返回 $false$。 - 如果 $i = z$ 或者 $j = z$ 或者 $i + j = z$，返回 $true$。
     * 时间复杂度 O(x + y)，空间复杂度 O(x + y)。其中 x 和 y 分别为 jug1Capacity 和 jug2Capacity。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0365.Water%20and%20Jug%20Problem/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Set<Long> vis = new HashSet<>();
            private int x, y, z;

            public boolean canMeasureWater(int jug1Capacity, int jug2Capacity, int targetCapacity) {
                // 两壶容量 x,y，问能否得到总量 z。贝祖定理给出 z 为 \gcd 的倍数即可，也可用状态搜索验证。状态数为 O(xy)，容量不大时可行。 dfs(i,j) 表示两壶当前水量。已访问则失败；某一壶或总和为 z 则成功。否则尝试加满、倒空、相互倾倒。从 (0,0) 出发。
                x = jug1Capacity;
                y = jug2Capacity;
                z = targetCapacity;
                return dfs(0, 0);
            }

            private boolean dfs(int i, int j) {
                // 样例 1 中，观察本行执行后 st 的变化（节选）  0 → 3000000 → 3000000 → 3000005。
                long st = f(i, j);
                if (!vis.add(st)) {
                    return false;
                }
                if (i == z || j == z || i + j == z) {
                    return true;
                }
                if (dfs(x, j) || dfs(i, y) || dfs(0, j) || dfs(i, 0)) {
                    return true;
                }
                int a = Math.min(i, y - j);
                int b = Math.min(j, x - i);
                return dfs(i - a, j + a) || dfs(i + b, j - b);
            }

            private long f(int i, int j) {
                return i * 1000000L + j;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/365.%20Water%20and%20Jug%20Problem
     */
    public static class Method2 {
        public static class Solution {
          public boolean canMeasureWater(int jug1Capacity, int jug2Capacity, int targetCapacity) {
            return targetCapacity == 0 || jug1Capacity + jug2Capacity >= targetCapacity &&
                                              targetCapacity % gcd(jug1Capacity, jug2Capacity) == 0;
          }

          private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(365, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":365,\"name\":\"canMeasureWater\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,5,4],\"expected\":true},{\"inputs\":[2,6,5],\"expected\":false},{\"inputs\":[1,2,3],\"expected\":true}]}";
}
