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
 * LeetCode 483 · 最小好进制 / Smallest Good Base · Hard
 * 配套笔记  ../LT_0483_二分查找_最小好进制.md
 * 手算样例 1（参数列表 → 参考结果）  ["13"] → "3"
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1634
 * https://leetcode.cn/problems/smallest-good-base/
 * 二分查找、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0483.Smallest%20Good%20Base/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/483.%20Smallest%20Good%20Base
 */
public class LT0483SmallestGoodBase {
    public String smallestGoodBase(String n) {
        return new Method1.Solution().smallestGoodBase(n);
    }

    public String smallestGoodBaseV2(String n) {
        return new Method2.Solution().smallestGoodBase(n);
    }

    /**
     * 解法 1 · 二分查找
     * 找最小进制 $k≥ 2$，使 $n$ 在该进制下全是 $1$。 $k=n-1$ 一定可行（ $11_k$），但 $n$ 达 $10^{18}$，不能从 $2$ 扫到 $n$。 位数 $m+1$ 满足 $m<60$。从大 $m$ 往小枚举，对 $k$ 二分使 $1+k+…+k^m$ 等于 $n$。更大的 $m$ 对应更小的 $k$，因此从 $63$ 向下能先碰到最小进制。 等比和关于 $k$ 单调，二分有意义。找不到则退回 $n-1$。
     * 时间复杂度 O(log^2 n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0483.Smallest%20Good%20Base/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String smallestGoodBase(String n) {
                long num = Long.parseLong(n);
                for (int len = 63; len >= 2; --len) {
                    long radix = getRadix(len, num);
                    if (radix != -1) {
                        return String.valueOf(radix);
                    }
                }
                return String.valueOf(num - 1);
            }

            private long getRadix(int len, long num) {
                long l = 2, r = num - 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = l + r >>> 1;
                    if (calc(mid, len) >= num)
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    else
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                }
                return calc(r, len) == num ? r : -1;
            }

            private long calc(long radix, int len) {
                long p = 1;
                long sum = 0;
                for (int i = 0; i < len; ++i) {
                    if (Long.MAX_VALUE - sum < p) {
                        return Long.MAX_VALUE;
                    }
                    // 4. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 8 → 57 → 400。
                    sum += p;
                    if (Long.MAX_VALUE / p < radix) {
                        p = Long.MAX_VALUE;
                    } else {
                        p *= radix;
                    }
                }
                return sum;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(log^2n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/483.%20Smallest%20Good%20Base
     */
    public static class Method2 {
        public static class Solution {
          public String smallestGoodBase(String n) {
            final long num = Long.parseLong(n);
            final int log2 = (int) (Math.log(num) / Math.log(2));

            for (int m = log2; m >= 2; --m) {
              int k = (int) Math.floor(Math.pow(num, 1.0 / m));
              long sum = 1;
              long prod = 1;
              for (int i = 0; i < m; ++i) {
                prod *= k;
                // 本轮对 sum 的贡献是 prod。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += prod;
              }
              if (sum == num)
                return String.valueOf(k);
            }

            return String.valueOf(num - 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(483, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":483,\"name\":\"smallestGoodBase\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"13\"],\"expected\":\"3\"},{\"inputs\":[\"4681\"],\"expected\":\"8\"},{\"inputs\":[\"1000000000000000000\"],\"expected\":\"999999999999999999\"}]}";
}
