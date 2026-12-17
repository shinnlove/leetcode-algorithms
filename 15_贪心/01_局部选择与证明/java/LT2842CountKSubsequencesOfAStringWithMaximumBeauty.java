package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2842 · 统计一个字符串的 k 子序列美丽值最大的数目 / Count K-Subsequences of a String With Maximum Beauty · Hard
 * 配套笔记  ../LT_2842_贪心_统计一个字符串的_k_子序列美丽值最大的数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["bcca",2] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1921
 * https://leetcode.cn/problems/count-k-subsequences-of-a-string-with-maximum-beauty/
 * 贪心 + 组合数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2842.Count%20K-Subsequences%20of%20a%20String%20With%20Maximum%20Beauty/README.md
 */
public class LT2842CountKSubsequencesOfAStringWithMaximumBeauty {
    public int countKSubsequencesWithMaxBeauty(String s, int k) {
        return new Method1.Solution().countKSubsequencesWithMaxBeauty(s, k);
    }

    /**
     * 解法 1 · 贪心 + 组合数学
     * 美丽值是子序列中各字符频次之和，且字符须互异。应优先选用频次最高的若干字符。将频次降序排列，严格大于第 $k$ 大频次的字符必须全选；并列在阈值上的字符用组合数从中选满剩余名额，再乘以该频次的幂。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集。本题中字符集为小写字母，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2842.Count%20K-Subsequences%20of%20a%20String%20With%20Maximum%20Beauty/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int mod = (int) 1e9 + 7;

            public int countKSubsequencesWithMaxBeauty(String s, int k) {
                int[] f = new int[26];
                int n = s.length();
                int cnt = 0;
                for (int i = 0; i < n; ++i) {
                    if (++f[s.charAt(i) - 'a'] == 1) {
                        ++cnt;
                    }
                }
                // 边界自测  令 cnt 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (cnt < k) {
                    return 0;
                }
                Integer[] vs = new Integer[cnt];
                for (int i = 0, j = 0; i < 26; ++i) {
                    if (f[i] > 0) {
                        vs[j++] = f[i];
                    }
                }
                Arrays.sort(vs, (a, b) -> b - a);
                long ans = 1;
                int val = vs[k - 1];
                int x = 0;
                for (int v : vs) {
                    if (v == val) {
                        ++x;
                    }
                }
                for (int v : vs) {
                    if (v == val) {
                        break;
                    }
                    --k;
                    ans = ans * v % mod;
                }
                int[][] c = new int[x + 1][x + 1];
                for (int i = 0; i <= x; ++i) {
                    c[i][0] = 1;
                    for (int j = 1; j <= i; ++j) {
                        c[i][j] = (c[i - 1][j - 1] + c[i - 1][j]) % mod;
                    }
                }
                ans = ((ans * c[x][k]) % mod) * qpow(val, k) % mod;
                return (int) ans;
            }

            private long qpow(long a, int n) {
                long ans = 1;
                for (; n > 0; n >>= 1) {
                    if ((n & 1) == 1) {
                        ans = ans * a % mod;
                    }
                    a = a * a % mod;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 思考：$k=1$ 要怎么做？ 从出现次数最多的字符中选一个字母。 思考：$k=2$ 要怎么做？ 从出现次数最多的开始选，如果有多个出现次数最多的呢？ 例如 $s=aaaabbbbcccc,\ k=2$，那么需要从 $3$ 种字母中选 $k$ 种，每种都有 $4$ 个字符可以选（题目说相同字符组成的子序列也算不同的），所以方案数为 $$ 4^k · C_3^k $$ 统计每个字符出现次数的个数，然后从大到小遍历次数 $c$ 及其个数 $num$。 - 如果 $num<k$，那么这 $c$ 种字符每种选一个，方案数为 $c^{num}$，然后将 $k$ 减去 $num$。 - 如果 $num≥ k$，根据上面的讨论，方案数为 $c^k· C_{num}^k$。 所有方案数相乘即为答案。 如果 $k$ 太大（循环中没有出现 $num≥ k$），那么不存在合法子序列，返回 $0$。 有关模运算的小知识见文末的讲解。
     * 时间复杂度：O(n)，其中 n 为 s 的长度。时间主要用在遍历字符串 s 上了。 空间复杂度：O(／\Sigma／)。其中 ／\Sigma／ 为字符集合的大小，本题中字符均为小写字母，所以 ／\Sigma／=26。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/112/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final long MOD = (long) 1e9 + 7;

            public int countKSubsequencesWithMaxBeauty(String s, int k) {
                var cnt = new int[26];
                for (char c : s.toCharArray())
                    // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[c - 'a']++;
                var cc = new TreeMap<Integer, Integer>();
                for (int c : cnt)
                    if (c > 0)
                        // 2. cc 用 c 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cc.merge(c, 1, Integer::sum);

                long ans = 1;
                for (var e : cc.descendingMap().entrySet()) {
                    int c = e.getKey(), num = e.getValue();
                    if (num >= k)
                        return (int) (ans * pow(c, k) % MOD * comb(num, k) % MOD);
                    ans = ans * pow(c, num) % MOD;
                    k -= num;
                }
                return 0; // k 太大，无法选 k 个不一样的字符
            }

            private long pow(long x, int n) {
                long res = 1;
                for (; n > 0; n /= 2) {
                    if (n % 2 > 0)
                        res = res * x % MOD;
                    x = x * x % MOD;
                }
                return res;
            }

            // 适用于 n 和 k 都比较小的场景（本题至多 26）
            private long comb(long n, int k) {
                long res = n;
                for (int i = 2; i <= k; i++)
                    res = res * --n / i; // n,n-1,n-2,... 中的前 i 个数至少有一个因子 i
                return res % MOD;
            }
        }
    }


    /**
     * 解法 3 · 字符排序键、散列表实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2842.%20Count%20K-Subsequences%20of%20a%20String%20With%20Maximum%20Beauty%20Solved
     */
    public static class Method3 {
        public static class Solution {
          public int countKSubsequencesWithMaxBeauty(String s, int k) {
            Map<Character, Integer> count = new HashMap<>();
            for (final char c : s.toCharArray())
              // 1. count 用 c 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(c, 1, Integer::sum);
            if (count.size() < k)
              return 0;

            long ans = 1;

            for (Pair<Integer, Integer> pair : getFreqCountPairs(count)) {
              final int fc = pair.getKey();
              final int numOfChars = pair.getValue();
              if (numOfChars >= k) {
                ans *= nCk(numOfChars, k) * modPow(fc, k);
                return (int) (ans % MOD);
              }
              ans *= modPow(fc, numOfChars);
              ans %= MOD;
              k -= numOfChars;
            }

            return (int) ans;
          }

