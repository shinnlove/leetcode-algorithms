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
 * LeetCode 947 · 移除最多的同行或同列石头 / Most Stones Removed with Same Row or Column · Medium
 * 配套笔记  ../LT_0947_图与网格搜索_移除最多的同行或同列石头.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]] → 5
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #516
 * https://leetcode.cn/problems/most-stones-removed-with-same-row-or-column/
 * 并查集、并查集（优化）、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0947.Most%20Stones%20Removed%20with%20Same%20Row%20or%20Column/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/112/c/947.md
 */
public class LT0947MostStonesRemovedWithSameRowOrColumn {
    public int removeStones(int[][] stones) {
        return new Method1.Solution().removeStones(stones);
    }

    public int removeStonesV2(int[][] stones) {
        return new Method2.Solution().removeStones(stones);
    }

    public int removeStonesV3(int[][] stones) {
        return new Method3.Solution().removeStones(stones);
    }

    /**
     * 解法 1 · 并查集
     * 同行或同列的石头可互相到达，一个连通块最后只能留一块，故答案为 $n$ 减去连通块数。两两检查是否同行同列并入并查集，成功合并的次数即为可移除数。 我们可以用并查集维护石头之间的关系。如果两块石头在同一行或同一列，我们就认为它们之间有关系，可以通过并查集将它们连接起来。最后，我们统计并查集中有多少个连通分量，这个数值就是可以剩余的石头的数量，那么总共可以移除的石头数量就是石头总数减去剩余的石头数量。我们也可以在合并的时候，记录成功合并的次数，这个次数就是可以移除的石头的数量。
     * 时间复杂度 O(n^2 α(n))，空间复杂度 O(n)。其中 n 为石头的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0947.Most%20Stones%20Removed%20with%20Same%20Row%20or%20Column/README.md
     */
    public static class Method1 {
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
                // 同行或同列的石头可互相到达，一个连通块最后只能留一块，故答案为 n 减去连通块数。两两检查是否同行同列并入并查集，成功合并的次数即为可移除数。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  1 → 2 → 3 → 4。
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
            public int removeStones(int[][] stones) {
                int n = stones.length;
                UnionFind uf = new UnionFind(n);
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]) {
                            ans += uf.union(i, j) ? 1 : 0;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 并查集（优化）
     * 方法一对石头两两连边，为平方级。行与列本身可作为并查集元素：把列加上偏移后与行合并，同一行或同一列自动连通。剩余块数等于不同行根的个数。 我们可以将石头的纵坐标加上一个偏移量，这样就可以将横坐标和纵坐标统一起来，然后用并查集维护横坐标和纵坐标之间的关系。 我们遍历每一块石头，将横坐标与纵坐标进行合并。 最后，我们再遍历所有石头，将每块石头的横坐标的根节点放到一个集合中，那么这个集合的数量就是可以剩余的石头的数量，总共可以移除的石头数量就是石头总数减去剩余的石头数量。
     * 时间复杂度 O(n α(m))，空间复杂度 O(m)。其中 n 和 m 分别为石头的数量和横纵坐标的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0947.Most%20Stones%20Removed%20with%20Same%20Row%20or%20Column/README.md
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
                // 方法一对石头两两连边，为平方级。行与列本身可作为并查集元素：把列加上偏移后与行合并，同一行或同一列自动连通。剩余块数等于不同行根的个数。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 10001 → 1 → 10001。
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
            public int removeStones(int[][] stones) {
                int m = 10001;
                UnionFind uf = new UnionFind(m << 1);
                for (int[] st : stones) {
                    uf.union(st[0], st[1] + m);
                }
                Set<Integer> s = new HashSet<>();
                for (int[] st : stones) {
                    s.add(uf.find(st[0]));
                }
                return stones.length - s.size();
            }
        }
    }

    /**
     * 解法 3 · 哈希计数与哈希集合
     * 如果一对点（石头），横坐标相同或者纵坐标相同，那么在这两个点之间连一条边，可以得到一个无向图。 这个图的大小为 $k$ 的连通块，可以移除其中 $k-1$ 块石头。移除后，剩下的 $1$ 块石头由于没有同行或同列的其他石头，所以不能移除。 每个连通块都剩下 $1$ 块石头，所以最终剩下「图的连通块个数」块石头。 移除的石头个数，就是 $n$ 减去图的连通块个数。 如果 $O(n^2)$ 枚举所有点对，连边，就太慢了。 对于 $x$ 相同的点，我们可以把这些点都连到同一个代表（或者说中介）上。对于 $y$ 相同的点，同理，把这些点都连到同一个代表（或者说中介）上。 如果两个点可以通过中介互相到达，那么这两个点属于同一个连通块。 这样只需要连 $2n$ 条边，大大地提高了效率。 进一步地，直接把中介 $x$ 和中介 $y$ 相连，这样只需要连 $n$ 条边。
     * 时间复杂度：O(nlog n)，其中 n 是 stones 的长度。并查集我只写了路径压缩，单次操作的均摊复杂度是 O(log n)。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/112/c/947.md
     */
    public static class Method3 {
        public static class Solution {
            public int removeStones(int[][] stones) {
                // 哈希表并查集
                Map<Integer, Integer> fa = new HashMap<>();

                final int OFFSET = 10001;
                for (int[] p : stones) {
                    // 样例 1 中，观察本行执行后 fx 的变化（节选）  0 → 10001 → 1 → 10002。
                    int fx = find(p[0], fa);
                    int fy = find(p[1] + OFFSET, fa);
                    fa.put(fx, fy);
                }

                // 记录不同的代表元
                Set<Integer> set = new HashSet<>();
                for (int[] p : stones) {
                    set.add(find(p[0], fa));
                }

                return stones.length - set.size();
            }

            private int find(int x, Map<Integer, Integer> fa) {
                Integer fx = fa.get(x);
                if (fx == null) {
                    return x;
                }
                if (fx != x) {
                    int root = find(fx, fa);
                    fa.put(x, root);
                    return root;
                }
                return x;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(947, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":947,\"name\":\"removeStones\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]],\"expected\":5},{\"inputs\":[[[0,0],[0,2],[1,1],[2,0],[2,2]]],\"expected\":3},{\"inputs\":[[[0,0]]],\"expected\":0}]}";
}
