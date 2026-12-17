package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 1109 · 航班预订统计 / Corporate Flight Bookings · Medium
 * 配套笔记  ../LT_1109_前后缀与差分_航班预订统计.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,10],[2,3,20],[2,5,25]],5] → [10,55,45,25,25]
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #908
 * https://leetcode.cn/problems/corporate-flight-bookings/
 * 差分数组、树状数组 + 差分思想
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1109.Corporate%20Flight%20Bookings/README.md
 */
public class LT1109CorporateFlightBookings {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        return new Method1.Solution().corpFlightBookings(bookings, n);
    }

    public int[] corpFlightBookingsV2(int[][] bookings, int n) {
        return new Method2.Solution().corpFlightBookings(bookings, n);
    }

    /**
     * 解法 1 · 差分数组
     * 每次预订给闭区间 $[first,last]$ 加上同一增量。若对区间内每个航班逐格修改，总时间与区间长度之和成正比，最坏达 $O(nm)$。 差分数组在左端点 $+seats$、在 $last+1$ 处 $-seats$，把一次区间更新降为两次单点操作；最后对差分数组求前缀和，即还原每个航班的座位数。 我们注意到，每一次预订都是在某个区间 `[first, last]` 内的所有航班上预订了 $seats$ 个座位。因此，我们可以利用差分数组的思想，对于每一次预订，将 $first$ 位置的数加上 $seats$，将 `last + 1` 位置的数减去 $seats$。最后，对差分数组求前缀和，即可得到每个航班预定的座位总数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为航班数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1109.Corporate%20Flight%20Bookings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] corpFlightBookings(int[][] bookings, int n) {
                // 每次预订给闭区间 [first,last] 加上同一增量。若对区间内每个航班逐格修改，总时间与区间长度之和成正比，最坏达 O(nm)。 差分数组在左端点 +seats、在 last+1 处 -seats，把一次区间更新降为两次单点操作；最后对差分数组求前缀和，即还原每个航班的座位数。
                int[] ans = new int[n];
                for (int[] e : bookings) {
                    // 1. 样例 1 中，观察本行执行后 first 的变化（节选）  1 → 2 → 2。
                    int first = e[0], last = e[1], seats = e[2];
                    ans[first - 1] += seats;
                    // 2. 边界自测  令 last 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (last < n) {
                        ans[last] -= seats;
                    }
                }
                for (int i = 1; i < n; ++i) {
                    ans[i] += ans[i - 1];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 树状数组 + 差分思想
     * 方法一的差分数组依赖最后一次整体前缀和，适合离线出答案。树状数组把「单点加、前缀查」均做到 $O(log n)$：对 $first$ 加、 $last+1$ 减后，查询位置 $i$ 的前缀和即航班 $i$ 的座位数。本题无需在线查询，渐近略慢，作为区间更新的另一种实现。 我们也可以利用树状数组，结合差分的思想，来实现上述操作。我们可以将每一次预订看作是在某个区间 `[first, last]` 内的所有航班上预订了 `seats` 个座位。因此，我们可以对每一次预订，对树状数组的 $first$ 位置加上 `seats`，对树状数组的 `last + 1` 位置减去 `seats`。最后，对树状数组每个位置求前缀和，即可得到每个航班预定的座位总数。 以下是树状数组的基本介绍： 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为航班数。 这两个操作的时间复杂度均为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1109.Corporate%20Flight%20Bookings/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] corpFlightBookings(int[][] bookings, int n) {
                // 方法一的差分数组依赖最后一次整体前缀和，适合离线出答案。树状数组把「单点加、前缀查」均做到 O(\log n)：对 first 加、 last+1 减后，查询位置 i 的前缀和即航班 i 的座位数。本题无需在线查询，渐近略慢，作为区间更新的另一种实现。
                BinaryIndexedTree tree = new BinaryIndexedTree(n);
                for (int[] e : bookings) {
                    // 1. 样例 1 中，观察本行执行后 first 的变化（节选）  1 → 2 → 2。
                    int first = e[0], last = e[1], seats = e[2];
                    tree.update(first, seats);
                    tree.update(last + 1, -seats);
                }
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = tree.query(i + 1);
                }
                return ans;
            }
        }

        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int delta) {
                while (x <= n) {
                    c[x] += delta;
                    x += x & -x;
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    // 2. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                    x -= x & -x;
                }
                return s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1109, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1109,\"name\":\"corpFlightBookings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,10],[2,3,20],[2,5,25]],5],\"expected\":[10,55,45,25,25]},{\"inputs\":[[[1,2,10],[2,2,15]],2],\"expected\":[10,25]}]}";
}
