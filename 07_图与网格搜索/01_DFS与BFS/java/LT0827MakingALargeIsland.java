package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.HashMap;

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
 * LeetCode 827 · 最大人工岛 / Making A Large Island · Hard
 * 配套笔记  ../LT_0827_图与网格搜索_最大人工岛.md
 * 先标记岛屿编号与面积，翻零时对相邻编号去重后求和。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,1]]] → 3
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #227
 * https://leetcode.cn/problems/making-a-large-island/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0827.Making%20A%20Large%20Island/README.md
 */
public class LT0827MakingALargeIsland {
    public int largestIsland(int[][] grid) {
        return new Method1.Solution().largestIsland(grid);
    }

    /**
     * 解法 1 · DFS
     * 最多把一个 $0$ 改成 $1$，求最大连通块。 $n≤ 500$，对每个 $0$ 做一次洪水填充会重复访问同一岛屿。 先 DFS 给每座岛编号并记下面积。再枚举每个 $0$，把其四邻不同岛的面积相加再加一。若全是 $1$，答案即最大岛面积。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为矩阵的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0827.Making%20A%20Large%20Island/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int root;
            private int[] cnt;
            private int[][] p;
            private int[][] grid;
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};

            public int largestIsland(int[][] grid) {
                n = grid.length;
                p = new int[n][n];
                this.grid = grid;
                cnt = new int[n * n + 1];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1 && p[i][j] == 0) {
                            ++root;
                            // 2. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                            ans = Math.max(ans, dfs(i, j));
                        }
                    }
                }
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 0) {
                            Set<Integer> s = new HashSet<>();
                            for (int k = 0; k < 4; ++k) {
                                int x = i + dirs[k];
                                int y = j + dirs[k + 1];
                                if (x >= 0 && x < n && y >= 0 && y < n) {
                                    // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  [2] → [1,2] → [1] → [1,2]。
                                    s.add(p[x][y]);
                                }
                            }
                            int t = 1;
                            for (int x : s) {
                                t += cnt[x];
                            }
                            // 4. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                            ans = Math.max(ans, t);
                        }
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                p[i][j] = root;
                ++cnt[root];
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k];
                    int y = j + dirs[k + 1];
                    if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 1 && p[x][y] == 0) {
                        dfs(x, y);
                    }
                }
                return cnt[root];
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 先标记各岛面积，再枚举翻转的格子，时间 O(mn)，区域编号、访问表或栈 O(mn)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0827_making_a_large_island/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int[] p;
            private int[] s;

            private void makeSet(int x, int y, int rl) {
                int a = x * rl + y;
                p[a] = a;
                s[a] = 1;
            }

            private void comb(int x1, int y1, int x2, int y2, int rl) {
                int a = find(x1 * rl + y1);
                int b = find(x2 * rl + y2);
                if (a == b) {
                    return;
                }
                if (s[a] < s[b]) {
                    int t = a;
                    a = b;
                    b = t;
                }
                p[b] = a;
                s[a] += s[b];
            }

            private int find(int a) {
                if (p[a] == a) {
                    return a;
                }
                // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[a] = find(p[a]);
                return p[a];
            }

            public int largestIsland(int[][] grid) {
                int rl = grid.length;
                int cl = grid[0].length;
                p = new int[rl * cl];
                s = new int[rl * cl];
                for (int i = 0; i < rl; i++) {
                    for (int j = 0; j < cl; j++) {
                        if (grid[i][j] == 0) {
                            continue;
                        }
                        makeSet(i, j, rl);
                        if (i > 0 && grid[i - 1][j] == 1) {
                            comb(i, j, i - 1, j, rl);
                        }
                        if (j > 0 && grid[i][j - 1] == 1) {
                            comb(i, j, i, j - 1, rl);
                        }
                    }
                }
                int m = 0;
                int t;
                HashMap<Integer, Integer> sz = new HashMap<>();
                for (int i = 0; i < rl; i++) {
                    for (int j = 0; j < cl; j++) {
                        if (grid[i][j] == 0) {
                            // find root, check if same and combine size
                            t = 1;
                            if (i > 0 && grid[i - 1][j] == 1) {
                                sz.put(find((i - 1) * rl + j), s[find((i - 1) * rl + j)]);
                            }
                            if (j > 0 && grid[i][j - 1] == 1) {
                                sz.put(find(i * rl + j - 1), s[find(i * rl + j - 1)]);
                            }
                            if ((i < rl - 1) && grid[i + 1][j] == 1) {
                                sz.put(find((i + 1) * rl + j), s[find((i + 1) * rl + j)]);
                            }
                            if ((j < cl - 1) && grid[i][j + 1] == 1) {
                                sz.put(find(i * rl + j + 1), s[find(i * rl + j + 1)]);
                            }
                            for (int val : sz.values()) {
                                t += val;
                            }
                            // 2. m 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                            m = Math.max(m, t);
                            sz.clear();
                        } else {
                            // 3. m 是滚动维护的历史最大值。新候选 s[i * rl + j] 不能改进时保留原值。
                            m = Math.max(m, s[i * rl + j]);
                        }
                    }
                }
                return m;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(827, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":827,\"name\":\"largestIsland\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0],[0,1]]],\"expected\":3},{\"inputs\":[[[1,1],[1,0]]],\"expected\":4},{\"inputs\":[[[1,1],[1,1]]],\"expected\":4},{\"inputs\":[[[1,0,0,1],[0,1,1,0],[1,1,1,1],[0,1,0,1]]],\"expected\":10},{\"inputs\":[[[0,1,0,1],[1,1,0,1],[0,1,1,0],[0,1,0,1]]],\"expected\":10},{\"inputs\":[[[0,0,0,1],[0,0,1,1],[1,1,1,0],[1,0,0,1]]],\"expected\":9},{\"inputs\":[[[1,0,0,1],[1,0,0,0],[1,0,0,1],[0,1,0,1]]],\"expected\":5},{\"inputs\":[[[1,0,1,0],[1,0,1,0],[1,1,1,1],[1,1,0,1]]],\"expected\":12},{\"inputs\":[[[1,0,0,0],[1,1,0,1],[0,1,0,0],[0,1,1,0]]],\"expected\":8},{\"inputs\":[[[1,0,1,1],[1,1,0,1],[0,1,1,0],[1,0,0,1]]],\"expected\":10},{\"inputs\":[[[0,1,1,1],[1,0,1,0],[0,1,0,1],[1,0,0,0]]],\"expected\":7},{\"inputs\":[[[0,0,1,1],[1,1,0,0],[1,0,1,0],[1,1,0,0]]],\"expected\":9},{\"inputs\":[[[0,1,0,1],[0,0,0,0],[0,1,1,0],[1,1,0,0]]],\"expected\":6},{\"inputs\":[[[0,1,0,0],[1,1,0,1],[0,1,1,0],[1,1,0,1]]],\"expected\":10},{\"inputs\":[[[0,0,0,1],[1,1,1,1],[1,0,1,1],[0,1,1,1]]],\"expected\":12},{\"inputs\":[[[1,1,1,1],[0,1,0,1],[0,1,0,1],[0,1,1,0]]],\"expected\":11},{\"inputs\":[[[0,0,0,1],[1,1,1,1],[0,1,1,1],[1,1,0,1]]],\"expected\":12},{\"inputs\":[[[1,0,0,0],[0,1,0,1],[0,0,0,1],[1,0,1,0]]],\"expected\":4},{\"inputs\":[[[1,0,0,1],[0,1,0,1],[0,0,0,0],[0,1,0,1]]],\"expected\":4},{\"inputs\":[[[1,0,1,0],[0,0,1,0],[1,0,1,1],[0,0,1,1]]],\"expected\":8},{\"inputs\":[[[1,1,1,1],[1,0,0,0],[0,0,1,0],[1,1,1,0]]],\"expected\":10},{\"inputs\":[[[1,0,0,0],[0,0,1,0],[1,1,1,0],[1,0,0,0]]],\"expected\":7},{\"inputs\":[[[1,1,0,1],[1,1,1,0],[1,1,0,1],[0,0,1,1]]],\"expected\":12},{\"inputs\":[[[1,0,1,1],[0,0,0,1],[1,0,0,1],[1,1,1,1]]],\"expected\":11},{\"inputs\":[[[1,1,0,0],[1,0,1,1],[1,0,0,1],[0,0,0,0]]],\"expected\":8},{\"inputs\":[[[1,1,0,1],[1,0,0,0],[0,0,1,1],[0,0,1,1]]],\"expected\":6},{\"inputs\":[[[1,0,0,0],[1,1,1,0],[1,1,0,0],[1,0,0,1]]],\"expected\":8},{\"inputs\":[[[0,1,0,0],[1,0,1,1],[0,0,1,0],[1,1,1,1]]],\"expected\":10},{\"inputs\":[[[1,1,1,0],[1,0,1,0],[0,1,0,1],[1,0,1,0]]],\"expected\":9},{\"inputs\":[[[0,1,1,0],[1,0,0,1],[1,1,1,1],[1,1,1,0]]],\"expected\":12},{\"inputs\":[[[0,0,0,1],[1,0,1,0],[1,0,1,0],[0,1,0,0]]],\"expected\":6},{\"inputs\":[[[0,0,0,0],[0,0,0,0],[1,1,1,0],[0,0,0,1]]],\"expected\":5},{\"inputs\":[[[0,1,0,1],[1,0,0,1],[0,0,1,0],[1,0,1,1]]],\"expected\":6},{\"inputs\":[[[0,1,1,0],[1,0,1,0],[0,0,1,0],[0,1,0,1]]],\"expected\":7},{\"inputs\":[[[0,1,0,0],[0,0,0,1],[0,0,1,0],[0,1,0,1]]],\"expected\":4},{\"inputs\":[[[1,1],[1,1]]],\"expected\":4},{\"inputs\":[[[0,0],[0,0]]],\"expected\":1}]}";
}
