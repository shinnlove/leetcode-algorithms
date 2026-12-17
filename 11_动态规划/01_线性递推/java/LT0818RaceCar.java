package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 818 · 赛车 / Race Car · Hard
 * 配套笔记  ../LT_0818_动态规划_赛车.md
 * 手算样例 1（参数列表 → 参考结果）  [3] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1525
 * https://leetcode.cn/problems/race-car/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0818.Race%20Car/README.md
 */
public class LT0818RaceCar {
    public int racecar(int target) {
        return new Method1.Solution().racecar(target);
    }

    /**
     * 解法 1 · 动态规划
     * 指令序列对应在数轴上加速或掉头，目标位置可达 $10^4$，直接 BFS 状态（位置、速度）偏多。注意到连续 $k$ 次 A 到达 $2^k-1$，任何目标都可由「越过再回头」或「中途回头再加速」拼成。 令 $dp[i]$ 为到达位置 $i$ 的最少指令。若 $i=2^k-1$ 则恰好 $k$ 次 A；否则比较「冲到 $2^k-1$ 再回头」以及在第 $k-1$ 次加速后提前回头走 $j$ 步再折返的代价，取最小。
     * 时间复杂度 O(n log n)。其中 n 为 target。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0818.Race%20Car/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int racecar(int target) {
                int[] dp = new int[target + 1];
                for (int i = 1; i <= target; ++i) {
                    int k = 32 - Integer.numberOfLeadingZeros(i);
                    // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    if (i == (1 << k) - 1) {
                        dp[i] = k;
                        continue;
                    }
                    dp[i] = dp[(1 << k) - 1 - i] + k + 1;
                    for (int j = 0; j < k; ++j) {
                        dp[i] = Math.min(dp[i], dp[i - (1 << (k - 1)) + (1 << j)] + k - 1 + j + 2);
                    }
                }
                // 2. 需要交出的状态是 dp[target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[target];
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0818_race_car/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int racecar(int target) {
                Queue<int[]> queue = new LinkedList<>();
                queue.add(new int[] {0, 1, 0});
                while (!queue.isEmpty()) {
                    int[] arr = queue.poll();
                    if (arr[0] == target) {
                        // 需要交出的状态是 arr[2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                        return arr[2];
                    }
                    queue.add(new int[] {arr[0] + arr[1], 2 * arr[1], 1 + arr[2]});
                    if ((arr[0] + arr[1]) > target && arr[1] > 0) {
                        queue.add(new int[] {arr[0], -1, 1 + arr[2]});
                    }
                    if ((arr[0]) + arr[1] < target && (arr[1] < 0)) {
                        queue.add(new int[] {arr[0], 1, 1 + arr[2]});
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合、队列
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/20-graph/Dijkstra%20%E7%AE%97%E6%B3%95/0818-race-car/src/Solution4.java
     */
    public static class Method3 {
        public static class Solution {

            // 方法三：暴力BFS

            public int racecar(int target) {
                State initState = new State(0, 1);
                Queue<State> queue = new LinkedList<>();
                queue.add(initState);

                Set<State> visited = new HashSet<>(Math.max(target, 64));
                visited.add(initState);

                int count = 0;
                while (!queue.isEmpty()) {
                    // 1. 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2。
                    int size = queue.size();
                    for (int i = 0; i < size; i++) {
                        State state = queue.poll();
                        State[] nextStates = state.move();
                        if (nextStates[0].getPosition() == target) {
                            return count + 1;
                        }

                        // 剪枝
                        if (nextStates[0].getPosition() < 0) {
                            continue;
                        }

                        // 去重
                        if (!visited.contains(nextStates[0])) {
                            queue.add(nextStates[0]);
                            visited.add(nextStates[0]);
                        }
                        if (!visited.contains(nextStates[1])) {
                            queue.add(nextStates[1]);
                            visited.add(nextStates[1]);
                        }
                    }
                    // 2. 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += 1;
                }
                return -1;
            }

            private class State {

                private int position;
                private int speed;

                public State(int position, int speed) {
                    this.position = position;
                    this.speed = speed;
                }

                public int getPosition() {
                    return position;
                }

                public State[] move() {
                    return new State[]{
                            new State(position + speed, speed * 2),
                            new State(position, speed > 0 ? -1 : 1),
                    };
                }

                @Override
                public boolean equals(Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null || getClass() != o.getClass()) {
                        return false;
                    }
                    State that = (State) o;
                    return position == that.position && speed == that.speed;
                }

                @Override
                public int hashCode() {
                    return position + speed * speed * 500000;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(818, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":818,\"name\":\"racecar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":2},{\"inputs\":[6],\"expected\":5}]}";
}
