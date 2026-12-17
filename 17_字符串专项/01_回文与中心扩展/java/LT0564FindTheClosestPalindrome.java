package com.shinnlove.springall.algorithm.leetcode.string_17.palindrome;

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
 * LeetCode 564 · 寻找最近的回文数 / Find the Closest Palindrome · Hard
 * 配套笔记  ../LT_0564_字符串专项_寻找最近的回文数.md
 * 手算样例 1（参数列表 → 参考结果）  ["123"] → "121"
 * 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
 * 17_字符串专项 / 01_回文与中心扩展 · 全局 #1612
 * https://leetcode.cn/problems/find-the-closest-palindrome/
 * 题解实现、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0564.Find%20the%20Closest%20Palindrome/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/564.%20Find%20the%20Closest%20Palindrome
 */
public class LT0564FindTheClosestPalindrome {
    public String nearestPalindromic(String n) {
        return new Method1.Solution().nearestPalindromic(n);
    }

    public String nearestPalindromicV2(String n) {
        return new Method2.Solution().nearestPalindromic(n);
    }

    /**
     * 解法 1 · 哈希集合
     * 要找与 $n$ 数值最接近且不等于 $n$ 的回文数。在附近枚举整数再判断回文，范围漫无边界。 最近回文只可能来自「镜像前半」及其 $\pm 1$，再加上位数变化的 $99\ldots9$ 与 $100\ldots001$。对前半加减一后按长度镜像，丢掉 $n$ 本身，再按距离、再按数值选取。候选只有常数个。
     * 对 d 位数生成常数个镜像候选；按字符生成 O(d) 时间、O(d) 空间。任意精度整数转换和比较另计。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0564.Find%20the%20Closest%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String nearestPalindromic(String n) {
                BigInteger x = new BigInteger(n);
                int l = n.length();
                Set<BigInteger> res = new HashSet<>();
                res.add(BigInteger.TEN.pow(l - 1).subtract(BigInteger.ONE));
                res.add(BigInteger.TEN.pow(l).add(BigInteger.ONE));
                BigInteger left = new BigInteger(n.substring(0, (l + 1) / 2));
                for (int d = -1; d <= 1; ++d) {
                    BigInteger i = left.add(BigInteger.valueOf(d));
                    BigInteger j = l % 2 == 0 ? i : i.divide(BigInteger.TEN);
                    while (j.signum() > 0) {
                        i = i.multiply(BigInteger.TEN).add(j.mod(BigInteger.TEN));
                        j = j.divide(BigInteger.TEN);
                    }
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  [99,1001,111] → [99,1001,121,111] → [99,131,1001,121,111]。
                    res.add(i);
                }
                res.remove(x);
                BigInteger ans = null;
                for (BigInteger t : res) {
                    BigInteger dist = t.subtract(x).abs();
                    if (ans == null || dist.compareTo(ans.subtract(x).abs()) < 0
                        || (dist.compareTo(ans.subtract(x).abs()) == 0 && t.compareTo(ans) < 0)) {
                        ans = t;
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(log n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/564.%20Find%20the%20Closest%20Palindrome
     */
    public static class Method2 {
        public static class Solution {
          public String nearestPalindromic(String n) {
            final long[] palindromes = getPalindromes(n);
            return Math.abs(palindromes[0] - Long.parseLong(n)) <=
                    Math.abs(palindromes[1] - Long.parseLong(n))
                ? String.valueOf(palindromes[0])
                : String.valueOf(palindromes[1]);
          }

          // Returns the two closest palindromes to the given number.
          private long[] getPalindromes(final String s) {
            final long num = Long.parseLong(s);
            final int n = s.length();
            long[] palindromes = new long[2];
            final String half = s.substring(0, (n + 1) / 2);
            final String reversedHalf = new StringBuilder(half.substring(0, n / 2)).reverse().toString();
            final long candidate = Long.parseLong(half + reversedHalf);

            // 边界自测  令 candidate 恰好等于 num，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (candidate < num)
              palindromes[0] = candidate;
            else {
              final String prevHalf = String.valueOf(Long.parseLong(half) - 1);
              final String reversedPrevHalf =
                  new StringBuilder(prevHalf.substring(0, Math.min(prevHalf.length(), n / 2)))
                      .reverse()
                      .toString();
              if (n % 2 == 0 && Long.parseLong(prevHalf) == 0)
                palindromes[0] = 9;
              else if (n % 2 == 0 && prevHalf.equals("9"))
                palindromes[0] = Long.parseLong(prevHalf + '9' + reversedPrevHalf);
              else
                palindromes[0] = Long.parseLong(prevHalf + reversedPrevHalf);
            }

            if (candidate > num)
              palindromes[1] = candidate;
            else {
              final String nextHalf = String.valueOf(Long.parseLong(half) + 1);
              final String reversedNextHalf =
                  new StringBuilder(nextHalf.substring(0, n / 2)).reverse().toString();
              palindromes[1] = Long.parseLong(nextHalf + reversedNextHalf);
            }

            return palindromes;
          }
        }
    }


    /**
     * 解法 3 · 乘除取位、递归调用实现
     * 对于连续的回文数，例如 $232,242,252,262,\ldots$ 这些数的左半边（包含回文中心）是连续的整数 $23,24,25,26,\ldots$ 设 $n$ 的左半（奇数长度时包含中心）为 $left$。一般地，最近回文数的左半只会在 $left-1, left, left+1$ 中，其余回文数一定比这三个更远。枚举这三个回文数。 注意本题不允许回文数与 $n$ 相同，可能出现 $n=999$，答案为 $1001$，或者 $n=101$，答案为 $99$ 的情况。虽然可以在枚举 $left-1, left, left+1$ 时处理，但特判是最方便的。 设 $m$ 是 $n$ 的十进制长度，额外枚举两种情况： - 十进制长为 $m-1$ 的最大回文数 $10^{m-1}-1$。 - 十进制长为 $m+1$ 的最小回文数 $10^m+1$。
     * 时间复杂度：O(log n)。n 的十进制长度为 O(log n)。 空间复杂度：O(log n) 或 O(1)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/564.md
     */
    public static class Method3 {
        public static class Solution {
            private long minD = Long.MAX_VALUE;
            private long ans;

            public String nearestPalindromic(String n) {
                long num = Long.parseLong(n);
                int m = n.length(); // num 的十进制长度
                update((long) Math.pow(10, m - 1) - 1, num); // 十进制长为 m-1 的最大回文数
                update((long) Math.pow(10, m) + 1, num);     // 十进制长为 m+1 的最小回文数

                int left = Integer.parseInt(n.substring(0, (m + 1) / 2));
                // 枚举十进制长为 m 的邻近回文数
                for (int l = left - 1; l <= left + 1; l++) {
                    long pal = l;
                    for (int x = m % 2 > 0 ? l / 10 : l; x > 0; x /= 10) {
                        // 1. pal 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        pal = pal * 10 + x % 10;
                    }
                    update(pal, num);
                }

                return Long.toString(ans);
            }

            private void update(long pal, long num) {
                // 2. 样例 1 中，观察本行执行后 d 的变化（节选）  24 → 878 → 12 → 2。
                long d = Math.abs(pal - num);
                if (d > 0 && (d < minD || d == minD && pal < ans)) {
                    minD = d;
                    ans = pal;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(564, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":564,\"name\":\"nearestPalindromic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"123\"],\"expected\":\"121\"},{\"inputs\":[\"1\"],\"expected\":\"0\"}]}";
}
