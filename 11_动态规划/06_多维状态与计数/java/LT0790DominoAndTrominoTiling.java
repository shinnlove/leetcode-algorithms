package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 790 · 多米诺和托米诺平铺 / Domino and Tromino Tiling · Medium
 * 配套笔记  ../LT_0790_动态规划_多米诺和托米诺平铺.md
 * 铺砖需表示完整覆盖和缺角状态。
 * 手算样例 1（参数列表 → 参考结果）  [3] → 5
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #190
 * https://leetcode.cn/problems/domino-and-tromino-tiling/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0790.Domino%20and%20Tromino%20Tiling/README.md
 */
public class LT0790DominoAndTrominoTiling {
    public int numTilings(int n) {
        return new Method1.Solution().numTilings(n);
    }

    /**
     * 解法 1 · 动态规划
     * 铺满 $2× n$，可用多米诺与 L 型三格，方案对 $10^9+7$ 取模。 $n≤ 1000$，按列枚举形状会重复子问题。 一列有四种填充：全满、只上、只下、全空。转移到第 $i$ 列只依赖第 $i-1$ 列这四态，对应补上一块竖/横/L。 滚动四个变量， $f[0]$ 为铺满前 $i$ 列的方案。初值空板为 $1$。 我们首先要读懂题意，题目实际上是让我们求铺满 $2× n$ 的面板的方案数，其中面板上的每个正方形只能被一个瓷砖覆盖。 瓷砖的形状有两种，分别是 `2 x 1` 型 和 `L` 型，并且两种瓷砖都可以旋转。我们将旋转后的瓷砖分别记为 `1 x 2` 型 和 `L'` 型。 我们定义 $f[i][j]$ 表示平铺前 $2× i$ 的面板，其中 $j$ 表示最后一列的状态。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为面板的列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0790.Domino%20and%20Tromino%20Tiling/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numTilings(int n) {
                // 铺满 2\times n，可用多米诺与 L 型三格，方案对 10^9+7 取模。 n\le 1000，按列枚举形状会重复子问题。 一列有四种填充：全满、只上、只下、全空。转移到第 i 列只依赖第 i-1 列这四态，对应补上一块竖/横/L。 滚动四个变量， f[0] 为铺满前 i 列的方案。初值空板为 1。
                long[] f = {1, 0, 0, 0};
                int mod = (int) 1e9 + 7;
                for (int i = 1; i <= n; ++i) {
                    long[] g = new long[4];
                    g[0] = (f[0] + f[1] + f[2] + f[3]) % mod;
                    g[1] = (f[2] + f[3]) % mod;
                    g[2] = (f[1] + f[3]) % mod;
                    g[3] = f[0];
                    // 样例 1 中，观察本行执行后 f 的变化（节选）  [1,0,0,1] → [2,1,1,1] → [5,2,2,2]。
                    f = g;
                }
                return (int) f[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(790, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":790,\"name\":\"numTilings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":5},{\"inputs\":[1],\"expected\":1}]}";
}
