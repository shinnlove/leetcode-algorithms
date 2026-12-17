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
 * LeetCode 902 · 最大为 N 的数字组合 / Numbers At Most N Given Digit Set · Hard
 * 配套笔记  ../LT_0902_动态规划_最大为_N_的数字组合.md
 * 手算样例 1（参数列表 → 参考结果）  [["1","3","5","7"],100] → 20
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #848
 * https://leetcode.cn/problems/numbers-at-most-n-given-digit-set/
 * 数位 DP、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0902.Numbers%20At%20Most%20N%20Given%20Digit%20Set/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/902.%20Numbers%20At%20Most%20N%20Given%20Digit%20Set
 */
public class LT0902NumbersAtMostNGivenDigitSet {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        return new Method1.Solution().atMostNGivenDigitSet(digits, n);
    }

    public int atMostNGivenDigitSetV2(String[] digits, int n) {
        return new Method2.Solution().atMostNGivenDigitSet(digits, n);
    }

    /**
     * 解法 1 · 数位 DP
     * 用给定数位拼出不超过 $n$ 的正整数，按长度枚举全部排列会在接近 $n$ 的位数上重复展开相同前缀。方案数只取决于当前位、是否仍为前导零、以及是否贴着上界。 将 $n$ 写成字符串 $s$，记忆化搜索 $dfs(i, lead, limit)$：前导零可继续填 $0$，否则只能填 $digits$ 中的数字，并按 $limit$ 限制本界。处理完所有位后，非前导零的构造计为 $1$。 对于区间 $[l,..r]$ 问题，我们一般会将其转化为 $[1,..r]$ 然后再减去 $[1,..l - 1]$ 的问题，即： $$ ans = \sum_{i=1}^{r} ans_i - \sum_{i=1}^{l-1} ans_i $$ 不过对于本题而言，我们只需要求出区间 $[1,..r]$ 的值即可。 这里我们用记忆化搜索来实现数位 DP。从起点向下搜索，到最底层得到方案数，一层层向上返回答案并累加，最后从搜索起点得到最终的答案。
     * 时间复杂度 O(D log n)，空间复杂度 O(log n)。其中 D = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0902.Numbers%20At%20Most%20N%20Given%20Digit%20Set/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Set<Integer> nums = new HashSet<>();
            private char[] s;
            private Integer[] f;

            public int atMostNGivenDigitSet(String[] digits, int n) {
                // 用给定数位拼出不超过 n 的正整数，按长度枚举全部排列会在接近 n 的位数上重复展开相同前缀。方案数只取决于当前位、是否仍为前导零、以及是否贴着上界。 将 n 写成字符串 s，记忆化搜索 dfs(i, lead, limit)：前导零可继续填 0，否则只能填 digits 中的数字，并按 limit 限制本界。处理完所有位后，非前导零的构造计为 1。
                s = String.valueOf(n).toCharArray();
                f = new Integer[s.length];
                for (String x : digits) {
                    // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,3] → [1,3,5] → [1,3,5,7]。
                    nums.add(Integer.parseInt(x));
                }
                return dfs(0, true, true);
            }

            private int dfs(int i, boolean lead, boolean limit) {
                if (i >= s.length) {
                    return lead ? 0 : 1;
                }
                if (!lead && !limit && f[i] != null) {
                    // 2. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i];
                }
                int up = limit ? s[i] - '0' : 9;
                int ans = 0;
                for (int j = 0; j <= up; ++j) {
                    if (j == 0 && lead) {
                        ans += dfs(i + 1, true, limit && j == up);
                    } else if (nums.contains(j)) {
                        ans += dfs(i + 1, false, limit && j == up);
                    }
                }
                if (!lead && !limit) {
                    f[i] = ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 时间 O(log n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/902.%20Numbers%20At%20Most%20N%20Given%20Digit%20Set
     */
    public static class Method2 {
        public static class Solution {
          public int atMostNGivenDigitSet(String[] digits, int n) {
            int ans = 0;
            final String num = String.valueOf(n);

            for (int i = 1; i < num.length(); ++i)
              ans += (int) Math.pow(digits.length, i);

            for (int i = 0; i < num.length(); ++i) {
              boolean dHasSameNum = false;
              for (final String digit : digits) {
                if (digit.charAt(0) < num.charAt(i))
                  ans += (int) Math.pow(digits.length, num.length() - i - 1);
                else if (digit.charAt(0) == num.charAt(i))
                  dHasSameNum = true;
              }
              if (!dHasSameNum)
                return ans;
            }

            return ans + 1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(902, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":902,\"name\":\"atMostNGivenDigitSet\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"1\",\"3\",\"5\",\"7\"],100],\"expected\":20},{\"inputs\":[[\"1\",\"4\",\"9\"],1000000000],\"expected\":29523},{\"inputs\":[[\"7\"],8],\"expected\":1}]}";
}
