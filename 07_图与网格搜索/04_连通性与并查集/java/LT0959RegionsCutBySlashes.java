package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 959 · 由斜杠划分区域 / Regions Cut By Slashes · Medium
 * 配套笔记  ../LT_0959_图与网格搜索_由斜杠划分区域.md
 * 手算样例 1（参数列表 → 参考结果）  [[" /","/ "]] → 2
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1071
 * https://leetcode.cn/problems/regions-cut-by-slashes/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0959.Regions%20Cut%20By%20Slashes/README.md
 */
public class LT0959RegionsCutBySlashes {
    public int regionsBySlashes(String[] grid) {
        return new Method1.Solution().regionsBySlashes(grid);
    }

    /**
     * 解法 1 · 拆分格子内部区域并合并边界
     * 斜线把格子切成若干区域， $n≤ 30$。把每个格子分成上下左右四块三角形，相邻块在无墙处合并：格子内部按 `'/'`、`'\\'` 或空格连边，格子之间沿共享边相连。并查集维护块数，初始 $4n^2$，每次成功合并减一。
     * n×n 方格拆成常数个部件。并查集合并时间 O(n²α(n²))，辅助 O(n²)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0959.Regions%20Cut%20By%20Slashes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;
            private int size;

            public int regionsBySlashes(String[] grid) {
                int n = grid.length;
                size = n * n * 4;
                p = new int[size];
                for (int i = 0; i < p.length; ++i) {
                    p[i] = i;
                }
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int k = i * n + j;
                        if (i < n - 1) {
                            union(4 * k + 2, (k + n) * 4);
                        }
                        if (j < n - 1) {
                            union(4 * k + 1, (k + 1) * 4 + 3);
                        }
                        char v = grid[i].charAt(j);
                        if (v == '/') {
                            union(4 * k, 4 * k + 3);
                            union(4 * k + 1, 4 * k + 2);
                        } else if (v == '\\') {
                            union(4 * k, 4 * k + 1);
                            union(4 * k + 2, 4 * k + 3);
                        } else {
                            union(4 * k, 4 * k + 1);
                            union(4 * k + 1, 4 * k + 2);
                            union(4 * k + 2, 4 * k + 3);
                        }
                    }
                }
                return size;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            private void union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  2 → 1 → 0 → 7。
                int pa = find(a);
                int pb = find(b);
                if (pa == pb) {
                    return;
                }
                p[pa] = pb;
                --size;
            }
        }
    }


    /**
     * 解法 2 · 并查集
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/10-Union-Find/2-Advance/0959-regions-cut-by-slashes/src/Solution3.java
     */
    public static class Method2 {
        public static class Solution {

            public int regionsBySlashes(String[] grid) {
                int N = grid.length;
                int size = 4 * N * N;

                UnionFind unionFind = new UnionFind(size);
                for (int i = 0; i < N; i++) {
                    char[] row = grid[i].toCharArray();
                    for (int j = 0; j < N; j++) {
                        // 1. 样例 1 中，观察本行执行后 index 的变化（节选）  0 → 4 → 8 → 12。
                        int index = 4 * (i * N + j);
                        char c = row[j];
                        // 单元格内合并
                        if (c == '/') {
                            // 合并 0、3，合并 1、2
                            unionFind.union(index, index + 3);
                            unionFind.union(index + 1, index + 2);
                        } else if (c == '\\') {
                            // 合并 0、1，合并 2、3
                            unionFind.union(index, index + 1);
                            unionFind.union(index + 2, index + 3);
                        } else {
                            unionFind.union(index, index + 1);
                            unionFind.union(index + 1, index + 2);
                            unionFind.union(index + 2, index + 3);
                        }

                        // 单元格间合并
                        // 向左合并：3 当前 1 （左一列）
                        if (j - 1 >= 0) {
                            unionFind.union(index + 3, 4 * (i * N + j - 1) + 1);
                        }
                        // 向下合并：2（当前）0 （下一行）
                        if (i + 1 < N) {
                            unionFind.union(index + 2, 4 * ((i + 1) * N + j));
                        }
                    }
                }
                return unionFind.getCount();
            }

            private class UnionFind {

                private int[] parent;

                private int count;

                public int getCount() {
                    return count;
                }

                public UnionFind(int n) {
                    this.count = n;
                    this.parent = new int[n];
                    for (int i = 0; i < n; i++) {
                        parent[i] = i;
                    }
                }

                public int find(int x) {
                    if (x != parent[x]) {
                        // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                        parent[x] = find(parent[x]);
                    }
                    return parent[x];
                }

                public void union(int x, int y) {
                    int rootX = find(x);
                    int rootY = find(y);

                    if (rootX == rootY) {
                        return;
                    }

                    parent[rootX] = rootY;
                    count--;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(959, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":959,\"name\":\"regionsBySlashes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\" /\",\"/ \"]],\"expected\":2},{\"inputs\":[[\" /\",\"  \"]],\"expected\":1},{\"inputs\":[[\"/\\\\\",\"\\\\/\"]],\"expected\":5}]}";
}
