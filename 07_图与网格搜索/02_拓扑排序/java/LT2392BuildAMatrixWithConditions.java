package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 2392 · 给定条件下构造矩阵 / Build a Matrix With Conditions · Hard
 * 配套笔记  ../LT_2392_图与网格搜索_给定条件下构造矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[1,2],[3,2]],[[2,1],[3,2]]] → [[3,0,0],[0,0,1],[0,2,0]]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1869
 * https://leetcode.cn/problems/build-a-matrix-with-conditions/
 * 拓扑排序、Topological Sort (DFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2392.Build%20a%20Matrix%20With%20Conditions/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/build-a-matrix-with-conditions.md
 */
public class LT2392BuildAMatrixWithConditions {
    public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
        return new Method1.Solution().buildMatrix(k, rowConditions, colConditions);
    }

    public int[][] buildMatrixV2(int k, int[][] rowConditions, int[][] colConditions) {
        return new Method2.Solution().buildMatrix(k, rowConditions, colConditions);
    }

    /**
     * 解法 1 · 拓扑排序
     * $1..k$ 各出现一次，行约束与列约束给出先后。 $k ≤ 400$，把先后看成有向边后做拓扑排序。若有环则无解。 对行条件、列条件分别拓扑得到两个排列，再按下标写入矩阵。某一维无法排出 $k$ 个点即返回空。
     * 时间复杂度 O(m+n+k)。其中 m 和 n 分别为 rowConditions 和 colConditions 的长度，而 k 为题目中给定的正整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2392.Build%20a%20Matrix%20With%20Conditions/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int k;

            public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
                this.k = k;
                List<Integer> row = f(rowConditions);
                List<Integer> col = f(colConditions);
                if (row == null || col == null) {
                    return new int[0][0];
                }
                int[][] ans = new int[k][k];
                int[] m = new int[k + 1];
                for (int i = 0; i < k; ++i) {
                    m[col.get(i)] = i;
                }
                for (int i = 0; i < k; ++i) {
                    ans[i][m[row.get(i)]] = row.get(i);
                }
                return ans;
            }

            private List<Integer> f(int[][] cond) {
                List<Integer>[] g = new List[k + 1];
                Arrays.setAll(g, key -> new ArrayList<>());
                int[] indeg = new int[k + 1];
                for (var e : cond) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    ++indeg[b];
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 1; i < indeg.length; ++i) {
                    if (indeg[i] == 0) {
                        // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,3] → [3]。
                        q.offer(i);
                    }
                }
                List<Integer> res = new ArrayList<>();
                while (!q.isEmpty()) {
                    for (int n = q.size(); n > 0; --n) {
                        int i = q.pollFirst();
                        res.add(i);
                        for (int j : g[i]) {
                            // 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                            if (--indeg[j] == 0) {
                                q.offer(j);
                            }
                        }
                    }
                }
                return res.size() == k ? res : null;
            }
        }
    }

    /**
     * 解法 2 · Topological Sort (DFS)
     * 以 dfs(i, adj) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * The problem asks us to place numbers `1` to `k` in a `k x k` matrix such that certain numbers appear above others (row conditions) and certain numbers appear to the left of others (column conditions). This is essentially two independent ordering problems: one for rows and one for columns. Each set of conditions forms a directed graph where an edge from A to B means A must come before B. Finding a valid ordering that satisfi…
     * 时间: O(k ^ 2 + n + m) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/build-a-matrix-with-conditions.md
     */
    public static class Method2 {
        public static class Solution {
            private Set<Integer> visit;
            private Set<Integer> path;
            private List<Integer> order;

            public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
                int[] rowOrder = topoSort(k, rowConditions);
                if (rowOrder == null) return new int[0][0];
                int[] colOrder = topoSort(k, colConditions);
                if (colOrder == null) return new int[0][0];

                Map<Integer, Integer> valToRow = new HashMap<>();
                for (int i = 0; i < rowOrder.length; i++) {
                    valToRow.put(rowOrder[i], i);
                }
                Map<Integer, Integer> valToCol = new HashMap<>();
                for (int i = 0; i < colOrder.length; i++) {
                    valToCol.put(colOrder[i], i);
                }

                int[][] res = new int[k][k];
                for (int num = 1; num <= k; num++) {
                    int r = valToRow.get(num);
                    int c = valToCol.get(num);
                    res[r][c] = num;
                }
                return res;
            }

            private int[] topoSort(int k, int[][] edges) {
                Map<Integer, List<Integer>> adj = new HashMap<>();
                for (int i = 1; i <= k; i++) {
                    // 样例 1 中，观察本行执行后 adj 的变化（节选）  {1:[]} → {1:[],2:[]} → {1:[],2:[],3:[]} → {1:[]}。
                    adj.put(i, new ArrayList<>());
                }
                for (int[] edge : edges) {
                    adj.get(edge[0]).add(edge[1]);
                }

                visit = new HashSet<>();
                path = new HashSet<>();
                order = new ArrayList<>();

                for (int i = 1; i <= k; i++) {
                    if (!visit.contains(i)) {
                        if (!dfs(i, adj)) {
                            return null;
                        }
                    }
                }

                Collections.reverse(order);
                return order.stream().mapToInt(i -> i).toArray();
            }

            private boolean dfs(int src, Map<Integer, List<Integer>> adj) {
                if (path.contains(src)) return false;
                if (visit.contains(src)) return true;

                visit.add(src);
                path.add(src);
                for (int nei : adj.get(src)) {
                    if (!dfs(nei, adj)) {
                        return false;
                    }
                }
                path.remove(src);
                order.add(src);
                return true;
            }
        }
    }


    /**
     * 解法 3 · 广度优先搜索
     * --- 数字之间的约束只发生在行与行、列于列，而行与列之间没有任何约束。 因此我们可以分别处理行与列中数字的相对顺序，如何求出这个相对顺序呢？ 拓扑排序。 对于 $rowConditions$，我们可以从 $above_i$ 向 $below_i$ 连一条有向边，得到一张有向图。在这张图上跑拓扑排序，得到的拓扑序就是行与行中数字的相对顺序，这样我们就知道了每一行要填哪个数字。如果得到的拓扑序长度不足 $k$，说明图中有环，无法构造，答案不存在。 对 $colConditions$ 也执行上述过程，得到每一列要填哪个数字，进而得到每个数字要填到哪一列中，这样我们就知道每一行的数字要填到哪一列了。 - 时间复杂度：$O(k+m)$，其中 $m$ 为 $rowConditions$ 的长度。 - 空间复杂度：$O(k+m)$。忽略返回值占用的空间复杂度。
     * 有 V 个点、E 条边、Q 个查询，排序和离线合并的时间上界 O((V+E+Q)log(V+E+Q+1))，存储 O(V+E+Q)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/308/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            int[] topoSort(int k, int[][] edges) {
                List<Integer>[] g = new ArrayList[k];
                Arrays.setAll(g, e -> new ArrayList<>());
                var inDeg = new int[k];
                for (var e : edges) {
                    int x = e[0] - 1, y = e[1] - 1; // 顶点编号从 0 开始，方便计算
                    g[x].add(y);
                    ++inDeg[y];
                }

                var order = new ArrayList<Integer>();
                var q = new ArrayDeque<Integer>();
                for (var i = 0; i < k; ++i)
                    if (inDeg[i] == 0) q.push(i);
                while (!q.isEmpty()) {
                    var x = q.pop();
                    // 样例 1 中，观察本行执行后 order 的变化（节选）  [2] → [2,0] → [2,0,1] → [2]。
                    order.add(x);
                    for (var y : g[x])
                        if (--inDeg[y] == 0) q.push(y);
                }
                return order.stream().mapToInt(x -> x).toArray();
            }

            public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
                int[] row = topoSort(k, rowConditions), col = topoSort(k, colConditions);
                if (row.length < k || col.length < k) return new int[][]{};
                var pos = new int[k];
                for (var i = 0; i < k; ++i)
                    pos[col[i]] = i;
                var ans = new int[k][k];
                for (var i = 0; i < k; ++i)
                    ans[i][pos[row[i]]] = row[i] + 1;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2392, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2392,\"name\":\"buildMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,2],[3,2]],[[2,1],[3,2]]],\"expected\":[[3,0,0],[0,0,1],[0,2,0]]},{\"inputs\":[3,[[1,2],[2,3],[3,1],[2,3]],[[2,1]]],\"expected\":[]}]}";
}
