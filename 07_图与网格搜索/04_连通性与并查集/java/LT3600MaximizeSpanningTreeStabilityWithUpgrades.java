package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 3600 · 升级后最大生成树稳定性 / Maximize Spanning Tree Stability with Upgrades · Hard
 * 配套笔记  ../LT_3600_图与网格搜索_升级后最大生成树稳定性.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[0,1,2,1],[1,2,3,0]],1] → 2
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1579
 * https://leetcode.cn/problems/maximize-spanning-tree-stability-with-upgrades/
 * 二分查找 + 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3600.Maximize%20Spanning%20Tree%20Stability%20with%20Upgrades/README.md
 */
public class LT3600MaximizeSpanningTreeStabilityWithUpgrades {
    public int maxStability(int n, int[][] edges, int k) {
        return new Method1.Solution().maxStability(n, edges, k);
    }

    /**
     * 解法 1 · 二分查找 + 并查集
     * 若枚举生成树并再枚举至多 $k$ 次升级，方案数为指数级，在 $n,m≤ 10^5$ 下不可行。稳定性由树上最小边权决定，因此「能否达到稳定性 $x$」对 $x$ 单调，可将最大值转化为判定。 必选边不能升级，其最小强度 $mn$ 构成上界；若必选边成环，或将全部边并入后仍不连通，则无解。 为此，对阈值 $lim$ 先并入强度不小于 $lim$ 的边，再至多用 $k$ 次升级并入满足 $2s≥ lim$ 的边。并查集维护连通性，即可在对数次判定中求出最大可行稳定性。
     * 时间复杂度 O((m α(n) + n) log M)，空间复杂度 O(n)。其中 m 和 n 分别是边的数量和节点数量，而 M 是边强度的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3600.Maximize%20Spanning%20Tree%20Stability%20with%20Upgrades/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            int[] p, size;
            int cnt;

            UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                cnt = n;
                for (int i = 0; i < n; i++) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            int find(int x) {
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 1 → 1 → 0。
                int pa = find(a), pb = find(b);
                if (pa == pb) return false;
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                cnt--;
                return true;
            }
        }

        public static class Solution {

            int n;
            int[][] edges;
            int k;

            private boolean check(int lim) {
                UnionFind uf = new UnionFind(n);

                for (int[] e : edges) {
                    int u = e[0], v = e[1], s = e[2];
                    if (s >= lim) {
                        uf.union(u, v);
                    }
                }

                int rem = k;
                for (int[] e : edges) {
                    int u = e[0], v = e[1], s = e[2];
                    if (s * 2 >= lim && rem > 0) {
                        if (uf.union(u, v)) {
                            rem--;
                        }
                    }
                }

                return uf.cnt == 1;
            }

            public int maxStability(int n, int[][] edges, int k) {
                this.n = n;
                this.edges = edges;
                this.k = k;

                UnionFind uf = new UnionFind(n);
                int mn = (int) 1e6;

                for (int[] e : edges) {
                    int u = e[0], v = e[1], s = e[2], must = e[3];
                    if (must == 1) {
                        // 3. mn 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
                        mn = Math.min(mn, s);
                        if (!uf.union(u, v)) {
                            return -1;
                        }
                    }
                }

                for (int[] e : edges) {
                    uf.union(e[0], e[1]);
                }

                if (uf.cnt > 1) {
                    return -1;
                }

                int l = 1, r = mn;
                while (l < r) {
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }

                return l;
            }
        }
    }


    /**
     * 解法 2 · 并查集
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3600_maximize_spanning_tree_stability_with_upgrades/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxStability(int n, int[][] edges, int k) {
                int low = 0;
                int high = 0;
                for (int[] edge : edges) {
                    // 1. high 是滚动维护的历史最大值。新候选 edge[2] 不能改进时保留原值。
                    high = Math.max(high, edge[2]);
                }
                high *= 2;
                int ans = -1;
                while (low <= high) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 1 → 2。
                    int mid = (low + high) / 2;
                    if (feasible(mid, n, edges, k)) {
                        ans = mid;
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }
                return ans;
            }

            private boolean feasible(int t, int n, int[][] edges, int k) {
                int[] par = new int[n];
                int[] rnk = new int[n];
                int[] comp = new int[] {n};
                for (int i = 0; i < n; i++) {
                    par[i] = i;
                }
                UnionFind uf = new UnionFind(par, rnk, comp);
                int cost = 0;
                int half = (t + 1) / 2;
                for (int[] edge : edges) {
                    int u = edge[0];
                    int v = edge[1];
                    int s = edge[2];
                    int m = edge[3];
                    if (m == 1 && (s < t || !uf.union(u, v))) {
                        return false;
                    }
                }
                for (int[] edge : edges) {
                    int u = edge[0];
                    int v = edge[1];
                    int s = edge[2];
                    int m = edge[3];
                    if (m == 0 && s >= t) {
                        uf.union(u, v);
                    }
                }
                if (comp[0] == 1) {
                    return true;
                }
                for (int[] edge : edges) {
                    int u = edge[0];
                    int v = edge[1];
                    int s = edge[2];
                    int m = edge[3];
                    if (m == 0 && s >= half && s < t && uf.union(u, v)) {
                        cost++;
                        if (cost > k) {
                            return false;
                        }
                    }
                }
                return comp[0] == 1;
            }

            private static class UnionFind {
                int[] par;
                int[] rnk;
                int[] comp;

                UnionFind(int[] par, int[] rnk, int[] comp) {
                    this.par = par;
                    this.rnk = rnk;
                    this.comp = comp;
                }

                int find(int x) {
                    if (par[x] != x) {
                        par[x] = find(par[x]);
                    }
                    return par[x];
                }

                boolean union(int a, int b) {
                    int ra = find(a);
                    int rb = find(b);
                    if (ra == rb) {
                        return false;
                    }
                    if (rnk[ra] < rnk[rb]) {
                        int temp = ra;
                        ra = rb;
                        rb = temp;
                    }
                    par[rb] = ra;
                    if (rnk[ra] == rnk[rb]) {
                        rnk[ra]++;
                    }
                    comp[0]--;
                    return true;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3600, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3600,\"name\":\"maxStability\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1,2,1],[1,2,3,0]],1],\"expected\":2},{\"inputs\":[3,[[0,1,4,0],[1,2,3,0],[0,2,1,0]],2],\"expected\":6},{\"inputs\":[3,[[0,1,1,1],[1,2,1,1],[2,0,1,1]],0],\"expected\":-1}]}";
}
