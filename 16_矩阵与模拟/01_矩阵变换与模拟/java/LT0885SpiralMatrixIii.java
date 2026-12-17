package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 885 · 螺旋矩阵 III / Spiral Matrix III · Medium
 * 配套笔记  ../LT_0885_矩阵与模拟_螺旋矩阵_III.md
 * 手算样例 1（参数列表 → 参考结果）  [1,4,0,0] → [[0,0],[0,1],[0,2],[0,3]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1692
 * https://leetcode.cn/problems/spiral-matrix-iii/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md
 */
public class LT0885SpiralMatrixIii {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        return new Method1.Solution().spiralMatrixIII(rows, cols, rStart, cStart);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 从给定起点按东、南、西、北螺旋走遍网格。步长模式为 $1,1,2,2,3,3,\ldots$，网格至多 $100× 100$，模拟即可。 按方向与当前步长前进，落在界内则记录。走完东南后步长加一，走完西北后再加一。收集满 $rows· cols$ 个点即停。
     * 设远角与起点最大切比雪夫距离为 R，螺旋行走 O(R²)，除返回坐标外辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
                int cnt = rows * cols;
                int[][] ans = new int[cnt][2];
                ans[0] = new int[] {rStart, cStart};
                if (cnt == 1) {
                    return ans;
                }
                for (int k = 1, idx = 1;; k += 2) {
                    // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                    int[][] dirs = new int[][] {{0, 1, k}, {1, 0, k}, {0, -1, k + 1}, {-1, 0, k + 1}};
                    for (int[] dir : dirs) {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  0 → 1 → 0 → -1。
                        int r = dir[0], c = dir[1], dk = dir[2];
                        while (dk-- > 0) {
                            rStart += r;
                            cStart += c;
                            if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
                                ans[idx++] = new int[] {rStart, cStart};
                                if (idx == cnt) {
                                    return ans;
                                }
                            }
                        }
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0885_spiral_matrix_iii/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            public int[][] spiralMatrixIII(int rows, int cols, int y, int x) {
                int localX = x;
                int localY = y;
                int[] i = {0};
                int[] moves = {0};
                int[][] result = new int[rows * cols][2];
                result[0][0] = y;
                result[0][1] = x;
                i[0]++;
                while (i[0] < result.length) {
                    moves[0]++;
                    // Move right
                    localX = getXRight(rows, cols, localX, localY, i, moves, result);
                    if (i[0] >= result.length) {
                        break;
                    }
                    // Move down
                    localY = getYDown(rows, cols, localX, localY, i, moves, result);
                    if (i[0] >= result.length) {
                        break;
                    }
                    moves[0]++;
                    // Move left
                    localX = getXLeft(rows, cols, localX, localY, i, moves, result);
                    if (i[0] >= result.length) {
                        break;
                    }
                    // Move up
                    localY = getYUp(rows, cols, localX, localY, i, moves, result);
                }
                return result;
            }

            private int getYUp(
                    int rows, int cols, int localX, int localY, int[] i, int[] moves, int[][] result) {
                if (localX < 0 || localX >= cols) {
                    localY -= moves[0];
                } else {
                    for (int j = 0; j < moves[0]; j++) {
                        localY--;
                        if (localY >= 0 && localY < rows) {
                            result[i[0]][0] = localY;
                            result[i[0]][1] = localX;
                            i[0]++;
                        }
                    }
                }
                return localY;
            }

            private int getXLeft(
                    int rows, int cols, int localX, int localY, int[] i, int[] moves, int[][] result) {
                if (localY < 0 || localY >= rows) {
                    localX -= moves[0];
                } else {
                    for (int j = 0; j < moves[0]; j++) {
                        localX--;
                        if (localX >= 0 && localX < cols) {
                            result[i[0]][0] = localY;
                            result[i[0]][1] = localX;
                            i[0]++;
                        }
                    }
                }
                return localX;
            }

            private int getYDown(
                    int rows, int cols, int localX, int localY, int[] i, int[] moves, int[][] result) {
                if (localX < 0 || localX >= cols) {
                    localY += moves[0];
                } else {
                    for (int j = 0; j < moves[0]; j++) {
                        // 样例 1 中，观察本行执行后 localY 的变化（节选）  1 → 0 → 1 → 2。
                        localY++;
                        if (localY >= 0 && localY < rows) {
                            result[i[0]][0] = localY;
                            result[i[0]][1] = localX;
                            i[0]++;
                        }
                    }
                }
                return localY;
            }

            private int getXRight(
                    int rows, int cols, int localX, int localY, int[] i, int[] moves, int[][] result) {
                if (localY < 0 || localY >= rows) {
                    localX += moves[0];
                } else {
                    for (int j = 0; j < moves[0]; j++) {
                        localX++;
                        if (localX >= 0 && localX < cols) {
                            result[i[0]][0] = localY;
                            result[i[0]][1] = localX;
                            i[0]++;
                        }
                    }
                }
                return localX;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(885, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":885,\"name\":\"spiralMatrixIII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,4,0,0],\"expected\":[[0,0],[0,1],[0,2],[0,3]]},{\"inputs\":[5,6,1,4],\"expected\":[[1,4],[1,5],[2,5],[2,4],[2,3],[1,3],[0,3],[0,4],[0,5],[3,5],[3,4],[3,3],[3,2],[2,2],[1,2],[0,2],[4,5],[4,4],[4,3],[4,2],[4,1],[3,1],[2,1],[1,1],[0,1],[4,0],[3,0],[2,0],[1,0],[0,0]]}]}";
}
