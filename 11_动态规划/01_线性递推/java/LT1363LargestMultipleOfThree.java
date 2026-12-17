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
 * LeetCode 1363 · 形成三的最大倍数 / Largest Multiple of Three · Hard
 * 11_动态规划 / 01_线性递推 · 全局 #1957
 * https://leetcode.cn/problems/largest-multiple-of-three/
 * 贪心 + 动态规划 + 逆推、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1363.Largest%20Multiple%20of%20Three/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1363.%20Largest%20Multiple%20of%20Three
 */
public class LT1363LargestMultipleOfThree {
    public String largestMultipleOfThree(int[] digits) {
        return new Method1.Solution().largestMultipleOfThree(digits);
    }

    public String largestMultipleOfThreeV2(int[] digits) {
        return new Method2.Solution().largestMultipleOfThree(digits);
    }

    /**
     * 解法 1 · 贪心 + 动态规划 + 逆推
     * 用给定数位组成能被 $3$ 整除的最大整数。贪心删掉模 $3$ 余数最小的若干位即可，但同等长度下还要尽量靠左放较大数位，实现上容易漏边界。数位和模 $3$ 为 $0$ 当且仅当所选集合模 $3$ 为 $0$，因此先升序，再用 $f[i][j]$ 表示前 $i$ 个数中选出和模 $3$ 为 $j$ 的最大个数。 从 $f[n][0]$ 逆推所选数位：能转移则取当前位。升序保证同等长度时较大位更晚被考虑、因而更先被写入答案；去掉前导零后即为最大整数。无法选出任何位（含单独的 $0$ 之外的空集）则返回空串。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1363.Largest%20Multiple%20of%20Three/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String largestMultipleOfThree(int[] digits) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(digits);
                int n = digits.length;
                int[][] f = new int[n + 1][3];
                final int inf = 1 << 30;
                for (var g : f) {
                    Arrays.fill(g, -inf);
                }
                f[0][0] = 0;
                for (int i = 1; i <= n; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        f[i][j] = Math.max(f[i - 1][j], f[i - 1][(j - digits[i - 1] % 3 + 3) % 3] + 1);
                    }
                }
                if (f[n][0] <= 0) {
                    return "";
                }
                StringBuilder sb = new StringBuilder();
                for (int i = n, j = 0; i > 0; --i) {
                    int k = (j - digits[i - 1] % 3 + 3) % 3;
                    if (f[i - 1][k] + 1 == f[i][j]) {
                        sb.append(digits[i - 1]);
                        j = k;
                    }
                }
                int i = 0;
                while (i < sb.length() - 1 && sb.charAt(i) == '0') {
                    ++i;
                }
                return sb.substring(i);
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 完整实现位于本题的 Java 文件。返回处 `return ans.length() > 0 && ans.charAt(0) == '0' ? "0" : ans.toString()` 给出了这一版最终取值的位置。
     * n 个数位，计数分桶或按模 3 做状态。排序版 O(n log n)，逐位 DP 常数状态为 O(n)；保留重建记录或结果时空间 O(n)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1363.%20Largest%20Multiple%20of%20Three
     */
    public static class Method2 {
        public static class Solution {
          public String largestMultipleOfThree(int[] digits) {
            StringBuilder ans = new StringBuilder();
            int[] mod1 = new int[] {1, 4, 7, 2, 5, 8};
            int[] mod2 = new int[] {2, 5, 8, 1, 4, 7};
            int[] count = new int[10];
            int sum = 0;

            for (int digit : digits) {
              ++count[digit];
              sum += digit;
            }

            while (sum % 3 != 0)
              for (int i : sum % 3 == 1 ? mod1 : mod2)
                if (count[i] > 0) {
                  --count[i];
                  sum -= i;
                  break;
                }

            for (int digit = 9; digit >= 0; --digit)
              ans.append(Character.toString('0' + digit).repeat(count[digit]));

            return ans.length() > 0 && ans.charAt(0) == '0' ? "0" : ans.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1363, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1363,\"name\":\"largestMultipleOfThree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,1,9]],\"expected\":\"981\"},{\"inputs\":[[8,6,7,1,0]],\"expected\":\"8760\"},{\"inputs\":[[1]],\"expected\":\"\"},{\"inputs\":[[0,0,0,0,0,0]],\"expected\":\"0\"}]}";
}
