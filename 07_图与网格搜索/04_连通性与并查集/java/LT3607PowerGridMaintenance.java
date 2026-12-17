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
 * LeetCode 3607 · 电网维护 / Power Grid Maintenance · Medium
 * 配套笔记  ../LT_3607_图与网格搜索_电网维护.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[1,2],[2,3],[3,4],[4,5]],[[1,3],[2,1],[1,1],[2,2],[1,2]]] → [3,2,3]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #921
 * https://leetcode.cn/problems/power-grid-maintenance/
 * 并查集 + 有序集合、懒删除堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3607.Power%20Grid%20Maintenance/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/b/README.md
 */
public class LT3607PowerGridMaintenance {
    public int[] processQueries(int c, int[][] connections, int[][] queries) {
        return new Method1.Solution().processQueries(c, connections, queries);
    }

    public int[] processQueriesV2(int c, int[][] connections, int[][] queries) {
        return new Method2.Solution().processQueries(c, connections, queries);
    }

    /**
     * 解法 1 · 并查集 + 有序集合
     * 连接关系在查询前已经固定，之后只会离线、不会加边。查询达 $2× 10^5$，每次在电网内线性寻找最小在线编号不可行。 并查集预处理每个电站所属连通块。块内在线编号需要支持删除与查最小，有序集合恰好提供这两种操作。 初始将 $1\ldots c$ 插入各自根的有序集合。查询 $[1,x]$ 时若 $x$ 仍在集合中则返回 $x$，否则返回集合最小元（空则 $-1$）；查询 $[2,x]$ 将其从根集合中删除。 我们可以使用并查集（Union-Find）来维护电站之间的连接关系，从而确定每个电站所属的电网。对于每个电网，我们使用有序集合（如 Python 中的 `SortedList`、Java 中的 `TreeSet` 或 C++ 中的 `std::set`）来存储该电网中所有在线的电站编号，以便能够高效地查询和删除电站。 具体步骤如下： 1. 初始化并查集，处理所有连接关系，将连接的电站合并到同一个集合中。
     * 时间复杂度 O((c + n + q) log c)，空间复杂度 O(c)。其中 c 是电站数量，而 n 和 q 分别是连接数量和查询数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3607.Power%20Grid%20Maintenance/README.md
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
                // 连接关系在查询前已经固定，之后只会离线、不会加边。查询达 2\times 10^5，每次在电网内线性寻找最小在线编号不可行。 并查集预处理每个电站所属连通块。块内在线编号需要支持删除与查最小，有序集合恰好提供这两种操作。 初始将 1\ldots c 插入各自根的有序集合。查询 [1,x] 时若 x 仍在集合中则返回 x，否则返回集合最小元（空则 -1）；查询 [2,x] 将其从根集合中删除。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  1 → 2 → 2 → 2。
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
            public int[] processQueries(int c, int[][] connections, int[][] queries) {
                UnionFind uf = new UnionFind(c + 1);
                for (int[] e : connections) {
                    uf.union(e[0], e[1]);
                }

                TreeSet<Integer>[] st = new TreeSet[c + 1];
                Arrays.setAll(st, k -> new TreeSet<>());
                for (int i = 1; i <= c; i++) {
                    int root = uf.find(i);
                    st[root].add(i);
                }

                List<Integer> ans = new ArrayList<>();
                for (int[] q : queries) {
                    int a = q[0], x = q[1];
                    int root = uf.find(x);

                    if (a == 1) {
                        if (st[root].contains(x)) {
                            ans.add(x);
                        } else if (!st[root].isEmpty()) {
                            ans.add(st[root].first());
                        } else {
                            ans.add(-1);
                        }
                    } else {
                        st[root].remove(x);
                    }
                }

                return ans.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    /**
     * 解法 2 · 懒删除堆
     * 以 dfs(y, g, belong, compId, pq) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 首先，建图 + DFS，把每个连通块中的节点加到各自的最小堆中。每个最小堆维护对应连通块的节点编号。 然后处理询问。 对于类型二，用一个 $offline$ 布尔数组表示离线的电站。这一步不修改堆。 对于类型一： - 如果电站 $x$ 在线，那么答案为 $x$。 - 否则检查 $x$ 所处堆的堆顶是否在线。若离线，则弹出堆顶，重复该过程。如果堆为不空，那么答案为堆顶，否则为 $-1$。 为了找到 $x$ 所属的堆，还需要一个数组 $belong$ 记录每个节点在哪个堆中。
     * 时间复杂度：O(clog c+n + qlog c) 或者 O(c+n + qlog c)，取决于实现，其中 n 是 connections 的长度，q 是 queries 的长度。 空间复杂度：O(c+n)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] processQueries(int c, int[][] connections, int[][] queries) {
                List<Integer>[] g = new ArrayList[c + 1];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : connections) {
                    int x = e[0], y = e[1];
                    g[x].add(y);
                    g[y].add(x);
                }

                int[] belong = new int[c + 1];
                Arrays.fill(belong, -1);
                List<PriorityQueue<Integer>> heaps = new ArrayList<>();
                PriorityQueue<Integer> pq;
                for (int i = 1; i <= c; i++) {
                    if (belong[i] >= 0) {
                        continue;
                    }
                    pq = new PriorityQueue<>();
                    dfs(i, g, belong, heaps.size(), pq);
                    heaps.add(pq);
                }

                int ansSize = 0;
                for (int[] q : queries) {
                    if (q[0] == 1) {
                        // 样例 1 中，观察本行执行后 ansSize 的变化（节选）  1 → 2 → 3。
                        ansSize++;
                    }
                }

                int[] ans = new int[ansSize];
                int idx = 0;
                boolean[] offline = new boolean[c + 1];
                for (int[] q : queries) {
                    int x = q[1];
                    if (q[0] == 2) {
                        offline[x] = true;
                        continue;
                    }
                    if (!offline[x]) {
                        ans[idx++] = x;
                        continue;
                    }
                    pq = heaps.get(belong[x]);
                    // 懒删除：取堆顶的时候，如果离线，才删除
                    while (!pq.isEmpty() && offline[pq.peek()]) {
                        pq.poll();
                    }
                    ans[idx++] = pq.isEmpty() ? -1 : pq.peek();
                }
                return ans;
            }

            private void dfs(int x, List<Integer>[] g, int[] belong, int compId, PriorityQueue<Integer> pq) {
                belong[x] = compId; // 记录节点 x 在哪个堆
                pq.offer(x);
                for (int y : g[x]) {
                    if (belong[y] < 0) {
                        dfs(y, g, belong, compId, pq);
                    }
                }
            }
        }
    }


    /**
     * 解法 3 · 倒序处理 + 维护最小值
     * 以 dfs(i, g, belong, cc) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * - 时间复杂度：$O(clog c+n + qlog c)$ 或者 $O(c+n + qlog c)$，取决于实现，其中 $n$ 是 $connections$ 的长度，$q$ 是 $queries$ 的长度。 - 空间复杂度：$O(c+n)$。返回值不计入。 倒序处理询问，离线变成在线，删除变成添加，每个连通块只需要一个 $int$ 变量就可以维护最小值。 注意可能存在同一个节点多次离线的情况，我们需要记录节点离线的最早时间（询问的下标）。对于倒序处理来说，离线的最早时间才是真正的在线时间。
     * 时间复杂度：O(c+n + q)，其中 n 是 connections 的长度，q 是 queries 的长度。 空间复杂度：O(c+n)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] processQueries(int c, int[][] connections, int[][] queries) {
                List<Integer>[] g = new ArrayList[c + 1];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : connections) {
                    int x = e[0], y = e[1];
                    g[x].add(y);
                    g[y].add(x);
                }

                int[] belong = new int[c + 1];
                Arrays.fill(belong, -1);
                int cc = 0; // 连通块编号
                for (int i = 1; i <= c; i++) {
                    if (belong[i] < 0) {
                        dfs(i, g, belong, cc);
                        cc++;
                    }
                }

                int[] offlineTime = new int[c + 1];
                Arrays.fill(offlineTime, Integer.MAX_VALUE);
                int q1 = 0;
                for (int i = queries.length - 1; i >= 0; i--) {
                    int[] q = queries[i];
                    if (q[0] == 2) {
                        offlineTime[q[1]] = i; // 记录最早离线时间
                    } else {
                        // 样例 1 中，观察本行执行后 q1 的变化（节选）  1 → 2 → 3。
                        q1++;
                    }
                }

                // 维护每个连通块的在线电站的最小编号
                int[] mn = new int[cc];
                Arrays.fill(mn, Integer.MAX_VALUE);
                for (int i = 1; i <= c; i++) {
                    if (offlineTime[i] == Integer.MAX_VALUE) { // 最终仍然在线
                        int j = belong[i];
                        mn[j] = Math.min(mn[j], i);
                    }
                }

                int[] ans = new int[q1];
                for (int i = queries.length - 1; i >= 0; i--) {
                    int[] q = queries[i];
                    int x = q[1];
                    int j = belong[x];
                    if (q[0] == 2) {
                        if (offlineTime[x] == i) { // 变回在线
                            mn[j] = Math.min(mn[j], x);
                        }
                    } else {
                        q1--;
                        if (i < offlineTime[x]) { // 已经在线（写 < 或者 <= 都可以）
                            ans[q1] = x;
                        } else if (mn[j] != Integer.MAX_VALUE) {
                            ans[q1] = mn[j];
                        } else {
                            ans[q1] = -1;
                        }
                    }
                }
                return ans;
            }

            private void dfs(int x, List<Integer>[] g, int[] belong, int compId) {
                belong[x] = compId;
                for (int y : g[x]) {
                    if (belong[y] < 0) {
                        dfs(y, g, belong, compId);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3607, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3607,\"name\":\"processQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[1,2],[2,3],[3,4],[4,5]],[[1,3],[2,1],[1,1],[2,2],[1,2]]],\"expected\":[3,2,3]},{\"inputs\":[3,[],[[1,1],[2,1],[1,1]]],\"expected\":[1,-1]}]}";
}
