package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;
import java.util.Arrays;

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
 * LeetCode 3593 · 使叶子路径成本相等的最小增量 / Minimum Increments to Equalize Leaf Paths · Medium
 * 配套笔记  ../LT_3593_二叉树与多叉树_使叶子路径成本相等的最小增量.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2]],[2,1,3]] → 1
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1804
 * https://leetcode.cn/problems/minimum-increments-to-equalize-leaf-paths/
 * 后序汇总子树最大路径和、DFS
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-increments-to-equalize-leaf-paths.cpp
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/455/c/README.md
 */
public class LT3593MinimumIncrementsToEqualizeLeafPaths {
    public int minIncrease(int n,int[][] edges,int[] cost) {
        return new Method1.Solution().minIncrease(n, edges, cost);
    }

    public int minIncreaseV2(int n, int[][] edges, int[] cost) {
        return new Method2.Solution().minIncrease(n, edges, cost);
    }

    /**
     * 解法 1 · 后序汇总子树最大路径和
     * 先确定父子关系，再逆序计算子树内最长根叶路径。每个低于兄弟最大值的分支都需要提升一个节点。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-increments-to-equalize-leaf-paths.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int minIncrease(int n,int[][] edges,int[] cost){
                List<Integer>[] adj=new List[n];for(int i=0;i<n;i++)adj[i]=new ArrayList<>();
                for(int[] e:edges){adj[e[0]].add(e[1]);adj[e[1]].add(e[0]);}
                int[] parent=new int[n],order=new int[n];parent[0]=-1;int end=1;
                for(int k=0;k<end;k++){int u=order[k];for(int v:adj[u])if(v!=parent[u]){parent[v]=u;order[end++]=v;}}
                long[] best=new long[n];int count=0;
                for(int k=n-1;k>=0;k--){int u=order[k];long mx=0;
                    // mx 是滚动维护的历史最大值。新候选 best[v] 不能改进时保留原值。
                    for(int v:adj[u])if(v!=parent[u])mx=Math.max(mx,best[v]);
                    for(int v:adj[u])if(v!=parent[u] && best[v]<mx)count++;
                    best[u]=cost[u]+mx;
                }return count;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(0, -1, 0, g, cost) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 注意点权 $cost[i]$ 只能增大，不能减小。 比如一个子树 $x$ 有 $3$ 个叶子，根到叶子的路径和分别为 $2,3,4$。 那么其中的 $2$ 和 $3$ 都要（通过修改叶子的点权）改成 $4$。 修改次数就是不等于最大值的路径和的个数。 现在，从根经过 $x$ 到叶子的路径和都是 $4$。 如果后面要增大这些路径和，只需增大 $cost[x]$，就可以统一增大这些条路径和。这样我们可以视作子树 $x$ 只有一个叶子，且路径和为 $4$。 $\text{DFS}(x)$ 返回从根经过 $x$ 到叶子的最大路径和，对于 $x$ 的儿子 $y$ 返回的最大路径和，统计其中的最大值，以及等于最大值的个数 $cnt$，那么需要修改的节点个数就是 $x$ 的儿子个数减去 $cnt$。 如果 $x$ 是叶子（只有一个邻居），只需返回路径和。
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/455/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int ans = 0;

            public int minIncrease(int n, int[][] edges, int[] cost) {
                List<Integer>[] g = new ArrayList[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    int x = e[0], y = e[1];
                    g[x].add(y);
                    g[y].add(x);
                }
                g[0].add(-1); // 避免误把根节点当作叶子

                dfs(0, -1, 0, g, cost);
                return ans;
            }

            private long dfs(int x, int fa, long pathSum, List<Integer>[] g, int[] cost) {
                // 样例 1 中，观察本行执行后 pathSum 的变化（节选）  2 → 3 → 5。
                pathSum += cost[x];
                if (g[x].size() == 1) {
                    return pathSum;
                }

                // 在根到叶子的 pathSum 中，有 cnt 个 pathSum 等于 maxS
                long maxS = 0;
                int cnt = 0;
                for (int y : g[x]) {
                    if (y == fa) {
                        continue;
                    }
                    long mx = dfs(y, x, pathSum, g, cost);
                    if (mx > maxS) {
                        maxS = mx;
                        cnt = 1;
                    } else if (mx == maxS) {
                        cnt++;
                    }
                }

                // 其余小于 maxS 的 pathSum，可以通过增大 cost[y] 的值，改成 maxS
                ans += g[x].size() - 1 - cnt; // -1 表示减去父节点，g[x].size()-1 是儿子个数
                return maxS;
            }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3593_minimum_increments_to_equalize_leaf_paths/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minIncrease(int n, int[][] edges, int[] cost) {
                int[][] g = packU(n, edges);
                int[][] pars = parents(g);
                int[] par = pars[0];
                int[] ord = pars[1];
                long[] dp = new long[n];
                int ret = 0;
                for (int i = n - 1; i >= 0; i--) {
                    int cur = ord[i];
                    long max = -1;
                    for (int e : g[cur]) {
                        if (par[cur] != e) {
                            // 1. max 是滚动维护的历史最大值。新候选 dp[e] 不能改进时保留原值。
                            max = Math.max(max, dp[e]);
                        }
                    }
                    for (int e : g[cur]) {
                        if (par[cur] != e && dp[e] != max) {
                            ret++;
                        }
                    }
                    dp[cur] = max + cost[cur];
                }
                return ret;
            }

            private int[][] parents(int[][] g) {
                int n = g.length;
                int[] par = new int[n];
                Arrays.fill(par, -1);
                int[] depth = new int[n];
                depth[0] = 0;
                int[] q = new int[n];
                q[0] = 0;
                int p = 0;
                int r = 1;
                while (p < r) {
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  0 → 2 → 1。
                    int cur = q[p];
                    for (int nex : g[cur]) {
                        if (par[cur] != nex) {
                            q[r++] = nex;
                            par[nex] = cur;
                            depth[nex] = depth[cur] + 1;
                        }
                    }
                    p++;
                }
                return new int[][] {par, q, depth};
            }

            private int[][] packU(int n, int[][] ft) {
                int[][] g = new int[n][];
                int[] p = new int[n];
                for (int[] u : ft) {
                    p[u[0]]++;
                    p[u[1]]++;
                }
                for (int i = 0; i < n; i++) {
                    g[i] = new int[p[i]];
                }
                for (int[] u : ft) {
                    g[u[0]][--p[u[0]]] = u[1];
                    g[u[1]][--p[u[1]]] = u[0];
                }
                return g;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3593, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3593,\"name\":\"minIncrease\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1],[0,2]],[2,1,3]],\"expected\":1},{\"inputs\":[3,[[0,1],[1,2]],[5,1,4]],\"expected\":0},{\"inputs\":[5,[[0,4],[0,1],[1,2],[1,3]],[3,4,1,1,7]],\"expected\":1}]}";
}
