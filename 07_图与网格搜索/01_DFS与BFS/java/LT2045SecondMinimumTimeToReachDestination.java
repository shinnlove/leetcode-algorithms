package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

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
 * LeetCode 2045 · 到达目的地的第二短时间 / Second Minimum Time to Reach Destination · Hard
 * 配套笔记  ../LT_2045_图与网格搜索_到达目的地的第二短时间.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[1,2],[1,3],[1,4],[3,4],[4,5]],3,5] → 13
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1477
 * https://leetcode.cn/problems/second-minimum-time-to-reach-destination/
 * BFS
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2045.%20Second%20Minimum%20Time%20to%20Reach%20Destination
 */
public class LT2045SecondMinimumTimeToReachDestination {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        return new Method1.Solution().secondMinimum(n, edges, time, change);
    }

    /**
     * 解法 1 · BFS
     * 时间 O(／V／ + ／E／), 其中 ／V／ = n and ／E／ = ／edges／，空间 O(／V／ + ／E／), 其中 ／V／ = n and ／E／ = ／edges／
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2045.%20Second%20Minimum%20Time%20to%20Reach%20Destination
     */
    public static class Method1 {
        public static class Solution {
          public int secondMinimum(int n, int[][] edges, int time, int change) {
            List<Integer>[] graph = new List[n + 1];
            // (index, time)
            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>(List.of(new Pair<>(1, 0)));
            // minTime[u][0] := the first minimum time to reach the node u
            // minTime[u][1] := the second minimum time to reach the node u
            int[][] minTime = new int[n + 1][2];
            Arrays.stream(minTime).forEach(A -> Arrays.fill(A, Integer.MAX_VALUE));
            minTime[1][0] = 0;

            for (int i = 1; i <= n; ++i)
              graph[i] = new ArrayList<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(v);
              graph[v].add(u);
            }

            while (!q.isEmpty()) {
              final int u = q.peek().getKey();
              final int prevTime = q.poll().getValue();
              // Start from green.
              // If `numChangeSignal` is odd, now red.
              // If `numChangeSignal` is even, now green.
              final int numChangeSignal = prevTime / change;
              final int waitTime = numChangeSignal % 2 == 0 ? 0 : change - prevTime % change;
              final int newTime = prevTime + waitTime + time;
              for (final int v : graph[u])
                if (newTime < minTime[v][0]) {
                  minTime[v][0] = newTime;
                  q.offer(new Pair<>(v, newTime));
                } else if (minTime[v][0] < newTime && newTime < minTime[v][1]) {
                  if (v == n)
                    return newTime;
                  minTime[v][1] = newTime;
                  q.offer(new Pair<>(v, newTime));
                }
            }

            throw new IllegalArgumentException();
          }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 边权相同，但红绿灯使等待与路径长度相关，且要的是严格次短到达时间。 $n ≤ 10^4$，普通最短路只保留最小值会丢掉次短。 对每个点记录最短与严格次短的边数。BFS 扩展：新距离优于最短则更新最短；介于两者之间则更新次短。到达 $n$ 的次短边数确定后，再按 $time$ 与 $change$ 模拟红灯等待。 队列中的状态是「点数、边数」，保证次短路径被保留。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2045.Second%20Minimum%20Time%20to%20Reach%20Destination/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int secondMinimum(int n, int[][] edges, int time, int change) {
                List<Integer>[] g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int u = e[0], v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                Deque<int[]> q = new LinkedList<>();
                q.offerLast(new int[] {1, 0});
                int[][] dist = new int[n + 1][2];
                for (int i = 0; i < n + 1; ++i) {
                    Arrays.fill(dist[i], Integer.MAX_VALUE);
                }
                dist[1][1] = 0;
                while (!q.isEmpty()) {
                    int[] e = q.pollFirst();
                    int u = e[0], d = e[1];
                    for (int v : g[u]) {
                        if (d + 1 < dist[v][0]) {
                            dist[v][0] = d + 1;
                            q.offerLast(new int[] {v, d + 1});
                        } else if (dist[v][0] < d + 1 && d + 1 < dist[v][1]) {
                            dist[v][1] = d + 1;
                            if (v == n) {
                                break;
                            }
                            q.offerLast(new int[] {v, d + 1});
                        }
                    }
                }
                int ans = 0;
                for (int i = 0; i < dist[n][1]; ++i) {
                    // 本轮对 ans 的贡献是 time。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += time;
                    if (i < dist[n][1] - 1 && (ans / change) % 2 == 1) {
                        ans = (ans + change) / change * change;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 队列
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2045_second_minimum_time_to_reach_destination/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            public int secondMinimum(int n, int[][] edges, int time, int change) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < adj.length; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  0 → 0 → 0 → 2。
                    int p = edge[0] - 1;
                    int q = edge[1] - 1;
                    adj[p].add(q);
                    adj[q].add(p);
                }
                int[] dis1 = new int[n];
                int[] dis2 = new int[n];
                Arrays.fill(dis1, Integer.MAX_VALUE);
                Arrays.fill(dis2, Integer.MAX_VALUE);
                dis1[0] = 0;
                Queue<int[]> queue = new LinkedList<>();
                queue.offer(new int[] {0, 0});
                while (!queue.isEmpty()) {
                    int[] temp = queue.poll();
                    int cur = temp[0];
                    int path = temp[1];
                    for (int node : adj[cur]) {
                        int newPath = path + 1;
                        if (newPath < dis1[node]) {
                            dis2[node] = dis1[node];
                            dis1[node] = newPath;
                            queue.offer(new int[] {node, newPath});
                        } else if ((newPath > dis1[node]) && (newPath < dis2[node])) {
                            dis2[node] = newPath;
                            queue.offer(new int[] {node, newPath});
                        }
                    }
                }
                return helper(dis2[n - 1], time, change);
            }

            private int helper(int pathValue, int time, int change) {
                int sum = 0;
                for (int i = 0; i < pathValue; i++) {
                    // 2. 本轮对 sum 的贡献是 time。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += time;
                    if (i == pathValue - 1) {
                        break;
                    }
                    if ((sum / change) % 2 != 0) {
                        sum = (sum / change + 1) * change;
                    }
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2045, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2045,\"name\":\"secondMinimum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[1,2],[1,3],[1,4],[3,4],[4,5]],3,5],\"expected\":13},{\"inputs\":[2,[[1,2]],3,2],\"expected\":11}]}";
}
