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
 * LeetCode 233 · 数字 1 的个数 / Number of Digit One · Hard
 * 配套笔记  ../LT_0233_数学与数论_数字_1_的个数.md
 * 手算样例 1（参数列表 → 参考结果）  [13] → 6
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #525
 * https://leetcode.cn/problems/number-of-digit-one/
 * 数位 DP、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0233.Number%20of%20Digit%20One/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/233.%20Number%20of%20Digit%20One
 */
public class LT0233NumberOfDigitOne {
    public int countDigitOne(int n) {
        return new Method1.Solution().countDigitOne(n);
    }

    public int countDigitOneV2(int n) {
        return new Method2.Solution().countDigitOne(n);
    }

    /**
     * 解法 1 · 数位 DP
     * 以 dfs(0, 0, true) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 逐个检查 $[1,n]$ 中的每一位，在 $n$ 很大时不可行。 $1$ 的出现次数只与数位及上界有关，适合数位 DP。 将 $n$ 视为数字串，记忆化搜索 $dfs(i,cnt,limit)$：从高位填到第 $i$ 位、已出现 $cnt$ 个 $1$，并记录是否贴着上界。枚举当前位数字后累加方案。 对于区间 $[l,..r]$ 问题，我们一般会将其转化为 $[1,..r]$ 然后再减去 $[1,..l - 1]$ 的问题，即： $$ ans = \sum_{i=1}^{r} ans_i - \sum_{i=1}^{l-1} ans_i $$ 不过对于本题而言，我们只需要求出区间 $[1,..r]$ 的值即可。 这里我们用记忆化搜索来实现数位 DP。从起点向下搜索，到最底层得到方案数，一层层向上返回答案并累加，最后从搜索起点得到最终的答案。 基本步骤如下： 我们首先将数字 $n$ 转化为字符串 $s$。
     * 时间复杂度 O(m^2D)，空间复杂度 O(m^2)。其中 m 为数字 n 的长度，而 D = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0233.Number%20of%20Digit%20One/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private char[] s;
            private Integer[][] f;

            public int countDigitOne(int n) {
                // 逐个检查 [1,n] 中的每一位，在 n 很大时不可行。 1 的出现次数只与数位及上界有关，适合数位 DP。 将 n 视为数字串，记忆化搜索 dfs(i,cnt,limit)：从高位填到第 i 位、已出现 cnt 个 1，并记录是否贴着上界。枚举当前位数字后累加方案。
                s = String.valueOf(n).toCharArray();
                m = s.length;
                f = new Integer[m][m];
                return dfs(0, 0, true);
            }

            private int dfs(int i, int cnt, boolean limit) {
                if (i >= m) {
                    return cnt;
                }
                if (!limit && f[i][cnt] != null) {
                    return f[i][cnt];
                }
                // 样例 1 中，观察本行执行后 up 的变化（节选）  1 → 9 → 3。
                int up = limit ? s[i] - '0' : 9;
                int ans = 0;
                for (int j = 0; j <= up; ++j) {
                    ans += dfs(i + 1, cnt + (j == 1 ? 1 : 0), limit && j == up);
                }
                if (!limit) {
                    f[i][cnt] = ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 时间 O(log n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/233.%20Number%20of%20Digit%20One
     */
    public static class Method2 {
        public static class Solution {
          public int countDigitOne(int n) {
            int ans = 0;

            for (long pow10 = 1; pow10 <= n; pow10 *= 10) {
              final long divisor = pow10 * 10;
              final int quotient = (int) (n / divisor);
              final int remainder = (int) (n % divisor);
              // 边界自测  令 quotient 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (quotient > 0)
                ans += quotient * pow10;
              if (remainder >= pow10)
                ans += Math.min(remainder - pow10 + 1, pow10);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 贡献法 + 数学公式
     * - 时间复杂度：$O(Dm)$，其中 $m=O(log n)$，$D=10$。由于每个状态只会计算一次，动态规划的时间复杂度 $=$ 状态个数 $×$ 单个状态的计算时间。本题状态个数等于 $O(m)$，单个状态的计算时间为 $O(D)$，所以总的时间复杂度为 $O(Dm)$。 - 空间复杂度：$O(m)$。即状态个数。 如果暴力枚举 $[1,n]$ 中的整数 $x$，计算 $x$ 中的 $1$ 的个数，就太慢了。 横看成岭侧成峰，对于 $[1,n]$ 中的整数： - 在个位中，一共出现了多少个 $1$？（个位数字为 $1$ 的整数有多少个？） - 在十位中，一共出现了多少个 $1$？（十位数字为 $1$ 的整数有多少个？） - 在百位中，一共出现了多少个 $1$？（百位数字为 $1$ 的整数有多少个？） - …… 把整数 $x$ 拆分成三段： $$ prefix\ | \ m\ |\ suffix $$ 设 $n$ 的十进制长度为 $k$。
     * 时间复杂度：O(log n)。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/233.md
     */
    public static class Method3 {
        public static class Solution {
            public int countDigitOne(int n) {
                int ans = 0;
                // 注：pow10 *= 10 只在 n = 1e9 的情况下会溢出，由于溢出后的值仍然大于 n，所以 pow10 的类型不需要定义成 long
                for (int pow10 = 1; pow10 <= n; pow10 *= 10) {
                    // 1. 样例 1 中，观察本行执行后 maxPrefix 的变化（节选）  1 → 0。
                    int maxPrefix = n / (pow10 * 10);
                    int M = n / pow10 % 10;

                    // 1. prefix < maxPrefix 时，低位不受约束
                    // m 填 1，suffix 随便填
                    ans += maxPrefix * pow10;

                    if (M > 1) {
                        // 2. prefix = maxPrefix 且 M > 1
                        // m 填 1，suffix 随便填
                        ans += pow10;
                    } else if (M == 1) {
                        // 3. prefix = maxPrefix 且 M = 1
                        // m 填 1，suffix 可以填 [0, maxSuffix] 中的任意整数
                        int maxSuffix = n % pow10;
                        // 2. 本轮对 ans 的贡献是 maxSuffix + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += maxSuffix + 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(233, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":233,\"name\":\"countDigitOne\",\"systemdesign\":false,\"examples\":[{\"inputs\":[13],\"expected\":6},{\"inputs\":[0],\"expected\":0}]}";
}
