package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.ArrayDeque;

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
 * LeetCode 2127 · 参加会议的最多员工数 / Maximum Employees to Be Invited to a Meeting · Hard
 * 配套笔记  ../LT_2127_图与网格搜索_参加会议的最多员工数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,1,2]] → 3
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1410
 * https://leetcode.cn/problems/maximum-employees-to-be-invited-to-a-meeting/
 * 图的最大环 + 最长链
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2127.Maximum%20Employees%20to%20Be%20Invited%20to%20a%20Meeting/README.md
 */
public class LT2127MaximumEmployeesToBeInvitedToAMeeting {
    public int maximumInvitations(int[] favorite) {
        return new Method1.Solution().maximumInvitations(favorite);
    }

    /**
     * 解法 1 · 图的最大环 + 最长链
     * 每人恰好喜欢一人，图由若干基环内向树组成。圆桌要求相邻都互相喜欢，因而要么坐在同一个环上，要么利用长度为 $2$ 的互喜欢对把两侧的链拼在一起。不同环互不连通，不能混坐。 环长至少为 $3$ 时，只能取该环本身，答案候选为全局最长环。所有长度为 $2$ 的环彼此可以同时入席，各自再接上指向该点的最长入链，这些链的长度可在拓扑消点后得到。 为此分别求最大环长，以及所有二元环上 $dist$ 之和，取较大者。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 favorite 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2127.Maximum%20Employees%20to%20Be%20Invited%20to%20a%20Meeting/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumInvitations(int[] favorite) {
                return Math.max(maxCycle(favorite), topologicalSort(favorite));
            }

            private int maxCycle(int[] fa) {
                int n = fa.length;
                boolean[] vis = new boolean[n];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (vis[i]) {
                        continue;
                    }
                    List<Integer> cycle = new ArrayList<>();
                    int j = i;
                    while (!vis[j]) {
                        cycle.add(j);
                        // 1. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = true;
                        j = fa[j];
                    }
                    for (int k = 0; k < cycle.size(); ++k) {
                        if (cycle.get(k) == j) {
                            // 2. ans 是滚动维护的历史最大值。新候选 cycle.size() - k 不能改进时保留原值。
                            ans = Math.max(ans, cycle.size() - k);
                        }
                    }
                }
                return ans;
            }

            private int topologicalSort(int[] fa) {
                int n = fa.length;
                int[] indeg = new int[n];
                int[] dist = new int[n];
                Arrays.fill(dist, 1);
                for (int v : fa) {
                    indeg[v]++;
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (indeg[i] == 0) {
                        // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,3]。
                        q.offer(i);
                    }
                }
                int ans = 0;
                while (!q.isEmpty()) {
                    int i = q.pollFirst();
                    dist[fa[i]] = Math.max(dist[fa[i]], dist[i] + 1);
                    // 4. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                    if (--indeg[fa[i]] == 0) {
                        q.offer(fa[i]);
                    }
                }
                for (int i = 0; i < n; ++i) {
                    if (i == fa[fa[i]]) {
                        ans += dist[i];
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索、哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2127.%20Maximum%20Employees%20to%20Be%20Invited%20to%20a%20Meeting
     */
    public static class Method2 {
        public static enum State { INIT, VISITING, VISITED }

        public static class Solution {
          public int maximumInvitations(int[] favorite) {
            final int n = favorite.length;
            int sumComponentsLength = 0; // the component: a -> b -> c <-> x <- y
            List<Integer>[] graph = new List[n];
            int[] inDegrees = new int[n];
            int[] maxChainLength = new int[n];
            Arrays.fill(maxChainLength, 1);
            Arrays.setAll(graph, i -> new ArrayList<>());

            // Build the graph.
            for (int i = 0; i < n; ++i) {
              graph[i].add(favorite[i]);
              ++inDegrees[favorite[i]];
            }

            // Perform topological sorting.
            Queue<Integer> q = IntStream.range(0, n)
                                   .filter(i -> inDegrees[i] == 0)
                                   .boxed()
                                   .collect(Collectors.toCollection(ArrayDeque::new));

            while (!q.isEmpty()) {
              final int u = q.poll();
              for (final int v : graph[u]) {
                if (--inDegrees[v] == 0)
                  q.offer(v);
                maxChainLength[v] = Math.max(maxChainLength[v], 1 + maxChainLength[u]);
              }
            }

            for (int i = 0; i < n; ++i)
              if (favorite[favorite[i]] == i)
                // i <-> favorite[i] (the cycle's length = 2)
                sumComponentsLength += maxChainLength[i] + maxChainLength[favorite[i]];

            int[] parent = new int[n];
            Arrays.fill(parent, -1);
            boolean[] seen = new boolean[n];
            State[] states = new State[n];

            for (int i = 0; i < n; ++i)
              if (!seen[i])
                findCycle(graph, i, parent, seen, states);

            return Math.max(sumComponentsLength / 2, maxCycleLength);
          }

          private int maxCycleLength = 0; // the cycle : a -> b -> c -> a

          private void findCycle(List<Integer>[] graph, int u, int[] parent, boolean[] seen,
                                 State[] states) {
            // 1. 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
            seen[u] = true;
            states[u] = State.VISITING;

            for (final int v : graph[u]) {
              if (!seen[v]) {
                parent[v] = u;
                findCycle(graph, v, parent, seen, states);
              } else if (states[v] == State.VISITING) {
                // Find the cycle's length.
                int curr = u;
                int cycleLength = 1;
                while (curr != v) {
                  curr = parent[curr];
                  ++cycleLength;
                }
                // 2. maxCycleLength 是滚动维护的历史最大值。新候选 cycleLength 不能改进时保留原值。
                maxCycleLength = Math.max(maxCycleLength, cycleLength);
              }
            }

            states[u] = State.VISITED;
          }
        }
    }


    /**
     * 解法 3 · 队列
     * 与首解相比，省去递归调用。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2127_maximum_employees_to_be_invited_to_a_meeting/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maximumInvitations(int[] fav) {
                int len = fav.length;
                int[] follow = new int[len];
                for (int k : fav) {
                    follow[k]++;
                }
                int[] pathlen = new int[len];
                boolean[] visit = new boolean[len];
                ArrayDeque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < len; i++) {
                    if (follow[i] == 0) {
                        // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,3]。
                        q.offer(i);
                    }
                }
                while (!q.isEmpty()) {
                    int i = q.poll();
                    int j = fav[i];
                    visit[i] = true;
                    pathlen[j] = Math.max(pathlen[j], pathlen[i] + 1);
                    if (--follow[j] == 0) {
                        q.offer(j);
                    }
                }
                int maxCycle = 0;
                int sumPath = 0;
                int i = 0;
                while (i < len) {
                    if (visit[i]) {
                        i++;
                    }
                    int clen = 0;
                    while (!visit[i]) {
                        clen++;
                        visit[i] = true;
                        i = fav[i];
                    }
                    if (clen == 2) {
                        sumPath += pathlen[i] + pathlen[fav[i]] + 2;
                    } else {
                        // 2. maxCycle 是滚动维护的历史最大值。新候选 clen 不能改进时保留原值。
                        maxCycle = Math.max(maxCycle, clen);
                    }
                    i++;
                }
                return Math.max(maxCycle, sumPath);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2127, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2127,\"name\":\"maximumInvitations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,1,2]],\"expected\":3},{\"inputs\":[[1,2,0]],\"expected\":3},{\"inputs\":[[3,0,1,4,1]],\"expected\":4}]}";
}
