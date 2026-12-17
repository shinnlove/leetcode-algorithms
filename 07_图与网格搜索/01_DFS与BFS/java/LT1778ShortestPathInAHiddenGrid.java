package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 1778 · 未知网格中的最短路径 / Shortest Path in a Hidden Grid · Medium
 * 配套笔记  ../LT_1778_图与网格搜索_未知网格中的最短路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[-1,0]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #937
 * https://leetcode.cn/problems/shortest-path-in-a-hidden-grid/
 * DFS 建图 + BFS 求最短路
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1778.Shortest%20Path%20in%20a%20Hidden%20Grid/README.md
 */
public class LT1778ShortestPathInAHiddenGrid {
    /**
     * 解法 1 · DFS 建图 + BFS 求最短路
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 网格不可见，只能通过 $canMove/move/isTarget$ 探路。最短路需要先知道哪些格子可达以及终点在哪。 假设起点为 $(0,0)$，DFS 向四向尝试并回溯（反向再 $move$），把可达格放入 $vis$，同时记下终点。 找不到终点则返回 $-1$；否则在已知可达集合上 BFS，边权为 $1$，得到最短格距。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1778.Shortest%20Path%20in%20a%20Hidden%20Grid/README.md
     */
    public static class Method1 {
        /**
         * // This is the GridMaster's API interface.
         * // You should not implement it, or speculate about its implementation
         * class GridMaster {
         *     boolean canMove(char direction);
         *     void move(char direction);
         *     boolean isTarget();
         * }
         */

        public static class Solution {
            private int[] target;
            private GridMaster master;
            private final int n = 2010;
            private final String s = "URDL";
            // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private final Set<Integer> vis = new HashSet<>();

            public int findShortestPath(GridMaster master) {
                this.master = master;
                dfs(0, 0);
                if (target == null) {
                    return -1;
                }
                vis.remove(0);
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0});
                for (int ans = 0; !q.isEmpty(); ++ans) {
                    for (int m = q.size(); m > 0; --m) {
                        var p = q.poll();
                        if (p[0] == target[0] && p[1] == target[1]) {
                            return ans;
                        }
                        for (int k = 0; k < 4; ++k) {
                            int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                            if (vis.remove(x * n + y)) {
                                q.offer(new int[] {x, y});
                            }
                        }
                    }
                }
                return -1;
            }

            private void dfs(int i, int j) {
                if (master.isTarget()) {
                    target = new int[] {i, j};
                    return;
                }
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (master.canMove(s.charAt(k)) && vis.add(x * n + y)) {
                        master.move(s.charAt(k));
                        dfs(x, y);
                        master.move(s.charAt((k + 2) % 4));
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1778, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1778,\"name\":\"findShortestPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[-1,0]]],\"expected\":2},{\"inputs\":[[[0,0,-1],[1,1,1],[2,0,0]]],\"expected\":4},{\"inputs\":[[[-1,0],[0,2]]],\"expected\":-1}]}";
}
