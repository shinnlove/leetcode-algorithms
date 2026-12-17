package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;
import java.util.PriorityQueue;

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
 * LeetCode 990 · 等式方程的可满足性 / Satisfiability of Equality Equations · Medium
 * 配套笔记  ../LT_0990_图与网格搜索_等式方程的可满足性.md
 * 等式先合并再检查不等式：先只处理==关系，把必须相等的字母并为同组；第二遍检查每条!=是否落在同组。顺序交错处理可能在后续合并后漏掉冲突。
 * 手算样例 1（参数列表 → 参考结果）  [["a==b","b!=a"]] → false
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #746
 * https://leetcode.cn/problems/satisfiability-of-equality-equations/
 * 题解实现、并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0990.Satisfiability%20of%20Equality%20Equations/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/990.%20Satisfiability%20of%20Equality%20Equations
 */
public class LT0990SatisfiabilityOfEqualityEquations {
    public boolean equationsPossible(String[] equations) {
        return new Method1.Solution().equationsPossible(equations);
    }

    public boolean equationsPossibleV2(String[] equations) {
        return new Method2.Solution().equationsPossible(equations);
    }

    /**
     * 解法 1 · 先合并等式，再核验不等式
     * 若干形如 $a = b$ / $a \ne b$ 的方程，判断能否同时成立。相等具有传递性，应先全部合并。并查集处理所有 `==`，再检查每条 `!=` 的两端是否已在同一连通块；若是则矛盾。
     * n 条等式，至多 26 个变量。并查集时间 O(n·α(26))，辅助 O(26)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0990.Satisfiability%20of%20Equality%20Equations/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public boolean equationsPossible(String[] equations) {
                p = new int[26];
                for (int i = 0; i < 26; ++i) {
                    p[i] = i;
                }
                for (String e : equations) {
                    int a = e.charAt(0) - 'a', b = e.charAt(3) - 'a';
                    if (e.charAt(1) == '=') {
                        p[find(a)] = find(b);
                    }
                }
                for (String e : equations) {
                    int a = e.charAt(0) - 'a', b = e.charAt(3) - 'a';
                    if (e.charAt(1) == '!' && find(a) == find(b)) {
                        return false;
                    }
                }
                return true;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/990.%20Satisfiability%20of%20Equality%20Equations
     */
    public static class Method2 {
        public static class UnionFind {
          public UnionFind(int n) {
            id = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; ++i)
              id[i] = i;
          }

          public void unionByRank(int u, int v) {
            final int i = find(u);
            final int j = find(v);
            if (i == j)
              return;
            if (rank[i] < rank[j]) {
              id[i] = j;
            } else if (rank[i] > rank[j]) {
              id[j] = i;
            } else {
              id[i] = j;
              ++rank[j];
            }
          }

          public int find(int u) {
            return id[u] == u ? u : (id[u] = find(id[u]));
          }

          private int[] id;
          private int[] rank;
        }

        public static class Solution {
          public boolean equationsPossible(String[] equations) {
            UnionFind uf = new UnionFind(26);

            for (final String e : equations)
              if (e.charAt(1) == '=') {
                final int x = e.charAt(0) - 'a';
                final int y = e.charAt(3) - 'a';
                uf.unionByRank(x, y);
              }

            for (final String e : equations)
              if (e.charAt(1) == '!') {
                final int x = e.charAt(0) - 'a';
                final int y = e.charAt(3) - 'a';
                if (uf.find(x) == uf.find(y))
                  return false;
              }

            return true;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、并查集
     * 设 V 个节点、E 条关系。建索引并并查集合并，无秩信息时用 O((V+E)log(V+1)) 的保守摊还界，空间 O(V+E)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/10-Union-Find/1-Basic/0990-satisfiability-of-equality-equations/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public boolean equationsPossible(String[] equations) {
                UnionFind unionFind = new UnionFind(26);

                for (String equation : equations) {
                    char[] charArray = equation.toCharArray();
                    if (charArray[1] == '=') {
                        int index1 = charArray[0] - 'a';
                        int index2 = charArray[3] - 'a';
                        unionFind.union(index1, index2);
                    }
                }

                for (String equation : equations) {
                    char[] charArray = equation.toCharArray();
                    if (charArray[1] == '!') {
                        int index1 = charArray[0] - 'a';
                        int index2 = charArray[3] - 'a';
                        if (unionFind.isConnected(index1, index2)) {
                            // 如果不在一个连通分量中，表示等式有矛盾，根据题意，返回 false
                            return false;
                        }
                    }
                }
                // 如果检查了所有不等式，都没有发现矛盾，返回 true
                return true;
            }

            private class UnionFind {

                private int[] parent;

                public UnionFind(int n) {
                    parent = new int[n];
                    for (int i = 0; i < n; i++) {
                        parent[i] = i;
                    }
                }

                public int find(int x) {
                    while (x != parent[x]) {
                        parent[x] = parent[parent[x]];
                        x = parent[x];
                    }
                    return x;
                }

                /**
                 * @param x
                 * @param y
                 * @return 如果合并成功，返回 true
                 */
                public void union(int x, int y) {
                    int rootX = find(x);
                    int rootY = find(y);
                    parent[rootX] = rootY;
                }

                public boolean isConnected(int x, int y) {
                    return find(x) == find(y);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(990, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":990,\"name\":\"equationsPossible\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"a==b\",\"b!=a\"]],\"expected\":false},{\"inputs\":[[\"b==a\",\"a==b\"]],\"expected\":true}]}";
}
