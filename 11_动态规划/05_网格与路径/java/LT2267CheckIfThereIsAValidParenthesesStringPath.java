package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;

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
 * LeetCode 2267 · 检查是否有合法括号字符串路径 /  Check if There Is a Valid Parentheses String Path · Hard
 * 配套笔记  ../LT_2267_动态规划_检查是否有合法括号字符串路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[["(","(","("],[")","(",")"],["(","(",")"],["(","(",")"]]] → true
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1602
 * https://leetcode.cn/problems/check-if-there-is-a-valid-parentheses-string-path/
 * DFS + 剪枝、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2267.Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2267.%20Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path
 */
public class LT2267CheckIfThereIsAValidParenthesesStringPath {
    public boolean hasValidPath(char[][] grid) {
        return new Method1.Solution().hasValidPath(grid);
    }

    public boolean hasValidPathV2(char[][] grid) {
        return new Method2.Solution().hasValidPath(grid);
    }

    /**
     * 解法 1 · DFS + 剪枝
     * 以 dfs(0, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 只向右或向下走，路径括号序列必须合法。 $m,n ≤ 100$，路径长度固定为 $m+n-1$。长度为奇数、起点是右括号或终点是左括号时必不合法。其余情况若搜索全部路径则指数过多，但合法前缀的平衡 $k$ 有上界：后面剩下的格子数必须还能把 $k$ 降到 $0$。 记忆化 $dfs(i,j,k)$：先按当前格更新 $k$，若 $k<0$ 或 $k$ 大于剩余步数则剪枝；终点要求 $k=0$。状态数 $O(mn(m+n))$。
     * 时间复杂度 O(mn(m + n))，空间复杂度 O(mn(m + n))。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2267.Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m, n;
            private char[][] grid;
            private boolean[][][] vis;

            public boolean hasValidPath(char[][] grid) {
                m = grid.length;
                n = grid[0].length;
                if ((m + n - 1) % 2 == 1 || grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
                    return false;
                }
                this.grid = grid;
                vis = new boolean[m][n][m + n];
                return dfs(0, 0, 0);
            }

            private boolean dfs(int i, int j, int k) {
                if (vis[i][j][k]) {
                    return false;
                }
                vis[i][j][k] = true;
                k += grid[i][j] == '(' ? 1 : -1;
                if (k < 0 || k > m - i + n - j) {
                    return false;
                }
                if (i == m - 1 && j == n - 1) {
                    return k == 0;
                }
                final int[] dirs = {1, 0, 1};
                for (int d = 0; d < 2; ++d) {
                    int x = i + dirs[d], y = j + dirs[d + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && dfs(x, y, k)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 时间 O(mn(m + n))，空间 O(mn(m + n))
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2267.%20Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path
     */
    public static class Method2 {
        public static class Solution {
          public boolean hasValidPath(char[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            Boolean[][][] mem = new Boolean[m][n][m + n];
            return hasValidPath(grid, 0, 0, 0, mem);
          }

          // Returns true if there's a path from grid[i][j] to grid[m - 1][n - 1], where
          // the number of '(' - the number of ')' == k.
          private boolean hasValidPath(char[][] grid, int i, int j, int k, Boolean[][][] mem) {
            if (i == grid.length || j == grid[0].length)
              return false;
            k += grid[i][j] == '(' ? 1 : -1;
            if (k < 0)
              return false;
            if (i == grid.length - 1 && j == grid[0].length - 1)
              return k == 0;
            if (mem[i][j][k] != null)
              // 需要交出的状态是 mem[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[i][j][k];
            return mem[i][j][k] = hasValidPath(grid, i + 1, j, k, mem) | //
                                  hasValidPath(grid, i, j + 1, k, mem);
          }
        }
    }


    /**
     * 解法 3 · 动态规划、递归
     * 以 dfs(0, 0, 0, 0, dp) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2267_check_if_there_is_a_valid_parentheses_string_path/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private char[][] grid;
            private int m;
            private int n;
            private static final char LFTPAR = '(';
            private static final char RGTPAR = ')';

            public boolean hasValidPath(char[][] grid) {
                this.grid = grid;
                this.m = grid.length;
                this.n = grid[0].length;
                Boolean[][][] dp = new Boolean[m][n][m + n + 1];
                if (grid[0][0] == RGTPAR) {
                    return false;
                }
                if ((m + n) % 2 == 0) {
                    return false;
                }
                return dfs(0, 0, 0, 0, dp);
            }

            private boolean dfs(int u, int v, int open, int close, Boolean[][][] dp) {
                if (grid[u][v] == LFTPAR) {
                    // 样例 1 中，观察本行执行后 open 的变化（节选）  1 → 2 → 3 → 4。
                    open++;
                } else {
                    close++;
                }
                if (u == m - 1 && v == n - 1) {
                    return open == close;
                }
                if (open < close) {
                    return false;
                }
                if (dp[u][v][open - close] != null) {
                    return dp[u][v][open - close];
                }
                if (u == m - 1) {
                    boolean result = dfs(u, v + 1, open, close, dp);
                    dp[u][v][open - close] = result;
                    return result;
                }
                if (v == n - 1) {
                    return dfs(u + 1, v, open, close, dp);
                }
                boolean rslt;
                if (grid[u][v] == LFTPAR) {
                    rslt = dfs(u + 1, v, open, close, dp) || dfs(u, v + 1, open, close, dp);
                } else {
                    rslt = dfs(u, v + 1, open, close, dp) || dfs(u + 1, v, open, close, dp);
                }
                dp[u][v][open - close] = rslt;
                return rslt;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2267, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2267,\"name\":\"hasValidPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"(\",\"(\",\"(\"],[\")\",\"(\",\")\"],[\"(\",\"(\",\")\"],[\"(\",\"(\",\")\"]]],\"expected\":true},{\"inputs\":[[[\")\",\")\"],[\"(\",\"(\"]]],\"expected\":false}]}";
}
