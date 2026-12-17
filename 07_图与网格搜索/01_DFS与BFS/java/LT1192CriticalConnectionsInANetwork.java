package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Arrays;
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
 * LeetCode 1192 · 查找集群内的关键连接 / Critical Connections in a Network · Hard
 * 配套笔记  ../LT_1192_图与网格搜索_查找集群内的关键连接.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[0,1],[1,2],[2,0],[1,3]]] → [[1,3]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #579
 * https://leetcode.cn/problems/critical-connections-in-a-network/
 * Tarjan 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1192.Critical%20Connections%20in%20a%20Network/README.md
 */
public class LT1192CriticalConnectionsInANetwork {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        return new Method1.Solution().criticalConnections(n, connections);
    }

    /**
     * 解法 1 · Tarjan 算法
     * 关键连接即桥：删除后连通分量增加。对每条边判断连通性若用并查集或 BFS，边数大时达不到要求。Tarjan 在一次 DFS 中维护发现序 $dfn$ 与最早返祖 $low$，树边满足 $low[v]>dfn[u]$ 时即为桥。无向图需跳过父边，避免把树边误当返祖。
     * 每个顶点、每条边访问常数次，时间及邻接表空间 O(V+E)，DFS 调用栈 O(V)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1192.Critical%20Connections%20in%20a%20Network/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int now;
            private List<Integer>[] g;
            private List<List<Integer>> ans = new ArrayList<>();
            private int[] dfn;
            private int[] low;

            public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                dfn = new int[n];
                low = new int[n];
                for (var e : connections) {
                    int a = e.get(0), b = e.get(1);
                    g[a].add(b);
                    g[b].add(a);
                }
                tarjan(0, -1);
                return ans;
            }

            private void tarjan(int a, int fa) {
                dfn[a] = low[a] = ++now;
                for (int b : g[a]) {
                    if (b == fa) {
                        continue;
                    }
                    if (dfn[b] == 0) {
                        tarjan(b, a);
                        low[a] = Math.min(low[a], low[b]);
                        if (low[b] > dfn[a]) {
                            ans.add(List.of(a, b));
                        }
                    } else {
                        low[a] = Math.min(low[a], dfn[b]);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1192, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1192,\"name\":\"criticalConnections\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[0,1],[1,2],[2,0],[1,3]]],\"expected\":[[1,3]]},{\"inputs\":[2,[[0,1]]],\"expected\":[[0,1]]}]}";
}
