package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 3343 · 统计平衡排列的数目 / Count Number of Balanced Permutations · Hard
 * 配套笔记  ../LT_3343_动态规划_统计平衡排列的数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["123"] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1747
 * https://leetcode.cn/problems/count-number-of-balanced-permutations/
 * 记忆化搜索 + 组合数学、记忆化、动态规划、排序、DFS、记忆化、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3343.Count%20Number%20of%20Balanced%20Permutations/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3343.%20Count%20Number%20of%20Balanced%20Permutations
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/422/d/README.md
 */
public class LT3343CountNumberOfBalancedPermutations {
    public int countBalancedPermutations(String num) {
        return new Method1.Solution().countBalancedPermutations(num);
    }

    public int countBalancedPermutationsV2(String num) {
        return new Method2.Solution().countBalancedPermutations(num);
    }

    public int countBalancedPermutationsV3(String num) {
        return new Method3.Solution().countBalancedPermutations(num);
    }

    /**
     * 解法 1 · 记忆化搜索 + 组合数学
     * 平衡排列要求奇数位数字和等于偶数位。总和为奇数则无解。 $n ≤ 80$，不能枚举排列，应按数字种类分配到奇偶两位。 $dfs(i,j,a,b)$ 表示从数字 $i$ 起，奇数位还需和 $j$、还需 $a$ 个位置，偶数位还需 $b$ 个位置。对数字 $i$ 枚举分给奇数位的个数 $l$，偶数位得 $r=cnt[i]-l$。 方案数乘组合数 $C_a^l C_b^r$，再递归下一种数字。各位独立，组合数避免对相同数字重复计数。
     * 时间复杂度 O(／\Sigma／n^2(n + ／\Sigma／))，空间复杂度 O(n^2／\Sigma／^2)。其中 ／\Sigma／ 表示数字的种类数，本题中 ／\Sigma／ = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3343.Count%20Number%20of%20Balanced%20Permutations/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int[] cnt = new int[10];
            private final int mod = (int) 1e9 + 7;
            private Integer[][][][] f;
            private long[][] c;

            public int countBalancedPermutations(String num) {
                int s = 0;
                for (char c : num.toCharArray()) {
                    cnt[c - '0']++;
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 3 → 6。
                    s += c - '0';
                }
                if (s % 2 == 1) {
                    return 0;
                }
                int n = num.length();
                int m = n / 2 + 1;
                f = new Integer[10][s / 2 + 1][m][m + 1];
                c = new long[m + 1][m + 1];
                c[0][0] = 1;
                for (int i = 1; i <= m; i++) {
                    c[i][0] = 1;
                    for (int j = 1; j <= i; j++) {
                        c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % mod;
                    }
                }
                return dfs(0, s / 2, n / 2, (n + 1) / 2);
            }

            private int dfs(int i, int j, int a, int b) {
                if (i > 9) {
                    return ((j | a | b) == 0) ? 1 : 0;
                }
                if (a == 0 && j != 0) {
                    return 0;
                }
                if (f[i][j][a][b] != null) {
                    // 2. 需要交出的状态是 f[i][j][a][b]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][a][b];
                }
                int ans = 0;
                for (int l = 0; l <= Math.min(cnt[i], a); ++l) {
                    int r = cnt[i] - l;
                    if (r >= 0 && r <= b && l * i <= j) {
                        int t = (int) (c[a][l] * c[b][r] % mod * dfs(i + 1, j - l * i, a - l, b - r) % mod);
                        ans = (ans + t) % mod;
                    }
                }
                return f[i][j][a][b] = ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、排序
     * 时间 O(n^3)，空间 O(n^3)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3343.%20Count%20Number%20of%20Balanced%20Permutations
     */
    public static class Method2 {
        public static class Solution {
          public int countBalancedPermutations(String num) {
            int[] nums = getNums(num);
            final int sum = Arrays.stream(nums).sum();
            if (sum % 2 == 1)
              return 0;

            // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(nums);
            reverse(nums, 0, nums.length - 1);

            final int even = (nums.length + 1) / 2;
            final int odd = nums.length / 2;
            final int evenBalance = sum / 2;
            Long[][][] mem = new Long[even + 1][odd + 1][evenBalance + 1];
            final long perm = getPerm(nums);
            return (
                int) ((countBalancedPermutations(nums, even, odd, evenBalance, mem) * modInverse(perm)) %
                      MOD);
          }

          private static final int MOD = 1_000_000_007;

