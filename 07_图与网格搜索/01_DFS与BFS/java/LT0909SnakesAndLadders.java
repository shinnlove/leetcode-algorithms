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
 * LeetCode 909 · 蛇梯棋 / Snakes and Ladders · Medium
 * 配套笔记  ../LT_0909_图与网格搜索_蛇梯棋.md
 * 棋盘落点可能再跳转，注意只触发一次蛇梯。
 * 手算样例 2（参数列表 → 参考结果）  [[[-1,-1],[-1,3]]] → 1
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #171
 * https://leetcode.cn/problems/snakes-and-ladders/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0909.Snakes%20and%20Ladders/README.md
 */
public class LT0909SnakesAndLadders {
    public int snakesAndLadders(int[][] board) {
        return new Method1.Solution().snakesAndLadders(board);
    }

    /**
     * 解法 1 · BFS
     * 棋盘边长 $n≤ 20$，格子至多 $400$。求最少掷骰次数，属于无权最短路。编号按蛇形映射到坐标，遇蛇或梯子则强制传送到目的地。 从 $1$ 开始按层 BFS，每格至多入队一次；走到 $n^2$ 时的层数即为答案，否则返回 $-1$。 我们可以使用广度优先搜索的方法，从起点开始，每次向前走 1 到 6 步，然后判断是否有蛇或梯子，如果有，就走到蛇或梯子的目的地，否则就走到下一个方格。 具体地，我们使用一个队列 $q$ 来存储当前可以到达的方格编号，初始时将编号 $1$ 放入队列。同时我们使用一个集合 $vis$ 来记录已经到达过的方格，避免重复访问，初始时将编号 $1$ 加入集合 $vis$。 在每一次的操作中，我们取出队首的方格编号 $x$，如果 $x$ 是终点，那么我们就可以返回当前的步数。否则我们将 $x$ 向前走 $1$ 到 $6$ 步，设新的编号为 $y$，如果 $y$ 落在棋盘外，那么我们就直接跳过。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是棋盘的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0909.Snakes%20and%20Ladders/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int snakesAndLadders(int[][] board) {
                // 棋盘边长 n\le 20，格子至多 400。求最少掷骰次数，属于无权最短路。编号按蛇形映射到坐标，遇蛇或梯子则强制传送到目的地。 从 1 开始按层 BFS，每格至多入队一次；走到 n^2 时的层数即为答案，否则返回 -1。
                int n = board.length;
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(1);
                int m = n * n;
                boolean[] vis = new boolean[m + 1];
                // 1. 记录已访问的位置 1。若其他路径也能到达这里，需要判断标记的有效期。
                vis[1] = true;
                for (int ans = 0; !q.isEmpty(); ++ans) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        int x = q.poll();
                        if (x == m) {
                            return ans;
                        }
                        for (int y = x + 1; y <= Math.min(x + 6, m); ++y) {
                            int i = (y - 1) / n, j = (y - 1) % n;
                            if (i % 2 == 1) {
                                j = n - j - 1;
                            }
                            i = n - i - 1;
                            // 2. 样例 1 中，观察本行执行后 z 的变化（节选）  15 → 3 → 4 → 5。
                            int z = board[i][j] == -1 ? y : board[i][j];
                            if (!vis[z]) {
                                // 3. 记录已访问的位置 z。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[z] = true;
                                q.offer(z);
                            }
                        }
                    }
                }
                return -1;
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索 - I
     * This is a shortest path problem on an implicit graph where each square connects to the next 1 to 6 squares (simulating a dice roll). BFS naturally finds the shortest path in an unweighted graph. The tricky part is converting between square numbers and board coordinates, since the board uses a boustrophedon (zigzag) pattern starting from the bottom-left.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/snakes-and-ladders.md
     */
    public static class Method2 {
        public static class Solution {
            public int snakesAndLadders(int[][] board) {
                int n = board.length;
                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[]{1, 0});
                Set<Integer> visit = new HashSet<>();

                while (!q.isEmpty()) {
                    int[] cur = q.poll();
                    // 样例 1 中，观察本行执行后 square 的变化（节选）  1 → 15 → 3 → 4。
                    int square = cur[0], moves = cur[1];

                    for (int i = 1; i <= 6; i++) {
                        int nextSquare = square + i;
                        int[] pos = intToPos(nextSquare, n);
                        int r = pos[0], c = pos[1];
                        if (board[r][c] != -1) {
                            nextSquare = board[r][c];
                        }
                        if (nextSquare == n * n) return moves + 1;
                        if (!visit.contains(nextSquare)) {
                            visit.add(nextSquare);
                            q.offer(new int[]{nextSquare, moves + 1});
                        }
                    }
                }
                return -1;
            }

            private int[] intToPos(int square, int n) {
                int r = (square - 1) / n;
                int c = (square - 1) % n;
                if (r % 2 == 1) c = n - 1 - c;
                r = n - 1 - r;
                return new int[]{r, c};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(909, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":909,\"name\":\"snakesAndLadders\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,35,-1,-1,13,-1],[-1,-1,-1,-1,-1,-1],[-1,15,-1,-1,-1,-1]]],\"expected\":4},{\"inputs\":[[[-1,-1],[-1,3]]],\"expected\":1}]}";
}
