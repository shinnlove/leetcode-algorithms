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
 * LeetCode 547 · 省份数量 / Number of Provinces · Medium
 * 配套笔记  ../LT_0547_图与网格搜索_省份数量.md
 * 邻接矩阵表示连通关系。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[1,1,0],[0,0,1]]] → 2
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #167
 * https://leetcode.cn/problems/number-of-provinces/
 * DFS、并查集、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0547.Number%20of%20Provinces/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-provinces.md
 */
public class LT0547NumberOfProvinces {
    public int findCircleNum(int[][] isConnected) {
        return new Method1.Solution().findCircleNum(isConnected);
    }

    public int findCircleNumV2(int[][] isConnected) {
        return new Method2.Solution().findCircleNum(isConnected);
    }

    public int findCircleNumV3(int[][] isConnected) {
        return new Method3.Solution().findCircleNum(isConnected);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 省份是连通块。邻接矩阵给出城市之间是否直接相连，从每个未访问城市 DFS/BFS 即可染完一块。 扫一遍城市，遇到未访问的起点就开一次 DFS 并把答案加一。访问数组保证每个城市只进入一次。 我们创建一个数组 $vis$，用于记录每个城市是否被访问过。 接下来，遍历每个城市 $i$，如果该城市未被访问过，则从该城市开始深度优先搜索，通过矩阵 $isConnected$ 得到与该城市直接相连的城市有哪些，这些城市和该城市属于同一个省，然后对这些城市继续深度优先搜索，直到同一个省的所有城市都被访问到，即可得到一个省，将答案 $ans$ 加 $1$，然后遍历下一个未被访问过的城市，直到遍历完所有的城市。 最后返回答案即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是城市的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0547.Number%20of%20Provinces/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] g;
            private boolean[] vis;

            public int findCircleNum(int[][] isConnected) {
                // 省份是连通块。邻接矩阵给出城市之间是否直接相连，从每个未访问城市 DFS/BFS 即可染完一块。 扫一遍城市，遇到未访问的起点就开一次 DFS 并把答案加一。访问数组保证每个城市只进入一次。
                g = isConnected;
                int n = g.length;
                vis = new boolean[n];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (!vis[i]) {
                        dfs(i);
                        ++ans;
                    }
                }
                return ans;
            }

            private void dfs(int i) {
                // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i] = true;
                for (int j = 0; j < g.length; ++j) {
                    if (!vis[j] && g[i][j] == 1) {
                        dfs(j);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * DFS 依赖递归栈与访问数组。并查集按边合并：初始 $n$ 个分量，每条互连且尚未同根的边把答案减一。 只枚举上三角避免重复边。路径压缩保证查找接近常数。最终答案即剩余根的个数。 我们也可以用并查集维护每个连通分量，初始时，每个城市都属于不同的连通分量，所以省份数量为 $n$。 接下来，遍历矩阵 $isConnected$，如果两个城市 $(i, j)$ 之间有相连关系，并且处于两个不同的连通分量，则它们将被合并成为一个连通分量，然后将省份数量减去 $1$。 最后返回省份数量即可。
     * 时间复杂度 O(n^2 log n)，空间复杂度 O(n)。其中 n 是城市的数量，而 log n 是并查集的路径压缩的时间复杂度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0547.Number%20of%20Provinces/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] p;

            public int findCircleNum(int[][] isConnected) {
                // DFS 依赖递归栈与访问数组。并查集按边合并：初始 n 个分量，每条互连且尚未同根的边把答案减一。 只枚举上三角避免重复边。路径压缩保证查找接近常数。最终答案即剩余根的个数。
                int n = isConnected.length;
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                int ans = n;
                for (int i = 0; i < n; ++i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (isConnected[i][j] == 1) {
                            int pa = find(i), pb = find(j);
                            if (pa != pb) {
                                p[pa] = pb;
                                --ans;
                            }
                        }
                    }
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * `BFS` provides an alternative to `DFS` for exploring connected components. Instead of going deep first, we explore all neighbors at the current level before moving to the next. The logic remains the same: start from an unvisited city, explore all reachable cities using a queue, and count each new starting point as a separate province.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-provinces.md
     */
    public static class Method3 {
        public static class Solution {
            public int findCircleNum(int[][] isConnected) {
                int n = isConnected.length;
                boolean[] visited = new boolean[n];
                Queue<Integer> q = new LinkedList<>();
                int res = 0;

                for (int i = 0; i < n; i++) {
                    if (!visited[i]) {
                        res++;
                        // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                        visited[i] = true;
                        q.add(i);
                        while (!q.isEmpty()) {
                            int node = q.poll();
                            for (int nei = 0; nei < n; nei++) {
                                if (isConnected[node][nei] == 1 && !visited[nei]) {
                                    // 2. 记录已访问的位置 nei。若其他路径也能到达这里，需要判断标记的有效期。
                                    visited[nei] = true;
                                    q.add(nei);
                                }
                            }
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(547, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":547,\"name\":\"findCircleNum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0],[1,1,0],[0,0,1]]],\"expected\":2},{\"inputs\":[[[1,0,0],[0,1,0],[0,0,1]]],\"expected\":3}]}";
}
