package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 2421 · 好路径的数目 / Number of Good Paths · Hard
 * 配套笔记  ../LT_2421_二叉树与多叉树_好路径的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,1,3],[[0,1],[0,2],[2,3],[2,4]]] → 6
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1198
 * https://leetcode.cn/problems/number-of-good-paths/
 * 排序 + 并查集、枚举所有候选 (DFS)、枚举所有候选 (BFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2421.Number%20of%20Good%20Paths/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
 */
public class LT2421NumberOfGoodPaths {
    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        return new Method1.Solution().numberOfGoodPaths(vals, edges);
    }

    public int numberOfGoodPathsV2(int[] vals, int[][] edges) {
        return new Method2.Solution().numberOfGoodPaths(vals, edges);
    }

    public int numberOfGoodPathsV3(int[] vals, int[][] edges) {
        return new Method3.Solution().numberOfGoodPaths(vals, edges);
    }

    /**
     * 解法 1 · 排序 + 并查集
     * 好路径要求两端点的值不小于路径上任一点。 $n ≤ 3× 10^4$，枚举路径不可行。若按点值从小到大加入，则新点一定是当前连通块中的最大值，块内以该值为端点的路径均为好路径。 按 $vals$ 排序后并查集合并：仅与值不超过当前点的邻居合并，贡献为两块中值为 $v$ 的点数之积。单点路径先计入 $n$。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2421.Number%20of%20Good%20Paths/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int numberOfGoodPaths(int[] vals, int[][] edges) {
                int n = vals.length;
                p = new int[n];
                int[][] arr = new int[n][2];
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                Map<Integer, Map<Integer, Integer>> size = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    arr[i] = new int[] {vals[i], i};
                    // 1. 只有第一次遇到键 i 才创建并写入 size，后续操作都复用同一份值。
                    size.computeIfAbsent(i, k -> new HashMap<>()).put(vals[i], 1);
                }
                Arrays.sort(arr, (a, b) -> a[0] - b[0]);
                int ans = n;
                for (var e : arr) {
                    int v = e[0], a = e[1];
                    for (int b : g[a]) {
                        if (vals[b] > v) {
                            continue;
                        }
                        // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  2 → 0 → 1 → 4。
                        int pa = find(a), pb = find(b);
                        if (pa != pb) {
                            ans += size.get(pa).getOrDefault(v, 0) * size.get(pb).getOrDefault(v, 0);
                            p[pa] = pb;
                            size.get(pb).put(
                                v, size.get(pb).getOrDefault(v, 0) + size.get(pa).getOrDefault(v, 0));
                        }
                    }
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 3. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选 (DFS)
     * A good path starts and ends with nodes having the same value, and all nodes along the path have values less than or equal to that value. For each node, we can run a `dfs` to explore all reachable nodes where path values stay at or below the starting node's value. We count nodes with the same value as valid endpoints.
     * 时间: O(n ^ 2) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
     */
    public static class Method2 {
        public static class Solution {
            public int numberOfGoodPaths(int[] vals, int[][] edges) {
                int n = vals.length;
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                    adj[edge[1]].add(edge[0]);
                }

                int res = 0;
                for (int node = 0; node < n; node++) {
                    res += dfs(node, node, -1, vals, adj);
                }
                return res;
            }

            private int dfs(int node, int startNode, int parent, int[] vals, List<Integer>[] adj) {
                if (vals[node] > vals[startNode]) {
                    return 0;
                }

                int res = 0;
                if (vals[node] == vals[startNode] && node >= startNode) {
                    // 1. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += 1;
                }

                for (int child : adj[node]) {
                    if (child == parent) {
                        continue;
                    }
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 1 → 0 → 1。
                    res += dfs(child, startNode, node, vals, adj);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选 (BFS)
     * This is the same logic as the `dfs` approach but uses `bfs` instead. Starting from each node, we explore all reachable nodes using a queue, only visiting neighbors with values at or below the starting node's value. We count valid endpoints with matching values.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
     */
    public static class Method3 {
        public static class Solution {
            public int numberOfGoodPaths(int[] vals, int[][] edges) {
                int n = vals.length;
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                    adj[edge[1]].add(edge[0]);
                }

                int res = 0;
                for (int startNode = 0; startNode < n; startNode++) {
                    Queue<Integer> q = new LinkedList<>();
                    Set<Integer> visited = new HashSet<>();
                    // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [1] → [2] → [3]。
                    q.offer(startNode);
                    visited.add(startNode);
                    int count = 0;

                    while (!q.isEmpty()) {
                        int node = q.poll();
                        if (vals[node] == vals[startNode] && node >= startNode) {
                            count++;
                        }

                        for (int child : adj[node]) {
                            if (!visited.contains(child) && vals[child] <= vals[startNode]) {
                                visited.add(child);
                                q.offer(child);
                            }
                        }
                    }

                    // 2. 本轮对 res 的贡献是 count。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += count;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2421, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2421,\"name\":\"numberOfGoodPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,1,3],[[0,1],[0,2],[2,3],[2,4]]],\"expected\":6},{\"inputs\":[[1,1,2,2,3],[[0,1],[1,2],[2,3],[2,4]]],\"expected\":7},{\"inputs\":[[1],[]],\"expected\":1}]}";
}
