package com.shinnlove.springall.algorithm.leetcode.dp_11.digits;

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
 * LeetCode 3007 · 价值和小于等于 K 的最大数字 / Maximum Number That Sum of the Prices Is Less Than or Equal to K · Medium
 * 配套笔记  ../LT_3007_动态规划_价值和小于等于_K_的最大数字.md
 * 手算样例 1（参数列表 → 参考结果）  [9,1] → 6
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #1689
 * https://leetcode.cn/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/
 * 二分查找 + 数位 DP、二分查找、位运算、试填法（逐位构造）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3007.Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3007.%20Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/c/README.md
 */
public class LT3007MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK {
    public long findMaximumNumber(long k, int x) {
        return new Method1.Solution().findMaximumNumber(k, x);
    }

    public long findMaximumNumberV2(long k, int x) {
        return new Method2.Solution().findMaximumNumber(k, x);
    }

    public long findMaximumNumberV3(long k, int x) {
        return new Method3.Solution().findMaximumNumber(k, x);
    }

    /**
     * 解法 1 · 二分查找 + 数位 DP
     * 价值随 $num$ 单调不减，而 $k$ 可达 $10^{15}$，不能逐个累加。 判定「 $1$ 到 $mid$ 的价值是否 $≤ k$」是一个典型的数位计数问题：每一位是否计分只取决于其下标是否为 $x$ 的倍数。 因此对 $num$ 二分，并用记忆化按二进制位统计：在受限/非受限下累计已经置位的有价位个数。
     * 时间复杂度 O(log^2 k)，空间复杂度 O(log k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3007.Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int x;
            private long num;
            private Long[][] f;

            public long findMaximumNumber(long k, int x) {
                this.x = x;
                long l = 1, r = (long) 1e17;
                while (l < r) {
                    long mid = (l + r + 1) >>> 1;
                    num = mid;
                    f = new Long[65][65];
                    // 1. 样例 1 中，观察本行执行后 pos 的变化（节选）  56 → 55 → 54 → 53。
                    int pos = 64 - Long.numberOfLeadingZeros(mid);
                    if (dfs(pos, 0, true) <= k) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }

            private long dfs(int pos, int cnt, boolean limit) {
                if (pos == 0) {
                    return cnt;
                }
                if (!limit && f[pos][cnt] != null) {
                    // 2. 需要交出的状态是 f[pos][cnt]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[pos][cnt];
                }
                long ans = 0;
                int up = limit ? (int) (num >> (pos - 1) & 1) : 1;
                for (int i = 0; i <= up; ++i) {
                    ans += dfs(pos - 1, cnt + (i == 1 && pos % x == 0 ? 1 : 0), limit && i == up);
                }
                if (!limit) {
                    f[pos][cnt] = ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、位运算
     * 时间 O(log 10^5)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3007.%20Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K
     */
    public static class Method2 {
        public static class Solution {
          public long findMaximumNumber(long k, int x) {
            long l = 1;
            long r = 1000000000000000L;

            while (l < r) {
              final long m = (l + r + 1) / 2;
              if (getSumPrices(m, x) > k)
                r = m - 1;
              else
                l = m;
            }

            return l;
          }

          // Returns the sum of prices of all numbers from 1 to `num`.
          private long getSumPrices(long num, int x) {
            long sumPrices = 0;
            ++num; // Increment `num` to account the 0-th row in the count of groups.
            for (int i = bitLength(num); i > 0; --i)
              if (i % x == 0) {
                // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                final long groupSize = 1L << i;
                final long halfGroupSize = 1L << i - 1;
                // 2. 样例 1 中，观察本行执行后 sumPrices 的变化（节选）  0 → 359262511644674 → 648156279111684 → 901865674489862。
                sumPrices += num / groupSize * halfGroupSize;
                sumPrices += Math.max(0L, (num % groupSize) - halfGroupSize);
              }
            return sumPrices;
          }

          private int bitLength(long num) {
            return Long.SIZE - Long.numberOfLeadingZeros(num);
          }
        }
    }

    /**
     * 解法 3 · 试填法（逐位构造）
     * - 时间复杂度：$O≤ft(\dfrac{log^2 k}{x}\right)$。$num$ 的二进制长度为 $m=O(x + log k)$，我们统计了其中的 $O(m/x)$ 个比特位，所以每次二分需要 $O≤ft(\dfrac{log k}{x}\right)$ 的时间。再算上 $O(x + log k)$ 的二分次数，总的时间复杂度为 $O≤ft(\dfrac{log^2 k}{x}\right)$。 - 空间复杂度：$O(1)$。 为方便计算，计算小于 $num$ 的价值和，最后返回的时候把 $num$ 减一，表示小于等于 $num$。 从高到低构建 $num$ 的每个比特位。设当前枚举到 $num$ 的从低到高的第 $i$ 个比特位（$i$ 从 $0$ 开始），设 $i$ 左边有 $pre_1$ 个编号是 $x$ 的倍数且填了 $1$ 的比特位。
     * 时间复杂度：O(x+log k)。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long findMaximumNumber(long k, int x) {
                long num = 0;
                long pre1 = 0;
                for (long i = 63 - Long.numberOfLeadingZeros((k + 1) << x); i >= 0; i--) {
                    // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  32 → 12 → 4 → 3。
                    long cnt = (pre1 << i) + (i / x << i >> 1);
                    if (cnt > k) {
                        continue;
                    }
                    k -= cnt;
                    // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    num |= 1L << i;
                    if ((i + 1) % x == 0) {
                        pre1++;
                    }
                }
                return num - 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3007, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3007,\"name\":\"findMaximumNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[9,1],\"expected\":6},{\"inputs\":[7,2],\"expected\":9}]}";
}
