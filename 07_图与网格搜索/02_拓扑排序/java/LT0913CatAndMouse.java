package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 913 · 猫和老鼠 / Cat and Mouse · Hard
 * 配套笔记  ../LT_0913_图与网格搜索_猫和老鼠.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]]] → 0
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1373
 * https://leetcode.cn/problems/cat-and-mouse/
 * 拓扑排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0913.Cat%20and%20Mouse/README.md
 */
public class LT0913CatAndMouse {
    public int catMouseGame(int[][] graph) {
        return new Method1.Solution().catMouseGame(graph);
    }

    /**
     * 解法 1 · 拓扑排序
     * 状态为（鼠位、猫位、轮到谁）， $n≤ 50$，正向搜索难以及时判定平局。从终局反推：鼠入洞则鼠胜，同格则猫胜。 上一状态若轮到的一方能走进己方必胜，则记为该方胜；否则将出度减一，减尽后记为对方胜。按此拓扑序扫完后读取初始状态 $(1,2,\text{鼠回合})$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 是图中的结点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0913.Cat%20and%20Mouse/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[][] g;
            private int[][][] ans;
            private int[][][] degree;

            private static final int HOLE = 0, MOUSE_START = 1, CAT_START = 2;
            private static final int MOUSE_TURN = 0, CAT_TURN = 1;
            private static final int MOUSE_WIN = 1, CAT_WIN = 2, TIE = 0;

            public int catMouseGame(int[][] graph) {
                n = graph.length;
                g = graph;
                ans = new int[n][n][2];
                degree = new int[n][n][2];
                for (int i = 0; i < n; ++i) {
                    for (int j = 1; j < n; ++j) {
                        degree[i][j][MOUSE_TURN] = g[i].length;
                        degree[i][j][CAT_TURN] = g[j].length;
                    }
                }
                for (int i = 0; i < n; ++i) {
                    for (int j : g[HOLE]) {
                        --degree[i][j][CAT_TURN];
                    }
                }
                Deque<int[]> q = new ArrayDeque<>();
                for (int j = 1; j < n; ++j) {
                    ans[0][j][MOUSE_TURN] = MOUSE_WIN;
                    ans[0][j][CAT_TURN] = MOUSE_WIN;
                    q.offer(new int[] {0, j, MOUSE_TURN});
                    q.offer(new int[] {0, j, CAT_TURN});
                }
                for (int i = 1; i < n; ++i) {
                    ans[i][i][MOUSE_TURN] = CAT_WIN;
                    ans[i][i][CAT_TURN] = CAT_WIN;
                    q.offer(new int[] {i, i, MOUSE_TURN});
                    q.offer(new int[] {i, i, CAT_TURN});
                }
                while (!q.isEmpty()) {
                    int[] state = q.poll();
                    int t = ans[state[0]][state[1]][state[2]];
                    List<int[]> prevStates = getPrevStates(state);
                    for (var prevState : prevStates) {
                        int pm = prevState[0], pc = prevState[1], pt = prevState[2];
                        if (ans[pm][pc][pt] == TIE) {
                            boolean win
                                = (t == MOUSE_WIN && pt == MOUSE_TURN) || (t == CAT_WIN && pt == CAT_TURN);
                            if (win) {
                                ans[pm][pc][pt] = t;
                                q.offer(prevState);
                            } else {
                                if (--degree[pm][pc][pt] == 0) {
                                    ans[pm][pc][pt] = t;
                                    q.offer(prevState);
                                }
                            }
                        }
                    }
                }
                return ans[MOUSE_START][CAT_START][MOUSE_TURN];
            }

            private List<int[]> getPrevStates(int[] state) {
                List<int[]> pre = new ArrayList<>();
                int m = state[0], c = state[1], t = state[2];
                // 样例 1 中，观察本行执行后 pt 的变化（节选）  1 → 0 → 1 → 0。
                int pt = t ^ 1;
                if (pt == CAT_TURN) {
                    for (int pc : g[c]) {
                        if (pc != HOLE) {
                            pre.add(new int[] {m, pc, pt});
                        }
                    }
                } else {
                    for (int pm : g[m]) {
                        pre.add(new int[] {pm, c, pt});
                    }
                }
                return pre;
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索
     * 时间 O(n^3)，空间 O(n^3)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/913.%20Cat%20and%20Mouse
     */
    public static class Method2 {
        public static enum State { DRAW, MOUSE_WIN, CAT_WIN }

        public static class Solution {
          public int catMouseGame(int[][] graph) {
            final int n = graph.length;
            // result of (cat, mouse, move)
            // move := 0 (mouse) / 1 (cat)
            int[][][] states = new int[n][n][2];
            int[][][] outDegree = new int[n][n][2];
            Queue<int[]> q = new ArrayDeque<>();

            for (int cat = 0; cat < n; ++cat)
              for (int mouse = 0; mouse < n; ++mouse) {
                outDegree[cat][mouse][0] = graph[mouse].length;
                outDegree[cat][mouse][1] =
                    graph[cat].length - (Arrays.stream(graph[cat]).anyMatch(v -> v == 0) ? 1 : 0);
              }

            // Start from the states s.t. the winner can be determined.
            for (int cat = 1; cat < n; ++cat)
              for (int move = 0; move < 2; ++move) {
                // Mouse is in the hole.
                states[cat][0][move] = State.MOUSE_WIN.ordinal();
                q.offer(new int[] {cat, 0, move, State.MOUSE_WIN.ordinal()});
                // Cat catches mouse.
                states[cat][cat][move] = State.CAT_WIN.ordinal();
                q.offer(new int[] {cat, cat, move, State.CAT_WIN.ordinal()});
              }

            while (!q.isEmpty()) {
              final int cat = q.peek()[0];
              final int mouse = q.peek()[1];
              final int move = q.peek()[2];
              final int state = q.poll()[3];
              if (cat == 2 && mouse == 1 && move == 0)
                return state;
              final int prevMove = move ^ 1;
              for (final int prev : graph[prevMove == 0 ? mouse : cat]) {
                final int prevCat = prevMove == 0 ? cat : prev;
                if (prevCat == 0) // invalid
                  continue;
                final int prevMouse = prevMove == 0 ? prev : mouse;
                // The state has been determined.
                if (states[prevCat][prevMouse][prevMove] > 0)
                  continue;
                if (prevMove == 0 && state == State.MOUSE_WIN.ordinal() ||
                    prevMove == 1 && state == State.CAT_WIN.ordinal() ||
                    --outDegree[prevCat][prevMouse][prevMove] == 0) {
                  states[prevCat][prevMouse][prevMove] = state;
                  q.offer(new int[] {prevCat, prevMouse, prevMove, state});
                }
              }
            }

            return states[2][1][0];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(913, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":913,\"name\":\"catMouseGame\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]]],\"expected\":0},{\"inputs\":[[[1,3],[0],[3],[0,2]]],\"expected\":1}]}";
}
