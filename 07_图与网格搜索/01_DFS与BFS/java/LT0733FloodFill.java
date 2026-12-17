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
 * LeetCode 733 · 图像渲染 / Flood Fill · Easy
 * 配套笔记  ../LT_0733_图与网格搜索_图像渲染.md
 * 从指定起点扩散同色连通块，旧色等于新色要提前返回。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,1,0],[1,0,1]],1,1,2] → [[2,2,2],[2,2,0],[2,0,1]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #339
 * https://leetcode.cn/problems/flood-fill/
 * DFS、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0733.Flood%20Fill/README.md
 */
public class LT0733FloodFill {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        return new Method1.Solution().floodFill(image, sr, sc, color);
    }

    public int[][] floodFillV2(int[][] image, int sr, int sc, int color) {
        return new Method2.Solution().floodFill(image, sr, sc, color);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(sr, sc) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 从起点把四连通的同色像素改成目标色。网格规模有限，一次遍历即可。起点颜色已是目标色时不应再走，否则会无限重入。 连通块是图上的四邻域，深度优先把每个仍为原色 $oc$ 的邻居改掉即可，改色本身兼作访问标记。 先记下 $oc$，仅当它与 $color$ 不同时从 $(sr,sc)$ 递归。时间与连通块大小成正比。 我们记初始像素的颜色为 $oc$，如果 $oc$ 不等于目标颜色 $color$，我们就从 $(sr, sc)$ 开始深度优先搜索，将所有符合条件的像素点的颜色都更改成目标颜色。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为二维数组 image 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0733.Flood%20Fill/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] image;
            private int oc;
            private int color;
            // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};

            public int[][] floodFill(int[][] image, int sr, int sc, int color) {
                oc = image[sr][sc];
                if (oc == color) {
                    return image;
                }
                this.image = image;
                this.color = color;
                dfs(sr, sc);
                return image;
            }

            private void dfs(int i, int j) {
                image[i][j] = color;
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < image.length && y >= 0 && y < image[0].length && image[x][y] == oc) {
                        dfs(x, y);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一用递归，连通块很大时栈深与网格同阶。同一连通只需改层序扩展。 队列从起点出发，弹出后把仍为 $oc$ 的四邻改色入队。渐近复杂度相同，避免递归栈。 我们首先判断初始像素的颜色是否等于目标颜色，如果等于，直接返回原图像。否则，我们可以使用广度优先搜索的方法，从 $(sr, sc)$ 开始，将所有符合条件的像素点的颜色都更改成目标颜色。 具体地，我们定义一个队列 $q$，将初始像素 $(sr, sc)$ 加入队列。然后我们不断从队列中取出像素点 $(i, j)$，将其颜色更改成目标颜色，并将其上下左右四个方向上与初始像素的原始颜色相同的像素点加入队列。直到队列为空，我们就完成了图像的渲染。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为二维数组 image 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0733.Flood%20Fill/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] floodFill(int[][] image, int sr, int sc, int color) {
                if (image[sr][sc] == color) {
                    return image;
                }
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {sr, sc});
                int oc = image[sr][sc];
                image[sr][sc] = color;
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int i = p[0], j = p[1];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < image.length && y >= 0 && y < image[0].length
                            && image[x][y] == oc) {
                            q.offer(new int[] {x, y});
                            image[x][y] = color;
                        }
                    }
                }
                return image;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0733_flood_fill/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
                int o = image[sr][sc];
                helper(image, sr, sc, newColor, o);
                return image;
            }

            private void helper(int[][] img, int r, int c, int n, int o) {
                // 边界自测  令 r 恰好等于 img.length，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (r >= img.length
                        || c >= img[0].length
                        || r < 0
                        || c < 0
                        || img[r][c] == n
                        || img[r][c] != o) {
                    return;
                }
                img[r][c] = n;
                helper(img, r + 1, c, n, o);
                helper(img, r - 1, c, n, o);
                helper(img, r, c + 1, n, o);
                helper(img, r, c - 1, n, o);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(733, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":733,\"name\":\"floodFill\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1],[1,1,0],[1,0,1]],1,1,2],\"expected\":[[2,2,2],[2,2,0],[2,0,1]]},{\"inputs\":[[[0,0,0],[0,0,0]],0,0,0],\"expected\":[[0,0,0],[0,0,0]]}]}";
}
