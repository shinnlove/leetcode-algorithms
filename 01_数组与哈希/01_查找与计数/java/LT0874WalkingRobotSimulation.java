package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.TreeSet;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 874 · 模拟行走机器人 / Walking Robot Simulation · Medium
 * 配套笔记  ../LT_0874_数组与哈希_模拟行走机器人.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,-1,3],[]] → 25
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1591
 * https://leetcode.cn/problems/walking-robot-simulation/
 * 哈希表 + 模拟、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0874.Walking%20Robot%20Simulation/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/94/b/874.md
 */
public class LT0874WalkingRobotSimulation {
    public int robotSim(int[] commands, int[][] obstacles) {
        return new Method1.Solution().robotSim(commands, obstacles);
    }

    public int robotSimV2(int[] commands, int[][] obstacles) {
        return new Method2.Solution().robotSim(commands, obstacles);
    }

    /**
     * 解法 1 · 哈希表 + 模拟
     * 机器人按指令转向或前进，障碍物挡住一步则停在原地。指令与障碍均 $≤ 10^4$，逐步模拟即可，但障碍查询必须 $O(1)$。 障碍放入集合，方向用循环数组。前进时每一步先看下一格是否在集合中，更新最远欧氏距离平方。
     * 时间复杂度 O(C × n + m)，空间复杂度 O(m)。其中 C 表示每次可以移动的最大步数，而 n 和 m 分别表示数组 commands 和数组 obstacles 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0874.Walking%20Robot%20Simulation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int robotSim(int[] commands, int[][] obstacles) {
                int[] dirs = {0, 1, 0, -1, 0};
                Set<Long> s = new HashSet<>(obstacles.length);
                for (var e : obstacles) {
                    s.add(f(e[0], e[1]));
                }
                int ans = 0, k = 0;
                int x = 0, y = 0;
                for (int c : commands) {
                    if (c == -2) {
                        k = (k + 3) % 4;
                    } else if (c == -1) {
                        k = (k + 1) % 4;
                    } else {
                        while (c-- > 0) {
                            // 1. 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 0 → 0 → 0。
                            int nx = x + dirs[k], ny = y + dirs[k + 1];
                            if (s.contains(f(nx, ny))) {
                                break;
                            }
                            x = nx;
                            y = ny;
                            // 2. ans 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                            ans = Math.max(ans, x * x + y * y);
                        }
                    }
                }
                return ans;
            }

            private long f(int x, int y) {
                return x * 200001L + y;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 总体思路：模拟机器人行走的过程。一步一步走，如果下一步是障碍物，则停止移动，继续执行下一个命令。 怎么表示机器人移动的方向？ 我们可以用一个向量数组 $$ dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)] $$ 分别表示顺时针的上右下左（北东南西）四个方向。 用一个下标 $k$ 表示当前机器人的方向为 $dirs[k]$，初始 $k=0$，表示初始方向为上。 - 右转：也就是顺时针转 $90^\circ$，把 $k$ 增加一。如果 $k=4$，则绕回到 $dirs$ 数组的最左边，即 $k$ 更新为 $0$。我们可以把 $k$ 统一更新为 $(k+1)\bmod 4$，这样可以兼容 $k=3$ 加一后变成 $0$ 的情况。 - 左转：也就是逆时针转 $90^\circ$，把 $k$ 减少一。如果 $k=0$，则绕回到 $dirs$ 数组的最右边，即 $k$ 更新为 $3$。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/94/b/874.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // 上右下左（顺时针）

            public int robotSim(int[] commands, int[][] obstacles) {
                HashSet<Integer> obstacleSet = new HashSet<>(obstacles.length, 1); // 预分配空间
                final int OFFSET = (int) 3e4;
                for (int[] p : obstacles) {
                    // p 是两个 16 位整数，合并成一个 32 位整数
                    obstacleSet.add((p[0] + OFFSET) << 16 | (p[1] + OFFSET));
                }

                int x = 0;
                int y = 0;
                int k = 0;
                int ans = 0;
                for (int c : commands) {
                    if (c == -1) { // 右转
                        k = (k + 1) % 4;
                    } else if (c == -2) { // 左转
                        k = (k + 3) % 4;
                    } else { // 直行
                        while (c-- > 0) {
                            // 1. 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 0 → 0 → 0。
                            int nx = x + DIRS[k][0];
                            int ny = y + DIRS[k][1];
                            if (obstacleSet.contains((nx + OFFSET) << 16 | (ny + OFFSET))) {
                                break;
                            }
                            x = nx;
                            y = ny;
                        }
                        // 2. ans 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                        ans = Math.max(ans, x * x + y * y);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0874_walking_robot_simulation/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int robotSim(int[] commands, int[][] obstacles) {
                // 0=right, 1=up, 2=left, 3=down
                int direction = 1;
                int x = 0;
                int y = 0;
                int maxDis = 0;
                Map<Integer, TreeSet<Integer>> xMap = new HashMap<>(obstacles.length);
                Map<Integer, TreeSet<Integer>> yMap = new HashMap<>(obstacles.length);
                for (int[] xy : obstacles) {
                    xMap.computeIfAbsent(xy[0], k -> new TreeSet<>()).add(xy[1]);
                    yMap.computeIfAbsent(xy[1], k -> new TreeSet<>()).add(xy[0]);
                }
                for (int cmd : commands) {
                    if (cmd == -1) {
                        direction += 3;
                        direction %= 4;
                    } else if (cmd == -2) {
                        direction += 1;
                        direction %= 4;
                    } else {
                        Integer next = null;
                        switch (direction) {
                            case 0:
                                x = getXPlusOne(x, y, yMap, cmd, next);
                                break;
                            case 1:
                                y = getXPlusOne(y, x, xMap, cmd, next);
                                break;
                            case 2:
                                x = getXMinusOne(x, y, yMap, cmd, next);
                                break;
                            case 3:
                                y = getXMinusOne(y, x, xMap, cmd, next);
                                break;
                            default:
                                // error
                                break;
                        }
                        // maxDis 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                        maxDis = Math.max(maxDis, x * x + y * y);
                    }
                }
                return maxDis;
            }

            private int getXMinusOne(
                    int x, int y, Map<Integer, TreeSet<Integer>> yMap, int cmd, Integer next) {
                if (yMap.containsKey(y)) {
                    next = yMap.get(y).floor(x - 1);
                }
                if (next != null) {
                    x = Math.max(x - cmd, next + 1);
                } else {
                    x -= cmd;
                }
                return x;
            }

            private int getXPlusOne(
                    int x, int y, Map<Integer, TreeSet<Integer>> yMap, int cmd, Integer next) {
                if (yMap.containsKey(y)) {
                    next = yMap.get(y).ceiling(x + 1);
                }
                if (next != null) {
                    x = Math.min(x + cmd, next - 1);
                } else {
                    x += cmd;
                }
                return x;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(874, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":874,\"name\":\"robotSim\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,-1,3],[]],\"expected\":25},{\"inputs\":[[4,-1,4,-2,4],[[2,4]]],\"expected\":65},{\"inputs\":[[6,-1,-1,6],[]],\"expected\":36}]}";
}
