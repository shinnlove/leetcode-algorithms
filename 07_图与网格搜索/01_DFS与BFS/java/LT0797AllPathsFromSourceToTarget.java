package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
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
 * LeetCode 797 · 所有可能的路径 / All Paths From Source to Target · Medium
 * 配套笔记  ../LT_0797_图与网格搜索_所有可能的路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3],[3],[]]] → [[0,1,3],[0,2,3]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #635
 * https://leetcode.cn/problems/all-paths-from-source-to-target/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0797.All%20Paths%20From%20Source%20to%20Target/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/797.%20All%20Paths%20From%20Source%20to%20Target
 */
public class LT0797AllPathsFromSourceToTarget {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        return new Method1.Solution().allPathsSourceTarget(graph);
    }

    public List<List<Integer>> allPathsSourceTargetV2(int[][] graph) {
        return new Method2.Solution().allPathsSourceTarget(graph);
    }

    /**
     * 解法 1 · BFS
     * 有向无环图上枚举 $0$ 到 $n-1$ 的全部路径。 $n≤ 15$，路径数可到指数级，但必须全部输出，广搜或深搜都可以。 队列保存整条路径，弹出后若终点则收入答案，否则把每个后继接在后面再入队。
     * DAG 中 P 条路径、路径最长 n。显式复制路径的时间及含结果的空间可用 O(n²·2ⁿ) 作保守上界；输出本身占所有返回路径的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0797.All%20Paths%20From%20Source%20to%20Target/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
                int n = graph.length;
                Queue<List<Integer>> queue = new ArrayDeque<>();
                queue.offer(Arrays.asList(0));
                List<List<Integer>> ans = new ArrayList<>();
                while (!queue.isEmpty()) {
                    List<Integer> path = queue.poll();
                    int u = path.get(path.size() - 1);
                    if (u == n - 1) {
                        ans.add(path);
                        continue;
                    }
                    for (int v : graph[u]) {
                        List<Integer> next = new ArrayList<>(path);
                        // 样例 1 中，观察本行执行后 next 的变化（节选）  [0,1] → [0,2] → [0,1,3] → [0,2,3]。
                        next.add(v);
                        queue.offer(next);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(graph, v, path, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 O(n · 2^n)，空间 O(n · 2^n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/797.%20All%20Paths%20From%20Source%20to%20Target
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
            List<List<Integer>> ans = new ArrayList<>();
            dfs(graph, 0, new ArrayList<>(List.of(0)), ans);
            return ans;
          }

          private void dfs(int[][] graph, int u, List<Integer> path, List<List<Integer>> ans) {
            if (u == graph.length - 1) {
              ans.add(new ArrayList<>(path));
              return;
            }

            for (final int v : graph[u]) {
              // 样例 1 中，观察本行执行后 path 的变化（节选）  [0,1] → [0,1,3] → [0,2] → [0,2,3]。
              path.add(v);
              dfs(graph, v, path, ans);
              path.remove(path.size() - 1);
            }
          }
        }
    }


    /**
     * 解法 3 · 位运算
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0797_all_paths_from_source_to_target/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private List<List<Integer>> res;

            public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
                res = new ArrayList<>();
                List<Integer> temp = new ArrayList<>();
                temp.add(0);
                // perform DFS
                solve(graph, temp, 0);
                return res;
            }

            private void solve(int[][] graph, List<Integer> temp, int lastNode) {
                if (lastNode == graph.length - 1) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  [[0,1,3]] → [[0,1,3],[0,2,3]]。
                    res.add(new ArrayList<>(temp));
                }
                for (int link : graph[lastNode]) {
                    temp.add(link);
                    solve(graph, temp, link);
                    temp.remove(temp.size() - 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(797, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":797,\"name\":\"allPathsSourceTarget\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3],[3],[]]],\"expected\":[[0,1,3],[0,2,3]]},{\"inputs\":[[[4,3,1],[3,2,4],[3],[4],[]]],\"expected\":[[0,4],[0,3,4],[0,1,3,4],[0,1,2,3,4],[0,1,4]]}]}";
}
