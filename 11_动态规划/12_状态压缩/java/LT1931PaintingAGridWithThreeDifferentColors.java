package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;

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
 * LeetCode 1931 · 用三种不同颜色为网格涂色 / Painting a Grid With Three Different Colors · Hard
 * 配套笔记  ../LT_1931_动态规划_用三种不同颜色为网格涂色.md
 * 手算样例 1（参数列表 → 参考结果）  [1,1] → 3
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #922
 * https://leetcode.cn/problems/painting-a-grid-with-three-different-colors/
 * 状态压缩 + 动态规划、记忆化、动态规划、位运算、记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1931.Painting%20a%20Grid%20With%20Three%20Different%20Colors/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1931.%20Painting%20a%20Grid%20With%20Three%20Different%20Colors
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/249/c/1931.md
 */
public class LT1931PaintingAGridWithThreeDifferentColors {
    public int colorTheGrid(int m, int n) {
        return new Method1.Solution().colorTheGrid(m, n);
    }

    public int colorTheGridV2(int m, int n) {
        return new Method2.Solution().colorTheGrid(m, n);
    }

    public int colorTheGridV3(int m, int n) {
        return new Method3.Solution().colorTheGrid(m, n);
    }

    /**
     * 解法 1 · 状态压缩 + 动态规划
     * 相邻格颜色必须不同。逐格涂色状态过多； $m≤ 5$、 $n≤ 1000$，一列只有 $3^m$ 种涂法，其中合法者更少。 先筛出列内相邻不同的掩码，再预处理两列对应位均不同的转移表。 $f[j]$ 表示上一列状态为 $j$ 的方案数，按列滚动相加。 首列只计合法掩码，其后 $n-1$ 轮转移，答案对所有状态求和并取模。 我们注意到，网格的行数不超过 $5$，那么一列中最多有 $3^5=243$ 种不同的颜色方案。 因此，我们定义 $f[i][j]$ 表示前 $i$ 列中，第 $i$ 列的涂色状态为 $j$ 的方案数。状态 $f[i][j]$ 由 $f[i - 1][k]$ 转移而来，其中 $k$ 是第 $i - 1$ 列的涂色状态，且 $k$ 和 $j$ 满足不同颜色相邻的要求。
     * 时间复杂度 O((m + n) 3^{2m})，空间复杂度 O(3^m)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1931.Painting%20a%20Grid%20With%20Three%20Different%20Colors/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;

            public int colorTheGrid(int m, int n) {
                // 相邻格颜色必须不同。逐格涂色状态过多； m\le 5、 n\le 1000，一列只有 3^m 种涂法，其中合法者更少。 先筛出列内相邻不同的掩码，再预处理两列对应位均不同的转移表。 f[j] 表示上一列状态为 j 的方案数，按列滚动相加。 首列只计合法掩码，其后 n-1 轮转移，答案对所有状态求和并取模。
                this.m = m;
                final int mod = (int) 1e9 + 7;
                int mx = (int) Math.pow(3, m);
                Set<Integer> valid = new HashSet<>();
                int[] f = new int[mx];
                for (int i = 0; i < mx; ++i) {
                    if (f1(i)) {
                        valid.add(i);
                        f[i] = 1;
                    }
                }
                Map<Integer, List<Integer>> d = new HashMap<>();
                for (int i : valid) {
                    for (int j : valid) {
                        if (f2(i, j)) {
                            // 1. 只有第一次遇到键 i 才创建并写入 d，后续操作都复用同一份值。
                            d.computeIfAbsent(i, k -> new ArrayList<>()).add(j);
                        }
                    }
                }
                for (int k = 1; k < n; ++k) {
                    int[] g = new int[mx];
                    for (int i : valid) {
                        for (int j : d.getOrDefault(i, Arrays.asList())) {
                            g[i] = (g[i] + f[j]) % mod;
                        }
                    }
                    f = g;
                }
                int ans = 0;
                for (int x : f) {
                    ans = (ans + x) % mod;
                }
                return ans;
            }

            private boolean f1(int x) {
                int last = -1;
                for (int i = 0; i < m; ++i) {
                    if (x % 3 == last) {
                        return false;
                    }
                    // 2. 样例 1 中，观察本行执行后 last 的变化（节选）  0 → 1 → 2。
                    last = x % 3;
                    x /= 3;
                }
                return true;
            }

            private boolean f2(int x, int y) {
                for (int i = 0; i < m; ++i) {
                    if (x % 3 == y % 3) {
                        return false;
                    }
                    x /= 3;
                    y /= 3;
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、位运算
     * 时间 O(n · 3^m · 2^m)，空间 O(n · 4^m + 4^m · 2^m)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1931.%20Painting%20a%20Grid%20With%20Three%20Different%20Colors
     */
    public static class Method2 {
        public static class Solution {
          public int colorTheGrid(int m, int n) {
            this.m = m;
            this.n = n;
            return dp(0, 0, 0, 0);
          }

