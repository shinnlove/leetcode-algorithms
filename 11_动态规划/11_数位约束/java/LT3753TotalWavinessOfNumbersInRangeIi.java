package com.shinnlove.springall.algorithm.leetcode.dp_11.digits;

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
 * LeetCode 3753 · 范围内总波动值 II / Total Waviness of Numbers in Range II · Hard
 * 配套笔记  ../LT_3753_动态规划_范围内总波动值_II.md
 * 手算样例 1（参数列表 → 参考结果）  [120,130] → 3
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #1700
 * https://leetcode.cn/problems/total-waviness-of-numbers-in-range-ii/
 * 数位 DP
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
 */
public class LT3753TotalWavinessOfNumbersInRangeIi {
    public long totalWaviness(long num1, long num2) {
        return new Method1.Solution().totalWaviness(num1, num2);
    }

    /**
     * 解法 1 · 数位 DP
     * 以 dfs(0, 10, 10, 0, true) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 上界到 $10^{15}$，不能再逐个数模拟。区间和化为 $calc(num2)-calc(num1-1)$。从高位填数时，峰谷只取决于已经写下的前两位，状态记录位置、前两位、是否已开始、是否贴上界，同时累加个数与波动值。
     * 时间复杂度 O(log x)，空间复杂度 O(log x)。其中 x 为上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private char[] cs;
            private long[][][][] cnt;
            private long[][][][] wav;

            public long totalWaviness(long num1, long num2) {
                return calc(num2) - calc(num1 - 1);
            }

            private long calc(long x) {
                if (x < 0) {
                    return 0;
                }
                // 样例 1 中，观察本行执行后 cs 的变化（节选）  [1,3,0] → [1,1,9]。
                cs = Long.toString(x).toCharArray();
                int n = cs.length;
                cnt = new long[n][11][11][2];
                wav = new long[n][11][11][2];
                for (int i = 0; i < n; ++i) {
                    for (int a = 0; a < 11; ++a) {
                        for (int b = 0; b < 11; ++b) {
                            Arrays.fill(cnt[i][a][b], -1);
                            Arrays.fill(wav[i][a][b], -1);
                        }
                    }
                }
                return dfs(0, 10, 10, 0, true)[1];
            }

            private long[] dfs(int pos, int prev2, int prev1, int started, boolean limit) {
                if (pos == cs.length) {
                    return new long[] {started, 0};
                }
                if (!limit && cnt[pos][prev2][prev1][started] != -1) {
                    return new long[] {cnt[pos][prev2][prev1][started], wav[pos][prev2][prev1][started]};
                }
                int up = limit ? cs[pos] - '0' : 9;
                long c = 0, w = 0;
                for (int d = 0; d <= up; ++d) {
                    boolean nlimit = limit && d == up;
                    int ns, np2, np1, add = 0;
                    if (started == 0) {
                        if (d == 0) {
                            ns = 0;
                            np2 = 10;
                            np1 = 10;
                        } else {
                            ns = 1;
                            np2 = 10;
                            np1 = d;
                        }
                    } else {
                        ns = 1;
                        np2 = prev1;
                        np1 = d;
                        if (prev2 != 10 && ((prev1 > prev2 && prev1 > d) || (prev1 < prev2 && prev1 < d))) {
                            add = 1;
                        }
                    }
                    long[] t = dfs(pos + 1, np2, np1, ns, nlimit);
                    c += t[0];
                    w += t[1] + t[0] * add;
                }
                if (!limit) {
                    cnt[pos][prev2][prev1][started] = c;
                    wav[pos][prev2][prev1][started] = w;
                }
                return new long[] {c, w};
            }
        }
    }


    /**
     * 解法 2 · 滚动状态、记忆化、递归
     * 以 dfs(0, 1, 0, 10, 10) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3753_total_waviness_of_numbers_in_range_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static class Pair {
                long count;
                long sum;

                Pair(long count, long sum) {
                    this.count = count;
                    this.sum = sum;
                }
            }

            private char[] digits;
            private Pair[][][][][] memo;
            private boolean[][][][][] seen;

            public long totalWaviness(long num1, long num2) {
                return solve(num2) - solve(num1 - 1);
            }

            private long solve(long x) {
                if (x <= 0) {
                    return 0;
                }
                // 样例 1 中，观察本行执行后 digits 的变化（节选）  [1,3,0] → [1,1,9]。
                digits = Long.toString(x).toCharArray();
                int n = digits.length;
                memo = new Pair[n][2][2][11][11];
                seen = new boolean[n][2][2][11][11];
                return dfs(0, 1, 0, 10, 10).sum;
            }

            private Pair dfs(int pos, int tight, int started, int prev2, int prev1) {
                if (pos == digits.length) {
                    return new Pair(1, 0);
                }
                if (seen[pos][tight][started][prev2][prev1]) {
                    return memo[pos][tight][started][prev2][prev1];
                }
                seen[pos][tight][started][prev2][prev1] = true;
                int limit = tight == 1 ? digits[pos] - '0' : 9;
                long totalCount = 0;
                long totalSum = 0;
                for (int d = 0; d <= limit; d++) {
                    int nextTight = (tight == 1 && d == limit) ? 1 : 0;
                    if (started == 0 && d == 0) {
                        // still leading zeros, number not started
                        Pair nxt = dfs(pos + 1, nextTight, 0, 10, 10);
                        totalCount += nxt.count;
                        totalSum += nxt.sum;
                    } else if (started == 0) {
                        // first real digit
                        Pair nxt = dfs(pos + 1, nextTight, 1, 10, d);
                        totalCount += nxt.count;
                        totalSum += nxt.sum;
                    } else if (prev2 == 10) {
                        // second real digit
                        Pair nxt = dfs(pos + 1, nextTight, 1, prev1, d);
                        totalCount += nxt.count;
                        totalSum += nxt.sum;
                    } else {
                        // now prev1 is an interior candidate, decide if it is peak/valley
                        int add = 0;
                        if ((prev1 > prev2 && prev1 > d) || (prev1 < prev2 && prev1 < d)) {
                            add = 1;
                        }
                        Pair nxt = dfs(pos + 1, nextTight, 1, prev1, d);
                        totalCount += nxt.count;
                        totalSum += nxt.sum + add * nxt.count;
                    }
                }
                memo[pos][tight][started][prev2][prev1] = new Pair(totalCount, totalSum);
                return memo[pos][tight][started][prev2][prev1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3753, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3753,\"name\":\"totalWaviness\",\"systemdesign\":false,\"examples\":[{\"inputs\":[120,130],\"expected\":3},{\"inputs\":[198,202],\"expected\":3},{\"inputs\":[4848,4848],\"expected\":2}]}";
}
