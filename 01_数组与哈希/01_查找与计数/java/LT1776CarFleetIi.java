package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Deque;
import java.util.LinkedList;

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
 * LeetCode 1776 · 车队 II / Car Fleet II · Hard
 * 配套笔记  ../LT_1776_数组与哈希_车队_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,1],[4,3],[7,2]]] → [1.0,-1.0,3.0,-1.0]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1334
 * https://leetcode.cn/problems/car-fleet-ii/
 * 栈、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1776.Car%20Fleet%20II/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/230/d/1776.md
 */
public class LT1776CarFleetIi {
    public double[] getCollisionTimes(int[][] cars) {
        return new Method1.Solution().getCollisionTimes(cars);
    }

    public double[] getCollisionTimesV2(int[][] cars) {
        return new Method2.Solution().getCollisionTimes(cars);
    }

    /**
     * 解法 1 · 栈
     * 车向右开，追上右车后并入更慢的车队。一辆车与谁相撞只取决于它右边的车。 $n$ 较大，需线性结构。 从右往左维护「右边尚未被更慢车消化」的候选栈。栈顶比当前车慢才可能被追上；若相撞时刻晚于栈顶自己再相撞的时刻，则栈顶会先消失，应弹出。 弹出后若栈空则永不追及，否则记录与栈顶的相撞时刻并把当前车入栈。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为车辆数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1776.Car%20Fleet%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double[] getCollisionTimes(int[][] cars) {
                int n = cars.length;
                double[] ans = new double[n];
                Arrays.fill(ans, -1.0);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty()) {
                        int j = stk.peek();
                        if (cars[i][1] > cars[j][1]) {
                            double t = (cars[j][0] - cars[i][0]) * 1.0 / (cars[i][1] - cars[j][1]);
                            if (ans[j] < 0 || t <= ans[j]) {
                                ans[i] = t;
                                break;
                            }
                        }
                        stk.pop();
                    }
                    // 样例 1 中，观察本行执行后 stk 的变化（节选）  [3] → [2,3] → [1] → [0,1]。
                    stk.push(i);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 设从左到右有四辆车 $A,B,C,D$。如果 $B$ 与 $C$ 的相遇用时比 $C$ 与 $D$ 的相遇用时还长，那么可以得到如下结论： 1. $B$ 一定不会与 $C$ 相遇（$C$ 已经与 $D$ 合并成一个车队，可以视作删除了 $C$）。 2. 对于在 $B$ 左边的车 $A$，就算 $A$ 的车速很快，它也必须先与 $B$ 相遇。而一旦 $A$ 与 $B$ 合并，合并后的车速就是 $B$ 的车速。由结论 1 可知，$A$ 不会再与 $C$ 相遇。 3. 综上，$C$ 对于 $B$ 及其左边的所有车来说都不再是有效的相遇对象，可以直接从候选车辆中删除。 具体地，倒着遍历 $cars$，同时用栈维护遍历过的车的下标。 对于车 $i$ 与栈顶车 $j$： - 如果 $i$ 比 $j$ 的车速更慢（或者相等），那么车 $i$ 无法与车 $j$ 相遇，弹出栈顶，继续循环。
     * 时间复杂度：O(n)，其中 n 是 cars 的长度。虽然我们写了个二重循环，但站在每个下标的视角看，一个下标在二重循环中最多入栈出栈各一次，因此总循环次数是 O(n)，所以时间复杂度是 O(n)。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/230/d/1776.md
     */
    public static class Method2 {
        public static class Solution {
            public double[] getCollisionTimes(int[][] cars) {
                // 更快的写法见【Java 数组】
                double[] ans = new double[cars.length];
                ArrayDeque<Integer> st = new ArrayDeque<>(); // 栈底用时长，栈顶用时短

                for (int i = cars.length - 1; i >= 0; i--) {
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  7 → 4 → 2 → 1。
                    int p = cars[i][0];
                    int v = cars[i][1];
                    while (!st.isEmpty()) {
                        int j = st.peek();
                        int w = cars[j][1];
                        // 2. 边界自测  令 v 恰好等于 w，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (v > w) {
                            double t = (double) (cars[j][0] - p) / (v - w);
                            if (ans[j] < 0 || t <= ans[j]) { // 车 i 与车 j 相遇
                                ans[i] = t;
                                break;
                            }
                        }
                        // 车 j 已合并（删除）
                        st.pop();
                    }
                    if (st.isEmpty()) { // 车 i 不会与下一辆车相遇
                        ans[i] = -1;
                    }
                    st.push(i);
                }

                return ans;
            }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1776_car_fleet_ii/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public double[] getCollisionTimes(int[][] cars) {
                Deque<Integer> stack = new LinkedList<>();
                int n = cars.length;
                double[] ans = new double[n];
                for (int i = n - 1; i >= 0; i--) {
                    ans[i] = -1.0;
                    int[] presentCar = cars[i];
                    // 1. 样例 1 中，观察本行执行后 presentCarSpeed 的变化（节选）  2 → 3 → 1 → 2。
                    int presentCarSpeed = presentCar[1];
                    while (!stack.isEmpty()) {
                        int previousCar = stack.peekLast();
                        int previousCarSpeed = cars[previousCar][1];
                        // 2. 边界自测  令 presentCarSpeed 恰好等于 previousCarSpeed，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (presentCarSpeed > previousCarSpeed
                                && (ans[previousCar] == -1.0
                                        || catchTime(cars, i, previousCar) <= ans[previousCar])) {
                            ans[i] = catchTime(cars, i, previousCar);
                            break;
                        }
                        stack.pollLast();
                    }
                    stack.offerLast(i);
                }
                return ans;
            }

            private double catchTime(int[][] cars, int presentCar, int previousCar) {
                int dist = cars[previousCar][0] - cars[presentCar][0];
                int speed = cars[presentCar][1] - cars[previousCar][1];
                return 1.0 * dist / speed;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1776, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1776,\"name\":\"getCollisionTimes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,1],[4,3],[7,2]]],\"expected\":[1.0,-1.0,3.0,-1.0]},{\"inputs\":[[[3,4],[5,4],[6,3],[9,1]]],\"expected\":[2.0,1.0,1.5,-1.0]}]}";
}
