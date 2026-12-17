package com.shinnlove.springall.algorithm.leetcode.dp_11.digits;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.math.BigInteger;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 2801 · 统计范围内的步进数字数目 / Count Stepping Numbers in Range · Hard
 * 配套笔记  ../LT_2801_动态规划_统计范围内的步进数字数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["1","11"] → 10
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #1505
 * https://leetcode.cn/problems/count-stepping-numbers-in-range/
 * 数位 DP、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2801.Count%20Stepping%20Numbers%20in%20Range/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2801.%20Count%20Stepping%20Numbers%20in%20Range
 */
public class LT2801CountSteppingNumbersInRange {
    public int countSteppingNumbers(String low, String high) {
        return new Method1.Solution().countSteppingNumbers(low, high);
    }

    public int countSteppingNumbersV2(String low, String high) {
        return new Method2.Solution().countSteppingNumbers(low, high);
    }

    /**
     * 解法 1 · 数位 DP
     * $low$ 与 $high$ 以数字串给出，直接枚举区间内每个整数并检查相邻数位之差是否为 $1$，在位数很大时不可行。区间计数可改为 $F(high)-F(low-1)$。步进数只约束相邻数位，与具体数值无关，适合数位 DP。按位置 $pos$、前一位 $pre$、前导零 $lead$ 与上界 $limit$ 记忆化：前导零不参与相邻比较，非前导零仅当尚无前一位或 $|i-pre|=1$ 时转移。
     * 时间复杂度 O(／\Sigma／^2 log M)，空间复杂度 O(／\Sigma／ log M)。其中 M 表示 high 数字的大小，而 ／\Sigma／ 表示数字集合。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2801.Count%20Stepping%20Numbers%20in%20Range/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int mod = (int) 1e9 + 7;
            private String num;
            private Integer[][] f;

            public int countSteppingNumbers(String low, String high) {
                f = new Integer[high.length() + 1][10];
                num = high;
                int a = dfs(0, -1, true, true);
                f = new Integer[high.length() + 1][10];
                num = new BigInteger(low).subtract(BigInteger.ONE).toString();
                int b = dfs(0, -1, true, true);
                return (a - b + mod) % mod;
            }

            private int dfs(int pos, int pre, boolean lead, boolean limit) {
                if (pos >= num.length()) {
                    return lead ? 0 : 1;
                }
                if (!lead && !limit && f[pos][pre] != null) {
                    // 1. 需要交出的状态是 f[pos][pre]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[pos][pre];
                }
                int ans = 0;
                // 2. 样例 1 中，观察本行执行后 up 的变化（节选）  1 → 9 → 1 → 0。
                int up = limit ? num.charAt(pos) - '0' : 9;
                for (int i = 0; i <= up; ++i) {
                    if (i == 0 && lead) {
                        ans += dfs(pos + 1, pre, true, limit && i == up);
                    } else if (pre == -1 || Math.abs(pre - i) == 1) {
                        ans += dfs(pos + 1, i, false, limit && i == up);
                    }
                    ans %= mod;
                }
                if (!lead && !limit) {
                    f[pos][pre] = ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 时间 O(／high／ · 10 · 2^2 · 10)，空间 O(／high／ · 10 · 2^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2801.%20Count%20Stepping%20Numbers%20in%20Range
     */
    public static class Method2 {
        public static class Solution {
          public int countSteppingNumbers(String low, String high) {
            final String lowWithLeadingZeros =
                String.valueOf('0').repeat(high.length() - low.length()) + low;
            Integer[][][][] mem = new Integer[high.length()][11][2][2];
            return count(lowWithLeadingZeros, high, 0, 10, /*isLeadingZero=*/true, true, true, mem);
          }

          private static final int MOD = 1_000_000_007;

