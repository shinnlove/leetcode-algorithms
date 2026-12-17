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
 * LeetCode 1765 · 地图中的最高点 / Map of Highest Peak · Medium
 * 配套笔记  ../LT_1765_图与网格搜索_地图中的最高点.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,0]]] → [[1,0],[2,1]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #980
 * https://leetcode.cn/problems/map-of-highest-peak/
 * BFS、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1765.Map%20of%20Highest%20Peak/README.md
 */
public class LT1765MapOfHighestPeak {
    public int[][] highestPeak(int[][] isWater) {
        return new Method1.Solution().highestPeak(isWater);
    }

    public int[][] highestPeakV2(int[][] isWater) {
        return new Method2.Solution().highestPeak(isWater);
    }

    /**
     * 解法 1 · BFS
     * 水域高度必须为 $0$，相邻高度差至多为 $1$，且希望陆地点尽量高。高度实际上是到最近水域的距离。 多源 BFS：所有水域入队并置 $0$，弹出时把未访问邻格设为当前高度加一。距离场即为所求高度图。 根据题目描述，水域的高度必须是 $0$，而任意相邻格子的高度差至多为 $1$。因此，我们可以从所有水域格子出发，用 BFS 搜索相邻且未访问过的格子，将其高度置为当前格子的高度再加一。 最后返回结果矩阵即可。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是整数矩阵 isWater 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1765.Map%20of%20Highest%20Peak/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] highestPeak(int[][] isWater) {
                // 水域高度必须为 0，相邻高度差至多为 1，且希望陆地点尽量高。高度实际上是到最近水域的距离。 多源 BFS：所有水域入队并置 0，弹出时把未访问邻格设为当前高度加一。距离场即为所求高度图。
                int m = isWater.length, n = isWater[0].length;
                int[][] ans = new int[m][n];
                Deque<int[]> q = new ArrayDeque<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        ans[i][j] = isWater[i][j] - 1;
                        if (ans[i][j] == 0) {
                            q.offer(new int[] {i, j});
                        }
                    }
                }
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int i = p[0], j = p[1];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                            ans[x][y] = ans[i][j] + 1;
                            q.offer(new int[] {x, y});
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法二仍是多源 BFS，只是按层用 $for$ 弹出当前队列长度，写法与方法一等价，复杂度不变。
     * m×n 网格的每个状态最多扩展一次。时间 O(mn)，辅助队列或已访问表 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1765.Map%20of%20Highest%20Peak/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] highestPeak(int[][] isWater) {
                int m = isWater.length, n = isWater[0].length;
                int[][] ans = new int[m][n];
                Deque<int[]> q = new ArrayDeque<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        ans[i][j] = isWater[i][j] - 1;
                        if (ans[i][j] == 0) {
                            q.offer(new int[] {i, j});
                        }
                    }
                }
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    for (int t = q.size(); t > 0; --t) {
                        var p = q.poll();
                        int i = p[0], j = p[1];
                        for (int k = 0; k < 4; ++k) {
                            int x = i + dirs[k], y = j + dirs[k + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                                ans[x][y] = ans[i][j] + 1;
                                q.offer(new int[] {x, y});
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1765, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1765,\"name\":\"highestPeak\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[0,0]]],\"expected\":[[1,0],[2,1]]},{\"inputs\":[[[0,0,1],[1,0,0],[0,0,0]]],\"expected\":[[1,1,0],[0,1,1],[1,2,2]]}]}";
}
