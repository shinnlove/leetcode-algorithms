package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 2843 · 统计对称整数的数目 /   Count Symmetric Integers · Easy
 * 配套笔记  ../LT_2843_数学与数论_统计对称整数的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [1,100] → 9
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1107
 * https://leetcode.cn/problems/count-symmetric-integers/
 * 枚举、上下界数位 DP
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2843.Count%20Symmetric%20Integers/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
 */
public class LT2843CountSymmetricIntegers {
    public int countSymmetricIntegers(int low, int high) {
        return new Method1.Solution().countSymmetricIntegers(low, high);
    }

    public int countSymmetricIntegersV2(int low, int high) {
        return new Method2.Solution().countSymmetricIntegers(low, high);
    }

    /**
     * 解法 1 · 枚举
     * $high≤ 10^4$，枚举区间内每个整数并判断位数为偶数且左右半段数字和相等即可。无需数位 DP。
     * 时间复杂度 O(n log m)，空间复杂度 O(log m)。其中 n 是 [low, high] 中整数的个数，而 m 是题目中给出的最大整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2843.Count%20Symmetric%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countSymmetricIntegers(int low, int high) {
                int ans = 0;
                for (int x = low; x <= high; ++x) {
                    // 1. 本轮对 ans 的贡献是 f(x)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += f(x);
                }
                return ans;
            }

            private int f(int x) {
                // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  "1" → "2" → "3" → "4"。
                String s = "" + x;
                int n = s.length();
                if (n % 2 == 1) {
                    return 0;
                }
                int a = 0, b = 0;
                for (int i = 0; i < n / 2; ++i) {
                    a += s.charAt(i) - '0';
                }
                for (int i = n / 2; i < n; ++i) {
                    b += s.charAt(i) - '0';
                }
                return a == b ? 1 : 0;
            }
        }
    }

    /**
     * 解法 2 · 上下界数位 DP
     * 以 dfs(0, -1, 0, true, true) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * - 时间复杂度：$O((high - low)log high)$。 - 空间复杂度：$O(log high)$。 如果 $high = 10^{18}$，方法一就超时了，怎么办？ 前置知识： 状态定义：$dfs(i, start, diff,limitLow,limitHigh)$ 表示构造第 $i$ 位及其之后数位的合法方案数，其余参数的含义为： - $start$ 表示从左往右第一个非零数字的下标。用于判断现在处于对称整数的左半还是右半。 - $diff$ 表示左半数字与右半数字之差。如果最终 $diff=0$，则说明我们成功构造出一个对称整数。 - $limitHigh$ 表示当前是否受到了 $high$ 的约束（我们要构造的数字不能超过 $high$）。若为真，则第 $i$ 位填入的数字至多为 $high[i]$，否则至多为 $9$，这个数记作 $hi$。
     * 时间复杂度：O(D^2n^3)，其中 D=10，n=O(log high)。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题 i 有 O(n) 个，start 有 O(n) 个，diff 有 O(Dn) 个，所以状态个数为 O(Dn^3)，单个状态的计算时间为 O(D)，所以总的时间复杂度为 O(D^2n^3)。 空间复杂度：O(Dn^3)。保存多少状态，就需要多少空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            private char[] lowS, highS;
            private int n, m, diffLh;
            private int[][][] memo;

            public int countSymmetricIntegers(int low, int high) {
                lowS = String.valueOf(low).toCharArray();
                highS = String.valueOf(high).toCharArray();
                n = highS.length;
                diffLh = n - lowS.length;

                // dfs 中的 start <= diffLh，左半元素和 <= floor(n/2) * 9
                memo = new int[n][diffLh + 1][n / 2 * 9 + 1];
                for (int[][] mat : memo) {
                    for (int[] row : mat) {
                        Arrays.fill(row, -1);
                    }
                }
                return dfs(0, -1, 0, true, true);
            }

            private int dfs(int i, int start, int diff, boolean limitLow, boolean limitHigh) {
                if (diff < 0) {
                    return 0;
                }
                if (i == n) {
                    return diff == 0 ? 1 : 0;
                }

                // start 当 isNum 用
                if (start != -1 && !limitLow && !limitHigh && memo[i][start][diff] != -1) {
                    return memo[i][start][diff];
                }

                // 样例 1 中，观察本行执行后 lo 的变化（节选）  0 → 0 → 1 → 0。
                int lo = limitLow && i >= diffLh ? lowS[i - diffLh] - '0' : 0;
                int hi = limitHigh ? highS[i] - '0' : 9;

                // 如果前面没有填数字，且剩余数位个数是奇数，那么当前数位不能填数字
                if (start < 0 && (n - i) % 2 > 0) {
                    // 如果必须填数字（lo > 0），不合法，返回 0
                    return lo > 0 ? 0 : dfs(i + 1, start, diff, true, false);
                }

                int res = 0;
                boolean isLeft = start < 0 || i < (start + n) / 2;
                for (int d = lo; d <= hi; d++) {
                    res += dfs(i + 1,
                               start < 0 && d > 0 ? i : start, // 记录第一个填数字的位置
                               diff + (isLeft ? d : -d), // 左半 +，右半 -
                               limitLow && d == lo,
                               limitHigh && d == hi);
                }

                if (start != -1 && !limitLow && !limitHigh) {
                    memo[i][start][diff] = res;
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 字符排序键实现
     * 枚举 $[low,high]$ 中的整数 $i$。 设 $i$ 的十进制字符串为 $s$。如果 $s$ 的长度为偶数，且 $s$ 左半字符 ASCII 值之和等于 $s$ 右半字符 ASCII 值之和，那么 $i$ 是一个对称整数，答案加一。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int countSymmetricIntegers(int low, int high) {
                int ans = 0;
                for (int i = low; i <= high; i++) {
                    char[] s = Integer.toString(i).toCharArray();
                    int n = s.length;
                    if (n % 2 > 0) {
                        continue;
                    }
                    int diff = 0;
                    for (int j = 0; j < n / 2; j++) {
                        diff += s[j];
                    }
                    for (int j = n / 2; j < n; j++) {
                        // 样例 1 中，观察本行执行后 diff 的变化（节选）  1 → 0 → -1 → -2。
                        diff -= s[j];
                    }
                    if (diff == 0) {
                        ans++;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2843, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2843,\"name\":\"countSymmetricIntegers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,100],\"expected\":9},{\"inputs\":[1200,1230],\"expected\":4}]}";
}
