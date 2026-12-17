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
 * LeetCode 305 · 岛屿数量 II / Number of Islands II · Hard
 * 配套笔记  ../LT_0305_图与网格搜索_岛屿数量_II.md
 * 手算样例 1（参数列表 → 参考结果）  [3,3,[[0,0],[0,1],[1,2],[2,1]]] → [1,1,2,3]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #730
 * https://leetcode.cn/problems/number-of-islands-ii/
 * 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0305.Number%20of%20Islands%20II/README.md
 */
public class LT0305NumberOfIslandsII {
    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        return new Method1.Solution().numIslands2(m, n, positions);
    }

    /**
     * 解法 1 · 并查集
     * 陆地按时间逐格加入，每次需报告当前岛屿数。若每步对整图重新 DFS/BFS，总代价与操作次数、网格规模的乘积成正比。 新陆地先自成一岛，再与四邻已有陆地合并。并查集维护连通分量：仅当邻格已是陆地且分属不同集合时合并，同时将计数减一。重复加入同一格不改变图。因此每次操作近似常数，整体随 $k$ 线性增长。 我们用一个二维数组 $grid$ 来表示一个地图，其中 $0$ 和 $1$ 分别表示水和陆地。初始时 $grid$ 中的所有单元格都是水单元格（即所有单元格都是 $0$），用一个变量 $cnt$ 来记录岛屿的数量。而岛屿之间的连通关系可以用一个并查集 $uf$ 来维护。 接下来，我们遍历数组 $positions$ 中的每个位置 $(i, j)$，如果 $grid[i][j]$ 为 $1$，说明该位置已经是陆地，我们直接将 $cnt$ 添加到答案中；否则，我们将 $grid[i][j]$ 的值改为 $1$，并且将 $cnt$ 的值增加 $1$。
     * 时间复杂度 O(k α(mn)) 或 O(k log(mn))。其中 k 是 positions 的长度，而 α 是阿克曼函数的反函数，本题中 α(m × n) 可以认为是一个很小的常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0305.Number%20of%20Islands%20II/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // 陆地按时间逐格加入，每次需报告当前岛屿数。若每步对整图重新 DFS/BFS，总代价与操作次数、网格规模的乘积成正比。 新陆地先自成一岛，再与四邻已有陆地合并。并查集维护连通分量：仅当邻格已是陆地且分属不同集合时合并，同时将计数减一。重复加入同一格不改变图。因此每次操作近似常数，整体随 k 线性增长。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public List<Integer> numIslands2(int m, int n, int[][] positions) {
                int[][] grid = new int[m][n];
                UnionFind uf = new UnionFind(m * n);
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                int cnt = 0;
                List<Integer> ans = new ArrayList<>();
                for (int[] p : positions) {
                    int i = p[0], j = p[1];
                    if (grid[i][j] == 1) {
                        ans.add(cnt);
                        continue;
                    }
                    grid[i][j] = 1;
                    ++cnt;
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1
                            && uf.union(i * n + j, x * n + y)) {
                            --cnt;
                        }
                    }
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,1] → [1,1,2] → [1,1,2,3]。
                    ans.add(cnt);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(305, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":305,\"name\":\"numIslands2\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,3,[[0,0],[0,1],[1,2],[2,1]]],\"expected\":[1,1,2,3]},{\"inputs\":[1,1,[[0,0]]],\"expected\":[1]}]}";
}
