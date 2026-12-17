package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 3770 · 可表示为连续质数和的最大质数 / Largest Prime from Consecutive Prime Sum · Medium
 * 配套笔记  ../LT_3770_二分查找_可表示为连续质数和的最大质数.md
 * 手算样例 1（参数列表 → 参考结果）  [20] → 17
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1519
 * https://leetcode.cn/problems/largest-prime-from-consecutive-prime-sum/
 * 预处理 + 二分查找、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3770.Largest%20Prime%20from%20Consecutive%20Prime%20Sum/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
 */
public class LT3770LargestPrimeFromConsecutivePrimeSum {
    public int largestPrime(int n) {
        return new Method1.Solution().largestPrime(n);
    }

    public int largestPrimeV2(int n) {
        return new Method2.Solution().largestPrime(n);
    }

    /**
     * 解法 1 · 预处理 + 二分查找
     * $n≤ 5× 10^5$，且必须从 $2$ 开始的连续质数之和。筛出上限内全部质数后，累加前缀和并保留其中仍为质数的值；询问时在该递增序列上二分不超过 $n$ 的最大值。
     * 时间复杂度方面，预处理质数的时间复杂度为 O(M log log M)，每次查询的时间复杂度为 O(log k)，其中 M 是预处理的上限，而 k 是数组 s 的长度，本题中 k ≤ 40。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3770.Largest%20Prime%20from%20Consecutive%20Prime%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MX = 500000;
            private static final boolean[] IS_PRIME = new boolean[MX + 1];
            private static final List<Integer> PRIMES = new ArrayList<>();
            private static final List<Integer> S = new ArrayList<>();

            static {
                Arrays.fill(IS_PRIME, true);
                IS_PRIME[0] = false;
                IS_PRIME[1] = false;

                for (int i = 2; i <= MX; i++) {
                    if (IS_PRIME[i]) {
                        // 1. 样例 1 中，观察本行执行后 PRIMES 的变化（节选）  [2] → [2,3] → [2,3,5] → [2,3,5,7]。
                        PRIMES.add(i);
                        if ((long) i * i <= MX) {
                            for (int j = i * i; j <= MX; j += i) {
                                IS_PRIME[j] = false;
                            }
                        }
                    }
                }

                S.add(0);
                int t = 0;
                for (int x : PRIMES) {
                    t += x;
                    // 2. 边界自测  令 t 恰好等于 MX，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (t > MX) {
                        break;
                    }
                    if (IS_PRIME[t]) {
                        S.add(t);
                    }
                }
            }

            public int largestPrime(int n) {
                int i = Collections.binarySearch(S, n + 1);
                if (i < 0) {
                    i = ~i;
                }
                return S.get(i - 1);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * - 时间复杂度：$O(log K)$，其中 $K=40$。在本题数据范围下，有 $40$ 个特殊质数。 - 空间复杂度：$O(1)$。 也可以用双指针直接预处理所有答案。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MX = 500_000;
            private static final boolean[] isPrime = new boolean[MX + 1];
            private static final List<Integer> primes = new ArrayList<>();
            private static final int[] ans = new int[MX + 1];
            private static boolean initialized = false;

            // 这样写比 static block 更快
            private void init() {
                if (initialized) {
                    return;
                }
                initialized = true;

                Arrays.fill(isPrime, true);
                isPrime[0] = isPrime[1] = false; // 0 和 1 不是质数
                for (int i = 2; i <= MX; i++) {
                    if (isPrime[i]) {
                        // 1. 样例 1 中，观察本行执行后 primes 的变化（节选）  [2] → [2,3] → [2,3,5] → [2,3,5,7]。
                        primes.add(i);
                        for (long j = (long) i * i; j <= MX; j += i) {
                            isPrime[(int) j] = false; // j 是质数 i 的倍数
                        }
                    }
                }

                int sum = 0;
                int last = 0;
                int j = 0;
                for (int i = 2; i <= MX; i++) {
                    if (sum + primes.get(j) <= i) {
                        // 2. 本轮对 sum 的贡献是 primes.get(j)。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += primes.get(j);
                        j++;
                        if (isPrime[sum]) {
                            last = sum;
                        }
                    }
                    ans[i] = last;
                }
            }

            public int largestPrime(int n) {
                init();
                return ans[n];
            }
        }
    }


    /**
     * 解法 3 · 二分查找
     * 预处理 $5× 10^5$ 以内的质数列表 $primes$。 计算质数列表的前缀和，如果前缀和是质数，那么加到特殊质数列表 $specialPrimes$ 中。 由于 $specialPrimes$ 是有序的，我们可以在 $specialPrimes$ 中二分查找最大的 $≤ n$ 的质数。关于二分查找的原理，请看【基础算法精讲 04】。 可以在 $specialPrimes$ 的最前面加个 $0$，从而简化判断逻辑。
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MX = 500_000;
            private static final boolean[] isPrime = new boolean[MX + 1];
            private static final List<Integer> primes = new ArrayList<>();
            private static final List<Integer> specialPrimes = new ArrayList<>();
            private static boolean initialized = false;

            // 这样写比 static block 更快
            private void init() {
                if (initialized) {
                    return;
                }
                initialized = true;

                Arrays.fill(isPrime, true);
                isPrime[0] = isPrime[1] = false; // 0 和 1 不是质数
                for (int i = 2; i <= MX; i++) {
                    if (isPrime[i]) {
                        // 1. 样例 1 中，观察本行执行后 primes 的变化（节选）  [2] → [2,3] → [2,3,5] → [2,3,5,7]。
                        primes.add(i);
                        for (long j = (long) i * i; j <= MX; j += i) {
                            isPrime[(int) j] = false; // j 是质数 i 的倍数
                        }
                    }
                }

                specialPrimes.add(0); // 哨兵
                int sum = 0;
                for (int p : primes) {
                    // 2. 本轮对 sum 的贡献是 p。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += p;
                    if (sum > MX) {
                        break;
                    }
                    if (isPrime[sum]) {
                        specialPrimes.add(sum);
                    }
                }
            }

            public int largestPrime(int n) {
                init();

                // 二分找 <= n 的最大特殊质数
                int i = Collections.binarySearch(specialPrimes, n + 1);
                if (i < 0) i = ~i;
                return specialPrimes.get(i - 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3770, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3770,\"name\":\"largestPrime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[20],\"expected\":17},{\"inputs\":[2],\"expected\":2}]}";
}
