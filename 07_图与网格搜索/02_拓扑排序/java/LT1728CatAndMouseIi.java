package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1728 · 猫和老鼠 II / Cat and Mouse II · Hard
 * 配套笔记  ../LT_1728_图与网格搜索_猫和老鼠_II.md
 * 手算样例 1（参数列表 → 参考结果）  [["####F","#C...","M...."],1,2] → true
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1888
 * https://leetcode.cn/problems/cat-and-mouse-ii/
 * 拓扑排序、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1728.Cat%20and%20Mouse%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1728.%20Cat%20and%20Mouse%20II
 */
public class LT1728CatAndMouseIi {
    public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
        return new Method1.Solution().canMouseWin(grid, catJump, mouseJump);
    }

    public boolean canMouseWinV2(String[] grid, int catJump, int mouseJump) {
        return new Method2.Solution().canMouseWin(grid, catJump, mouseJump);
    }

    /**
     * 解法 1 · 拓扑排序
     * 状态由鼠位、猫位与行棋方决定，规则含跳跃与停留。从初态正向搜索需处理循环与 $1000$ 步上限，判定复杂。 终点、同格、猫先到食物等局面胜负已知。从这些终局沿「上一步可能位置」反推，可确定每个状态的必胜或必败。 记录每个状态的出度：当前行棋方若能一步走到己方已胜的局面则立刻胜；否则出度减尽仍全是对方胜，则必败。初始鼠走时若结果为鼠胜则返回真。
     * 时间复杂度 O(m^2n^2(m + n))，空间复杂度 O(m^2n^2)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1728.Cat%20and%20Mouse%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};

            public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
                int m = grid.length;
                int n = grid[0].length();
                int catStart = 0, mouseStart = 0, food = 0;
                List<Integer>[] gMouse = new List[m * n];
                List<Integer>[] gCat = new List[m * n];
                Arrays.setAll(gMouse, i -> new ArrayList<>());
                Arrays.setAll(gCat, i -> new ArrayList<>());

                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        char c = grid[i].charAt(j);
                        if (c == '#') {
                            continue;
                        }
                        int v = i * n + j;
                        if (c == 'C') {
                            catStart = v;
                        } else if (c == 'M') {
                            mouseStart = v;
                        } else if (c == 'F') {
                            food = v;
                        }

                        for (int d = 0; d < 4; ++d) {
                            for (int k = 0; k <= mouseJump; k++) {
                                int x = i + k * dirs[d];
                                int y = j + k * dirs[d + 1];
                                if (x < 0 || x >= m || y < 0 || y >= n || grid[x].charAt(y) == '#') {
                                    break;
                                }
                                gMouse[v].add(x * n + y);
                            }
                            for (int k = 0; k <= catJump; k++) {
                                int x = i + k * dirs[d];
                                int y = j + k * dirs[d + 1];
                                if (x < 0 || x >= m || y < 0 || y >= n || grid[x].charAt(y) == '#') {
                                    break;
                                }
                                gCat[v].add(x * n + y);
                            }
                        }
                    }
                }

                return calc(gMouse, gCat, mouseStart, catStart, food) == 1;
            }

            private int calc(
                List<Integer>[] gMouse, List<Integer>[] gCat, int mouseStart, int catStart, int hole) {
                int n = gMouse.length;
                int[][][] degree = new int[n][n][2];
                int[][][] ans = new int[n][n][2];
                Deque<int[]> q = new ArrayDeque<>();

                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        degree[i][j][0] = gMouse[i].size();
                        degree[i][j][1] = gCat[j].size();
                    }
                }

                for (int i = 0; i < n; i++) {
                    ans[hole][i][1] = 1;
                    ans[i][hole][0] = 2;
                    ans[i][i][1] = 2;
                    ans[i][i][0] = 2;
                    q.offer(new int[] {hole, i, 1});
                    q.offer(new int[] {i, hole, 0});
                    q.offer(new int[] {i, i, 0});
                    q.offer(new int[] {i, i, 1});
                }

                while (!q.isEmpty()) {
                    int[] state = q.poll();
                    int m = state[0], c = state[1], t = state[2];
                    // 2. 样例 1 中，观察本行执行后 result 的变化（节选）  1 → 2 → 2 → 2。
                    int result = ans[m][c][t];
                    for (int[] prevState : getPrevStates(gMouse, gCat, state, ans)) {
                        int pm = prevState[0], pc = prevState[1], pt = prevState[2];
                        if (pt == result - 1) {
                            ans[pm][pc][pt] = result;
                            q.offer(prevState);
                        } else {
                            degree[pm][pc][pt]--;
                            if (degree[pm][pc][pt] == 0) {
                                ans[pm][pc][pt] = result;
                                q.offer(prevState);
                            }
                        }
                    }
                }

                return ans[mouseStart][catStart][0];
            }

            private List<int[]> getPrevStates(
                List<Integer>[] gMouse, List<Integer>[] gCat, int[] state, int[][][] ans) {
                int m = state[0], c = state[1], t = state[2];
                int pt = t ^ 1;
                List<int[]> pre = new ArrayList<>();
                if (pt == 1) {
                    for (int pc : gCat[c]) {
                        if (ans[m][pc][1] == 0) {
                            pre.add(new int[] {m, pc, pt});
                        }
                    }
                } else {
                    for (int pm : gMouse[m]) {
                        if (ans[pm][c][0] == 0) {
                            pre.add(new int[] {pm, c, 0});
                        }
                    }
                }
                return pre;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 时间 O(m^3n^3 · (m + n))，空间 O(m^3n^3)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1728.%20Cat%20and%20Mouse%20II
     */
    public static class Method2 {
        public static class Solution {
          public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
            final int m = grid.length;
            final int n = grid[0].length();
            int nFloors = 0;
            int cat = 0;   // cat's position
            int mouse = 0; // mouse's position

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j) {
                if (grid[i].charAt(j) != '#')
                  ++nFloors;
                if (grid[i].charAt(j) == 'C')
                  cat = hash(i, j, n);
                else if (grid[i].charAt(j) == 'M')
                  mouse = hash(i, j, n);
              }

            Boolean[][][] mem = new Boolean[m * n][m * n][nFloors * 2];
            return canMouseWin(grid, cat, mouse, 0, catJump, mouseJump, m, n, nFloors, mem);
          }

          private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

          // Returns true if the mouse can win, where the cat is on (i / 8, i % 8), the
          // mouse is on (j / 8, j % 8), and the turns is k.
          private boolean canMouseWin(String[] grid, int cat, int mouse, int turn, int catJump,
                                      int mouseJump, int m, int n, int nFloors, Boolean[][][] mem) {
            // We already search the whole touchable grid.
            if (turn == nFloors * 2)
              return false;
            if (mem[cat][mouse][turn] != null)
              return mem[cat][mouse][turn];

            if (turn % 2 == 0) {
              // the mouse's turn
              int i = mouse / n;
              int j = mouse % n;
              for (int[] dir : DIRS) {
                for (int jump = 0; jump <= mouseJump; ++jump) {
                  int x = i + dir[0] * jump;
                  int y = j + dir[1] * jump;
                  if (x < 0 || x == m || y < 0 || y == n)
                    break;
                  if (grid[x].charAt(y) == '#')
                    break;
                  // The mouse eats the food, so the mouse wins.
                  if (grid[x].charAt(y) == 'F')
                    return mem[cat][mouse][turn] = true;
                  if (canMouseWin(grid, cat, hash(x, y, n), turn + 1, catJump, mouseJump, m, n, nFloors,
                                  mem))
                    return mem[cat][mouse][turn] = true;
                }
              }
              // The mouse can't win, so the mouse loses.
              return mem[cat][mouse][turn] = false;
            } else {
              // the cat's turn
              final int i = cat / n;
              final int j = cat % n;
              for (int[] dir : DIRS)
                for (int jump = 0; jump <= catJump; ++jump) {
                  final int x = i + dir[0] * jump;
                  final int y = j + dir[1] * jump;
                  if (x < 0 || x == m || y < 0 || y == n)
                    break;
                  if (grid[x].charAt(y) == '#')
                    break;
                  // The cat eats the food, so the mouse loses.
                  if (grid[x].charAt(y) == 'F')
                    return mem[cat][mouse][turn] = false;
                  final int nextCat = hash(x, y, n);
                  if (nextCat == mouse)
                    return mem[cat][mouse][turn] = false;
                  if (!canMouseWin(grid, nextCat, mouse, turn + 1, catJump, mouseJump, m, n, nFloors, mem))
                    return mem[cat][mouse][turn] = false;
                }
              // The cat can't win, so the mouse wins.
              return mem[cat][mouse][turn] = true;
            }
          }

          private int hash(int i, int j, int n) {
            return i * n + j;
          }
        }
    }


    /**
     * 解法 3 · 位异或、记忆化、递归
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1728_cat_and_mouse_ii/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private static final int MOUSE_TURN = 0;
            private final List<Integer>[][] graphs = new List[2][];
            private int foodPos;
            private int[][][] memo;

            public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
                int m = grid.length;
                int n = grid[0].length();
                int mousePos = 0;
                int catPos = 0;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        char c = grid[i].charAt(j);
                        if (c == 'F') {
                            foodPos = i * n + j;
                        } else if (c == 'C') {
                            catPos = i * n + j;
                        } else if (c == 'M') {
                            mousePos = i * n + j;
                        }
                    }
                }
                graphs[0] = buildGraph(mouseJump, grid);
                graphs[1] = buildGraph(catJump, grid);
                memo = new int[m * n][m * n][2];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        char c = grid[i].charAt(j);
                        if (c == '#' || c == 'F') {
                            continue;
                        }
                        int catTurn = 1;
                        dfs(i * n + j, foodPos, catTurn);
                    }
                }
                return memo[mousePos][catPos][MOUSE_TURN] < 0;
            }

            private List<Integer>[] buildGraph(int jump, String[] grid) {
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] dirs = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
                int m = grid.length;
                int n = grid[0].length();
                List<Integer>[] graph = new List[m * n];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        List<Integer> list = new ArrayList<>();
                        graph[i * n + j] = list;
                        if (grid[i].charAt(j) == '#') {
                            continue;
                        }
                        // 2. 样例 1 中，观察本行执行后 list 的变化（节选）  [4] → [6] → [7] → [8]。
                        list.add(i * n + j);
                        for (int[] dir : dirs) {
                            for (int step = 1; step <= jump; step++) {
                                int x = i + dir[0] * step;
                                int y = j + dir[1] * step;
                                if (x < 0 || x >= m || y < 0 || y >= n || grid[x].charAt(y) == '#') {
                                    break;
                                }
                                list.add(x * n + y);
                            }
                        }
                    }
                }
                return graph;
            }

            private void dfs(int p1, int p2, int turn) {
                if (p1 == p2) {
                    return;
                }
                if ((turn == 0 ? p2 : p1) == foodPos) {
                    return;
                }
                if (memo[p1][p2][turn] < 0) {
                    return;
                }
                memo[p1][p2][turn] = -1;
                turn ^= 1;
                for (int w : graphs[turn][p2]) {
                    if (turn == MOUSE_TURN || ++memo[w][p1][turn] == graphs[turn][w].size()) {
                        dfs(w, p1, turn);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1728, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1728,\"name\":\"canMouseWin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"####F\",\"#C...\",\"M....\"],1,2],\"expected\":true},{\"inputs\":[[\"M.C...F\"],1,4],\"expected\":true},{\"inputs\":[[\"M.C...F\"],1,3],\"expected\":false},{\"inputs\":[[\"C...#\",\"...#F\",\"....#\",\"M....\"],2,5],\"expected\":false},{\"inputs\":[[\".M...\",\"..#..\",\"#..#.\",\"C#.#.\",\"...#F\"],3,1],\"expected\":true}]}";
}
