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
 * LeetCode 2360 · 图中的最长环 / Longest Cycle in a Graph · Hard
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1576
 * https://leetcode.cn/problems/longest-cycle-in-a-graph/
 * 遍历出发点
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2360.Longest%20Cycle%20in%20a%20Graph/README.md
 */
public class LT2360LongestCycleInAGraph {
    public int longestCycle(int[] edges) {
        return new Method1.Solution().longestCycle(edges);
    }

    /**
     * 解法 1 · 遍历出发点
     * 每个点至多一条出边，图由链指向环组成。 $n ≤ 10^5$，从每个未访点沿唯一后继走即可。 沿途标记访问并记下路径。若停在未定义后继则无环；若停在本路径中的点，则从该点到路径末尾即一环，用其长度更新答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2360.Longest%20Cycle%20in%20a%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestCycle(int[] edges) {
                int n = edges.length;
                boolean[] vis = new boolean[n];
                int ans = -1;
                for (int i = 0; i < n; ++i) {
                    if (vis[i]) {
                        continue;
                    }
                    int j = i;
                    List<Integer> cycle = new ArrayList<>();
                    for (; j != -1 && !vis[j]; j = edges[j]) {
                        vis[j] = true;
                        cycle.add(j);
                    }
                    if (j == -1) {
                        continue;
                    }
                    for (int k = 0; k < cycle.size(); ++k) {
                        if (cycle.get(k) == j) {
                            ans = Math.max(ans, cycle.size() - k);
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
     * 遍历每个顶点、每条边常数次，含构图 O(V+E) 时间与 O(V+E) 空间；复制邻居列表与输出也在此界内。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2301_2400/s2360_longest_cycle_in_a_graph/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int longestCycle(int[] edges) {
                int n = edges.length;
                boolean[] vis = new boolean[n];
                boolean[] dfsvis = new boolean[n];
                int[] path = new int[n];
                int maxLength = -1;
                for (int i = 0; i < n; i++) {
                    if (!vis[i]) {
                        path[i] = 1;
                        maxLength = Math.max(maxLength, dfs(i, 1, path, vis, dfsvis, edges));
                    }
                }
                return maxLength;
            }

            private int dfs(
                    int node, int pathLength, int[] path, boolean[] vis, boolean[] dfsvis, int[] edges) {
                vis[node] = true;
                dfsvis[node] = true;
                int length = -1;
                if (edges[node] != -1 && !vis[edges[node]]) {
                    path[edges[node]] = pathLength + 1;
                    length = dfs(edges[node], pathLength + 1, path, vis, dfsvis, edges);
                } else if (edges[node] != -1 && dfsvis[edges[node]]) {
                    length = pathLength - path[edges[node]] + 1;
                }
                dfsvis[node] = false;
                return length;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2360, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2360,\"name\":\"longestCycle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,-1,3,1]],\"expected\":-1}]}";
}
