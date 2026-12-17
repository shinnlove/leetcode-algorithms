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
 * LeetCode 3310 · 移除可疑的方法 / Remove Methods From Project · Medium
 * 配套笔记  ../LT_3310_图与网格搜索_移除可疑的方法.md
 * 手算样例 1（参数列表 → 参考结果）  [4,1,[[1,2],[0,1],[3,2]]] → [0,1,2,3]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1344
 * https://leetcode.cn/problems/remove-methods-from-project/
 * 两次 DFS、两次显式栈、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3310.%20Remove%20Methods%20From%20Project
 */
public class LT3310RemoveMethodsFromProject {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        return new Method1.Solution().remainingMethods(n, k, invocations);
    }

    public List<Integer> remainingMethodsV2(int n, int k, int[][] invocations) {
        return new Method2.Solution().remainingMethods(n, k, invocations);
    }

    public List<Integer> remainingMethodsV3(int n, int k, int[][] invocations) {
        return new Method3.Solution().remainingMethods(n, k, invocations);
    }

    /**
     * 解法 1 · 两次 DFS
     * 从 $k$ 沿调用边可达的方法是可疑的，但不能删除仍被干净方法调用的节点，否则会误伤整块可达代码。图规模允许线性遍历。 第一次沿有向边从 $k$ 标记可疑闭包。第二次从所有尚未标记的点出发，沿无向边把被干净方法触及的节点撤销标记。 两次遍历后仍保持可疑的方法才真正删除，其余下标即为答案。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别表示方法数量和调用关系数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
     */
    public static class Method1 {
        public static class Solution {
            private boolean[] suspicious;
            private boolean[] vis;
            private List<Integer>[] f;
            private List<Integer>[] g;

            public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
                suspicious = new boolean[n];
                vis = new boolean[n];
                f = new List[n];
                g = new List[n];
                Arrays.setAll(f, i -> new ArrayList<>());
                Arrays.setAll(g, i -> new ArrayList<>());
                for (var e : invocations) {
                    int a = e[0], b = e[1];
                    f[a].add(b);
                    f[b].add(a);
                    g[a].add(b);
                }
                dfs(k);
                for (int i = 0; i < n; ++i) {
                    if (!suspicious[i] && !vis[i]) {
                        dfs2(i);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    if (!suspicious[i]) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。
                        ans.add(i);
                    }
                }
                return ans;
            }

            private void dfs(int i) {
                suspicious[i] = true;
                for (int j : g[i]) {
                    if (!suspicious[j]) {
                        dfs(j);
                    }
                }
            }

            private void dfs2(int i) {
                // 2. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i] = true;
                for (int j : f[i]) {
                    if (!vis[j]) {
                        suspicious[j] = false;
                        dfs2(j);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 两次显式栈
     * 从 $k$ 沿调用边可达的方法是可疑的，但不能删除仍被干净方法调用的节点。 $n ≤ 10^5$，图上线性遍历即可。 从 $k$ 递归走进被调方法，链上的调用深度就是 $n$，会超出递归栈。可疑集合和后来被撤销的集合都只取决于可达性，与邻居顺序无关。 因此两次都改用显式栈。第一次沿有向边从 $k$ 标记可疑闭包，入栈时打标记。第二次从所有尚未标记的点出发，沿无向边把被干净方法触及的节点撤销标记。两次之后仍可疑的方法删除，其余下标即为答案。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别表示方法数量和调用关系数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
                List<Integer>[] f = new List[n];
                List<Integer>[] g = new List[n];
                Arrays.setAll(f, i -> new ArrayList<>());
                Arrays.setAll(g, i -> new ArrayList<>());
                for (var e : invocations) {
                    int a = e[0], b = e[1];
                    f[a].add(b);
                    f[b].add(a);
                    g[a].add(b);
                }
                boolean[] suspicious = new boolean[n];
                suspicious[k] = true;
                Deque<Integer> stk = new ArrayDeque<>();
                stk.push(k);
                while (!stk.isEmpty()) {
                    int i = stk.pop();
                    for (int j : g[i]) {
                        if (!suspicious[j]) {
                            suspicious[j] = true;
                            stk.push(j);
                        }
                    }
                }
                boolean[] vis = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    if (suspicious[i] || vis[i]) {
                        continue;
                    }
                    // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i] = true;
                    stk.push(i);
                    while (!stk.isEmpty()) {
                        int u = stk.pop();
                        for (int j : f[u]) {
                            if (!vis[j]) {
                                suspicious[j] = false;
                                // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[j] = true;
                                stk.push(j);
                            }
                        }
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    if (!suspicious[i]) {
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · BFS
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3310.%20Remove%20Methods%20From%20Project
     */
    public static class Method3 {
        public static class Solution {
          public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
            List<Integer> ans = new ArrayList<>();
            List<Integer>[] graph = new List[n];
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] invocation : invocations) {
              final int u = invocation[0];
              final int v = invocation[1];
              graph[u].add(v);
            }

            Queue<Integer> q = new ArrayDeque<>(List.of(k));
            boolean[] seen = new boolean[n];
            // 1. 记录已访问的位置 k。若其他路径也能到达这里，需要判断标记的有效期。
            seen[k] = true;

            while (!q.isEmpty())
              // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
              for (int sz = q.size(); sz > 0; --sz)
                for (final int v : graph[q.poll()])
                  if (!seen[v]) {
                    q.offer(v);
                    // 3. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
                    seen[v] = true;
                  }

            for (int u = 0; u < n; ++u) {
              if (seen[u])
                continue;
              for (final int v : graph[u])
                if (seen[v]) {
                  ans = new ArrayList<>(n);
                  for (int i = 0; i < n; ++i)
                    ans.add(i);
                  return ans;
                }
              ans.add(u);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3310, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3310,\"name\":\"remainingMethods\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,1,[[1,2],[0,1],[3,2]]],\"expected\":[0,1,2,3]},{\"inputs\":[5,0,[[1,2],[0,2],[0,1],[3,4]]],\"expected\":[3,4]},{\"inputs\":[3,2,[[1,2],[0,1],[2,0]]],\"expected\":[]}]}";
}