          // Returns the number of valid integers, considering the i-th digit, where
          // `prevDigit` is the previous digit, `tight1` indicates if the current
          // digit is tightly bound for `low`, and `tight2` indicates if the current
          // digit is tightly bound for `high`.
          private int count(final String low, final String high, int i, int prevDigit,
                            boolean isLeadingZero, boolean tight1, boolean tight2, Integer[][][][] mem) {
            if (i == high.length())
              return 1;
            if (mem[i][prevDigit][tight1 ? 1 : 0][tight2 ? 1 : 0] != null)
              return mem[i][prevDigit][tight1 ? 1 : 0][tight2 ? 1 : 0];

            int res = 0;
            final int minDigit = tight1 ? low.charAt(i) - '0' : 0;
            final int maxDigit = tight2 ? high.charAt(i) - '0' : 9;

            for (int d = minDigit; d <= maxDigit; ++d) {
              final boolean nextTight1 = tight1 && (d == minDigit);
              final boolean nextTight2 = tight2 && (d == maxDigit);
              if (isLeadingZero)
                // Can place any digit in [minDigit, maxDigit].
                res += count(low, high, i + 1, d, isLeadingZero && d == 0, nextTight1, nextTight2, mem);
              else if (Math.abs(d - prevDigit) == 1)
                // Can only place prevDigit - 1 or prevDigit + 1.
                res += count(low, high, i + 1, d, false, nextTight1, nextTight2, mem);
              // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3 → 4。
              res %= MOD;
            }

            return mem[i][prevDigit][tight1 ? 1 : 0][tight2 ? 1 : 0] = res;
          }
        }
    }


    /**
     * 解法 3 · 记忆化
     * 见【基础算法精讲 17】。 定义 $\text{calc}(n)$ 表示不超过 $n$ 的步进数字数目。那么答案就是 $$ \begin{aligned} &\text{calc}(high) - \text{calc}(low-1)\\ =\ &\text{calc}(high) - \text{calc}(low) + \text{valid}(low) \end{aligned} $$ 由于 $low$ 是个很大的数字，不方便减一（Python 用户可以无视），所以用 $\text{valid}(low)$ 表示：如果 $low$ 是步进数字，那么多减了 $1$，再加 $1$ 补回来。
     * 时间复杂度：O(nD^2)，其中 n 为 high 的长度，D=10。由于每个状态只会计算一次，因此动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题状态个数为 O(nD)，单个状态的计算时间为 O(D)，因此时间复杂度为 O(nD^2)。 空间复杂度：O(nD)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/356/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int countSteppingNumbers(String low, String high) {
                return (calc(high) - calc(low) + MOD + (valid(low) ? 1 : 0)) % MOD; // +MOD 防止算出负数
            }

            private char s[];
            // 1. 分开记录 memo 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            private int memo[][];

            private int calc(String s) {
                this.s = s.toCharArray();
                int m = s.length();
                memo = new int[m][10];
                for (int i = 0; i < m; i++)
                    Arrays.fill(memo[i], -1); // -1 表示没有计算过
                return f(0, 0, true, false);
            }

            // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            private int f(int i, int pre, boolean isLimit, boolean isNum) {
                if (i == s.length)
                    return isNum ? 1 : 0; // isNum 为 true 表示得到了一个合法数字
                if (!isLimit && isNum && memo[i][pre] != -1)
                    // 3. 需要交出的状态是 memo[i][pre]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][pre];
                int res = 0;
                if (!isNum) // 可以跳过当前数位
                    res = f(i + 1, pre, false, false);
                int up = isLimit ? s[i] - '0' : 9; // 如果前面填的数字都和 s 的一样，那么这一位至多填数字 s[i]（否则就超过 s 啦）
                for (int d = isNum ? 0 : 1; d <= up; d++) // 枚举要填入的数字 d
                    if (!isNum || Math.abs(d - pre) == 1) // 第一位数字随便填，其余必须相差 1
                        res = (res + f(i + 1, d, isLimit && d == up, true)) % MOD;
                if (!isLimit && isNum)
                    memo[i][pre] = res;
                return res;
            }

            private boolean valid(String s) {
                for (int i = 1; i < s.length(); i++)
                    if (Math.abs((int) s.charAt(i) - (int) s.charAt(i - 1)) != 1)
                        return false;
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2801, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2801,\"name\":\"countSteppingNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1\",\"11\"],\"expected\":10},{\"inputs\":[\"90\",\"101\"],\"expected\":2}]}";
}