          private static final int MOD = 1_000_000_007;

          private List<Pair<Integer, Integer>> getFreqCountPairs(Map<Character, Integer> count) {
            // freqCount := (f(c), # of chars with f(c))
            Map<Integer, Integer> freqCount = new HashMap<>();
            for (final int value : count.values())
              // 2. freqCount 用 value 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              freqCount.merge(value, 1, Integer::sum);
            List<Pair<Integer, Integer>> freqCountPairs = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : freqCount.entrySet())
              freqCountPairs.add(new Pair<>(entry.getKey(), entry.getValue()));
            freqCountPairs.sort((a, b) -> b.getKey().compareTo(a.getKey()));
            return freqCountPairs;
          }

          private long nCk(int n, int k) {
            long res = 1;
            for (int i = 1; i <= k; ++i)
              res = res * (n - i + 1) / i;
            return res;
          }

          private int modPow(long x, long n) {
            if (n == 0)
              return 1;
            if (n % 2 == 1)
              return (int) (x * modPow(x % MOD, (n - 1)) % MOD);
            return modPow(x * x % MOD, (n / 2)) % MOD;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2842, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2842,\"name\":\"countKSubsequencesWithMaxBeauty\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"bcca\",2],\"expected\":4},{\"inputs\":[\"abbcd\",4],\"expected\":2}]}";
}
