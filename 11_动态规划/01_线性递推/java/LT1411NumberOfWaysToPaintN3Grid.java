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
 * LeetCode 1411 · 给 N x 3 网格图涂色的方案数 / Number of Ways to Paint N × 3 Grid · Hard
 * 配套笔记  ../LT_1411_动态规划_给_N_x_3_网格图涂色的方案数.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → 12
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1270
 * https://leetcode.cn/problems/number-of-ways-to-paint-n-3-grid/
 * 递推、状态压缩 + 动态规划、记忆化搜索（轮廓线 DP）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/184/d/1411.md
 */
public class LT1411NumberOfWaysToPaintN3Grid {
    public int numOfWays(int n) {
        return new Method1.Solution().numOfWays(n);
    }

    public int numOfWaysV2(int n) {
        return new Method2.Solution().numOfWays(n);
    }

    public int numOfWaysV3(int n) {
        return new Method3.Solution().numOfWays(n);
    }

    /**
     * 解法 1 · 递推
     * 每格 $3$ 色且相邻不同色， $n≤ 5000$，直接给整张网格染色是 $3^{3n}$ 量级。一行仅三格，合法染色可按对称性分成两类： $010$ 型（两色）与 $012$ 型（三色）。 统计两类各自能转移到下一行的方案数，得到 $g_0=3f_0+2f_1$、 $g_1=2f_0+2f_1$。第一行两类各 $6$ 种，递推 $n-1$ 步后求和即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是网格的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numOfWays(int n) {
                int mod = (int) 1e9 + 7;
                long f0 = 6, f1 = 6;
                for (int i = 0; i < n - 1; ++i) {
                    long g0 = (3 * f0 + 2 * f1) % mod;
                    long g1 = (2 * f0 + 2 * f1) % mod;
                    f0 = g0;
                    f1 = g1;
                }
                return (int) (f0 + f1) % mod;
            }
        }
    }

    /**
     * 解法 2 · 状态压缩 + 动态规划
     * 方法一依赖人工分类转移系数。列数固定为 $3$，一行至多 $3^3=27$ 种涂色，可把合法行状态显式枚举，再预处理行间是否相邻合法。 $f[i][j]$ 表示第 $i$ 行状态为 $j$ 的方案数，由上一行所有相容状态累加。滚动数组后空间只保留一层，实现不必推导封闭系数。
     * 时间复杂度 O((m + n) 3^{2m})，空间复杂度 O(3^m)。其中 n 和 m 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numOfWays(int n) {
                final int mod = (int) 1e9 + 7;
                int m = 27;
                Set<Integer> valid = new HashSet<>();
                int[] f = new int[m];
                for (int i = 0; i < m; ++i) {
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
                    int[] g = new int[m];
                    for (int i : valid) {
                        for (int j : d.getOrDefault(i, List.of())) {
                            g[j] = (g[j] + f[i]) % mod;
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
                for (int i = 0; i < 3; ++i) {
                    if (x % 3 == last) {
                        return false;
                    }
                    // 2. 样例 1 中，观察本行执行后 last 的变化（节选）  0 → 1 → 0 → 2。
                    last = x % 3;
                    x /= 3;
                }
                return true;
            }

            private boolean f2(int x, int y) {
                for (int i = 0; i < 3; ++i) {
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
     * 解法 3 · 记忆化搜索（轮廓线 DP）
     * 以 dfs(n, 0, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 考虑暴力搜索，枚举每个格子涂哪种颜色。 从下往上涂色（这样可以在多组测试数据间复用记忆化的结果），我们需要知道： - 当前在给哪个格子涂色？用 $(i,j)$ 表示，即 $i$ 行 $j$ 列。 - $i+1$ 行具体怎么涂色？用 $preRow$ 表示。$(i,j)$ 的颜色不能等于 $(i+1,j)$ 的颜色。 - $i$ 行具体怎么涂色？用 $curRow$ 表示。$(i,j)$ 的颜色不能等于 $(i,j-1)$ 的颜色。 三种颜色分别用 $0,1,2$ 表示，存储一个格子的颜色信息需要 $2$ 个比特位，一行的颜色就需要 $2· 3 = 6$ 个比特位。 注意取模。为什么可以在中途取模？原理见 模运算的世界：当加减乘除遇上取模。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/184/d/1411.md
     */
    public static class Method3 {
        public static class Solution {
        	private static final int MOD = 1_000_000_007;

        	// 全局 memo，记忆化的内容可以在不同测试数据间共享
        	private static Map<Integer, Integer> memo = new HashMap<>();

        	public int numOfWays(int n) {
        		return dfs(n, 0, 0, 0);
        	}

            // (i, j)：当前位置 
            // preRow：上一行（i+1 行）的颜色
            // curRow：当前这一行已填入的颜色
        	private int dfs(int i, int j, int preRow, int curRow) {
        		if (i == 0) { // 所有格子都已涂色
        			return 1; // 找到一个合法方案
        		}

        		if (j == 3) { // i 行已涂色
        		    // 开始对 i-1 行涂色，curRow 变成 preRow
        			return dfs(i - 1, 0, curRow, 0);
        		}

                // 参数压缩到一个 int 中
        		int key = (i << 14) | (j << 12) | (preRow << 6) | curRow;
        		if (memo.containsKey(key)) { // 之前计算过
        			return memo.get(key);
        		}

        		int res = 0;
        		for (int color = 0; color < 3; color++) { // 枚举 (i, j) 的颜色 color
        			if (preRow > 0 && color == (preRow >> (j * 2) & 3) || // 不能和下面相邻格子 (i+1, j) 颜色相同
        				j > 0 && color == (curRow >> ((j - 1) * 2) & 3)) { // 不能和左侧相邻格子 (i, j-1) 颜色相同
        				continue;
        			}
        			res = (res + dfs(i, j + 1, preRow, curRow | (color << (j * 2)))) % MOD;
        		}

        		memo.put(key, res); // 记忆化
        		return res;
        	}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1411, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1411,\"name\":\"numOfWays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":12},{\"inputs\":[2],\"expected\":54},{\"inputs\":[3],\"expected\":246},{\"inputs\":[7],\"expected\":106494},{\"inputs\":[5000],\"expected\":30228214}]}";
}