          // Returns the number of permutations where there are `even` even indices
          // left, `odd` odd indices left, and `evenBalance` is the target sum of the
          // remaining numbers to be placed in even indices.
          private long countBalancedPermutations(int[] nums, int even, int odd, int evenBalance,
                                                 Long[][][] mem) {
            if (evenBalance < 0)
              return 0;
            if (even == 0)
              return evenBalance == 0 ? factorial(odd) : 0;
            final int index = nums.length - (even + odd);
            if (odd == 0) {
              long remainingSum = 0;
              for (int i = index; i < nums.length; ++i)
                remainingSum += nums[i];
              return remainingSum == evenBalance ? factorial(even) : 0;
            }
            if (mem[even][odd][evenBalance] != null)
              return mem[even][odd][evenBalance];
            final long placeEven =
                countBalancedPermutations(nums, even - 1, odd, evenBalance - nums[index], mem) * even % MOD;
            final long placeOdd =
                countBalancedPermutations(nums, even, odd - 1, evenBalance, mem) * odd % MOD;
            return mem[even][odd][evenBalance] = (placeEven + placeOdd) % MOD;
          }

          private int[] getNums(String num) {
            int[] nums = new int[num.length()];
            for (int i = 0; i < num.length(); ++i)
              nums[i] = num.charAt(i) - '0';
            return nums;
          }

          private long getPerm(int[] nums) {
            long res = 1;
            int[] count = new int[10];
            for (final int num : nums)
              ++count[num];
            for (final int freq : count)
              res = res * factorial(freq) % MOD;
            return res;
          }

          private long factorial(int n) {
            long res = 1;
            for (int i = 2; i <= n; ++i)
              res = res * i % MOD;
            return res;
          }

          private long modInverse(long a) {
            long m = MOD;
            long y = 0;
            long x = 1;
            while (a > 1) {
              final long q = a / m;
              long t = m;
              m = a % m;
              a = t;
              t = y;
              y = x - q * y;
              x = t;
            }

            return x < 0 ? x + MOD : x;
          }

          private void reverse(int[] nums, int l, int r) {
            while (l < r)
              swap(nums, l++, r--);
          }

          private void swap(int[] nums, int i, int j) {
            final int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
          }
        }
    }

    /**
     * 解法 3 · DFS、记忆化、前缀和
     * 时间复杂度：O(n^2S)，其中 n 为 num 的长度，S 为 num 的数字和的一半，这不超过 9n/2。注意本题要把状态 i 和枚举 k 结合起来看，这二者一起是 O(n) 的。 空间复杂度：O(DnS)，其中 D=10。保存多少状态，就需要多少空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/422/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private static final int MX = 41;

            private static final long[] F = new long[MX]; // f[i] = i!
            private static final long[] INV_F = new long[MX]; // inv_f[i] = i!^-1

            static {
                F[0] = 1;
                for (int i = 1; i < MX; i++) {
                    F[i] = F[i - 1] * i % MOD;
                }
                INV_F[MX - 1] = pow(F[MX - 1], MOD - 2);
                for (int i = MX - 1; i > 0; i--) {
                    INV_F[i - 1] = INV_F[i] * i % MOD;
                }
            }

            public int countBalancedPermutations(String num) {
                int[] cnt = new int[10];
                int total = 0;
                for (char c : num.toCharArray()) {
                    cnt[c - '0']++;
                    total += c - '0';
                }

                if (total % 2 > 0) {
                    return 0;
                }

                for (int i = 1; i < 10; i++) {
                    cnt[i] += cnt[i - 1];
                }

                int n = num.length();
                int n1 = n / 2;
                int[][][] memo = new int[10][n1 + 1][total / 2 + 1];
                for (int[][] mat : memo) {
                    for (int[] row : mat) {
                        Arrays.fill(row, -1);
                    }
                }
                return (int) (F[n1] * F[n - n1] % MOD * dfs(9, n1, total / 2, cnt, memo) % MOD);
            }

            private int dfs(int i, int left1, int leftS, int[] cnt, int[][][] memo) {
                if (i < 0) {
                    return leftS == 0 ? 1 : 0;
                }
                if (memo[i][left1][leftS] != -1) {
                    // 1. 需要交出的状态是 memo[i][left1][leftS]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][left1][leftS];
                }
                long res = 0;
                int c = cnt[i] - (i > 0 ? cnt[i - 1] : 0);
                int left2 = cnt[i] - left1;
                for (int k = Math.max(c - left2, 0); k <= Math.min(c, left1) && k * i <= leftS; k++) {
                    long r = dfs(i - 1, left1 - k, leftS - k * i, cnt, memo);
                    res = (res + r * INV_F[k] % MOD * INV_F[c - k]) % MOD;
                }
                return memo[i][left1][leftS] = (int) res;
            }

            private static long pow(long x, int n) {
                long res = 1;
                for (; n > 0; n /= 2) {
                    if (n % 2 > 0) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  799434881 → 602098752 → 211484535 → 110187474。
                        res = res * x % MOD;
                    }
                    x = x * x % MOD;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3343, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3343,\"name\":\"countBalancedPermutations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"123\"],\"expected\":2},{\"inputs\":[\"112\"],\"expected\":1},{\"inputs\":[\"12345\"],\"expected\":0}]}";
}
