package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Objects;
import java.util.List;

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
 * LeetCode 3552 · 网格传送门旅游 / Grid Teleportation Traversal · Medium
 * 配套笔记  ../LT_3552_图与网格搜索_网格传送门旅游.md
 * 手算样例 1（参数列表 → 参考结果）  [["A..",".A.","..."]] → 2
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1416
 * https://leetcode.cn/problems/grid-teleportation-traversal/
 * 0-1 BFS、堆、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3552.Grid%20Teleportation%20Traversal/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3552.%20Grid%20Teleportation%20Traversal
 */
public class LT3552GridTeleportationTraversal {
    public int minMoves(String[] matrix) {
        return new Method1.Solution().minMoves(matrix);
    }

    public int minMovesV2(String[] matrix) {
        return new Method2.Solution().minMoves(matrix);
    }

    /**
     * 解法 1 · 0-1 BFS
     * 普通四向移动代价为 $1$，同字母传送代价为 $0$，且墙不可入。这是边权仅含 $0$、 $1$ 的最短路，0-1 BFS 优于通用 Dijkstra。 传送门按字母建表，第一次走到某字母时把该字母全部出口从队头扩展并把该字母从表中删除，避免重复传送。队尾放普通一步，队头放零代价传送。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3552.Grid%20Teleportation%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMoves(String[] matrix) {
                int m = matrix.length, n = matrix[0].length();
                Map<Character, List<int[]>> g = new HashMap<>();
                for (int i = 0; i < m; i++) {
                    // 1. 样例 1 中，观察本行执行后 row 的变化（节选）  "A.." → ".A." → "..."。
                    String row = matrix[i];
                    for (int j = 0; j < n; j++) {
                        char c = row.charAt(j);
                        if (Character.isAlphabetic(c)) {
                            // 2. 只有第一次遇到键 c 才创建并写入 g，后续操作都复用同一份值。
                            g.computeIfAbsent(c, k -> new ArrayList<>()).add(new int[] {i, j});
                        }
                    }
                }
                // 3. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                int INF = Integer.MAX_VALUE / 2;
                int[][] dist = new int[m][n];
                for (int[] arr : dist) Arrays.fill(arr, INF);
                dist[0][0] = 0;
                Deque<int[]> q = new ArrayDeque<>();
                q.add(new int[] {0, 0});
                while (!q.isEmpty()) {
                    int[] cur = q.pollFirst();
                    int i = cur[0], j = cur[1];
                    int d = dist[i][j];
                    if (i == m - 1 && j == n - 1) return d;
                    char c = matrix[i].charAt(j);
                    if (g.containsKey(c)) {
                        for (int[] pos : g.get(c)) {
                            int x = pos[0], y = pos[1];
                            if (d < dist[x][y]) {
                                dist[x][y] = d;
                                q.addFirst(new int[] {x, y});
                            }
                        }
                        g.remove(c);
                    }
                    for (int idx = 0; idx < 4; idx++) {
                        int a = dirs[idx], b = dirs[idx + 1];
                        int x = i + a, y = j + b;
                        if (0 <= x && x < m && 0 <= y && y < n && matrix[x].charAt(y) != '#'
                            && d + 1 < dist[x][y]) {
                            dist[x][y] = d + 1;
                            q.addLast(new int[] {x, y});
                        }
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 堆、哈希集合
     * 时间 O(mnlog mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3552.%20Grid%20Teleportation%20Traversal
     */
    public static class Method2 {
        public static class Solution {
          // Similar to 3341. Find Minimum Time to Reach Last Room I
          public int minMoves(String[] matrix) {
            if (matrix[matrix.length - 1].charAt(matrix[0].length() - 1) == '#')
              return -1;

            List<Pair<Integer, Integer>>[] teleportPositions = new ArrayList[26];

            for (int i = 0; i < 26; ++i)
              teleportPositions[i] = new ArrayList<>();

            for (int i = 0; i < matrix.length; ++i)
              for (int j = 0; j < matrix[0].length(); ++j) {
                final char c = matrix[i].charAt(j);
                if (c != '.' && c != '#')
                  teleportPositions[c - 'A'].add(new Pair<>(i, j));
              }

            return dijkstra(matrix, teleportPositions, new Pair<>(0, 0),
                            new Pair<>(matrix.length - 1, matrix[0].length() - 1));
          }

          private int dijkstra(String[] matrix, List<Pair<Integer, Integer>>[] teleportPositions,
                               Pair<Integer, Integer> src, Pair<Integer, Integer> dst) {
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = matrix.length;
            final int n = matrix[0].length();
            int[][] dist = new int[m][n];
            Arrays.stream(dist).forEach(A -> Arrays.fill(A, Integer.MAX_VALUE));
            boolean[] seen = new boolean[26];

            dist[0][0] = 0;
            Queue<Pair<Integer, Pair<Integer, Integer>>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Pair::getKey)) {
                  { offer(new Pair<>(dist[0][0], src)); } // (d, u)
                };

