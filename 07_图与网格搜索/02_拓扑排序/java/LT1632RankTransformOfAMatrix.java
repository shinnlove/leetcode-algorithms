package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.Arrays;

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
 * LeetCode 1632 · 矩阵转换后的排名 / Rank Transform of a Matrix · Hard
 * 配套笔记  ../LT_1632_图与网格搜索_矩阵转换后的排名.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]]] → [[1,2],[2,3]]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1218
 * https://leetcode.cn/problems/rank-transform-of-a-matrix/
 * 排序 + 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1632.Rank%20Transform%20of%20a%20Matrix/README.md
 */
public class LT1632RankTransformOfAMatrix {
    public int[][] matrixRankTransform(int[][] matrix) {
        return new Method1.Solution().matrixRankTransform(matrix);
    }

    /**
     * 解法 1 · 排序 + 并查集
     * 秩由同行同列中更小的值决定，相同值还必须同秩。若无重复，按值从小到大扫描、取所在行与列已有最大秩加一即可； $m,n ≤ 500$ 且存在重复时，同值可能通过「同行/同列」连锁。 把同一数值的格子按行、列并查（列编号平移 $m$），每个连通块共享「块内行、列最大秩加一」。 按值排序处理，用行、列最大秩数组更新答案后重置并查集，以免不同数值互相粘连。
     * 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1632.Rank%20Transform%20of%20a%20Matrix/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            private int[] p;
            private int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public void union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 0 → 1 → 1。
                int pa = find(a), pb = find(b);
                if (pa != pb) {
                    if (size[pa] > size[pb]) {
                        p[pb] = pa;
                        size[pa] += size[pb];
                    } else {
                        p[pa] = pb;
                        size[pb] += size[pa];
                    }
                }
            }

            public void reset(int x) {
                p[x] = x;
                size[x] = 1;
            }
        }

        public static class Solution {
            public int[][] matrixRankTransform(int[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                TreeMap<Integer, List<int[]>> d = new TreeMap<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        d.computeIfAbsent(matrix[i][j], k -> new ArrayList<>()).add(new int[] {i, j});
                    }
                }
                int[] rowMax = new int[m];
                int[] colMax = new int[n];
                int[][] ans = new int[m][n];
                UnionFind uf = new UnionFind(m + n);
                int[] rank = new int[m + n];
                for (var ps : d.values()) {
                    for (var p : ps) {
                        uf.union(p[0], p[1] + m);
                    }
                    for (var p : ps) {
                        int i = p[0], j = p[1];
                        rank[uf.find(i)] = Math.max(rank[uf.find(i)], Math.max(rowMax[i], colMax[j]));
                    }
                    for (var p : ps) {
                        int i = p[0], j = p[1];
                        ans[i][j] = 1 + rank[uf.find(i)];
                        rowMax[i] = ans[i][j];
                        colMax[j] = ans[i][j];
                    }
                    for (var p : ps) {
                        uf.reset(p[0]);
                        uf.reset(p[1] + m);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1632_rank_transform_of_a_matrix/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[][] matrixRankTransform(int[][] matrix) {
                int rowCount = matrix.length;
                int colCount = matrix[0].length;
                long[] nums = new long[rowCount * colCount];
                int numsIdx = 0;
                int[] rows = new int[rowCount];
                int[] cols = new int[colCount];

                for (int r = rowCount - 1; r >= 0; r--) {
                    for (int c = colCount - 1; c >= 0; c--) {
                        nums[numsIdx++] = ((long) matrix[r][c] << 32) | ((long) r << 16) | c;
                    }
                }
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int nIdx = 0;
                while (nIdx < numsIdx) {
                    // 2. 样例 1 中，观察本行执行后 num 的变化（节选）  4294967296 → 8589934592 → 12884901888 → 17179869184。
                    long num = nums[nIdx] & 0xFFFFFFFF00000000L;
                    int endIdx = nIdx + 1;
                    while (endIdx < numsIdx && ((nums[endIdx] & 0xFFFFFFFF00000000L) == num)) {
                        endIdx++;
                    }
                    doGroup(matrix, nums, nIdx, endIdx, rows, cols);
                    nIdx = endIdx;
                }
                return matrix;
            }

            private void doGroup(
                    int[][] matrix, long[] nums, int startIdx, int endIdx, int[] rows, int[] cols) {
                if (startIdx + 1 == endIdx) {
                    int r = ((int) nums[startIdx] >> 16) & 0xFFFF;
                    int c = (int) nums[startIdx] & 0xFFFF;
                    matrix[r][c] = rows[r] = cols[c] = Math.max(rows[r], cols[c]) + 1;
                } else {
                    int rowCount = matrix.length;
                    int[] ufind = new int[rowCount + matrix[0].length];
                    Arrays.fill(ufind, -1);
                    for (int nIdx = startIdx; nIdx < endIdx; nIdx++) {
                        int r = ((int) nums[nIdx] >> 16) & 0xFFFF;
                        int c = (int) nums[nIdx] & 0xFFFF;
                        int pr = getIdx(ufind, r);
                        int pc = getIdx(ufind, rowCount + c);
                        if (pr != pc) {
                            ufind[pr] =
                                    Math.min(
                                            Math.min(ufind[pr], ufind[pc]),
                                            -Math.max(rows[r], cols[c]) - 1);
                            ufind[pc] = pr;
                        }
                    }
                    for (int nIdx = startIdx; nIdx < endIdx; nIdx++) {
                        int r = ((int) nums[nIdx] >> 16) & 0xFFFF;
                        int c = (int) nums[nIdx] & 0xFFFF;
                        matrix[r][c] = rows[r] = cols[c] = -ufind[getIdx(ufind, r)];
                    }
                }
            }

            private int getIdx(int[] ufind, int idx) {
                if (ufind[idx] < 0) {
                    return idx;
                } else {
                    ufind[idx] = getIdx(ufind, ufind[idx]);
                    return ufind[idx];
                }
            }
        }
    }


    /**
     * 解法 3 · 并查集、排序、哈希计数
     * 时间 O(mnlog mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1632.%20Rank%20Transform%20of%20a%20Matrix
     */
    public static class Method3 {
        public static class UnionFind {
          public void union(int u, int v) {
            id.putIfAbsent(u, u);
            id.putIfAbsent(v, v);
            final int i = find(u);
            final int j = find(v);
            if (i != j)
              id.put(i, j);
          }

