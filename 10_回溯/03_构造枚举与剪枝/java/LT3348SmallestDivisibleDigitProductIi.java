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
 * LeetCode 3348 · 最小可整除数位乘积 II / Smallest Divisible Digit Product II · Hard
 * 配套笔记  ../LT_3348_回溯_最小可整除数位乘积_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["1234",256] → "1488"
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1090
 * https://leetcode.cn/problems/smallest-divisible-digit-product-ii/
 * 题解实现、哈希计数、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3348.Smallest%20Divisible%20Digit%20Product%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3348.%20Smallest%20Divisible%20Digit%20Product%20II
 */
public class LT3348SmallestDivisibleDigitProductIi {
    public String smallestNumber(String num, long t) {
        return new Method1.Solution().smallestNumber(num, t);
    }

    public String smallestNumberV2(String num, long t) {
        return new Method2.Solution().smallestNumber(num, t);
    }

    /**
     * 解法 1 · 前缀和
     * 求不小于 $num$ 的最小无零整数，使其数位积被 $t$ 整除。 $|num| ≤ 2 × 10^5$，不能从 $n$ 起逐个尝试。 $t$ 若含 $2,3,5,7$ 以外的质因子则无解。否则把剩余质因子尽量打成 $8,9,6,4$ 等较大数位，使位数最少。 自右向左尝试把某一位抬高，并用剩余空位填充 $1$ 与必要因子；若长度不够则在更高位补 $1$ 后构造。这样得到字典序最小的合法数。
     * n 为原数位数，a 为满足因子需求所需的附加位数。对每个候选字符试常数个质因子，若重复构造后缀，保守 O((n+a)²) 时间，O(n+a) 空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3348.Smallest%20Divisible%20Digit%20Product%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int[][] DIGIT_PRIMES = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 1, 0},
                {1, 1, 0, 0},
                {0, 0, 0, 1},
                {3, 0, 0, 0},
                {0, 2, 0, 0},
            };

            public String smallestNumber(String num, long t) {
                int[] required = new int[4];
                if (!factorize(t, required)) {
                    return "-1";
                }
                int[] need = toDigits(required);
                if (sum(need) > num.length()) {
                    return construct(need);
                }

                int[] prefix = new int[4];
                for (int i = 0; i < num.length(); ++i) {
                    add(prefix, DIGIT_PRIMES[num.charAt(i) - '0']);
                }
                int firstZero = num.indexOf('0');
                if (firstZero == -1) {
                    firstZero = num.length();
                    if (isSubset(required, prefix)) {
                        return num;
                    }
                }

                int n = num.length();
                for (int i = n - 1; i >= 0; --i) {
                    subtractInPlace(prefix, DIGIT_PRIMES[num.charAt(i) - '0']);
                    int space = n - 1 - i;
                    // 1. 边界自测  令 i 恰好等于 firstZero，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (i > firstZero) {
                        continue;
                    }
                    for (int bigger = num.charAt(i) - '0' + 1; bigger < 10; ++bigger) {
                        int[] suffix = toDigits(subtract(subtract(required, prefix), DIGIT_PRIMES[bigger]));
                        if (sum(suffix) <= space) {
                            StringBuilder ans = new StringBuilder();
                            ans.append(num, 0, i);
                            ans.append(bigger);
                            ans.append("1".repeat(space - sum(suffix)));
                            ans.append(construct(suffix));
                            return ans.toString();
                        }
                    }
                }
                int[] ext = toDigits(required);
                return "1".repeat(n + 1 - sum(ext)) + construct(ext);
            }

            private boolean factorize(long t, int[] counts) {
                int[] primes = {2, 3, 5, 7};
                for (int i = 0; i < 4; ++i) {
                    while (t % primes[i] == 0) {
                        t /= primes[i];
                        ++counts[i];
                    }
                }
                return t == 1;
            }

            private int[] toDigits(int[] primes) {
                // 2. 样例 1 中，观察本行执行后 count8 的变化（节选）  2 → 2 → 2 → 2。
                int count8 = primes[0] / 3;
                int remaining2 = primes[0] % 3;
                int count9 = primes[1] / 2;
                int count3 = primes[1] % 2;
                int count4 = remaining2 / 2;
                int count2 = remaining2 % 2;
                int count6 = 0;
                if (count2 == 1 && count3 == 1) {
                    count2 = 0;
                    count3 = 0;
                    count6 = 1;
                }
                if (count3 == 1 && count4 == 1) {
                    count2 = 1;
                    count6 = 1;
                    count3 = 0;
                    count4 = 0;
                }
                return new int[] {
                    0, 0, count2, count3, count4, primes[2], count6, primes[3], count8, count9};
            }

            private String construct(int[] digits) {
                StringBuilder sb = new StringBuilder();
                for (int d = 2; d < 10; ++d) {
                    sb.append(String.valueOf(d).repeat(digits[d]));
                }
                return sb.toString();
            }

            private boolean isSubset(int[] a, int[] b) {
                for (int i = 0; i < a.length; ++i) {
                    if (b[i] < a[i]) {
                        return false;
                    }
                }
                return true;
            }

            private int[] subtract(int[] a, int[] b) {
                int[] res = new int[a.length];
                for (int i = 0; i < a.length; ++i) {
                    res[i] = Math.max(0, a[i] - b[i]);
                }
                return res;
            }

            private void subtractInPlace(int[] a, int[] b) {
                for (int i = 0; i < a.length; ++i) {
                    a[i] = Math.max(0, a[i] - b[i]);
                }
            }

            private void add(int[] a, int[] b) {
                for (int i = 0; i < a.length; ++i) {
                    a[i] += b[i];
                }
            }

            private int sum(int[] a) {
                int s = 0;
                for (int v : a) {
                    s += v;
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、前缀和
     * 时间 O(num + log t)，空间 O(num)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3348.%20Smallest%20Divisible%20Digit%20Product%20II
     */
    public static class Method2 {
        public static class Solution {
          public String smallestNumber(String num, long t) {
            Pair<Map<Integer, Integer>, Boolean> primeCountResult = getPrimeCount(t);
            Map<Integer, Integer> primeCount = primeCountResult.getKey();
            boolean isDivisible = primeCountResult.getValue();
            if (!isDivisible)
              return "-1";

            Map<Integer, Integer> factorCount = getFactorCount(primeCount);
            if (sumValues(factorCount) > num.length())
              return construct(factorCount);

            Map<Integer, Integer> primeCountPrefix = getPrimeCount(num);
            int firstZeroIndex = num.indexOf('0');
            if (firstZeroIndex == -1) {
              firstZeroIndex = num.length();
              if (isSubset(primeCount, primeCountPrefix))
                return num;
            }

            for (int i = num.length() - 1; i >= 0; --i) {
              final int d = num.charAt(i) - '0';
              // Remove the current digit's factors from primeCountPrefix.
              primeCountPrefix = subtract(primeCountPrefix, FACTOR_COUNTS.get(d));
              final int spaceAfterThisDigit = num.length() - 1 - i;
              // 1. 边界自测  令 i 恰好等于 firstZeroIndex，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (i > firstZeroIndex)
                continue;
              for (int biggerDigit = d + 1; biggerDigit < 10; ++biggerDigit) {
                // Compute the required factors after replacing with a larger digit.
                Map<Integer, Integer> factorsAfterReplacement = getFactorCount(
                    subtract(subtract(primeCount, primeCountPrefix), FACTOR_COUNTS.get(biggerDigit)));
                // Check if the replacement is possible within the available space.
                if (sumValues(factorsAfterReplacement) <= spaceAfterThisDigit) {
                  // Fill extra space with '1', if any, and construct the result.
                  final int fillOnes = spaceAfterThisDigit - sumValues(factorsAfterReplacement);
                  return num.substring(0, i) + // Keep the prefix unchanged.
                      biggerDigit +            // Replace the current digit.
                      "1".repeat(fillOnes) + // Fill remaining space with '1'.
                      construct(factorsAfterReplacement);
                }
              }
            }

            // No solution of the same length exists, so we need to extend the number
            // by prepending '1's and adding the required factors.
            Map<Integer, Integer> factorsAfterExtension = getFactorCount(primeCount);
            return "1".repeat(num.length() + 1 - sumValues(factorsAfterExtension)) +
                construct(factorsAfterExtension);
          }

