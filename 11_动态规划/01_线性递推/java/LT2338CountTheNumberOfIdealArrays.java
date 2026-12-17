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
 * LeetCode 2338 · 统计理想数组的数目 / Count the Number of Ideal Arrays · Hard
 * 配套笔记  ../LT_2338_动态规划_统计理想数组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [2,5] → 10
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1871
 * https://leetcode.cn/problems/count-the-number-of-ideal-arrays/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2338.Count%20the%20Number%20of%20Ideal%20Arrays/README.md
 */
public class LT2338CountTheNumberOfIdealArrays {
    public int idealArrays(int n, int maxValue) {
        return new Method1.Solution().idealArrays(n, maxValue);
    }

    /**
     * 解法 1 · 动态规划
     * 理想数组要求后项是前项的整数倍。 $n$ 与 $maxValue$ 均可达 $10^4$，不能枚举数组。一条严格倍增链的长度不超过 $log maxValue$。 先统计以 $i$ 结尾、含 $j$ 个不同值的链数 $f[i][j]$，再把长度为 $j$ 的链用隔板法扩成 $n$ 位，乘组合数 $c_{n-1}^{j-1}$。组合数按行递推，链长上限取 $16$。
     * 时间复杂度 O(m log^2 m)，空间复杂度 O(m log m)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2338.Count%20the%20Number%20of%20Ideal%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int idealArrays(int n, int maxValue) {
                final int mod = (int) 1e9 + 7;
                int[][] c = new int[n][16];
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j <= i && j < 16; ++j) {
                        c[i][j] = j == 0 ? 1 : (c[i - 1][j] + c[i - 1][j - 1]) % mod;
                    }
                }
                long[][] f = new long[maxValue + 1][16];
                for (int i = 1; i <= maxValue; ++i) {
                    f[i][1] = 1;
                }
                for (int j = 1; j < 15; ++j) {
                    for (int i = 1; i <= maxValue; ++i) {
                        int k = 2;
                        for (; k * i <= maxValue; ++k) {
                            f[k * i][j + 1] = (f[k * i][j + 1] + f[i][j]) % mod;
                        }
                    }
                }
                long ans = 0;
                for (int i = 1; i <= maxValue; ++i) {
                    for (int j = 1; j < 16; ++j) {
                        ans = (ans + f[i][j] * c[n - 1][j - 1]) % mod;
                    }
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 预处理阶乘及其逆元（适用于更大的数据范围）
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/301/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private static final int MAX_N = 10_000;
            private static final int MAX_E = 13;

            private static final List<Integer>[] EXP = new ArrayList[MAX_N + 1];
            private static final int[][] C = new int[MAX_N + MAX_E][MAX_E + 1];

            private static boolean done = false;

            private void init() {
                // 这样写比 static block 更快
                if (done) {
                    return;
                }
                done = true;

                // EXP[x] 为 x 分解质因数后，每个质因数的指数
                for (int x = 1; x < EXP.length; x++) {
                    EXP[x] = new ArrayList<>();
                    int t = x;
                    for (int i = 2; i * i <= t; i++) {
                        int e = 0;
                        for (; t % i == 0; t /= i) {
                            // 1. 样例 1 中，观察本行执行后 e 的变化（节选）  1 → 2 → 1 → 1。
                            e++;
                        }
                        if (e > 0) {
                            EXP[x].add(e);
                        }
                    }
                    if (t > 1) {
                        EXP[x].add(1);
                    }
                }

                // 预处理组合数
                for (int i = 0; i < MAX_N + MAX_E; i++) {
                    C[i][0] = 1;
                    for (int j = 1; j <= Math.min(i, MAX_E); j++) {
                        C[i][j] = (C[i - 1][j] + C[i - 1][j - 1]) % MOD;
                    }
                }
            }

            public int idealArrays(int n, int maxValue) {
                init();
                long ans = 0;
                for (int x = 1; x <= maxValue; x++) {
                    long mul = 1;
                    for (int e : EXP[x]) {
                        mul = mul * C[n + e - 1][e] % MOD;
                    }
                    // 2. 本轮对 ans 的贡献是 mul。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += mul;
                }
                return (int) (ans % MOD);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2338, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2338,\"name\":\"idealArrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,5],\"expected\":10},{\"inputs\":[5,3],\"expected\":11}]}";
}
