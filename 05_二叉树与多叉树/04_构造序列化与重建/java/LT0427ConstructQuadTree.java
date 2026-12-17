package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;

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
 * LeetCode 427 · 建立四叉树 / Construct Quad Tree · Medium
 * 配套笔记  ../LT_0427_二叉树与多叉树_建立四叉树.md
 * 四叉树把均匀区域压缩成叶子。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → [[0,1],[1,0],[1,1],[1,1],[1,0]]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #306
 * https://leetcode.cn/problems/construct-quad-tree/
 * DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0427.Construct%20Quad%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/427.%20Construct%20Quad%20Tree
 */
public class LT0427ConstructQuadTree {
    /**
     * 解法 1 · DFS
     * 四叉树要求一块区域全同则为叶子，否则四等分。若对每个可能的子矩形都重新扫描，存在重复，但 $n≤ 64$ 且每次四分，总扫描量可接受。 DFS 扫描当前矩形是否同时出现 $0$ 与 $1$：若只有一种值则建叶子，否则递归四块并挂到四个孩子。 叶节点的 $val$ 取该块颜色；先判定全同再决定是否分裂，避免对纯色块继续切分。 DFS 递归遍历 grid，先判断 grid 是否为叶子节点，是则返回叶子节点相关信息；否则递归 grid 4 个子节点。
     * 时间 O(n² log n)，辅助递归栈 O(log n)，输出树 O(n²)；本实现每层重新扫描子区域，n 为边长。用二维前缀和判同值可降到 O(n²)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0427.Construct%20Quad%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public QuadNode construct(int[][] grid) {
                // 四叉树要求一块区域全同则为叶子，否则四等分。若对每个可能的子矩形都重新扫描，存在重复，但 n\le 64 且每次四分，总扫描量可接受。 DFS 扫描当前矩形是否同时出现 0 与 1：若只有一种值则建叶子，否则递归四块并挂到四个孩子。 叶节点的 val 取该块颜色；先判定全同再决定是否分裂，避免对纯色块继续切分。
                return dfs(0, 0, grid.length - 1, grid[0].length - 1, grid);
            }

            private QuadNode dfs(int a, int b, int c, int d, int[][] grid) {
                int zero = 0, one = 0;
                for (int i = a; i <= c; ++i) {
                    for (int j = b; j <= d; ++j) {
                        if (grid[i][j] == 0) {
                            zero = 1;
                        } else {
                            one = 1;
                        }
                    }
                }
                // 样例 1 中，观察本行执行后 isLeaf 的变化（节选）  false → true → true → true。
                boolean isLeaf = zero + one == 1;
                boolean val = isLeaf && one == 1;
                QuadNode node = new QuadNode(val, isLeaf);
                if (isLeaf) {
                    return node;
                }
                node.topLeft = dfs(a, b, (a + c) / 2, (b + d) / 2, grid);
                node.topRight = dfs(a, (b + d) / 2 + 1, (a + c) / 2, d, grid);
                node.bottomLeft = dfs((a + c) / 2 + 1, b, c, (b + d) / 2, grid);
                node.bottomRight = dfs((a + c) / 2 + 1, (b + d) / 2 + 1, c, d, grid);
                return node;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2 log_4 n)，空间 O(log_4 n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/427.%20Construct%20Quad%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public QuadNode construct(int[][] grid) {
            return helper(grid, 0, 0, grid.length);
          }

          private QuadNode helper(int[][] grid, int i, int j, int w) {
            if (allSame(grid, i, j, w))
              return new QuadNode(grid[i][j] == 1, /*isLeaf=*/true);
            final int half = w / 2;
            return new QuadNode(/*val=*/true, /*isLeaf=*/false,
                            /*topLeft=*/helper(grid, i, j, half),
                            /*topRight=*/helper(grid, i, j + half, half),
                            /*bottomLeft=*/helper(grid, i + half, j, half),
                            /*bottomRight=*/helper(grid, i + half, j + half, half));
          }

          private boolean allSame(int[][] grid, int i, int j, int w) {
            for (int x = i; x < i + w; ++x)
              for (int y = j; y < j + w; ++y)
                if (grid[x][y] != grid[i][j])
                  return false;
            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(427, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":427,\"name\":\"construct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,0]]],\"expected\":[[0,1],[1,0],[1,1],[1,1],[1,0]]},{\"inputs\":[[[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,1,1,1,1],[1,1,1,1,1,1,1,1],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0]]],\"expected\":[[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]}]}";
}