          public Map<Integer, List<Integer>> getGroupIdToValues() {
            Map<Integer, List<Integer>> groupIdToValues = new HashMap<>();
            for (Map.Entry<Integer, Integer> entry : id.entrySet()) {
              final int u = entry.getKey();
              final int i = find(u);
              groupIdToValues.putIfAbsent(i, new ArrayList<>());
              groupIdToValues.get(i).add(u);
            }
            return groupIdToValues;
          }

          private Map<Integer, Integer> id = new HashMap<>();

          private int find(int u) {
            return id.getOrDefault(u, u) == u ? u : find(id.get(u));
          }
        }

        public static class Solution {
          public int[][] matrixRankTransform(int[][] matrix) {
            final int m = matrix.length;
            final int n = matrix[0].length;
            int[][] ans = new int[m][n];
            // {val: [(i, j)]}
            TreeMap<Integer, List<Pair<Integer, Integer>>> valToGrids = new TreeMap<>();
            // rank[i] := the maximum rank of the row or column so far
            int[] maxRankSoFar = new int[m + n];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j) {
                final int val = matrix[i][j];
                valToGrids.putIfAbsent(val, new ArrayList<>());
                valToGrids.get(val).add(new Pair<>(i, j));
              }

            for (Map.Entry<Integer, List<Pair<Integer, Integer>>> entry : valToGrids.entrySet()) {
              final int val = entry.getKey();
              List<Pair<Integer, Integer>> grids = entry.getValue();
              UnionFind uf = new UnionFind();
              for (Pair<Integer, Integer> grid : grids) {
                final int i = grid.getKey();
                final int j = grid.getValue();
                // Union i-th row with j-th col.
                uf.union(i, j + m);
              }
              for (List<Integer> values : uf.getGroupIdToValues().values()) {
                // Get the maximum rank of all the included rows and columns.
                int maxRank = 0;
                for (final int i : values)
                  // maxRank 是滚动维护的历史最大值。新候选 maxRankSoFar[i] 不能改进时保留原值。
                  maxRank = Math.max(maxRank, maxRankSoFar[i]);
                // Update all the rows and columns to maxRank + 1.
                for (final int i : values)
                  maxRankSoFar[i] = maxRank + 1;
              }
              for (Pair<Integer, Integer> grid : grids) {
                final int i = grid.getKey();
                final int j = grid.getValue();
                ans[i][j] = maxRankSoFar[i];
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1632, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1632,\"name\":\"matrixRankTransform\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,4]]],\"expected\":[[1,2],[2,3]]},{\"inputs\":[[[7,7],[7,7]]],\"expected\":[[1,1],[1,1]]},{\"inputs\":[[[20,-21,14],[-19,4,19],[22,-47,24],[-19,4,19]]],\"expected\":[[4,2,3],[1,3,4],[5,1,6],[1,3,4]]}]}";
}
