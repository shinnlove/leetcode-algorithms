package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.Queue;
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
 * LeetCode 864 · 获取所有钥匙的最短路径 / Shortest Path to Get All Keys · Hard
 * 配套笔记  ../LT_0864_图与网格搜索_获取所有钥匙的最短路径.md
 * 手算样例 1（参数列表 → 参考结果）  [["@.a..","###.#","b.A.B"]] → 8
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1605
 * https://leetcode.cn/problems/shortest-path-to-get-all-keys/
 * 状态压缩 + BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0864.Shortest%20Path%20to%20Get%20All%20Keys/README.md
 */
public class LT0864ShortestPathToGetAllKeys {
    public int shortestPathAllKeys(String[] grid) {
        return new Method1.Solution().shortestPathAllKeys(grid);
    }

    /**
     * 解法 1 · 状态压缩 + BFS
     * 网格中取齐全部钥匙，锁挡住没有对应钥匙的路径。钥匙至多 $6$ 把、网格 $30× 30$，位置加钥匙集合构成可 BFS 的状态。 状态 $(i,j,mask)$ 表示坐标与已持钥匙。遇墙或未开锁则跳过，拾到钥匙就置位。 $mask$ 为全集时的层数即最短步数。
     * 时间复杂度 O(mn 2^k)，空间复杂度 O(mn 2^k)。其中 m 和 n 分别为网格的行数和列数，而 k 为钥匙的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0864.Shortest%20Path%20to%20Get%20All%20Keys/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private int[] dirs = {-1, 0, 1, 0, -1};

            public int shortestPathAllKeys(String[] grid) {
                int m = grid.length, n = grid[0].length();
                int k = 0;
                int si = 0, sj = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        char c = grid[i].charAt(j);
                        if (Character.isLowerCase(c)) {
                            ++k;
                        } else if (c == '@') {
                            si = i;
                            sj = j;
                        }
                    }
                }
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {si, sj, 0});
                boolean[][][] vis = new boolean[m][n][1 << k];
                // 2. 记录已访问的位置 si, sj, 0。若其他路径也能到达这里，需要判断标记的有效期。
                vis[si][sj][0] = true;
                int ans = 0;
                while (!q.isEmpty()) {
                    for (int t = q.size(); t > 0; --t) {
                        var p = q.poll();
                        int i = p[0], j = p[1], state = p[2];
                        if (state == (1 << k) - 1) {
                            return ans;
                        }
                        for (int h = 0; h < 4; ++h) {
                            int x = i + dirs[h], y = j + dirs[h + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n) {
                                char c = grid[x].charAt(y);
                                if (c == '#'
                                    || (Character.isUpperCase(c) && ((state >> (c - 'A')) & 1) == 0)) {
                                    continue;
                                }
                                // 3. 样例 1 中，观察本行执行后 nxt 的变化（节选）  0 → 0 → 0 → 1。
                                int nxt = state;
                                if (Character.isLowerCase(c)) {
                                    nxt |= 1 << (c - 'a');
                                }
                                if (!vis[x][y][nxt]) {
                                    // 4. 记录已访问的位置 x, y, nxt。若其他路径也能到达这里，需要判断标记的有效期。
                                    vis[x][y][nxt] = true;
                                    q.offer(new int[] {x, y, nxt});
                                }
                            }
                        }
                    }
                    ++ans;
                }
                return -1;
            }
        }
    }


    /**
     * 解法 2 · 位掩码、队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0864_shortest_path_to_get_all_keys/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int m;
            private int n;

            public int shortestPathAllKeys(String[] stringGrid) {
                // strategy: BFS + masking
                m = stringGrid.length;
                n = stringGrid[0].length();
                char[][] grid = new char[m][n];
                int index = 0;
                // convert to char Array
                for (String s : stringGrid) {
                    grid[index++] = s.toCharArray();
                }
                // number of keys
                int count = 0;
                Queue<int[]> q = new LinkedList<>();
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        // find starting position
                        if (grid[i][j] == '@') {
                            q.add(new int[] {i, j, 0});
                        }
                        // count number of keys
                        if ('a' <= grid[i][j] && grid[i][j] <= 'f') {
                            // 1. 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2。
                            count++;
                        }
                    }
                }
                int[] dx = {-1, 0, 1, 0};
                int[] dy = {0, -1, 0, 1};
                // this is the amt of keys we need
                int target = (1 << count) - 1;
                // keep track of position and current state
                boolean[][][] visited = new boolean[m][n][target + 1];
                // set initial position and state to true
                visited[q.peek()[0]][q.peek()[1]][0] = true;
                int steps = 0;
                while (!q.isEmpty()) {
                    // use size to make sure everything is on one level
                    int size = q.size();
                    while (--size >= 0) {
                        int[] curr = q.poll();
                        int x = curr[0];
                        int y = curr[1];
                        int state = curr[2];
                        // found all keys
                        if (state == target) {
                            return steps;
                        }
                        for (int i = 0; i < 4; i++) {
                            int nx = x + dx[i];
                            int ny = y + dy[i];
                            // use new state so we don't mess up current state
                            int nState = state;
                            // out of bounds or reached wall
                            if (!inBounds(nx, ny) || grid[nx][ny] == '#') {
                                continue;
                            }
                            // found key
                            // use OR to add key to our current state because if we already had the key the
                            // digit would still be 1/true
                            if ('a' <= grid[nx][ny] && grid[nx][ny] <= 'f') {
                                // bit mask our found key
                                nState = state | (1 << (grid[nx][ny] - 'a'));
                            }
                            // found lock
                            // use & to see if we have the key
                            // 0 means that the digit we are looking at is 0
                            // need a 1 at the digit spot which means there is a key there
                            if (('A' > grid[nx][ny]
                                            || grid[nx][ny] > 'F'
                                            || ((nState & (1 << (grid[nx][ny] - 'A'))) != 0))
                                    && !visited[nx][ny][nState]) {
                                q.add(new int[] {nx, ny, nState});
                                // 2. 记录已访问的位置 nx, ny, nState。若其他路径也能到达这里，需要判断标记的有效期。
                                visited[nx][ny][nState] = true;
                            }
                        }
                    }
                    steps++;
                }
                return -1;
            }

            private boolean inBounds(int x, int y) {
                return x >= 0 && x < m && y >= 0 && y < n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(864, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":864,\"name\":\"shortestPathAllKeys\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"@.a..\",\"###.#\",\"b.A.B\"]],\"expected\":8},{\"inputs\":[[\"@..aA\",\"..B#.\",\"....b\"]],\"expected\":6},{\"inputs\":[[\"@Aa\"]],\"expected\":-1}]}";
}
