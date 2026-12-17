package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Queue;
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
 * LeetCode 3568 · 清理教室的最少移动 / Minimum Moves to Clean the Classroom · Medium
 * 配套笔记  ../LT_3568_图与网格搜索_清理教室的最少移动.md
 * 手算样例 1（参数列表 → 参考结果）  [["S.","XL"],2] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1152
 * https://leetcode.cn/problems/minimum-moves-to-clean-the-classroom/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3568.Minimum%20Moves%20to%20Clean%20the%20Classroom/README.md
 */
public class LT3568MinimumMovesToCleanTheClassroom {
    public int minMoves(String[] classroom, int energy) {
        return new Method1.Solution().minMoves(classroom, energy);
    }

    /**
     * 解法 1 · BFS
     * 格子少、垃圾个数更少，状态可取「位置 × 剩余能量 × 未收垃圾掩码」。能量耗尽不能走，踩到 $R$ 恢复满能量。 分层 BFS 按步数扩展；垃圾掩码为 $0$ 时返回步数。同一状态只入队一次，避免重复。
     * 时间复杂度 O(mn energy 2^{count})，空间复杂度 O(mn energy 2^{count})。其中 m 和 n 分别是网格的行数和列数，而 count 是垃圾单元格的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3568.Minimum%20Moves%20to%20Clean%20the%20Classroom/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMoves(String[] classroom, int energy) {
                int m = classroom.length, n = classroom[0].length();
                int[][] d = new int[m][n];
                int x = 0, y = 0, cnt = 0;
                for (int i = 0; i < m; i++) {
                    // 1. 样例 1 中，观察本行执行后 row 的变化（节选）  "S." → "XL"。
                    String row = classroom[i];
                    for (int j = 0; j < n; j++) {
                        char c = row.charAt(j);
                        if (c == 'S') {
                            x = i;
                            y = j;
                        } else if (c == 'L') {
                            d[i][j] = cnt;
                            cnt++;
                        }
                    }
                }
                if (cnt == 0) {
                    return 0;
                }
                boolean[][][][] vis = new boolean[m][n][energy + 1][1 << cnt];
                List<int[]> q = new ArrayList<>();
                q.add(new int[] {x, y, energy, (1 << cnt) - 1});
                vis[x][y][energy][(1 << cnt) - 1] = true;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                int ans = 0;
                while (!q.isEmpty()) {
                    List<int[]> t = q;
                    q = new ArrayList<>();
                    for (int[] state : t) {
                        int i = state[0], j = state[1], curEnergy = state[2], mask = state[3];
                        if (mask == 0) {
                            return ans;
                        }
                        if (curEnergy <= 0) {
                            continue;
                        }
                        for (int k = 0; k < 4; k++) {
                            int nx = i + dirs[k], ny = j + dirs[k + 1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n && classroom[nx].charAt(ny) != 'X') {
                                int nxtEnergy = classroom[nx].charAt(ny) == 'R' ? energy : curEnergy - 1;
                                int nxtMask = mask;
                                if (classroom[nx].charAt(ny) == 'L') {
                                    nxtMask &= ~(1 << d[nx][ny]);
                                }
                                if (!vis[nx][ny][nxtEnergy][nxtMask]) {
                                    vis[nx][ny][nxtEnergy][nxtMask] = true;
                                    q.add(new int[] {nx, ny, nxtEnergy, nxtMask});
                                }
                            }
                        }
                    }
                    ans++;
                }
                return -1;
            }
        }
    }


    /**
     * 解法 2 · 位掩码、队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3568_minimum_moves_to_clean_the_classroom/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings({"java:S135", "java:S6541"})
        public static class Solution {
            private static class State {
                int x;
                int y;
                int energy;
                int mask;
                int steps;

                State(int x, int y, int energy, int mask, int steps) {
                    this.x = x;
                    this.y = y;
                    this.energy = energy;
                    this.mask = mask;
                    this.steps = steps;
                }
            }

            public int minMoves(String[] classroom, int energy) {
                int m = classroom.length;
                int n = classroom[0].length();
                char[][] grid = new char[m][n];
                for (int i = 0; i < m; i++) {
                    grid[i] = classroom[i].toCharArray();
                }
                int startX = -1;
                int startY = -1;
                List<int[]> lumetarkon = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        char c = grid[i][j];
                        if (c == 'S') {
                            startX = i;
                            startY = j;
                        } else if (c == 'L') {
                            lumetarkon.add(new int[] {i, j});
                        }
                    }
                }
                int totalLitter = lumetarkon.size();
                int allMask = (1 << totalLitter) - 1;
                int[][][] visited = new int[m][n][1 << totalLitter];
                for (int[][] layer : visited) {
                    for (int[] row : layer) {
                        Arrays.fill(row, -1);
                    }
                }
                Queue<State> queue = new ArrayDeque<>();
                queue.offer(new State(startX, startY, energy, 0, 0));
                visited[startX][startY][0] = energy;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
                while (!queue.isEmpty()) {
                    State curr = queue.poll();
                    if (curr.mask == allMask) {
                        return curr.steps;
                    }
                    for (int[] dir : dirs) {
                        // 2. 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 1 → 0 → -1。
                        int nx = curr.x + dir[0];
                        int ny = curr.y + dir[1];
                        if (nx < 0 || ny < 0 || nx >= m || ny >= n || grid[nx][ny] == 'X') {
                            continue;
                        }
                        int nextEnergy = curr.energy - 1;
                        if (nextEnergy < 0) {
                            continue;
                        }
                        char cell = grid[nx][ny];
                        if (cell == 'R') {
                            nextEnergy = energy;
                        }
                        int nextMask = curr.mask;
                        if (cell == 'L') {
                            for (int i = 0; i < lumetarkon.size(); i++) {
                                int[] pos = lumetarkon.get(i);
                                if (pos[0] == nx && pos[1] == ny) {
                                    nextMask |= (1 << i);
                                    break;
                                }
                            }
                        }
                        if (visited[nx][ny][nextMask] < nextEnergy) {
                            visited[nx][ny][nextMask] = nextEnergy;
                            queue.offer(new State(nx, ny, nextEnergy, nextMask, curr.steps + 1));
                        }
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3568, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3568,\"name\":\"minMoves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"S.\",\"XL\"],2],\"expected\":2},{\"inputs\":[[\"LS\",\"RL\"],4],\"expected\":3},{\"inputs\":[[\"L.S\",\"RXL\"],3],\"expected\":-1}]}";
}
