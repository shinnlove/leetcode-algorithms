package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Queue;
import java.util.List;
import java.util.LinkedList;
import java.util.Objects;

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
 * LeetCode 3286 · 穿越网格图的安全路径 / Find a Safe Walk Through a Grid · Medium
 * 配套笔记  ../LT_3286_图与网格搜索_穿越网格图的安全路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]],1] → true
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1236
 * https://leetcode.cn/problems/find-a-safe-walk-through-a-grid/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3286.Find%20a%20Safe%20Walk%20Through%20a%20Grid/README.md
 */
public class LT3286FindASafeWalkThroughAGrid {
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        return new Method1.Solution().findSafeWalk(grid, health);
    }

    /**
     * 解法 1 · BFS
     * 格子 $1$ 消耗 $1$ 点生命，需以剩余生命为正走到终点。 $m,n≤ 50$，普通 BFS 只记到达与否不够，因为更少消耗的路径可能后到。 $dist[i][j]$ 为到达该格的最小消耗，松弛成功则入队。边权为 $0/1$，队列 BFS 仍正确。终点消耗小于 $health$ 则可行。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩形的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3286.Find%20a%20Safe%20Walk%20Through%20a%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean findSafeWalk(List<List<Integer>> grid, int health) {
                int m = grid.size();
                int n = grid.get(0).size();
                int[][] dist = new int[m][n];
                for (int[] row : dist) {
                    Arrays.fill(row, Integer.MAX_VALUE);
                }
                dist[0][0] = grid.get(0).get(0);
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0});
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] curr = q.poll();
                    int x = curr[0], y = curr[1];
                    for (int i = 0; i < 4; i++) {
                        // 2. 样例 1 中，观察本行执行后 nx 的变化（节选）  -1 → 0 → 1 → 0。
                        int nx = x + dirs[i];
                        int ny = y + dirs[i + 1];
                        if (nx >= 0 && nx < m && ny >= 0 && ny < n
                            && dist[nx][ny] > dist[x][y] + grid.get(nx).get(ny)) {
                            dist[nx][ny] = dist[x][y] + grid.get(nx).get(ny);
                            q.offer(new int[] {nx, ny});
                        }
                    }
                }
                return dist[m - 1][n - 1] < health;
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3201_3300/s3286_find_a_safe_walk_through_a_grid/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean findSafeWalk(List<List<Integer>> grid, int health) {
                int n = grid.size();
                int m = grid.get(0).size();
                int[] dr = new int[] {0, 0, 1, -1};
                int[] dc = new int[] {1, -1, 0, 0};
                boolean[][][] visited = new boolean[n][m][health + 1];
                Queue<int[]> bfs = new LinkedList<>();
                bfs.add(new int[] {0, 0, health - grid.get(0).get(0)});
                visited[0][0][health - grid.get(0).get(0)] = true;
                while (!bfs.isEmpty()) {
                    // 1. 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2 → 4 → 5。
                    int size = bfs.size();
                    while (size-- > 0) {
                        int[] currNode = bfs.poll();
                        int r = Objects.requireNonNull(currNode)[0];
                        int c = currNode[1];
                        int h = currNode[2];
                        if (r == n - 1 && c == m - 1 && h > 0) {
                            return true;
                        }
                        for (int k = 0; k < 4; k++) {
                            int nr = r + dr[k];
                            int nc = c + dc[k];
                            if (isValidMove(nr, nc, n, m)) {
                                int nh = h - grid.get(nr).get(nc);
                                if (nh >= 0 && !visited[nr][nc][nh]) {
                                    // 2. 记录已访问的位置 nr, nc, nh。若其他路径也能到达这里，需要判断标记的有效期。
                                    visited[nr][nc][nh] = true;
                                    bfs.add(new int[] {nr, nc, nh});
                                }
                            }
                        }
                    }
                }
                return false;
            }

            private boolean isValidMove(int r, int c, int n, int m) {
                return r >= 0 && c >= 0 && r < n && c < m;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3286, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3286,\"name\":\"findSafeWalk\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]],1],\"expected\":true},{\"inputs\":[[[0,1,1,0,0,0],[1,0,1,0,0,0],[0,1,1,1,0,1],[0,0,1,0,1,0]],3],\"expected\":false},{\"inputs\":[[[1,1,1],[1,0,1],[1,1,1]],5],\"expected\":true}]}";
}
