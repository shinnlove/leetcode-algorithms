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
 * LeetCode 1319 · 连通网络的操作次数 / Number of Operations to Make Network Connected · Medium
 * 配套笔记  ../LT_1319_图与网格搜索_连通网络的操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[0,1],[0,2],[1,2]]] → 1
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #547
 * https://leetcode.cn/problems/number-of-operations-to-make-network-connected/
 * 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1319.Number%20of%20Operations%20to%20Make%20Network%20Connected/README.md
 */
public class LT1319NumberOfOperationsToMakeNetworkConnected {
    public int makeConnected(int n, int[][] connections) {
        return new Method1.Solution().makeConnected(n, connections);
    }

    /**
     * 解法 1 · 并查集
     * 用已有线缆把 $n$ 台机器连成一个网络，每次操作搬动一条线。 $n$、 $m$ 可达 $10^5$，不宜反复建图试连。连通分量数为 $k$ 时，至少需要 $k-1$ 条多余边才能拼成一棵生成树。 并查集扫描边：两端已在同一集合则记为冗余，否则合并并减少分量。若冗余边少于 $k-1$，无法连通，返回 $-1$；否则答案为 $k-1$。 我们可以用并查集维护计算机之间的联通关系。遍历所有的连接，对于每个连接 $(a, b)$，如果 $a$ 和 $b$ 已经联通，那么这个连接是多余的，我们将多余的连接数加一；否则，我们将 $a$ 和 $b$ 连通，然后将联通分量数减一。 最后，如果联通分量数减一大于多余的连接数，说明我们无法使所有计算机联通，返回 -1；否则，返回联通分量数减一。
     * 时间复杂度 O(m log n)，空间复杂度 O(n)。其中 n 和 m 分别是计算机的数量和连接的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1319.Number%20of%20Operations%20to%20Make%20Network%20Connected/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int makeConnected(int n, int[][] connections) {
                // 用已有线缆把 n 台机器连成一个网络，每次操作搬动一条线。 n、 m 可达 10^5，不宜反复建图试连。连通分量数为 k 时，至少需要 k-1 条多余边才能拼成一棵生成树。 并查集扫描边：两端已在同一集合则记为冗余，否则合并并减少分量。若冗余边少于 k-1，无法连通，返回 -1；否则答案为 k-1。
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                int cnt = 0;
                for (int[] e : connections) {
                    // 1. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 1 → 2。
                    int pa = find(e[0]), pb = find(e[1]);
                    if (pa == pb) {
                        ++cnt;
                    } else {
                        p[pa] = pb;
                        --n;
                    }
                }
                return n - 1 > cnt ? -1 : n - 1;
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
     * 解法 2 · 哈希集合、并查集
     * 设 V 个节点、E 条关系。建索引并并查集合并，无秩信息时用 O((V+E)log(V+1)) 的保守摊还界，空间 O(V+E)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1319.java
     */
    public static class Method2 {
        public static class Solution {
        /**
         * My completely original UnionFind solution, good to apply UnionFind template.
         * 1. if number of edges + 1 < n, then there's no way to make all nodes connected;
         * 2. then check how many disconnected clusters are there total, the answer is that number minus one
         *
         */
        public int makeConnected(int n, int[][] connections) {
            int m = connections.length;
            if (m + 1 < n) {
                return -1;
            }
            UnionFind uf = new UnionFind(n);
            for (int[] connection : connections) {
                int a = connection[0];
                int b = connection[1];
                uf.union(a, b);
            }

            //this for loop is needed to be sure all nodes have found its representative, i.e. its absolute root node, to enforce path compression
            for (int i = 0; i < n; i++) {
                uf.find(i);
            }

            Set<Integer> heads = new HashSet<>();
            for (int id : uf.ids) {
                // 样例 1 中，观察本行执行后 heads 的变化（节选）  [2] → [2] → [2] → [2,3]。
                heads.add(id);
            }
            return heads.size() - 1;
        }

        private class UnionFind {
            int[] ids;

            public UnionFind(int n) {
                ids = new int[n];
                for (int i = 0; i < n; i++) {
                    ids[i] = i;
                }
            }

            public void union(int a, int b) {
                int x = find(a);
                int y = find(b);
                if (x != y) {
                    ids[x] = y;
                }
            }

            private int find(int a) {
                if (ids[a] != a) {
                    ids[a] = find(ids[a]);
                }
                return ids[a];
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1319, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1319,\"name\":\"makeConnected\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[0,1],[0,2],[1,2]]],\"expected\":1},{\"inputs\":[6,[[0,1],[0,2],[0,3],[1,2],[1,3]]],\"expected\":2},{\"inputs\":[6,[[0,1],[0,2],[0,3],[1,2]]],\"expected\":-1}]}";
}