            while (!minHeap.isEmpty()) {
              final int d = minHeap.peek().getKey();
              final Pair<Integer, Integer> u = minHeap.poll().getValue();
              if (u.equals(dst))
                return d;
              final int i = u.getKey();
              final int j = u.getValue();
              if (d > dist[i][j])
                continue;
              final char c = matrix[i].charAt(j);
              if (Character.isUpperCase(c) && !seen[c - 'A']) {
                // 记录已访问的位置 c - 'A'。若其他路径也能到达这里，需要判断标记的有效期。
                seen[c - 'A'] = true;
                for (Pair<Integer, Integer> pos : teleportPositions[c - 'A']) {
                  final int x = pos.getKey();
                  final int y = pos.getValue();
                  if (d < dist[x][y]) {
                    dist[x][y] = d;
                    minHeap.offer(new Pair<>(d, new Pair<>(x, y)));
                  }
                }
              }
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == m || y < 0 || y == n)
                  continue;
                if (matrix[x].charAt(y) == '#')
                  continue;
                if (d + 1 < dist[x][y]) {
                  dist[x][y] = d + 1;
                  minHeap.offer(new Pair<>(d + 1, new Pair<>(x, y)));
                }
              }
            }

            return -1;
          }
        }
    }


    /**
     * 解法 3 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3552_grid_teleportation_traversal/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings({"java:S107", "unchecked"})
        public static class Solution {
            private static final int[][] ADJACENT = new int[][] {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

            private List<int[]>[] initializePortals(int m, int n, String[] matrix) {
                List<int[]>[] portalsToPositions = new ArrayList[26];
                for (int i = 0; i < 26; i++) {
                    portalsToPositions[i] = new ArrayList<>();
                }
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        // 1. 样例 1 中，观察本行执行后 curr 的变化（节选）  A → . → . → .。
                        char curr = matrix[i].charAt(j);
                        if (curr >= 'A' && curr <= 'Z') {
                            portalsToPositions[curr - 'A'].add(new int[] {i, j});
                        }
                    }
                }
                return portalsToPositions;
            }

            private void initializeQueue(
                    Queue<int[]> queue,
                    boolean[][] visited,
                    String[] matrix,
                    List<int[]>[] portalsToPositions) {
                if (matrix[0].charAt(0) != '.') {
                    int idx = matrix[0].charAt(0) - 'A';
                    for (int[] pos : portalsToPositions[idx]) {
                        queue.offer(pos);
                        // 2. 记录已访问的位置 pos[0], pos[1]。若其他路径也能到达这里，需要判断标记的有效期。
                        visited[pos[0]][pos[1]] = true;
                    }
                } else {
                    queue.offer(new int[] {0, 0});
                }
                // 3. 记录已访问的位置 0, 0。若其他路径也能到达这里，需要判断标记的有效期。
                visited[0][0] = true;
            }

            private boolean isValidMove(int r, int c, int m, int n, boolean[][] visited, String[] matrix) {
                return !(r < 0 || r == m || c < 0 || c == n || visited[r][c] || matrix[r].charAt(c) == '#');
            }

            private boolean processPortal(
                    int r,
                    int c,
                    int m,
                    int n,
                    Queue<int[]> queue,
                    boolean[][] visited,
                    String[] matrix,
                    List<int[]>[] portalsToPositions) {
                int idx = matrix[r].charAt(c) - 'A';
                for (int[] pos : portalsToPositions[idx]) {
                    if (pos[0] == m - 1 && pos[1] == n - 1) {
                        return true;
                    }
                    queue.offer(pos);
                    visited[pos[0]][pos[1]] = true;
                }
                return false;
            }

            public int minMoves(String[] matrix) {
                int m = matrix.length;
                int n = matrix[0].length();
                if ((m == 1 && n == 1)
                        || (matrix[0].charAt(0) != '.'
                                && matrix[m - 1].charAt(n - 1) == matrix[0].charAt(0))) {
                    return 0;
                }
                List<int[]>[] portalsToPositions = initializePortals(m, n, matrix);
                boolean[][] visited = new boolean[m][n];
                Queue<int[]> queue = new LinkedList<>();
                initializeQueue(queue, visited, matrix, portalsToPositions);
                int moves = 0;
                while (!queue.isEmpty()) {
                    int sz = queue.size();
                    while (sz-- > 0) {
                        int[] curr = queue.poll();
                        for (int[] adj : ADJACENT) {
                            int r = adj[0] + Objects.requireNonNull(curr)[0];
                            int c = adj[1] + curr[1];
                            if (!isValidMove(r, c, m, n, visited, matrix)) {
                                continue;
                            }
                            if (matrix[r].charAt(c) != '.') {
                                if (processPortal(r, c, m, n, queue, visited, matrix, portalsToPositions)) {
                                    return moves + 1;
                                }
                            } else {
                                if (r == m - 1 && c == n - 1) {
                                    return moves + 1;
                                }
                                queue.offer(new int[] {r, c});
                                // 4. 记录已访问的位置 r, c。若其他路径也能到达这里，需要判断标记的有效期。
                                visited[r][c] = true;
                            }
                        }
                    }
                    moves++;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3552, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3552,\"name\":\"minMoves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"A..\",\".A.\",\"...\"]],\"expected\":2},{\"inputs\":[[\".#...\",\".#.#.\",\".#.#.\",\"...#.\"]],\"expected\":13}]}";
}
