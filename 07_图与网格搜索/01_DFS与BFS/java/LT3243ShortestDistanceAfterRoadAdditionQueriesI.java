package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3243 · 新增道路查询后的最短距离 I / Shortest Distance After Road Addition Queries I · Medium
 * 配套笔记  ../LT_3243_图与网格搜索_新增道路查询后的最短距离_I.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[2,4],[0,2],[0,4]]] → [3,2,1]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1564
 * https://leetcode.cn/problems/shortest-distance-after-road-addition-queries-i/
 * BFS、按节点编号做 DAG 最短路、增量传播发生改善的距离
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3243.Shortest%20Distance%20After%20Road%20Addition%20Queries%20I/README.md
 * 本版依据题面独立实现
 */
public class LT3243ShortestDistanceAfterRoadAdditionQueriesI {
    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        return new Method1.Solution().shortestDistanceAfterQueries(n, queries);
    }

    public int[] shortestDistanceAfterQueriesV2(int n,int[][] queries) {
        return new Method2.Solution().shortestDistanceAfterQueries(n, queries);
    }

    public int[] shortestDistanceAfterQueriesV3(int n,int[][] qs) {
        return new Method3.Solution().shortestDistanceAfterQueries(n, qs);
    }

    /**
     * 解法 1 · BFS
     * 初始为链 $0\to 1\to…\to n-1$，每次加一条向前的边后问 $0$ 到 $n-1$ 的最短路。 $n,q≤ 500$，每次重新最短路可以接受。 边权为 $1$，BFS 即可。加边后从 $0$ 再搜一层，把距离写入答案。总时间 $O(q(n+q))$。
     * 时间复杂度 O(q(n + q))，空间复杂度 O(n + q)。其中 n 和 q 分别为城市数量和查询数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3243.Shortest%20Distance%20After%20Road%20Addition%20Queries%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int n;

            public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
                this.n = n;
                g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int i = 0; i < n - 1; ++i) {
                    g[i].add(i + 1);
                }
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int u = queries[i][0], v = queries[i][1];
                    g[u].add(v);
                    ans[i] = bfs(0);
                }
                return ans;
            }

            private int bfs(int i) {
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(i);
                boolean[] vis = new boolean[n];
                // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i] = true;
                for (int d = 0;; ++d) {
                    // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int k = q.size(); k > 0; --k) {
                        int u = q.poll();
                        if (u == n - 1) {
                            return d;
                        }
                        for (int v : g[u]) {
                            if (!vis[v]) {
                                // 3. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[v] = true;
                                q.offer(v);
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 按节点编号做 DAG 最短路
     * 道路一律从小编号指向大编号，节点编号本身就是拓扑序。每次插边后从左向右松弛一次，交叉捷径也能正确处理。
     * q 次查询总时间 O(q(n+q))，辅助 O(n+q)。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            public int[] shortestDistanceAfterQueries(int n,int[][] queries){
                List<List<Integer>> g=new ArrayList<>();for(int i=0;i<n;i++){g.add(new ArrayList<>());if(i+1<n)g.get(i).add(i+1);}
                int[] ans=new int[queries.length];
                for(int t=0;t<ans.length;t++){g.get(queries[t][0]).add(queries[t][1]);int[] d=new int[n];
                    for(int i=0;i<n;i++)d[i]=i;
                    for(int i=0;i<n;i++)for(int j:g.get(i))d[j]=Math.min(d[j],d[i]+1);
                    ans[t]=d[n-1];}
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 增量传播发生改善的距离
     * 保留从 0 到每个节点的最短距离。新边无法让终点更近时直接返回；只有插边终点的距离下降才需要更新后续节点。按编号扫描可保证每轮每条后续边至多处理一次。
     * 每次最坏 O(n+q)，总时间 O(q(n+q))，辅助 O(n+q)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public int[] shortestDistanceAfterQueries(int n,int[][] qs){
                List<List<Integer>> g=new ArrayList<>();int[] d=new int[n];
                for(int i=0;i<n;i++){d[i]=i;g.add(new ArrayList<>());if(i+1<n)g.get(i).add(i+1);}
                int[] ans=new int[qs.length];
                for(int t=0;t<qs.length;t++){int a=qs[t][0],b=qs[t][1];g.get(a).add(b);
                    if(d[a]+1<d[b]){d[b]=d[a]+1;for(int u=b;u<n;u++)for(int v:g.get(u))d[v]=Math.min(d[v],d[u]+1);}
                    ans[t]=d[n-1];}
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3243, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3243,\"name\":\"shortestDistanceAfterQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[2,4],[0,2],[0,4]]],\"expected\":[3,2,1]},{\"inputs\":[4,[[0,3],[0,2]]],\"expected\":[1,1]},{\"inputs\":[7,[[0,3],[2,6],[0,2]]],\"expected\":[4,3,2]}]}";
}
