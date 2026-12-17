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
 * LeetCode 2523 · 范围内最接近的两个质数 / Closest Prime Numbers in Range · Medium
 * 配套笔记  ../LT_2523_数学与数论_范围内最接近的两个质数.md
 * 手算样例 1（参数列表 → 参考结果）  [10,19] → [11,13]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1083
 * https://leetcode.cn/problems/closest-prime-numbers-in-range/
 * 线性筛、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2523.Closest%20Prime%20Numbers%20in%20Range/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/326/d/README.md
 */
public class LT2523ClosestPrimeNumbersInRange {
    public int[] closestPrimes(int left, int right) {
        return new Method1.Solution().closestPrimes(left, right);
    }

    public int[] closestPrimesV2(int left, int right) {
        return new Method2.Solution().closestPrimes(left, right);
    }

    /**
     * 解法 1 · 线性筛
     * 在 $[left,right]$ 中找差最小的相邻质数对。 $right≤ 10^6$，对区间内每个数单独判素会重复做试除。 线性筛一次求出 $[2,right]$ 的全部质数，再过滤落在区间内的部分，扫描相邻差并记录最小者。区间内质数不足两个则返回 $[-1,-1]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n = right。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2523.Closest%20Prime%20Numbers%20in%20Range/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] closestPrimes(int left, int right) {
                int cnt = 0;
                boolean[] st = new boolean[right + 1];
                int[] prime = new int[right + 1];
                for (int i = 2; i <= right; ++i) {
                    if (!st[i]) {
                        prime[cnt++] = i;
                    }
                    for (int j = 0; prime[j] <= right / i; ++j) {
                        st[prime[j] * i] = true;
                        if (i % prime[j] == 0) {
                            break;
                        }
                    }
                }
                int i = -1, j = -1;
                for (int k = 0; k < cnt; ++k) {
                    if (prime[k] >= left && prime[k] <= right) {
                        if (i == -1) {
                            i = k;
                        }
                        j = k;
                    }
                }
                int[] ans = new int[] {-1, -1};
                if (i == j || i == -1) {
                    return ans;
                }
                int mi = 1 << 30;
                for (int k = i; k < j; ++k) {
                    int d = prime[k + 1] - prime[k];
                    // 边界自测  令 d 恰好等于 mi，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d < mi) {
                        mi = d;
                        ans[0] = prime[k];
                        ans[1] = prime[k + 1];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 分两步： 1. 筛质数，做法见 204. 计数质数。 2. 找 $[left,right]$ 范围内的最小质数间隙（prime gap），暴力枚举范围内的所有相邻质数即可。 1. 找范围内的第一个质数可以用二分查找。 2. 可以往质数表末尾额外插入 $2$ 个 $10^6+1$，这样无需判断下标是否越界。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/326/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private final static int MX = (int) 1e6;
            private final static int[] primes = new int[78500];

            static {
                var np = new boolean[MX + 1];
                var pi = 0;
                for (var i = 2; i <= MX; ++i)
                    if (!np[i]) {
                        primes[pi++] = i;
                        for (var j = i; j <= MX / i; ++j) // 避免溢出的写法
                            np[i * j] = true;
                    }
                primes[pi++] = MX + 1;
                primes[pi++] = MX + 1; // 保证下面下标不会越界
            }

            public int[] closestPrimes(int left, int right) {
                int p = -1, q = -1;
                for (var i = lowerBound(primes, left); primes[i + 1] <= right; ++i)
                    if (p < 0 || primes[i + 1] - primes[i] < q - p) {
                        p = primes[i];
                        q = primes[i + 1];
                    }
                return new int[]{p, q};
            }

            // 见 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(int[] nums, int target) {
                int left = -1, right = nums.length; // 开区间 (left, right)
                while (left + 1 < right) { // 区间不为空
                    // 循环不变量：
                    // nums[left] < target
                    // nums[right] >= target
                    int mid = left + (right - left) / 2;
                    // 边界自测  令 nums[mid] 恰好等于 target，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (nums[mid] < target)
                        left = mid; // 范围缩小到 (mid, right)
                    else
                        right = mid; // 范围缩小到 (left, mid)
                }
                return right;
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2501_2600/s2523_closest_prime_numbers_in_range/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] closestPrimes(int left, int right) {
                int diff = -1;
                int x = -1;
                int y = -1;
                int prev = -1;
                for (int i = left; i <= right; i++) {
                    // 1. 样例 1 中，观察本行执行后 isPrime 的变化（节选）  false → true → false → true。
                    boolean isPrime = isPrime(i);
                    if (isPrime) {
                        if (prev != -1) {
                            int d = i - prev;
                            if (diff == -1 || d < diff) {
                                diff = d;
                                x = prev;
                                y = i;
                                // 2. 边界自测  令 diff 恰好等于 2，仍会进入这一分支。若改变比较符号，最小反例是什么？
                                if (diff <= 2) {
                                    return new int[] {x, y};
                                }
                            }
                        }
                        prev = i;
                    }
                }
                return new int[] {x, y};
            }

            private boolean isPrime(int x) {
                if (x == 1) {
                    return false;
                }
                double sqrt = Math.sqrt(x);
                for (int i = 2; i <= sqrt; i++) {
                    if (x % i == 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2523, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2523,\"name\":\"closestPrimes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,19],\"expected\":[11,13]},{\"inputs\":[4,6],\"expected\":[-1,-1]}]}";
}
