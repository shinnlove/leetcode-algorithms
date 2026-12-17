package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 685 · 冗余连接 II / Redundant Connection II · Hard
 * 配套笔记  ../LT_0685_图与网格搜索_冗余连接_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[1,3],[2,3]]] → [2,3]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1884
 * https://leetcode.cn/problems/redundant-connection-ii/
 * 并查集、并查集（模板做法）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0685.Redundant%20Connection%20II/README.md
 */
public class LT0685RedundantConnectionIi {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        return new Method1.Solution().findRedundantDirectedConnection(edges);
    }

    public int[] findRedundantDirectedConnectionV2(int[][] edges) {
        return new Method2.Solution().findRedundantDirectedConnection(edges);
    }

    /**
     * 解法 1 · 并查集
     * 有向树多一条边后，可能出现入度为 $2$ 的点，或指向根形成环，或二者兼有。无向并查集不能直接处理双入边。 先找入度为 $2$ 的两条边。若存在，尝试丢掉较后的那条再并查：仍成环则应删较早的。若没有双入边，则按无向情形删掉成环的那条。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为边的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0685.Redundant%20Connection%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int[] findRedundantDirectedConnection(int[][] edges) {
                int n = edges.length;
                int[] ind = new int[n];
                for (var e : edges) {
                    ++ind[e[1] - 1];
                }
                List<Integer> dup = new ArrayList<>();
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    if (ind[edges[i][1] - 1] == 2) {
                        // 1. 样例 1 中，观察本行执行后 dup 的变化（节选）  [1] → [1,2]。
                        dup.add(i);
                    }
                    p[i] = i;
                }
                if (!dup.isEmpty()) {
                    for (int i = 0; i < n; ++i) {
                        if (i == dup.get(1)) {
                            continue;
                        }
                        int pu = find(edges[i][0] - 1);
                        int pv = find(edges[i][1] - 1);
                        if (pu == pv) {
                            return edges[dup.get(0)];
                        }
                        p[pu] = pv;
                    }
                    return edges[dup.get(1)];
                }
                for (int i = 0;; ++i) {
                    int pu = find(edges[i][0] - 1);
                    int pv = find(edges[i][1] - 1);
                    if (pu == pv) {
                        return edges[i];
                    }
                    p[pu] = pv;
                }
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 并查集（模板做法）
     * 判定逻辑与方法一相同，只是把路径压缩与按秩合并收进模板类，主函数只处理 `dup` 与 `union` 失败。
     * 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为边的数量，而 α(n) 是阿克曼函数的反函数，可以认为是一个很小的常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0685.Redundant%20Connection%20II/README.md
     */
    public static class Method2 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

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

            public boolean union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public int[] findRedundantDirectedConnection(int[][] edges) {
                int n = edges.length;
                int[] ind = new int[n];
                for (var e : edges) {
                    ++ind[e[1] - 1];
                }
                List<Integer> dup = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    if (ind[edges[i][1] - 1] == 2) {
                        // 2. 样例 1 中，观察本行执行后 dup 的变化（节选）  [1] → [1,2]。
                        dup.add(i);
                    }
                }
                UnionFind uf = new UnionFind(n);
                if (!dup.isEmpty()) {
                    for (int i = 0; i < n; ++i) {
                        if (i == dup.get(1)) {
                            continue;
                        }
                        if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                            return edges[dup.get(0)];
                        }
                    }
                    return edges[dup.get(1)];
                }
                for (int i = 0;; ++i) {
                    if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                        return edges[i];
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(685, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":685,\"name\":\"findRedundantDirectedConnection\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[1,3],[2,3]]],\"expected\":[2,3]},{\"inputs\":[[[1,2],[2,3],[3,4],[4,1],[1,5]]],\"expected\":[4,1]}]}";
}