          private static final Map<Integer, Map<Integer, Integer>> FACTOR_COUNTS = Map.of(
              0, Map.of(), 1, Map.of(), 2, Map.of(2, 1), 3, Map.of(3, 1), 4, Map.of(2, 2), 5, Map.of(5, 1),
              6, Map.of(2, 1, 3, 1), 7, Map.of(7, 1), 8, Map.of(2, 3), 9, Map.of(3, 2));

          // Returns the prime count of t and if t is divisible by 2, 3, 5, 7.
          private Pair<Map<Integer, Integer>, Boolean> getPrimeCount(long t) {
            Map<Integer, Integer> count = new HashMap<>(Map.of(2, 0, 3, 0, 5, 0, 7, 0));
            for (int prime : new int[] {2, 3, 5, 7}) {
              while (t % prime == 0) {
                t /= prime;
                count.put(prime, count.get(prime) + 1);
              }
            }
            return new Pair<>(count, t == 1);
          }

          // Returns the prime count of `num`.
          private Map<Integer, Integer> getPrimeCount(String num) {
            Map<Integer, Integer> count = new HashMap<>(Map.of(2, 0, 3, 0, 5, 0, 7, 0));
            for (final char c : num.toCharArray()) {
              Map<Integer, Integer> digitFactors = FACTOR_COUNTS.get(c - '0');
              for (Map.Entry<Integer, Integer> entry : digitFactors.entrySet()) {
                final int prime = entry.getKey();
                final int freq = entry.getValue();
                count.merge(prime, freq, Integer::sum);
              }
            }
            return count;
          }