          private static final int MOD = 1_000_000_007;
          private int m;
          private int n;
          private int[][] mem = new int[1000][1024];

          // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
          private int dp(int r, int c, int prevColMask, int currColMask) {
            if (c == n)
              return 1;
            if (mem[c][prevColMask] != 0)
              // 2. 需要交出的状态是 mem[c][prevColMask]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[c][prevColMask];
            if (r == m)
              return dp(0, c + 1, currColMask, 0);

            int ans = 0;

            // 1 := red, 2 := green, 3 := blue
            for (int color = 1; color <= 3; ++color) {
              if (getColor(prevColMask, r) == color)
                continue;
              if (r > 0 && getColor(currColMask, r - 1) == color)
                continue;
              // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
              ans += dp(r + 1, c, prevColMask, setColor(currColMask, r, color));
              ans %= MOD;
            }

            if (r == 0)
              mem[c][prevColMask] = ans;

            return ans;
          }

          // e.g. __ __ __ __ __
          //      01 10 11 11 11
          //      R  G  B  B  B
          // getColor(0110111111, 3) -> G
          private int getColor(int mask, int r) {
            return mask >> r * 2 & 3;
          }

          private int setColor(int mask, int r, int color) {
            return mask | color << r * 2;
          }
        }
    }

    /**
     * 解法 3 · 记忆化搜索
     * 如果只有红绿两种颜色，可以把这两种颜色分别用 $0$ 和 $1$ 表示，用一个长为 $m$ 的二进制数表示一列的颜色。 例如 $m=5$，二进制数 $01010_{(2)}$ 表示红绿红绿红。 本题有红绿蓝三种颜色，可以分别用 $0,1,2$ 表示，用一个长为 $m$ 的三进制数表示一列的颜色。 例如 $m=5$，三进制数 $01202_{(3)}$ 表示红绿蓝红蓝。 首先预处理所有合法的（没有相邻相同颜色的）三进制数，记在数组 $valid$ 中。 然后对于每个 $valid[i]$，预处理它的下一列颜色，要求左右相邻颜色不同。把 $valid$ 的下标记在数组 $nxt[i]$ 中。 预处理这些数据之后，就可以 DP 了。 对于 $m× n$ 的网格，如果最后一列填的是三进制数 $valid[j]$，那么问题为：对于 $m× (n-1)$ 的网格，最后一列填的是三进制数 $valid[j]$ 的情况下的涂色方案数。
     * 设合法单列状态数 S≤3·2^(m−1)。预计算相容性 O(mS²)，对 n 列转移 O(nS²)，兼容表和记忆化空间 O(S²+nS)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/249/c/1931.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;

            public int colorTheGrid(int m, int n) {
                int[] pow3 = new int[m];
                pow3[0] = 1;
                for (int i = 1; i < m; i++) {
                    pow3[i] = pow3[i - 1] * 3;
                }

                List<Integer> valid = new ArrayList<>();
                next:
                for (int color = 0; color < pow3[m - 1] * 3; color++) {
                    for (int i = 1; i < m; i++) {
                        if (color / pow3[i] % 3 == color / pow3[i - 1] % 3) { // 相邻颜色相同
                            continue next;
                        }
                    }
                    // 1. 样例 1 中，观察本行执行后 valid 的变化（节选）  [0] → [0,1] → [0,1,2]。
                    valid.add(color);
                }

                int nv = valid.size();
                List<Integer>[] nxt = new ArrayList[nv];
                Arrays.setAll(nxt, i -> new ArrayList<>());
                for (int i = 0; i < nv; i++) {
                    next2:
                    for (int j = 0; j < nv; j++) {
                        for (int p3 : pow3)
                            if (valid.get(i) / p3 % 3 == valid.get(j) / p3 % 3) { // 相邻颜色相同
                                continue next2;
                            }
                        nxt[i].add(j);
                    }
                }

                int[][] memo = new int[n][nv];
                for (int[] row : memo) {
                    Arrays.fill(row, -1);
                }

                long ans = 0;
                for (int j = 0; j < nv; j++) {
                    ans += dfs(n - 1, j, nxt, memo);
                }
                return (int) (ans % MOD);
            }

            private int dfs(int i, int j, List<Integer>[] nxt, int[][] memo) {
                if (i == 0) {
                    return 1; // 找到了一个合法涂色方案
                }
                if (memo[i][j] != -1) { // 之前计算过
                    // 2. 需要交出的状态是 memo[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][j];
                }
                long res = 0;
                for (int k : nxt[j]) {
                    res += dfs(i - 1, k, nxt, memo);
                }
                return memo[i][j] = (int) (res % MOD); // 记忆化
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1931, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1931,\"name\":\"colorTheGrid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,1],\"expected\":3},{\"inputs\":[1,2],\"expected\":6},{\"inputs\":[5,5],\"expected\":580986}]}";
}
