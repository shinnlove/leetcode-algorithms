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
 * LeetCode 204 · 计数质数 / Count Primes · Medium
 * 配套笔记  ../LT_0204_数学与数论_计数质数.md
 * 埃氏筛从 p*p 开始标记。
 * 手算样例 1（参数列表 → 参考结果）  [10] → 4
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #297
 * https://leetcode.cn/problems/count-primes/
 * 埃氏筛、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0204.Count%20Primes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-primes.md
 */
public class LT0204CountPrimes {
    public int countPrimes(int n) {
        return new Method1.Solution().countPrimes(n);
    }

    public int countPrimesV2(int n) {
        return new Method2.Solution().countPrimes(n);
    }

    /**
     * 解法 1 · 埃氏筛
     * 对每个 $x$ 试除到 $\sqrt{x}$ 可统计素数，但 $n$ 可达 $5× 10^6$，重复试除偏慢。若 $x$ 为素数，则 $2x,3x,\ldots$ 必为合数。 为此用埃氏筛：从小到大扫描，遇到素数便将其倍数标记为合数，最后统计仍为素数的个数。每个合数只被其因子划去，时间约为 $O(n log log n)$。 如果 $x$ 是质数，那么大于 $x$ 的 $x$ 的倍数 $2x$,$3x$,… 一定不是质数，因此我们可以从这里入手。 设 $primes[i]$ 表示数 $i$ 是不是质数，如果是质数则为 $true$，否则为 $false$。 我们在 $[2,n]$ 范围内顺序遍历每个数 $i$，如果这个数为质数（ $primes[i] = true$），质数个数增 1，然后将其所有的倍数 $j$ 都标记为合数（除了该质数本身），即 $primes[j]=false$，这样在运行结束的时候我们即能知道质数的个数。
     * 时间复杂度 O(n log log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0204.Count%20Primes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPrimes(int n) {
                // 对每个 x 试除到 \sqrt{x} 可统计素数，但 n 可达 5\times 10^6，重复试除偏慢。若 x 为素数，则 2x,3x,\ldots 必为合数。 为此用埃氏筛：从小到大扫描，遇到素数便将其倍数标记为合数，最后统计仍为素数的个数。每个合数只被其因子划去，时间约为 O(n \log \log n)。
                boolean[] primes = new boolean[n];
                Arrays.fill(primes, true);
                int ans = 0;
                for (int i = 2; i < n; ++i) {
                    if (primes[i]) {
                        ++ans;
                        for (int j = i + i; j < n; j += i) {
                            primes[j] = false;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The most straightforward way to count primes is to check each number individually. A number is prime if it has no divisors other than 1 and itself. We can optimize the divisibility check by only testing divisors up to the square root of the number, since if a number has a factor larger than its square root, it must also have a corresponding factor smaller than its square root.
     * 时间: O(n √ {n}) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-primes.md
     */
    public static class Method2 {
        public static class Solution {
            public int countPrimes(int n) {
                int res = 0;
                for (int num = 2; num < n; num++) {
                    boolean isPrime = true;
                    for (int i = 2; i * i <= num; i++) {
                        if (num % i == 0) {
                            isPrime = false;
                            break;
                        }
                    }
                    if (isPrime) {
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3 → 4。
                        res++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(204, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":204,\"name\":\"countPrimes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10],\"expected\":4},{\"inputs\":[0],\"expected\":0},{\"inputs\":[1],\"expected\":0},{\"inputs\":[2],\"expected\":0}]}";
}