          private Map<Integer, Integer> getFactorCount(Map<Integer, Integer> count) {
            // 2^3 = 8
            final int count8 = count.get(2) / 3;
            final int remaining2 = count.get(2) % 3;
            // 3^2 = 9
            final int count9 = count.get(3) / 2;
            int count3 = count.get(3) % 2;
            // 2^2 = 4
            int count4 = remaining2 / 2;
            // 2. 样例 1 中，观察本行执行后 count2 的变化（节选）  0 → 1 → 0 → 1。
            int count2 = remaining2 % 2;
            // Combine 2 and 3 to 6 if both are present
            int count6 = 0;
            if (count2 == 1 && count3 == 1) {
              count2 = 0;
              count3 = 0;
              count6 = 1;
            }
            // Combine 3 and 4 to 2 and 6 if both are present
            if (count3 == 1 && count4 == 1) {
              count2 = 1;
              count6 = 1;
              count3 = 0;
              count4 = 0;
            }
            return Map.of(2, count2, 3, count3, 4, count4, 5, count.get(5), 6, count6, 7, count.get(7), 8,
                          count8, 9, count9);
          }

          private String construct(Map<Integer, Integer> factors) {
            StringBuilder sb = new StringBuilder();
            for (int digit = 2; digit < 10; ++digit)
              sb.append(String.valueOf(digit).repeat(factors.get(digit)));
            return sb.toString();
          }

          // Returns true if a is a subset of b.
          private boolean isSubset(Map<Integer, Integer> a, Map<Integer, Integer> b) {
            for (Map.Entry<Integer, Integer> entry : a.entrySet())
              if (b.get(entry.getKey()) < entry.getValue())
                return false;
            return true;
          }

          // Returns a - b.
          private Map<Integer, Integer> subtract(Map<Integer, Integer> a, Map<Integer, Integer> b) {
            Map<Integer, Integer> res = new HashMap<>(a);
            for (Map.Entry<Integer, Integer> entry : b.entrySet()) {
              final int key = entry.getKey();
              final int value = entry.getValue();
              res.put(key, Math.max(0, res.get(key) - value));
            }
            return res;
          }

          // Returns the sum of the values in `count`.
          private int sumValues(Map<Integer, Integer> count) {
            return count.values().stream().mapToInt(Integer::intValue).sum();
          }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * n 为原数位数，a 为满足因子需求所需的附加位数。对每个候选字符试常数个质因子，若重复构造后缀，保守 O((n+a)²) 时间，O(n+a) 空间。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3348_smallest_divisible_digit_product_ii/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String smallestNumber(String num, long t) {
                long tmp = t;
                for (int i = 9; i > 1; i--) {
                    while (tmp % i == 0) {
                        tmp /= i;
                    }
                }
                // 1. 边界自测  令 tmp 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (tmp > 1) {
                    return "-1";
                }

                char[] s = num.toCharArray();
                int n = s.length;
                long[] leftT = new long[n + 1];
                leftT[0] = t;
                int i0 = n - 1;
                for (int i = 0; i < n; i++) {
                    if (s[i] == '0') {
                        i0 = i;
                        break;
                    }
                    leftT[i + 1] = leftT[i] / gcd(leftT[i], (long) s[i] - '0');
                }
                if (leftT[n] == 1) {
                    return num;
                }
                for (int i = i0; i >= 0; i--) {
                    while (++s[i] <= '9') {
                        // 2. 样例 1 中，观察本行执行后 tt 的变化（节选）  128 → 64 → 128 → 16。
                        long tt = leftT[i] / gcd(leftT[i], (long) s[i] - '0');
                        for (int j = n - 1; j > i; j--) {
                            if (tt == 1) {
                                s[j] = '1';
                                continue;
                            }
                            for (int k = 9; k > 1; k--) {
                                if (tt % k == 0) {
                                    s[j] = (char) ('0' + k);
                                    tt /= k;
                                    break;
                                }
                            }
                        }
                        if (tt == 1) {
                            return new String(s);
                        }
                    }
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 9; i > 1; i--) {
                    while (t % i == 0) {
                        ans.append((char) ('0' + i));
                        t /= i;
                    }
                }
                while (ans.length() <= n) {
                    ans.append('1');
                }
                return ans.reverse().toString();
            }

            private long gcd(long a, long b) {
                while (a != 0) {
                    long tmp = a;
                    a = b % a;
                    b = tmp;
                }
                return b;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3348, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3348,\"name\":\"smallestNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1234\",256],\"expected\":\"1488\"},{\"inputs\":[\"12355\",50],\"expected\":\"12355\"},{\"inputs\":[\"11111\",26],\"expected\":\"-1\"}]}";
}
