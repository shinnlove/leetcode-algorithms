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
 * LeetCode 1926 · 迷宫中离入口最近的出口 / Nearest Exit from Entrance in Maze · Medium
 * 配套笔记  ../LT_1926_图与网格搜索_迷宫中离入口最近的出口.md
 * 四方向最近出口，入口本身不能算出口。
 * 手算样例 1（参数列表 → 参考结果）  [[["+","+",".","+"],[".",".",".","+"],["+","+","+","."]],[1,2]] → 1
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #310
 * https://leetcode.cn/problems/nearest-exit-from-entrance-in-maze/
 * BFS、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1926.Nearest%20Exit%20from%20Entrance%20in%20Maze/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/b/1926.md
 */
public class LT1926NearestExitFromEntranceInMaze {
    public int nearestExit(char[][] maze, int[] entrance) {
        return new Method1.Solution().nearestExit(maze, entrance);
    }

    public int nearestExitV2(char[][] maze, int[] entrance) {
        return new Method2.Solution().nearestExit(maze, entrance);
    }

    /**
     * 解法 1 · BFS
     * 最近出口是无权网格最短路。DFS 或按路径长度排序都不如按层扩展稳定。入口本身若在边界上也不算出口。 从入口 BFS，把走过的空格改为墙以免再入队。首次走到边界空格时的层数即为答案；队列空则不可达。 层内先弹出再扩四邻，保证步数按距离递增。 我们可以从入口开始，进行广度优先搜索，每次搜索到一个新的空格子，就将其标记为已访问，并将其加入队列，直到找到一个边界上的空格子，返回步数。 具体地，我们定义一个队列 $q$，初始时我们将 $entrance$ 加入队列。定义一个变量 $ans$ 记录步数，初始为 $1$。然后我们开始进行广度优先搜索，每一轮我们取出队列中的所有元素，遍历这些元素，对于每个元素，我们尝试向四个方向移动，如果移动后的位置是一个空格子，我们将其加入队列，并将其标记为已访问。如果移动后的位置是边界上的空格子，我们返回 $ans$。如果队列为空，我们返回 $-1$。这一轮搜索结束后，我们将 $ans$ 加一，继续进行下一轮搜索。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是迷宫的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1926.Nearest%20Exit%20from%20Entrance%20in%20Maze/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int nearestExit(char[][] maze, int[] entrance) {
                // 最近出口是无权网格最短路。DFS 或按路径长度排序都不如按层扩展稳定。入口本身若在边界上也不算出口。 从入口 BFS，把走过的空格改为墙以免再入队。首次走到边界空格时的层数即为答案；队列空则不可达。 层内先弹出再扩四邻，保证步数按距离递增。
                int m = maze.length, n = maze[0].length;
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(entrance);
                maze[entrance[0]][entrance[1]] = '+';
                for (int ans = 1; !q.isEmpty(); ++ans) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        int[] p = q.poll();
                        for (int d = 0; d < 4; ++d) {
                            int x = p[0] + dirs[d], y = p[1] + dirs[d + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && maze[x][y] == '.') {
                                if (x == 0 || x == m - 1 || y == 0 || y == n - 1) {
                                    return ans;
                                }
                                maze[x][y] = '+';
                                q.offer(new int[] {x, y});
                            }
                        }
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 首先，请先学会更简单的二叉树 BFS，讲解请看【基础算法精讲 13】，本文用双列表实现。 网格图 BFS 与二叉树 BFS 的区别是，二叉树只会往下访问左右儿子，不会往上访问父节点；而网格图存在左右横跳的可能，我们要避免重复访问之前访问过的格子。 为此，我们可以在格子坐标 $(i,j)$ 入队前，用一个二维布尔数组 $vis$ 标记 $vis[i][j] = true$。 这样做的好处是，如果发现要入队的格子坐标的 $vis[i][j] = true$，那么就不入队。 这可以避免反复横跳，或者重复访问之前访问过的格子。也能保证队列（列表）中没有重复的格子坐标。
     * m×n 网格的每个状态最多扩展一次。时间 O(mn)，辅助队列或已访问表 O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/b/1926.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

            public int nearestExit(char[][] maze, int[] entrance) {
                int m = maze.length;
                int n = maze[0].length;
                boolean[][] vis = new boolean[m][n];

                int sx = entrance[0];
                int sy = entrance[1]; // 起点
                vis[sx][sy] = true; // 访问标记
                List<int[]> q = List.of(new int[]{sx, sy});

                for (int ans = 1; !q.isEmpty(); ans++) {
                    List<int[]> tmp = q;
                    q = new ArrayList<>();
                    for (int[] p : tmp) {
                        // 注意起点不算终点，不能在这里判断 p 是不是终点
                        for (int[] d : DIRS) { // 访问相邻的格子
                            int x = p[0] + d[0];
                            int y = p[1] + d[1];
                            if (0 <= x && x < m && 0 <= y && y < n && maze[x][y] == '.' && !vis[x][y]) { // 之前没有访问过
                                if (x == 0 || y == 0 || x == m - 1 || y == n - 1) { // 到达终点
                                    return ans;
                                }
                                vis[x][y] = true; // 访问标记
                                q.add(new int[]{x, y});
                            }
                        }
                    }
                }
                return -1; // 无法到达终点
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1926, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1926,\"name\":\"nearestExit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"+\",\"+\",\".\",\"+\"],[\".\",\".\",\".\",\"+\"],[\"+\",\"+\",\"+\",\".\"]],[1,2]],\"expected\":1},{\"inputs\":[[[\"+\",\"+\",\"+\"],[\".\",\".\",\".\"],[\"+\",\"+\",\"+\"]],[1,0]],\"expected\":2},{\"inputs\":[[[\".\",\"+\"]],[0,0]],\"expected\":-1}]}";
}
