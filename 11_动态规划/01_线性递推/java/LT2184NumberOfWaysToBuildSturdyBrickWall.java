package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 2184 · 建造坚实的砖墙的方法数 / Number of Ways to Build Sturdy Brick Wall · Medium
 * 配套笔记  ../LT_2184_动态规划_建造坚实的砖墙的方法数.md
 * 手算样例 1（参数列表 → 参考结果）  [2,3,[1,2]] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1924
 * https://leetcode.cn/problems/number-of-ways-to-build-sturdy-brick-wall/
 * DFS + 动态规划、动态规划、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2184.Number%20of%20Ways%20to%20Build%20Sturdy%20Brick%20Wall/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2184.%20Number%20of%20Ways%20to%20Build%20Sturdy%20Brick%20Wall
 */
public class LT2184NumberOfWaysToBuildSturdyBrickWall {
    public int buildWall(int height, int width, int[] bricks) {
        return new Method1.Solution().buildWall(height, width, bricks);
    }

    public int buildWallV2(int height, int width, int[] bricks) {
        return new Method2.Solution().buildWall(height, width, bricks);
    }

    /**
     * 解法 1 · DFS + 动态规划
     * 墙的每一层是若干砖块拼满宽度，且相邻两层的竖缝不能对齐。层高与砖种有限，先列出一层的所有切分，再决定层与层之间的相容关系。 DFS 枚举砖长组成和为 $width$ 的序列；两个序列若除两端外存在相同前缀和则不相容。层间转移是在相容排列上的路径计数，可用 DP： $dp[i][j]$ 表示第 $i$ 层用排列 $j$ 的方案数。 首层每种排列为 $1$，向上累加邻居，最后一层求和取模。
     * 行宽 w、行高 h、合法行 S 种。枚举行后检查相邻行兼容关系 O(S²·w)，DP O(hS²)，空间 O(S²+hS)，另计生成行的搜索成本。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2184.Number%20of%20Ways%20to%20Build%20Sturdy%20Brick%20Wall/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> res = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private static final int MOD = (int) 1e9 + 7;
            private int width;
            private int[] bricks;

            public int buildWall(int height, int width, int[] bricks) {
                this.width = width;
                this.bricks = bricks;
                dfs(0);
                int n = res.size();
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    if (check(res.get(i), res.get(i))) {
                        g[i].add(i);
                    }
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (check(res.get(i), res.get(j))) {
                            g[i].add(j);
                            g[j].add(i);
                        }
                    }
                }
                int[][] dp = new int[height][n];
                for (int j = 0; j < n; ++j) {
                    dp[0][j] = 1;
                }
                for (int i = 1; i < height; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k : g[j]) {
                            dp[i][j] = (dp[i][j] + dp[i - 1][k]) % MOD;
                        }
                    }
                }
                int ans = 0;
                for (int j = 0; j < n; ++j) {
                    ans = (ans + dp[height - 1][j]) % MOD;
                }
                return ans;
            }

            private boolean check(List<Integer> a, List<Integer> b) {
                int s1 = a.get(0);
                int s2 = b.get(0);
                int i = 1, j = 1;
                while (i < a.size() && j < b.size()) {
                    if (s1 == s2) {
                        return false;
                    }
                    if (s1 < s2) {
                        s1 += a.get(i++);
                    } else {
                        s2 += b.get(j++);
                    }
                }
                return true;
            }

            private void dfs(int v) {
                if (v > width) {
                    return;
                }
                if (v == width) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[1,1,1]] → [[1,1,1],[1,2]] → [[1,1,1],[1,2],[2,1]]。
                    res.add(new ArrayList<>(t));
                    return;
                }
                for (int x : bricks) {
                    t.add(x);
                    dfs(v + x);
                    t.remove(t.size() - 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 动态规划、位运算
     * 时间 O(n · height), 其中 n = ／rows／，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2184.%20Number%20of%20Ways%20to%20Build%20Sturdy%20Brick%20Wall
     */
    public static class Method2 {
        public static class Solution {
          public int buildWall(int height, int width, int[] bricks) {
            final int MOD = 1_000_000_007;
            // Stores the valid rows in bitmask.
            List<Integer> rows = new ArrayList<>();
            buildRows(width, bricks, 0, rows);

            final int n = rows.size();
            // dp[i] := the number of ways to build `h` height walls With rows[i] in the bottom
            long[] dp = new long[n];
            // graph[i] := the valid neighbors of rows[i]
            List<Integer>[] graph = new List[n];

            Arrays.fill(dp, 1);
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int i = 0; i < n; ++i)
              for (int j = 0; j < n; ++j)
                if ((rows.get(i) & rows.get(j)) == 0)
                  graph[i].add(j);

            for (int h = 2; h <= height; ++h) {
              long[] newDp = new long[n];
              for (int i = 0; i < n; ++i)
                for (final int v : graph[i]) {
                  newDp[i] += dp[v];
                  newDp[i] %= MOD;
                }
              dp = newDp;
            }

            return (int) (Arrays.stream(dp).sum() % MOD);
          }

          private void buildRows(int width, int[] bricks, int path, List<Integer> rows) {
            for (final int brick : bricks)
              if (brick == width)
                rows.add(path);
              else if (brick < width) {
                final int newWidth = width - brick;
                buildRows(newWidth, bricks, path | 1 << newWidth, rows);
              }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2184, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2184,\"name\":\"buildWall\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,3,[1,2]],\"expected\":2},{\"inputs\":[1,1,[5]],\"expected\":0}]}";
}
