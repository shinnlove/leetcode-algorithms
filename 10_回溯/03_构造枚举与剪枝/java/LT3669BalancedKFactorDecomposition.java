package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 3669 · K 因数分解 / Balanced K-Factor Decomposition · Medium
 * 配套笔记  ../LT_3669_回溯_K_因数分解.md
 * 手算样例 1（参数列表 → 参考结果）  [100,2] → [10,10]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1937
 * https://leetcode.cn/problems/balanced-k-factor-decomposition/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3669.Balanced%20K-Factor%20Decomposition/README.md
 */
public class LT3669BalancedKFactorDecomposition {
    public int[] minDifference(int n, int k) {
        return new Method1.Solution().minDifference(n, k);
    }

    /**
     * 解法 1 · DFS
     * 把 $n$ 拆成 $k$ 个正因数之积，使最大数与最小数之差最小。 $k≤ 5$、 $n≤ 10^5$，可预处理每个数的因数表后搜索。 $dfs(i,x,mi,mx)$ 表示还要选 $i$ 个数、当前剩余为 $x$。枚举 $x$ 的因数 $y$ 写入路径，递归 $x/y$。 当 $i=0$ 时用最后的 $x$ 更新极差。记录极差最小的一条路径。因数预筛使每个剩余值的分支为 $O(\sigma(x))$。
     * 设 D 为正约数个数、K 为拆分份数。枚举约数并回溯，保守 O(√n+K·D^K) 时间，因数表与搜索路径 O(D+K)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3669.Balanced%20K-Factor%20Decomposition/README.md
     */
    public static class Method1 {
        public static class Solution {
            static final int MX = 100_001;
            static List<Integer>[] g = new ArrayList[MX];

            static {
                for (int i = 0; i < MX; i++) {
                    g[i] = new ArrayList<>();
                }
                for (int i = 1; i < MX; i++) {
                    for (int j = i; j < MX; j += i) {
                        g[j].add(i);
                    }
                }
            }

            private int cur;
            private int[] ans;
            private int[] path;

            public int[] minDifference(int n, int k) {
                cur = Integer.MAX_VALUE;
                ans = null;
                path = new int[k];
                dfs(k - 1, n, Integer.MAX_VALUE, 0);
                return ans;
            }

            private void dfs(int i, int x, int mi, int mx) {
                if (i == 0) {
                    int d = Math.max(mx, x) - Math.min(mi, x);
                    // 1. 边界自测  令 d 恰好等于 cur，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d < cur) {
                        cur = d;
                        path[i] = x;
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [100,1] → [50,2] → [25,4] → [20,5]。
                        ans = path.clone();
                    }
                    return;
                }
                for (int y : g[x]) {
                    path[i] = y;
                    dfs(i - 1, x / y, Math.min(mi, y), Math.max(mx, y));
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3669, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3669,\"name\":\"minDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[100,2],\"expected\":[10,10]},{\"inputs\":[44,3],\"expected\":[2,2,11]}]}";
}
