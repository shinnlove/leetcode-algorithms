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
 * LeetCode 357 · 统计各位数字都不同的数字个数 / Count Numbers with Unique Digits · Medium
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #854
 * https://leetcode.cn/problems/count-numbers-with-unique-digits/
 * 状态压缩 + 数位 DP、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0357.Count%20Numbers%20with%20Unique%20Digits/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/357.%20Count%20Numbers%20with%20Unique%20Digits
 */
public class LT0357CountNumbersWithUniqueDigits {
    public int countNumbersWithUniqueDigits(int n) {
        return new Method1.Solution().countNumbersWithUniqueDigits(n);
    }

    public int countNumbersWithUniqueDigitsV2(int n) {
        return new Method2.Solution().countNumbersWithUniqueDigits(n);
    }

    /**
     * 解法 1 · 状态压缩 + 数位 DP
     * 统计 $x$ 位数以内各位数字均不同的个数，含 $0$。枚举再判重在 $n=8$ 时仍可，但数位 DP 统一处理前导零与已用数字。 $dfs(i,mask,lead)$ 表示还剩 $i+1$ 位、已用数字集合为 $mask$、是否仍前导零。前导零不占用数字；否则把 $j$ 记入 $mask$。 $n$ 位从 $i=n-1$ 开始，记忆化后状态很少。 对于区间 $[l,..r]$ 问题，我们一般会将其转化为 $[1,..r]$ 然后再减去 $[1,..l - 1]$ 的问题，即： $$ ans = \sum_{i=1}^{r} ans_i - \sum_{i=1}^{l-1} ans_i $$ 不过对于本题而言，我们只需要求出区间 $[1,..10^n-1]$ 的值即可。 这里我们用记忆化搜索来实现数位 DP。从起点向下搜索，到最底层得到方案数，一层层向上返回答案并累加，最后从搜索起点得到最终的答案。
     * 时间复杂度 O(n × D 2^D)，空间复杂度 O(n 2^D)。其中 n 为数字 n 的长度，而 D = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0357.Count%20Numbers%20with%20Unique%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][] f;

            public int countNumbersWithUniqueDigits(int n) {
                // 统计 x 位数以内各位数字均不同的个数，含 0。枚举再判重在 n=8 时仍可，但数位 DP 统一处理前导零与已用数字。 dfs(i,mask,lead) 表示还剩 i+1 位、已用数字集合为 mask、是否仍前导零。前导零不占用数字；否则把 j 记入 mask。 n 位从 i=n-1 开始，记忆化后状态很少。
                f = new Integer[n][1 << 10];
                return dfs(n - 1, 0, true);
            }

            private int dfs(int i, int mask, boolean lead) {
                if (i < 0) {
                    return 1;
                }
                if (!lead && f[i][mask] != null) {
                    return f[i][mask];
                }
                int ans = 0;
                for (int j = 0; j <= 9; ++j) {
                    if ((mask >> j & 1) == 1) {
                        continue;
                    }
                    if (lead && j == 0) {
                        ans += dfs(i - 1, mask, true);
                    } else {
                        ans += dfs(i - 1, mask | 1 << j, false);
                    }
                }
                if (!lead) {
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    f[i][mask] = ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(9)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/357.%20Count%20Numbers%20with%20Unique%20Digits
     */
    public static class Method2 {
        public static class Solution {
          public int countNumbersWithUniqueDigits(int n) {
            if (n == 0)
              return 1;

            int ans = 10;
            int uniqueDigits = 9;

            for (int availableNum = 9; n > 1 && availableNum > 0; --n, --availableNum) {
              uniqueDigits *= availableNum;
              ans += uniqueDigits;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(357, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":357,\"name\":\"countNumbersWithUniqueDigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":91},{\"inputs\":[0],\"expected\":1}]}";
}
