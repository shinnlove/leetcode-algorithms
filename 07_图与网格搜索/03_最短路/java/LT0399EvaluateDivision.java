package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;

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
 * LeetCode 399 · 除法求值 / Evaluate Division · Medium
 * 配套笔记  ../LT_0399_图与网格搜索_除法求值.md
 * 带权图记录比值，沿路径乘积。
 * 手算样例 3（参数列表 → 参考结果）  [[["a","b"]],[0.5],[["a","b"],["b","a"],["a","c"],["x","y"]]] → [0.5,2.0,-1.0,-1.0]
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #92
 * https://leetcode.cn/problems/evaluate-division/
 * 题解实现、广度优先搜索、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0399.Evaluate%20Division/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-division.md
 */
public class LT0399EvaluateDivision {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        return new Method1.Solution().calcEquation(equations, values, queries);
    }

    public double[] calcEquationV2(List<List<String>> equations, double[] values, List<List<String>> queries) {
        return new Method2.Solution().calcEquation(equations, values, queries);
    }

    public double[] calcEquationV3(List<List<String>> equations, double[] values, List<List<String>> queries) {
        return new Method3.Solution().calcEquation(equations, values, queries);
    }

    /**
     * 解法 1 · 带权并查集维护商值
     * 已知 $a/b$ 的值，查询其他比值。建图后 BFS/DFS 求路径乘积即可，变量多时并查集带权更省。 $w[x]$ 表示 $x$ 相对根的比值。`find` 路径压缩时把权乘到根。合并 $a/b=v$ 时按 $w[pa]=w[b]· v/w[a]$ 接上。查询若不同根或不存在则 $-1$，否则 $w[c]/w[d]$。
     * 令 V 为变量数，E 为等式数，Q 为查询数。路径压缩并查集在只使用路径压缩时可用 O((E+Q) log V) 的保守摊还上界，存储 O(V)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0399.Evaluate%20Division/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<String, String> p;
            private Map<String, Double> w;

            public double[] calcEquation(
                List<List<String>> equations, double[] values, List<List<String>> queries) {
                int n = equations.size();
                p = new HashMap<>();
                w = new HashMap<>();
                for (List<String> e : equations) {
                    // 样例 1 中，观察本行执行后 p 的变化（节选）  {"a":"a"} → {"a":"a","b":"b"}。
                    p.put(e.get(0), e.get(0));
                    p.put(e.get(1), e.get(1));
                    w.put(e.get(0), 1.0);
                    w.put(e.get(1), 1.0);
                }
                for (int i = 0; i < n; ++i) {
                    List<String> e = equations.get(i);
                    String a = e.get(0), b = e.get(1);
                    String pa = find(a), pb = find(b);
                    if (Objects.equals(pa, pb)) {
                        continue;
                    }
                    p.put(pa, pb);
                    w.put(pa, w.get(b) * values[i] / w.get(a));
                }
                int m = queries.size();
                double[] ans = new double[m];
                for (int i = 0; i < m; ++i) {
                    String c = queries.get(i).get(0), d = queries.get(i).get(1);
                    ans[i] = !p.containsKey(c) || !p.containsKey(d) || !Objects.equals(find(c), find(d))
                        ? -1.0
                        : w.get(c) / w.get(d);
                }
                return ans;
            }

            private String find(String x) {
                if (!Objects.equals(p.get(x), x)) {
                    String origin = p.get(x);
                    p.put(x, find(p.get(x)));
                    w.put(x, w.get(x) * w.get(origin));
                }
                return p.get(x);
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * We can think of each equation `a / b = value` as a directed edge from `a` to `b` with weight `value`, and an edge from `b` to `a` with weight `1/value`. This transforms the problem into a graph traversal: to evaluate `x / y`, we need to find a path from `x` to `y` and multiply the edge weights along that path. BFS works well here because we explore all neighbors at the current distance before moving further. Starting from t…
     * 时间: O(m * n) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-division.md
     */
    public static class Method2 {
        public static class Solution {
            public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
                Map<String, List<Pair>> adj = new HashMap<>(); // Map a -> list of [b, a/b]

                for (int i = 0; i < equations.size(); i++) {
                    String a = equations.get(i).get(0);
                    String b = equations.get(i).get(1);
                    adj.putIfAbsent(a, new ArrayList<>());
                    adj.putIfAbsent(b, new ArrayList<>());
                    adj.get(a).add(new Pair(b, values[i]));
                    adj.get(b).add(new Pair(a, 1 / values[i]));
                }

                double[] res = new double[queries.size()];
                for (int i = 0; i < queries.size(); i++) {
                    // 样例 1 中，观察本行执行后 src 的变化（节选）  "a" → "b" → "a" → "a"。
                    String src = queries.get(i).get(0);
                    String target = queries.get(i).get(1);
                    res[i] = bfs(src, target, adj);
                }

                return res;
            }

            private double bfs(String src, String target, Map<String, List<Pair>> adj) {
                if (!adj.containsKey(src) || !adj.containsKey(target)) {
                    return -1.0;
                }

                Queue<Pair> q = new LinkedList<>();
                Set<String> visited = new HashSet<>();
                q.offer(new Pair(src, 1.0));
                visited.add(src);

                while (!q.isEmpty()) {
                    Pair current = q.poll();
                    String node = current.node;
                    double weight = current.weight;

                    if (node.equals(target)) {
                        return weight;
                    }

                    for (Pair neighbor : adj.get(node)) {
                        if (!visited.contains(neighbor.node)) {
                            visited.add(neighbor.node);
                            q.offer(new Pair(neighbor.node, weight * neighbor.weight));
                        }
                    }
                }

                return -1.0;
            }

            class Pair {
                String node;
                double weight;

                Pair(String node, double weight) {
                    this.node = node;
                    this.weight = weight;
                }
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * Like BFS, DFS also explores paths through the graph, but it goes deep before backtracking. We recursively explore from the source, multiplying edge weights as we go. The first complete path we find from source to target gives us the answer. DFS is often simpler to implement recursively. At each step, we check if we have reached the target. If not, we try all unvisited neighbors, and if any recursive call succeeds (returns a…
     * 时间: O(e + m * (n + e)) 空间: O(n + e + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-division.md
     */
    public static class Method3 {
        public static class Solution {
            public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
                Map<String, List<Pair>> adj = new HashMap<>(); // Map a -> list of [b, a/b]

                for (int i = 0; i < equations.size(); i++) {
                    String a = equations.get(i).get(0);
                    String b = equations.get(i).get(1);
                    adj.putIfAbsent(a, new ArrayList<>());
                    adj.putIfAbsent(b, new ArrayList<>());
                    adj.get(a).add(new Pair(b, values[i]));
                    adj.get(b).add(new Pair(a, 1 / values[i]));
                }

                double[] res = new double[queries.size()];
                for (int i = 0; i < queries.size(); i++) {
                    // 样例 1 中，观察本行执行后 src 的变化（节选）  "a" → "b" → "a" → "a"。
                    String src = queries.get(i).get(0);
                    String target = queries.get(i).get(1);
                    res[i] = dfs(src, target, adj, new HashSet<>());
                }

                return res;
            }

            private double dfs(String src, String target, Map<String, List<Pair>> adj, Set<String> visited) {
                if (!adj.containsKey(src) || !adj.containsKey(target)) {
                    return -1.0;
                }
                if (src.equals(target)) {
                    return 1.0;
                }

                visited.add(src);

                for (Pair neighbor : adj.get(src)) {
                    if (!visited.contains(neighbor.node)) {
                        double result = dfs(neighbor.node, target, adj, visited);
                        if (result != -1.0) {
                            return neighbor.weight * result;
                        }
                    }
                }

                return -1.0;
            }

            class Pair {
                String node;
                double weight;

                Pair(String node, double weight) {
                    this.node = node;
                    this.weight = weight;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(399, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":399,\"name\":\"calcEquation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"a\",\"b\"],[\"b\",\"c\"]],[2.0,3.0],[[\"a\",\"c\"],[\"b\",\"a\"],[\"a\",\"e\"],[\"a\",\"a\"],[\"x\",\"x\"]]],\"expected\":[6.0,0.5,-1.0,1.0,-1.0]},{\"inputs\":[[[\"a\",\"b\"],[\"b\",\"c\"],[\"bc\",\"cd\"]],[1.5,2.5,5.0],[[\"a\",\"c\"],[\"c\",\"b\"],[\"bc\",\"cd\"],[\"cd\",\"bc\"]]],\"expected\":[3.75,0.4,5.0,0.2]},{\"inputs\":[[[\"a\",\"b\"]],[0.5],[[\"a\",\"b\"],[\"b\",\"a\"],[\"a\",\"c\"],[\"x\",\"y\"]]],\"expected\":[0.5,2.0,-1.0,-1.0]}]}";
}
