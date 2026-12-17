package com.shinnlove.springall.algorithm.leetcode.math_20.geometry;
import java.util.Arrays;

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
 * LeetCode 587 · 安装栅栏 / Erect the Fence · Hard
 * 配套笔记  ../LT_0587_数学与数论_安装栅栏.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]] → [[1,1],[2,0],[3,3],[2,4],[4,2]]
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1635
 * https://leetcode.cn/problems/erect-the-fence/
 * Andrew 算法、排序、哈希集合、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0587.Erect%20the%20Fence/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/587.%20Erect%20the%20Fence
 */
public class LT0587ErectTheFence {
    public int[][] outerTrees(int[][] trees) {
        return new Method1.Solution().outerTrees(trees);
    }

    public int[][] outerTreesV2(int[][] trees) {
        return new Method2.Solution().outerTrees(trees);
    }

    /**
     * 解法 1 · Andrew 算法
     * 围栏是点集的凸包。 $n$ 不大时 Jarvis 可以，Andrew 扫描在排序后线性围一圈，更稳。边上的点也要留下，因此叉积用严格 $<0$ 才弹出，共线点保留。 按坐标排序后先走下凸壳，再用访问标记走上凸壳，避免重复。最后弹出起点。点数少于 $4$ 时全部返回。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0587.Erect%20the%20Fence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] outerTrees(int[][] trees) {
                int n = trees.length;
                // 边界自测  令 n 恰好等于 4，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n < 4) {
                    return trees;
                }
                Arrays.sort(trees, (a, b) -> { return a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]; });
                boolean[] vis = new boolean[n];
                int[] stk = new int[n + 10];
                int cnt = 1;
                for (int i = 1; i < n; ++i) {
                    while (cnt > 1 && cross(trees[stk[cnt - 1]], trees[stk[cnt - 2]], trees[i]) < 0) {
                        vis[stk[--cnt]] = false;
                    }
                    vis[i] = true;
                    stk[cnt++] = i;
                }
                int m = cnt;
                for (int i = n - 1; i >= 0; --i) {
                    if (vis[i]) {
                        continue;
                    }
                    while (cnt > m && cross(trees[stk[cnt - 1]], trees[stk[cnt - 2]], trees[i]) < 0) {
                        --cnt;
                    }
                    stk[cnt++] = i;
                }
                int[][] ans = new int[cnt - 1][2];
                for (int i = 0; i < ans.length; ++i) {
                    ans[i] = trees[stk[i]];
                }
                return ans;
            }

            private int cross(int[] a, int[] b, int[] c) {
                return (b[0] - a[0]) * (c[1] - b[1]) - (b[1] - a[1]) * (c[0] - b[0]);
            }
        }
    }

    /**
     * 解法 2 · 排序、哈希集合、栈
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/587.%20Erect%20the%20Fence
     */
    public static class Method2 {
        // Monotone Chain
        public static class Solution {
          public int[][] outerTrees(int[][] trees) {
            Stack<int[]> hull = new Stack<>();

            Arrays.sort(
                trees,
                Comparator.comparingInt((int[] tree) -> tree[0]).thenComparingInt((int[] tree) -> tree[1]));

            // Build the lower hull: left-to-right scan.
            for (int[] tree : trees) {
              while (hull.size() > 1 && cross(hull.peek(), hull.get(hull.size() - 2), tree) > 0)
                hull.pop();
              // 样例 1 中，观察本行执行后 hull 的变化（节选）  [[1,1]] → [[1,1],[2,0]] → [[1,1],[2,2]] → [[1,1],[2,4]]。
              hull.push(tree);
            }
            hull.pop();

            // Build the upper hull: right-to-left scan.
            for (int i = trees.length - 1; i >= 0; --i) {
              while (hull.size() > 1 && cross(hull.peek(), hull.get(hull.size() - 2), trees[i]) > 0)
                hull.pop();
              hull.push(trees[i]);
            }

            // Remove the redundant elements from the stack.
            return new HashSet<>(hull).stream().toArray(int[][] ::new);
          }

          private int cross(int[] p, int[] q, int[] r) {
            return (q[1] - p[1]) * (r[0] - q[0]) - (q[0] - p[0]) * (r[1] - q[1]);
          }
        }
    }


    /**
     * 解法 3 · 计数表
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0587_erect_the_fence/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static final int MAX = 100;

            public int[][] outerTrees(int[][] trees) {
                int n = trees.length;
                // 1. 边界自测  令 n 恰好等于 2，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (n <= 2) {
                    return trees;
                }
                radixSort2D(trees);
                int[][] st = new int[n * 2][];
                int idx = 0;
                for (int[] t : trees) {
                    while (idx > 1 && polarOrder(st[idx - 2], st[idx - 1], t) < 0) {
                        // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  3 → 2 → 2。
                        idx--;
                    }
                    st[idx++] = t;
                }
                for (int i = n - 1; i >= 0; i--) {
                    while (idx > 1 && polarOrder(st[idx - 2], st[idx - 1], trees[i]) < 0) {
                        idx--;
                    }
                    st[idx++] = trees[i];
                }
                return Arrays.stream(st, 0, idx).distinct().toArray(int[][]::new);
            }

            private void radixSort2D(int[][] trees) {
                int[][] aux = new int[trees.length][];
                for (int p = 1; p >= 0; p--) {
                    int[] count = new int[MAX + 2];
                    for (int[] t : trees) {
                        count[t[p] + 1]++;
                    }
                    for (int c = 0; c <= MAX; c++) {
                        count[c + 1] += count[c];
                    }
                    for (int[] t : trees) {
                        aux[count[t[p]]++] = t;
                    }
                    System.arraycopy(aux, 0, trees, 0, trees.length);
                }
            }

            private int polarOrder(int[] p, int[] q, int[] r) {
                return (q[0] - p[0]) * (r[1] - q[1]) - (q[1] - p[1]) * (r[0] - q[0]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(587, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":587,\"name\":\"outerTrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]],\"expected\":[[1,1],[2,0],[3,3],[2,4],[4,2]]},{\"inputs\":[[[1,2],[2,2],[4,2]]],\"expected\":[[4,2],[2,2],[1,2]]}]}";
}
