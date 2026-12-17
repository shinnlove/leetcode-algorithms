package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 853 · 车队 / Car Fleet · Medium
 * 配套笔记  ../LT_0853_栈与队列_车队.md
 * 先按位置排序，追上前车后合并为一个车队。
 * 手算样例 1（参数列表 → 参考结果）  [12,[10,8,0,5,3],[2,4,1,1,3]] → 3
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #495
 * https://leetcode.cn/problems/car-fleet/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0853.Car%20Fleet/README.md
 */
public class LT0853CarFleet {
    public int carFleet(int target, int[] position, int[] speed) {
        return new Method1.Solution().carFleet(target, position, speed);
    }

    /**
     * 解法 1 · 排序
     * 靠近终点的车不能被后方超越，后方若更早到达则会追上并成同一车队。 $n≤ 10^5$，模拟超车过程过慢。 按位置从近到远看到达时间：若当前车用时大于前方车队用时，则自成一队并更新车队时间；否则并入前方。车队数即答案。 我们将车辆按照位置降序排序，这样我们只需要比较相邻两辆车的到达时间即可。 我们初始化一个变量 $pre$ 表示上一辆车到达终点的时间，如果当前车辆到达终点的时间大于 $pre$，说明当前车辆无法追上前面的车辆，因此需要另外开一个车队，否则当前车辆会与前面的车辆组成一个车队。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是车辆的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0853.Car%20Fleet/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int carFleet(int target, int[] position, int[] speed) {
                // 靠近终点的车不能被后方超越，后方若更早到达则会追上并成同一车队。 n\le 10^5，模拟超车过程过慢。 按位置从近到远看到达时间：若当前车用时大于前方车队用时，则自成一队并更新车队时间；否则并入前方。车队数即答案。
                int n = position.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                Arrays.sort(idx, (i, j) -> position[j] - position[i]);
                int ans = 0;
                double pre = 0;
                for (int i : idx) {
                    double t = 1.0 * (target - position[i]) / speed[i];
                    // 1. 边界自测  令 t 恰好等于 pre，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (t > pre) {
                        ++ans;
                        // 2. 样例 1 中，观察本行执行后 pre 的变化（节选）  1.0 → 7.0 → 12.0。
                        pre = t;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 栈
     * Cars that start closer to the target are processed first. For each car, we compute the time it will take to reach the target. If a car behind reaches the target no faster than the car in front, it will eventually catch up and join the same fleet. So we only keep the car’s time if it forms a new fleet; otherwise, it merges with the previous one. Using a stack helps us easily compare each car’s time with the fleet ahead of it.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-fleet.md
     */
    public static class Method2 {
        public static class Solution {
            public int carFleet(int target, int[] position, int[] speed) {
                int[][] pair = new int[position.length][2];
                for (int i = 0; i < position.length; i++) {
                    pair[i][0] = position[i];
                    pair[i][1] = speed[i];
                }
                Arrays.sort(pair, (a, b) -> Integer.compare(b[0], a[0]));
                Stack<Double> stack = new Stack<>();
                for (int[] p : pair) {
                    // 样例 1 中，观察本行执行后 stack 的变化（节选）  [1.0] → [1.0,1.0] → [1.0,7.0] → [1.0,7.0,3.0]。
                    stack.push((double) (target - p[0]) / p[1]);
                    if (stack.size() >= 2 &&
                        stack.peek() <= stack.get(stack.size() - 2))
                    {
                        stack.pop();
                    }
                }
                return stack.size();
            }
        }
    }


    /**
     * 解法 3 · 正序遍历 + 栈
     * 本题的关键是什么？是距离、速度还是时间？ 一辆车虽然开得快，但可能离 $target$ 远，右边的车都已经开到 $target$ 了还没追上。 怎么判断能否在右边的车到达 $target$ 之前（或者恰好到达）追上右边的车？ 计算每辆车开到 $target$ 的用时。只要比右边的车更早（或者同时）到达 $target$，那么就能与右边的车组成一个车队（合并）。此外，这还说明右边的车更慢，所以合并时，相当于删除了左边的车。 按照位置排序后，从左到右遍历车。 把遍历过的车的用时保存在一个栈中，如果当前车的用时比栈顶大（或者相等），那么栈顶车就会在一定时间后与当前车合并，于是弹出栈顶。反复直到栈为空，或者栈顶车的用时严格大于当前车的用时。 最后，从栈底到栈顶，车的用时是严格递减的，每辆车都无法及时地追上其右边的车，无法合并。所以最终答案为栈的大小。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/89/b/853.md
     */
    public static class Method3 {
        public static class Solution {
            public int carFleet(int target, int[] position, int[] speed) {
                int[][] a = new int[position.length][2];
                for (int i = 0; i < position.length; i++) {
                    a[i] = new int[]{position[i], speed[i]};
                }
                Arrays.sort(a, (p, q) -> p[0] - q[0]);

                ArrayDeque<Double> st = new ArrayDeque<>();
                for (int[] p : a) {
                    double t = (double) (target - p[0]) / p[1];
                    while (!st.isEmpty() && st.peek() <= t) {
                        st.pop(); // 栈顶车追上当前车，与当前车合并（删除栈顶车）
                    }
                    // 样例 1 中，观察本行执行后 st 的变化（节选）  [12.0] → [3.0,12.0] → [7.0,12.0] → [1.0,7.0,12.0]。
                    st.push(t);
                }
                return st.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(853, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":853,\"name\":\"carFleet\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,[10,8,0,5,3],[2,4,1,1,3]],\"expected\":3},{\"inputs\":[10,[3],[3]],\"expected\":1},{\"inputs\":[100,[0,2,4],[4,2,1]],\"expected\":1}]}";
}
