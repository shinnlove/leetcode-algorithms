package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 2477 · 到达首都的最少油耗 / Minimum Fuel Cost to Report to the Capital · Medium
 * 配套笔记  ../LT_2477_二叉树与多叉树_到达首都的最少油耗.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3]],5] → 3
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1172
 * https://leetcode.cn/problems/minimum-fuel-cost-to-report-to-the-capital/
 * 贪心 + DFS、贪心 + 显式栈、Topological Sort (Kahn's Algorithm)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2477.Minimum%20Fuel%20Cost%20to%20Report%20to%20the%20Capital/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-fuel-cost-to-report-to-the-capital.md
 */
public class LT2477MinimumFuelCostToReportToTheCapital {
    public long minimumFuelCost(int[][] roads, int seats) {
        return new Method1.Solution().minimumFuelCost(roads, seats);
    }

    public long minimumFuelCostV2(int[][] roads, int seats) {
        return new Method2.Solution().minimumFuelCost(roads, seats);
    }

    public long minimumFuelCostV3(int[][] roads, int seats) {
        return new Method3.Solution().minimumFuelCost(roads, seats);
    }

    /**
     * 解法 1 · 贪心 + DFS
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 所有人最终到首都，车只向根行驶。 $n ≤ 10^5$，子树 $sz$ 人从孩子走到当前节点至少需要 $⌈ sz/seats⌉$ 升油，且应在子树内尽量拼车。 自底向上 DFS：孩子子树大小为 $t$ 时，边油耗加 $⌈ t/seats⌉$，并累加到本子树人数。根无需再向上。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2477.Minimum%20Fuel%20Cost%20to%20Report%20to%20the%20Capital/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int seats;
            private long ans;

            public long minimumFuelCost(int[][] roads, int seats) {
                int n = roads.length + 1;
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                this.seats = seats;
                for (var e : roads) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                dfs(0, -1);
                return ans;
            }

            private int dfs(int a, int fa) {
                int sz = 1;
                for (int b : g[a]) {
                    if (b != fa) {
                        int t = dfs(b, a);
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
                        ans += (t + seats - 1) / seats;
                        sz += t;
                    }
                }
                return sz;
            }
        }
    }

    /**
     * 解法 2 · 贪心 + 显式栈
     * 所有人最终到首都，车只向根行驶。 $n$ 可以到 $10^5$。一条链上第一次递归总是走向唯一的孩子，深度就是 $n$，会超出默认递归上限。 每条边的油耗只由孩子子树的人数决定，必须先知道孩子再算父亲。 因此用显式栈做后序：进入节点时先压入离开标记，再压入子节点。离开时孩子的人数已经写好，边油耗加上 $⌈ t/seats⌉$，并累加到本节点。根没有向上的边。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2477.Minimum%20Fuel%20Cost%20to%20Report%20to%20the%20Capital/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long minimumFuelCost(int[][] roads, int seats) {
                int n = roads.length + 1;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : roads) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                long ans = 0;
                int[] sz = new int[n];
                Arrays.fill(sz, 1);
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, -1, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int a = cur[0], fa = cur[1], state = cur[2];
                    if (state == 0) {
                        stk.push(new int[] {a, fa, 1});
                        for (int b : g[a]) {
                            if (b != fa) {
                                stk.push(new int[] {b, a, 0});
                            }
                        }
                    } else {
                        for (int b : g[a]) {
                            if (b != fa) {
                                int t = sz[b];
                                // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
                                ans += (t + seats - 1) / seats;
                                sz[a] += t;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Topological Sort (Kahn's Algorithm)
     * Instead of recursion, we can process the tree level by level starting from the leaf nodes. Leaves have only one connection, so we identify them by their degree. As each leaf "sends" its passengers toward the capital, we remove it from consideration and check if its neighbor becomes a new leaf. This approach simulates the natural flow of people gathering and moving inward. Each time a node is processed, we calculate how many…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-fuel-cost-to-report-to-the-capital.md
     */
    public static class Method3 {
        public static class Solution {
            public long minimumFuelCost(int[][] roads, int seats) {
                int n = roads.length + 1;
                List<Integer>[] adj = new ArrayList[n];
                int[] indegree = new int[n];
                int[] passengers = new int[n];
                Arrays.fill(passengers, 1);
                long res = 0;

                for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

                for (int[] road : roads) {
                    int src = road[0], dst = road[1];
                    adj[src].add(dst);
                    adj[dst].add(src);
                    indegree[src]++;
                    indegree[dst]++;
                }

                Queue<Integer> q = new LinkedList<>();
                for (int i = 1; i < n; i++) {
                    if (indegree[i] == 1) q.offer(i);
                }

                while (!q.isEmpty()) {
                    int node = q.poll();
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3。
                    res += (int) Math.ceil((double) passengers[node] / seats);
                    for (int parent : adj[node]) {
                        if (--indegree[parent] == 1 && parent != 0) q.offer(parent);
                        passengers[parent] += passengers[node];
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2477, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2477,\"name\":\"minimumFuelCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[0,2],[0,3]],5],\"expected\":3},{\"inputs\":[[[3,1],[3,2],[1,0],[0,4],[0,5],[4,6]],2],\"expected\":7},{\"inputs\":[[],1],\"expected\":0}]}";
}
