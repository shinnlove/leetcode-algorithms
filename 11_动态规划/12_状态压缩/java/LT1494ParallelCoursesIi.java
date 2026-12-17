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
 * LeetCode 1494 · 并行课程 II / Parallel Courses II · Hard
 * 配套笔记  ../LT_1494_动态规划_并行课程_II.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[2,1],[3,1],[1,4]],2] → 3
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1297
 * https://leetcode.cn/problems/parallel-courses-ii/
 * 状态压缩 + BFS + 子集枚举、动态规划、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1494.Parallel%20Courses%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1494.%20Parallel%20Courses%20II
 */
public class LT1494ParallelCoursesIi {
    public int minNumberOfSemesters(int n, int[][] relations, int k) {
        return new Method1.Solution().minNumberOfSemesters(n, relations, k);
    }

    public int minNumberOfSemestersV2(int n, int[][] relations, int k) {
        return new Method2.Solution().minNumberOfSemesters(n, relations, k);
    }

    /**
     * 解法 1 · 状态压缩 + BFS + 子集枚举
     * $n≤ 15$，每学期至多修 $k$ 门且须满足先修。状态是已修课程的二进制集合，边权均为 $1$，最短学期数即 BFS 层数。 当前可修的是先修已全部完成且尚未修的课。若不超过 $k$ 门则全部修；否则枚举恰好 $k$ 门的子集入队。终点为除 $0$ 号空位外的全 $1$。
     * 时间复杂度 O(3^n)，空间复杂度 O(2^n)。其中 n 是题目给定的课程数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1494.Parallel%20Courses%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minNumberOfSemesters(int n, int[][] relations, int k) {
                int[] d = new int[n + 1];
                for (var e : relations) {
                    d[e[1]] |= 1 << e[0];
                }
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0});
                Set<Integer> vis = new HashSet<>();
                vis.add(0);
                while (!q.isEmpty()) {
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  [0,0] → [12,1] → [14,2] → [30,3]。
                    var p = q.pollFirst();
                    int cur = p[0], t = p[1];
                    if (cur == (1 << (n + 1)) - 2) {
                        return t;
                    }
                    int nxt = 0;
                    for (int i = 1; i <= n; ++i) {
                        if ((cur & d[i]) == d[i]) {
                            // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                            nxt |= 1 << i;
                        }
                    }
                    nxt ^= cur;
                    if (Integer.bitCount(nxt) <= k) {
                        if (vis.add(nxt | cur)) {
                            q.offer(new int[] {nxt | cur, t + 1});
                        }
                    } else {
                        int x = nxt;
                        while (nxt > 0) {
                            if (Integer.bitCount(nxt) == k && vis.add(nxt | cur)) {
                                q.offer(new int[] {nxt | cur, t + 1});
                            }
                            nxt = (nxt - 1) & x;
                        }
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 动态规划、位运算
     * 时间 O(2^n · n)，空间 O(2^n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1494.%20Parallel%20Courses%20II
     */
    public static class Method2 {
        public static class Solution {
          public int minNumberOfSemesters(int n, int[][] relations, int k) {
            // dp[i] := the minimum number of semesters to take the courses, where i is
            // the bitmask of the taken courses
            int[] dp = new int[1 << n];
            Arrays.fill(dp, n);
            // prereq[i] := the bitmask of all the dependencies of the i-th course
            int[] prereq = new int[n];

            for (int[] r : relations) {
              final int prevCourse = r[0] - 1;
              final int nextCourse = r[1] - 1;
              prereq[nextCourse] |= 1 << prevCourse;
            }

            dp[0] = 0; // Don't need time to finish 0 course.

            for (int i = 0; i < dp.length; ++i) {
              // the bitmask of all the courses can be taken
              int coursesCanBeTaken = 0;
              // Can take the j-th course if i contains all of j's prerequisites.
              for (int j = 0; j < n; ++j)
                if ((i & prereq[j]) == prereq[j])
                  // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                  coursesCanBeTaken |= 1 << j;
              // Don't take any course which is already taken.
              // (i represents set of courses that are already taken)
              coursesCanBeTaken &= ~i;
              // Enumerate every bitmask subset of `coursesCanBeTaken`.
              for (int s = coursesCanBeTaken; s > 0; s = (s - 1) & coursesCanBeTaken)
                if (Integer.bitCount(s) <= k)
                  // Any combination of courses (if <= k) can be taken now.
                  // i | s := combining courses taken with courses can be taken.
                  dp[i | s] = Math.min(dp[i | s], dp[i] + 1);
            }

            // 2. 需要交出的状态是 dp[(1 << n) - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[(1 << n) - 1];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1494, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1494,\"name\":\"minNumberOfSemesters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[2,1],[3,1],[1,4]],2],\"expected\":3},{\"inputs\":[5,[[2,1],[3,1],[4,1],[1,5]],2],\"expected\":4},{\"inputs\":[11,[],2],\"expected\":6}]}";
}
