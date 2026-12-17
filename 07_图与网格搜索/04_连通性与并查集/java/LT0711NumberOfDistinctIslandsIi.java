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
 * LeetCode 711 · 不同岛屿的数量 II / Number of Distinct Islands II · Hard
 * 配套笔记  ../LT_0711_图与网格搜索_不同岛屿的数量_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]] → 1
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1358
 * https://leetcode.cn/problems/number-of-distinct-islands-ii/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0711.Number%20of%20Distinct%20Islands%20II/README.md
 */
public class LT0711NumberOfDistinctIslandsIi {
    public int numDistinctIslands2(int[][] grid) {
        return new Method1.Solution().numDistinctIslands2(grid);
    }

    /**
     * 解法 1 · DFS与排序
     * 统计网格中四连通岛屿的个数，旋转与镜像视为同一形状。网格不超过 $50× 50$，枚举每个岛屿后比较形状是可行的。 普通「不同岛屿」只需把相对坐标规范化；本题同一块陆地在 $8$ 种二面体变换下都算相同，因此要把每种变换后的坐标都算出来，再平移到原点并取其中字典序最小者作为签名。 DFS 收集一座岛的格子，对 $(i,j)$ 生成 $(\pm i,\pm j)$ 与 $(\pm j,\pm i)$ 共八组，各组排序后减去首点，再在八组中取最小元组放入集合。集合大小即为答案。
     * n 个格子。对每个岛的八种变换归一化、排序，整体 O(n log n) 时间，空间 O(n)，含形状签名。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0711.Number%20of%20Distinct%20Islands%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] grid;

            public int numDistinctIslands2(int[][] grid) {
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                Set<List<List<Integer>>> s = new HashSet<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            List<Integer> shape = new ArrayList<>();
                            dfs(i, j, shape);
                            s.add(normalize(shape));
                        }
                    }
                }
                return s.size();
            }

            private List<List<Integer>> normalize(List<Integer> shape) {
                List<int[]>[] shapes = new List[8];
                for (int i = 0; i < 8; ++i) {
                    shapes[i] = new ArrayList<>();
                }
                for (int e : shape) {
                    int i = e / n;
                    int j = e % n;
                    shapes[0].add(new int[] {i, j});
                    shapes[1].add(new int[] {i, -j});
                    shapes[2].add(new int[] {-i, j});
                    shapes[3].add(new int[] {-i, -j});
                    shapes[4].add(new int[] {j, i});
                    shapes[5].add(new int[] {j, -i});
                    shapes[6].add(new int[] {-j, i});
                    shapes[7].add(new int[] {-j, -i});
                }
                for (List<int[]> e : shapes) {
                    e.sort((a, b) -> {
                        int i1 = a[0];
                        int j1 = a[1];
                        int i2 = b[0];
                        int j2 = b[1];
                        if (i1 == i2) {
                            return j1 - j2;
                        }
                        return i1 - i2;
                    });
                    int a = e.get(0)[0];
                    int b = e.get(0)[1];
                    for (int k = e.size() - 1; k >= 0; --k) {
                        int i = e.get(k)[0];
                        int j = e.get(k)[1];
                        e.set(k, new int[] {i - a, j - b});
                    }
                }
                Arrays.sort(shapes, (a, b) -> {
                    for (int k = 0; k < a.size(); ++k) {
                        int i1 = a.get(k)[0];
                        int j1 = a.get(k)[1];
                        int i2 = b.get(k)[0];
                        int j2 = b.get(k)[1];
                        if (i1 != i2) {
                            return i1 - i2;
                        }
                        if (j1 != j2) {
                            return j1 - j2;
                        }
                    }
                    return 0;
                });
                List<List<Integer>> ans = new ArrayList<>();
                for (int[] e : shapes[0]) {
                    ans.add(Arrays.asList(e[0], e[1]));
                }
                return ans;
            }

            private void dfs(int i, int j, List<Integer> shape) {
                // 1. 样例 1 中，观察本行执行后 shape 的变化（节选）  [0] → [0,1] → [0,1,5] → [14]。
                shape.add(i * n + j);
                grid[i][j] = 0;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k];
                    int y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                        dfs(x, y, shape);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(711, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":711,\"name\":\"numDistinctIslands2\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]],\"expected\":1},{\"inputs\":[[[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]],\"expected\":1}]}";
}
