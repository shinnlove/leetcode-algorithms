package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 134 · 加油站 / Gas Station · Medium
 * 配套笔记  ../LT_0134_贪心_加油站.md
 * 当前油量负时可淘汰整段候选起点，总油量决定是否可行。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],[3,4,5,1,2]] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #118
 * https://leetcode.cn/problems/gas-station/
 * 从任意起点开始遍历、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0134.Gas%20Station/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/gas-station.md
 */
public class LT0134GasStation {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        return new Method1.Solution().canCompleteCircuit(gas, cost);
    }

    public int canCompleteCircuitV2(int[] gas, int[] cost) {
        return new Method2.Solution().canCompleteCircuit(gas, cost);
    }

    public int canCompleteCircuitV3(int[] gas, int[] cost) {
        return new Method3.Solution().canCompleteCircuit(gas, cost);
    }

    /**
     * 解法 1 · 从任意起点开始遍历
     * 问能否走完一圈以及从哪一站出发。 $n≤ 10^5$，从每个起点模拟一圈是 $O(n^2)$。总油量小于总消耗则无解。 从某站出发油量为负，说明起点必须更靠前才能「补贴」这段亏空。代码从末站起向前扩起点、向后扩终点，亏空时把 $i$ 左移补油，每个站进出一次，最后看剩余是否非负。 我们用 $i$, $j$ 分别标记起点和终点，用 $s$ 表示当前剩余汽油，而 $cnt$ 表示当前行驶过的加油站数量。初始时，我们将起点设在最后一个位置，即 $i=n-1$。 开始行驶，移动 $j$。若发现当前剩余汽油小于 $0$，说明当前 $i$ 作为起点不符合要求，我们将起点 $i$ 循环左移，并且更新剩余汽油，直至剩余汽油是非负数。 当行驶过的加油站数量达到 $n$ 时，结束行驶过程。若此时剩余汽油 $s$ 仍然小于 $0$，说明不存在这样的起点，返回 $-1$。否则，返回起点 $i$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 表示加油站的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0134.Gas%20Station/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int canCompleteCircuit(int[] gas, int[] cost) {
                // 问能否走完一圈以及从哪一站出发。 n\le 10^5，从每个起点模拟一圈是 O(n^2)。总油量小于总消耗则无解。 从某站出发油量为负，说明起点必须更靠前才能「补贴」这段亏空。代码从末站起向前扩起点、向后扩终点，亏空时把 i 左移补油，每个站进出一次，最后看剩余是否非负。
                int n = gas.length;
                int i = n - 1, j = n - 1;
                int cnt = 0, s = 0;
                while (cnt < n) {
                    // 1. 本轮对 s 的贡献是 gas[j] - cost[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += gas[j] - cost[j];
                    ++cnt;
                    j = (j + 1) % n;
                    while (s < 0 && cnt < n) {
                        --i;
                        // 2. 本轮对 s 的贡献是 gas[i] - cost[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += gas[i] - cost[i];
                        ++cnt;
                    }
                }
                return s < 0 ? -1 : i;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * We need to find a gas station index from which we can complete the full circular route without the gas tank ever becoming negative. Instead of simulating the trip from every station (brute force), this approach uses two pointers to narrow down the possible starting station efficiently. Think of the route as a circle that we are trying to “cover” from both ends: - `start` moves backward from the end of the array - `end` move…
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/gas-station.md
     */
    public static class Method2 {
        public static class Solution {
            public int canCompleteCircuit(int[] gas, int[] cost) {
                int n = gas.length;
                int start = n - 1, end = 0;
                int tank = gas[start] - cost[start];
                // 1. 边界自测  令 start 恰好等于 end，不会进入循环体。若改变比较符号，最小反例是什么？
                while (start > end) {
                    if (tank < 0) {
                        start--;
                        tank += gas[start] - cost[start];
                    } else {
                        // 2. 样例 1 中，观察本行执行后 tank 的变化（节选）  1 → -1 → 0。
                        tank += gas[end] - cost[end];
                        end++;
                    }
                }
                return tank >= 0 ? start : -1;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We need to find a starting gas station index such that we can travel around the entire circle exactly once without the gas tank ever going negative. The most direct (brute force) idea is: - try starting from every station `i` - simulate the trip around the circle - if at any point the tank becomes negative, that start index fails - if we return back to `i` successfully, then `i` is a valid answer At each station: - we gain …
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/gas-station.md
     */
    public static class Method3 {
        public static class Solution {
            public int canCompleteCircuit(int[] gas, int[] cost) {
                int n = gas.length;

                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 tank 的变化（节选）  -2 → -2 → -2 → 3。
                    int tank = gas[i] - cost[i];
                    if (tank < 0) continue;

                    int j = (i + 1) % n;
                    while (j != i) {
                        tank += gas[j] - cost[j];
                        if (tank < 0) break;
                        j = (j + 1) % n;
                    }

                    if (j == i) return i;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(134, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":134,\"name\":\"canCompleteCircuit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],[3,4,5,1,2]],\"expected\":3},{\"inputs\":[[2,3,4],[3,4,3]],\"expected\":-1}]}";
}
