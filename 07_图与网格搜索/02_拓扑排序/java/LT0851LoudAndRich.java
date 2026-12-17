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
 * LeetCode 851 · 喧闹和富有 / Loud and Rich · Medium
 * 配套笔记  ../LT_0851_图与网格搜索_喧闹和富有.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]],[3,2,5,4,6,1,7,0]] → [5,5,2,5,4,5,6,7]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1163
 * https://leetcode.cn/problems/loud-and-rich/
 * DFS、DFS、记忆化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0851.Loud%20and%20Rich/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/851.%20Loud%20and%20Rich
 */
public class LT0851LoudAndRich {
    public int[] loudAndRich(int[][] richer, int[] quiet) {
        return new Method1.Solution().loudAndRich(richer, quiet);
    }

    public int[] loudAndRichV2(int[][] richer, int[] quiet) {
        return new Method2.Solution().loudAndRich(richer, quiet);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 在「更富有」构成的 DAG 上，每人要找自己及所有更富者中最安静的人。 $n≤ 500$，对每个人做一次搜索会重复走同一子图。 建从穷人指向富人的边，记忆化 DFS：答案先取自己，再与所有更富邻居的答案比安静值。每个点只算一次，再按编号输出。
     * 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为 richer 数组和 quiet 数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0851.Loud%20and%20Rich/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int n;
            private int[] quiet;
            private int[] ans;

            public int[] loudAndRich(int[][] richer, int[] quiet) {
                n = quiet.length;
                this.quiet = quiet;
                g = new List[n];
                ans = new int[n];
                Arrays.fill(ans, -1);
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var r : richer) {
                    g[r[1]].add(r[0]);
                }
                for (int i = 0; i < n; ++i) {
                    dfs(i);
                }
                return ans;
            }

            private void dfs(int i) {
                if (ans[i] != -1) {
                    return;
                }
                ans[i] = i;
                for (int j : g[i]) {
                    dfs(j);
                    if (quiet[ans[j]] < quiet[ans[i]]) {
                        ans[i] = ans[j];
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · DFS、记忆化
     * 以 dfs(graph, i, quiet, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 O(／V／ + ／E／), 其中 ／V／ = ／quiet／ and ／E／ = ／richer／，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/851.%20Loud%20and%20Rich
     */
    public static class Method2 {
        public static class Solution {
          public int[] loudAndRich(int[][] richer, int[] quiet) {
            final int n = quiet.length;
            int[] ans = new int[n];
            List<Integer>[] graph = new List[n];

            Arrays.fill(ans, -1);
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] r : richer) {
              final int u = r[1];
              final int v = r[0];
              graph[u].add(v);
            }

            for (int i = 0; i < n; ++i)
              dfs(graph, i, quiet, ans);

            return ans;
          }

          private int dfs(List<Integer>[] graph, int u, int[] quiet, int[] ans) {
            if (ans[u] != -1)
              return ans[u];

            ans[u] = u;

            for (final int v : graph[u]) {
              final int res = dfs(graph, v, quiet, ans);
              if (quiet[res] < quiet[ans[u]])
                ans[u] = res;
            }

            return ans[u];
          }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0851_loud_and_rich/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] loudAndRich(int[][] richer, int[] quiet) {
                int[] result = new int[quiet.length];
                for (int i = 0; i < quiet.length; i++) {
                    result[i] = i;
                }
                for (int k = 0; k < quiet.length; k++) {
                    boolean changed = false;
                    for (int[] r : richer) {
                        if (quiet[result[r[0]]] < quiet[result[r[1]]]) {
                            result[r[1]] = result[r[0]];
                            changed = true;
                        }
                    }
                    if (!changed) {
                        break;
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(851, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":851,\"name\":\"loudAndRich\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]],[3,2,5,4,6,1,7,0]],\"expected\":[5,5,2,5,4,5,6,7]},{\"inputs\":[[],[0]],\"expected\":[0]}]}";
}
