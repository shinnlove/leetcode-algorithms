package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;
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
 * LeetCode 1697 · 检查边长度限制的路径是否存在 / Checking Existence of Edge Length Limited Paths · Hard
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1868
 * https://leetcode.cn/problems/checking-existence-of-edge-length-limited-paths/
 * 离线查询 + 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1697.Checking%20Existence%20of%20Edge%20Length%20Limited%20Paths/README.md
 */
public class LT1697CheckingExistenceOfEdgeLengthLimitedPaths {
    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        return new Method1.Solution().distanceLimitedPathsExist(n, edgeList, queries);
    }

    /**
     * 解法 1 · 离线查询 + 并查集
     * 多次询问两点之间是否存在所有边权都严格小于 $limit$ 的路径。在线对每问重建图过慢，询问之间互相独立，可离线。 边与询问都按权/限制升序，双指针把权小于当前 $limit$ 的边加入并查集，再查询两点是否同根。 用下标记下原询问顺序，填回答案数组。
     * 时间复杂度 O(m log m + q log q)。其中 m 和 q 分别为边数和查询数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1697.Checking%20Existence%20of%20Edge%20Length%20Limited%20Paths/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(edgeList, (a, b) -> a[2] - b[2]);
                int m = queries.length;
                boolean[] ans = new boolean[m];
                Integer[] qid = new Integer[m];
                for (int i = 0; i < m; ++i) {
                    qid[i] = i;
                }
                Arrays.sort(qid, (i, j) -> queries[i][2] - queries[j][2]);
                int j = 0;
                for (int i : qid) {
                    int a = queries[i][0], b = queries[i][1], limit = queries[i][2];
                    while (j < edgeList.length && edgeList[j][2] < limit) {
                        int u = edgeList[j][0], v = edgeList[j][1];
                        p[find(u)] = find(v);
                        ++j;
                    }
                    ans[i] = find(a) == find(b);
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }


    /**
     * 解法 2 · 并查集、排序
     * 先把关系映射到代表元，再对代表元做合并或比较。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 有 V 个点、E 条边、Q 个查询，排序和离线合并的时间上界 O((V+E+Q)log(V+E+Q+1))，存储 O(V+E+Q)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1697_checking_existence_of_edge_length_limited_paths/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static class Dsu {
                private int[] parent;

                public Dsu(int n) {
                    parent = new int[n];
                    Arrays.fill(parent, -1);
                }

                public int find(int num) {
                    if (parent[num] == -1) {
                        return num;
                    }
                    parent[num] = find(parent[num]);
                    return parent[num];
                }

                public void union(int a, int b) {
                    int p1 = find(a);
                    int p2 = find(b);
                    if (p1 != p2) {
                        parent[p2] = p1;
                    }
                }
            }

            public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(edgeList, (o1, o2) -> Integer.compare(o1[2], o2[2]));
                int[][] data = new int[queries.length][4];
                for (int i = 0; i < queries.length; i++) {
                    data[i] = new int[] {queries[i][0], queries[i][1], queries[i][2], i};
                }
                Arrays.sort(data, (o1, o2) -> Integer.compare(o1[2], o2[2]));
                Dsu d = new Dsu(n);
                int j = 0;
                boolean[] ans = new boolean[queries.length];
                for (int[] datum : data) {
                    while (j < edgeList.length && edgeList[j][2] < datum[2]) {
                        // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
                        d.union(edgeList[j][0], edgeList[j][1]);
                        j++;
                    }
                    if (d.find(datum[0]) == d.find(datum[1])) {
                        ans[datum[3]] = true;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1697, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1697,\"name\":\"distanceLimitedPathsExist\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1,2],[1,2,4],[2,0,8],[1,0,16]],[[0,1,2],[0,2,5]]],\"expected\":[false,true]},{\"inputs\":[5,[[0,1,10],[1,2,5],[2,3,9],[3,4,13]],[[0,4,14],[1,4,13]]],\"expected\":[true,false]}]}";
}
