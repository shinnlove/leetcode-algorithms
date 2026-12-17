package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 2101 · 引爆最多的炸弹 / Detonate the Maximum Bombs · Medium
 * 配套笔记  ../LT_2101_图与网格搜索_引爆最多的炸弹.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,1,3],[6,1,4]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1050
 * https://leetcode.cn/problems/detonate-the-maximum-bombs/
 * BFS、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2101.Detonate%20the%20Maximum%20Bombs/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/detonate-the-maximum-bombs.md
 */
public class LT2101DetonateTheMaximumBombs {
    public int maximumDetonation(int[][] bombs) {
        return new Method1.Solution().maximumDetonation(bombs);
    }

    public int maximumDetonationV2(int[][] bombs) {
        return new Method2.Solution().maximumDetonation(bombs);
    }

    public int maximumDetonationV3(int[][] bombs) {
        return new Method3.Solution().maximumDetonation(bombs);
    }

    /**
     * 解法 1 · BFS
     * 一次引爆会沿「落在爆炸半径内」的关系连锁下去，需要求从某一枚炸弹出发可达的炸弹数最大值。若把每对炸弹都当作无向关系处理，则会漏掉半径不同所造成的单向可达；若每次引爆都重新扫描全部炸弹，重复计算过多。 $n≤ 100$，预先对每对炸弹用距离与半径建有向图 $g$ 只需 $O(n^2)$。从图上任意一点出发的连锁引爆即为有向图上的可达点集，用 BFS 即可在 $O(n^2)$ 内求出。 为此先枚举有序对建边，再以每一枚炸弹为起点做 BFS；一旦某次搜索覆盖全部 $n$ 枚即可提前返回。 我们定义一个长度为 $n$ 的数组 $g$，其中 $g[i]$ 表示炸弹 $i$ 的爆炸范围内可以引爆的所有炸弹的下标。 然后，我们遍历所有炸弹，对于两个炸弹 $(x_1, y_1, r_1)$ 和 $(x_2, y_2, r_2)$，我们计算它们之间的距离 $dist = \sqrt{(x_1 - x_2)^2 + (y_1 - y_2)^2}$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为炸弹的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2101.Detonate%20the%20Maximum%20Bombs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumDetonation(int[][] bombs) {
                // 一次引爆会沿「落在爆炸半径内」的关系连锁下去，需要求从某一枚炸弹出发可达的炸弹数最大值。若把每对炸弹都当作无向关系处理，则会漏掉半径不同所造成的单向可达；若每次引爆都重新扫描全部炸弹，重复计算过多。 n\le 100，预先对每对炸弹用距离与半径建有向图 g 只需 O(n^2)。从图上任意一点出发的连锁引爆即为有向图上的可达点集，用 BFS 即可在 O(n^2) 内求出。 为此先枚举有序对建边，再以每一枚炸弹为起点做 BFS；一旦某次搜索覆盖全部 n 枚即可提前返回。
                int n = bombs.length;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < n - 1; ++i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        int[] p1 = bombs[i], p2 = bombs[j];
                        double dist = Math.hypot(p1[0] - p2[0], p1[1] - p2[1]);
                        if (dist <= p1[2]) {
                            g[i].add(j);
                        }
                        if (dist <= p2[2]) {
                            g[j].add(i);
                        }
                    }
                }
                int ans = 0;
                boolean[] vis = new boolean[n];
                for (int k = 0; k < n; ++k) {
                    Arrays.fill(vis, false);
                    // 2. 记录已访问的位置 k。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[k] = true;
                    int cnt = 0;
                    Deque<Integer> q = new ArrayDeque<>();
                    // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [1]。
                    q.offer(k);
                    while (!q.isEmpty()) {
                        int i = q.poll();
                        ++cnt;
                        for (int j : g[i]) {
                            if (!vis[j]) {
                                // 4. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[j] = true;
                                q.offer(j);
                            }
                        }
                    }
                    if (cnt == n) {
                        return n;
                    }
                    ans = Math.max(ans, cnt);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * When a bomb detonates, it triggers other bombs within its blast radius. This creates a chain reaction that can be modeled as a directed graph. Bomb A has an edge to bomb B if B is within A's blast radius. Note that this relationship is not symmetric since bombs have different radii. To find the maximum detonation, we try detonating each bomb and use DFS to count how many bombs explode in the chain reaction.
     * 时间: O(n ^ 3) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/detonate-the-maximum-bombs.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumDetonation(int[][] bombs) {
                int n = bombs.length;
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }

                for (int i = 0; i < n; i++) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        int x1 = bombs[i][0], y1 = bombs[i][1], r1 = bombs[i][2];
                        int x2 = bombs[j][0], y2 = bombs[j][1], r2 = bombs[j][2];
                        long d = (long) (x1 - x2) * (x1 - x2) + (long) (y1 - y2) * (y1 - y2);

                        if (d <= (long) r1 * r1) {
                            adj[i].add(j);
                        }
                        if (d <= (long) r2 * r2) {
                            adj[j].add(i);
                        }
                    }
                }

                int res = 0;
                for (int i = 0; i < n; i++) {
                    // 2. res 是滚动维护的历史最大值。新候选 dfs(i, new HashSet<>(), adj) 不能改进时保留原值。
                    res = Math.max(res, dfs(i, new HashSet<>(), adj));
                }
                return res;
            }

            private int dfs(int i, Set<Integer> visit, List<Integer>[] adj) {
                if (!visit.add(i)) return 0;
                for (int nei : adj[i]) {
                    dfs(nei, visit, adj);
                }
                return visit.size();
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * This is the same approach as recursive DFS but uses an explicit stack instead of the call stack. This avoids potential stack overflow issues for very large inputs and can be more efficient in some languages due to reduced function call overhead.
     * 时间: O(n ^ 3) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/detonate-the-maximum-bombs.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumDetonation(int[][] bombs) {
                int n = bombs.length;
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }

                for (int i = 0; i < n; i++) {
                    int x1 = bombs[i][0], y1 = bombs[i][1], r1 = bombs[i][2];
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        int x2 = bombs[j][0], y2 = bombs[j][1], r2 = bombs[j][2];
                        long d = (long) (x1 - x2) * (x1 - x2) + (long) (y1 - y2) * (y1 - y2);

                        if (d <= (long) r1 * r1) adj[i].add(j);
                        if (d <= (long) r2 * r2) adj[j].add(i);
                    }
                }

                int res = 0;
                for (int i = 0; i < n; i++) {
                    Stack<Integer> stack = new Stack<>();
                    boolean[] visit = new boolean[n];
                    // 2. 样例 1 中，观察本行执行后 stack 的变化（节选）  [0] → [1]。
                    stack.push(i);
                    visit[i] = true;
                    int count = 1;

                    while (!stack.isEmpty()) {
                        int node = stack.pop();
                        for (int nei : adj[node]) {
                            if (!visit[nei]) {
                                visit[nei] = true;
                                count++;
                                stack.push(nei);
                            }
                        }
                    }
                    // 3. res 是滚动维护的历史最大值。新候选 count 不能改进时保留原值。
                    res = Math.max(res, count);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2101, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2101,\"name\":\"maximumDetonation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1,3],[6,1,4]]],\"expected\":2},{\"inputs\":[[[1,1,5],[10,10,5]]],\"expected\":1},{\"inputs\":[[[1,2,3],[2,3,1],[3,4,2],[4,5,3],[5,6,4]]],\"expected\":5}]}";
}
