package com.shinnlove.springall.algorithm.leetcode.math_20.combinatorics;
import java.util.Arrays;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.List;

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
 * LeetCode 3272 · 统计好整数的数目 / Find the Count of Good Integers · Hard
 * 配套笔记  ../LT_3272_数学与数论_统计好整数的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [3,5] → 27
 * 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
 * 20_数学与数论 / 03_组合计数与模运算 · 全局 #1854
 * https://leetcode.cn/problems/find-the-count-of-good-integers/
 * 枚举 + 组合数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3272.Find%20the%20Count%20of%20Good%20Integers/README.md
 */
public class LT3272FindTheCountOfGoodIntegers {
    public long countGoodIntegers(int n, int k) {
        return new Method1.Solution().countGoodIntegers(n, k);
    }

    /**
     * 解法 1 · 枚举 + 组合数学
     * 好整数是「存在某个 $k$ 回文数与它数字相同」的 $n$ 位数。 $n≤ 10$，枚举全部 $n$ 位数不可行，但回文由前半唯一决定，前半约 $10^{⌈ n/2⌉}$ 个。 枚举前半拼出回文，能被 $k$ 整除则按其数位多重集合计一次排列（最高位非零），用排序串去重以免同一多重集合重复加。阶乘表计算 $\frac{(n-x_0)(n-1)!}{\prod x_i!}$。
     * 时间复杂度 O({10}^m n log n)，空间复杂度 O({10}^m n)。其中 m = ⌊ \frac{n - 1}{2} ⌋。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3272.Find%20the%20Count%20of%20Good%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countGoodIntegers(int n, int k) {
                long[] fac = new long[n + 1];
                fac[0] = 1;
                for (int i = 1; i <= n; i++) {
                    fac[i] = fac[i - 1] * i;
                }

                long ans = 0;
                Set<String> vis = new HashSet<>();
                int base = (int) Math.pow(10, (n - 1) / 2);

                for (int i = base; i < base * 10; i++) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  "10" → "11" → "12" → "13"。
                    String s = String.valueOf(i);
                    StringBuilder sb = new StringBuilder(s).reverse();
                    s += sb.substring(n % 2);
                    if (Long.parseLong(s) % k != 0) {
                        continue;
                    }

                    char[] arr = s.toCharArray();
                    // 2. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(arr);
                    String t = new String(arr);
                    if (vis.contains(t)) {
                        continue;
                    }
                    vis.add(t);
                    int[] cnt = new int[10];
                    for (char c : arr) {
                        cnt[c - '0']++;
                    }

                    long res = (n - cnt[0]) * fac[n - 1];
                    for (int x : cnt) {
                        res /= fac[x];
                    }
                    // 3. 本轮对 ans 的贡献是 res。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += res;
                }

                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表、哈希集合、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3201_3300/s3272_find_the_count_of_good_integers/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private final List<String> palindromes = new ArrayList<>();

            private long factorial(int n) {
                long res = 1;
                for (int i = 2; i <= n; i++) {
                    res *= i;
                }
                return res;
            }

            private Map<Character, Integer> countDigits(String s) {
                Map<Character, Integer> freq = new HashMap<>();
                for (char c : s.toCharArray()) {
                    // 1. 查 freq 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    freq.put(c, freq.getOrDefault(c, 0) + 1);
                }
                return freq;
            }

            private long calculatePermutations(Map<Character, Integer> freq, int length) {
                long totalPermutations = factorial(length);
                for (int count : freq.values()) {
                    totalPermutations /= factorial(count);
                }
                return totalPermutations;
            }

            private long calculateValidPermutations(String s) {
                Map<Character, Integer> freq = countDigits(s);
                int n = s.length();
                long totalPermutations = calculatePermutations(freq, n);
                // 2. 查 freq 时，键 '0' 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                if (freq.getOrDefault('0', 0) > 0) {
                    freq.put('0', freq.get('0') - 1);
                    long invalidPermutations = calculatePermutations(freq, n - 1);
                    totalPermutations -= invalidPermutations;
                }
                return totalPermutations;
            }

            private void generatePalindromes(
                    int f, int r, int k, int lb, int sum, StringBuilder ans, int[] rem) {
                if (f > r) {
                    if (sum == 0) {
                        palindromes.add(ans.toString());
                    }
                    return;
                }
                for (int i = lb; i <= 9; i++) {
                    ans.setCharAt(f, (char) ('0' + i));
                    ans.setCharAt(r, (char) ('0' + i));
                    // 3. 样例 1 中，观察本行执行后 chk 的变化（节选）  0 → 1 → 1 → 1。
                    int chk = sum;
                    chk = (chk + rem[f] * i) % k;
                    if (f != r) {
                        chk = (chk + rem[r] * i) % k;
                    }
                    generatePalindromes(f + 1, r - 1, k, 0, chk, ans, rem);
                }
            }

            private List<String> allKPalindromes(int n, int k) {
                StringBuilder ans = new StringBuilder(n);
                ans.append("0".repeat(Math.max(0, n)));
                int[] rem = new int[n];
                rem[0] = 1;
                for (int i = 1; i < n; i++) {
                    rem[i] = (rem[i - 1] * 10) % k;
                }
                palindromes.clear();
                generatePalindromes(0, n - 1, k, 1, 0, ans, rem);
                return palindromes;
            }

            public long countGoodIntegers(int n, int k) {
                List<String> ans = allKPalindromes(n, k);
                Set<String> st = new HashSet<>();
                for (String str : ans) {
                    char[] arr = str.toCharArray();
                    // 4. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(arr);
                    st.add(new String(arr));
                }
                List<String> v = new ArrayList<>(st);
                long chk = 0;
                for (String str : v) {
                    long cc = calculateValidPermutations(str);
                    chk += cc;
                }
                return chk;
            }
        }
    }


    /**
     * 解法 3 · 排序、哈希计数、哈希集合
     * 时间 O(n · 10^{n / 2})，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3272.%20Find%20the%20Count%20of%20Good%20Integers
     */
    public static class Method3 {
        public static class Solution {
          public long countGoodIntegers(int n, int k) {
            final int halfLength = (n + 1) / 2;
            final int minHalf = (int) Math.pow(10, halfLength - 1);
            final int maxHalf = (int) Math.pow(10, halfLength);
            long ans = 0;
            Set<String> seen = new HashSet<>();

            for (int num = minHalf; num < maxHalf; ++num) {
              final String firstHalf = String.valueOf(num);
              final String secondHalf = new StringBuilder(firstHalf).reverse().toString();
              final String palindrome = firstHalf + secondHalf.substring(n % 2);
              if (Long.parseLong(palindrome) % k != 0)
                continue;
              char[] sortedDigits = palindrome.toCharArray();
              // 1. 直接重排 sortedDigits 会改变下标对应的元素。后面若需要原下标，必须另行保留。
              Arrays.sort(sortedDigits);
              String sortedDigitsStr = new String(sortedDigits);
              if (seen.contains(sortedDigitsStr))
                continue;
              // 2. 样例 1 中，观察本行执行后 seen 的变化（节选）  ["055"] → ["055","155"] → ["055","155","255"] → ["055","155","255","355"]。
              seen.add(sortedDigitsStr);
              int[] digitCount = new int[10];
              for (char c : palindrome.toCharArray())
                ++digitCount[c - '0'];
              // Leading zeros are not allowed, so the first digit is special.
              final int firstDigitChoices = n - digitCount[0];
              long permutations = firstDigitChoices * factorial(n - 1);
              // For each repeated digit, divide by the factorial of the frequency since
              // permutations that swap identical digits don't create a new number.
              for (final int freq : digitCount)
                if (freq > 1)
                  permutations /= factorial(freq);
              // 3. 本轮对 ans 的贡献是 permutations。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += permutations;
            }

            return ans;
          }

          private long factorial(int n) {
            long res = 1;
            for (int i = 2; i <= n; ++i)
              res *= i;
            return res;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3272, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3272,\"name\":\"countGoodIntegers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,5],\"expected\":27},{\"inputs\":[1,4],\"expected\":2},{\"inputs\":[5,6],\"expected\":2468}]}";
}
