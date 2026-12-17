package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 994 · 腐烂的橘子 / Rotting Oranges · Medium
 * 配套笔记  ../LT_0994_图与网格搜索_腐烂的橘子.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,1,1],[1,1,0],[0,1,1]]] → 4
 * 自测  所有初始烂橘子在第 0 分钟同时传播。隔着空格无法感染的鲜橘子会令答案为 −1。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #20
 * https://leetcode.cn/problems/rotting-oranges/
 * 多源 BFS 按层传播、按分钟重新扫描网格、从每个新鲜橘子反向寻找最近腐烂源
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0994.Rotting%20Oranges/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotting-fruit.md
 * 本版依据题面条件独立编写
 */
public class LT0994RottingOranges {
    public int orangesRotting(int[][] grid) {
        return new Method1.Solution().orangesRotting(grid);
    }

    public int orangesRottingV2(int[][] grid) {
        return new Method2.Solution().orangesRotting(grid);
    }

    public int orangesRottingV3(int[][] g) {
        return new Method3.Solution().orangesRotting(g);
    }

    /**
     * 解法 1 · 多源 BFS 按层传播
     * 腐烂每分钟向四邻扩散，求全部变烂的最短时间。多源同时扩散，属于无权最短路。先把所有烂橘入队并统计鲜橘，按层 BFS；鲜橘计数归零时的层数即为答案，队列空仍有鲜橘则返回 $-1$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0994.Rotting%20Oranges/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int orangesRotting(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                Deque<int[]> q = new ArrayDeque<>();
                int cnt = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            ++cnt;
                        } else if (grid[i][j] == 2) {
                            q.offer(new int[] {i, j});
                        }
                    }
                }
                final int[] dirs = {-1, 0, 1, 0, -1};
                for (int ans = 1; !q.isEmpty() && cnt > 0; ++ans) {
                    // 1. 锁定本分钟可传播的橘子数量，新感染的要到下一分钟才能向外传播。
                    for (int k = q.size(); k > 0; --k) {
                        var p = q.poll();
                        for (int d = 0; d < 4; ++d) {
                            int x = p[0] + dirs[d], y = p[1] + dirs[d + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                                // 2. 入队时立即染色，避免两个邻居同时发现它而重复减少鲜橘子数。
                                grid[x][y] = 2;
                                q.offer(new int[] {x, y});
                                if (--cnt == 0) {
                                    return ans;
                                }
                            }
                        }
                    }
                }
                return cnt > 0 ? -1 : 0;
            }
        }
    }

    /**
     * 解法 2 · 按分钟重新扫描网格
     * This is still BFS by levels, but instead of using a queue, we simulate "minutes" with grid marking. Think of each loop iteration as 1 minute: - Cells with value 2 are the oranges that are rotten _at the start of this minute_. - Any fresh neighbor they rot during this minute is temporarily marked as 3 (meaning "will become rotten next minute"). - After scanning the whole grid, we convert all 3 → 2 to prepare for the next min…
     * 时间: O((m * n) ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotting-fruit.md
     */
    public static class Method2 {
        public static class Solution {
            public int orangesRotting(int[][] grid) {
                int ROWS = grid.length, COLS = grid[0].length;
                int fresh = 0, time = 0;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] == 1) fresh++;
                    }
                }

                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

                while (fresh > 0) {
                    boolean flag = false;
                    for (int r = 0; r < ROWS; r++) {
                        for (int c = 0; c < COLS; c++) {
                            if (grid[r][c] == 2) {
                                for (int[] d : directions) {
                                    // 2. 样例 1 中，观察本行执行后 row 的变化（节选）  0 → 0 → 1 → -1。
                                    int row = r + d[0], col = c + d[1];
                                    if (row >= 0 && col >= 0 &&
                                        row < ROWS && col < COLS &&
                                        grid[row][col] == 1) {
                                        grid[row][col] = 3;
                                        fresh--;
                                        flag = true;
                                    }
                                }
                            }
                        }
                    }

                    if (!flag) return -1;

                    for (int r = 0; r < ROWS; r++) {
                        for (int c = 0; c < COLS; c++) {
                            if (grid[r][c] == 3) grid[r][c] = 2;
                        }
                    }

                    time++;
                }

                return time;
            }
        }
    }

    /**
     * 解法 3 · 从每个新鲜橘子反向寻找最近腐烂源
     * 原图中每个新鲜格子的变坏时刻等于它到任意初始腐烂格子的最短距离。分别做 BFS，取这些最近距离的最大值。有格子找不到源就返回 −1。
     * 设 V 为格子数，F 为新鲜橘子数。时间 O(FV)，辅助 O(V)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public int orangesRotting(int[][] g){
                int rows=g.length,cols=g[0].length,best=0;int[] d={0,1,0,-1,0};
                for(int i=0;i<rows;i++)for(int j=0;j<cols;j++)if(g[i][j]==1){
                    Queue<int[]> q=new ArrayDeque<>();boolean[][] seen=new boolean[rows][cols];
                    q.add(new int[]{i,j,0});seen[i][j]=true;int found=-1;
                    while(!q.isEmpty()){int[] t=q.remove();if(g[t[0]][t[1]]==2){found=t[2];break;}
                        for(int k=0;k<4;k++){int r=t[0]+d[k],c=t[1]+d[k+1];
                            if(r>=0&&r<rows&&c>=0&&c<cols&&!seen[r][c]&&g[r][c]!=0){seen[r][c]=true;q.add(new int[]{r,c,t[2]+1});}
                        }
                    }
                    // best 是滚动维护的历史最大值。新候选 found 不能改进时保留原值。
                    if(found<0)return -1;best=Math.max(best,found);
                }
                return best;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(994, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":994,\"name\":\"orangesRotting\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1,1],[1,1,0],[0,1,1]]],\"expected\":4},{\"inputs\":[[[2,1,1],[0,1,1],[1,0,1]]],\"expected\":-1},{\"inputs\":[[[0,2]]],\"expected\":0}]}";
}
