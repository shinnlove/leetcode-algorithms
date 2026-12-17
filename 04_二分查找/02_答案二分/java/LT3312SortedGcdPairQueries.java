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
 * LeetCode 3312 · 查询排序后的最大公约数 / Sorted GCD Pair Queries · Hard
 * 配套笔记  ../LT_3312_二分查找_查询排序后的最大公约数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,4],[0,2,2]] → [1,2,2]
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1190
 * https://leetcode.cn/problems/sorted-gcd-pair-queries/
 * 预处理 + 前缀和 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3312.Sorted%20GCD%20Pair%20Queries/README.md
 */
public class LT3312SortedGcdPairQueries {
    public int[] gcdValues(int[] nums, long[] queries) {
        return new Method1.Solution().gcdValues(nums, queries);
    }

    /**
     * 解法 1 · 预处理 + 前缀和 + 二分查找
     * 询问的是所有无序对 GCD 升序后的第 $q$ 项。 $n ≤ 10^5$，不能枚举数对。 对数论计数可先算「GCD 为 $i$ 的倍数」再容斥：倍数个数为 $v$ 时先加 $v(v-1)/2$，再从大到小减去 $cntG[2i],cntG[3i],\ldots$，得到恰为 $i$ 的对数。 对 $cntG$ 做前缀和后，每个询问二分第一个超过 $q$ 的位置即为答案。
     * 时间复杂度 O(n + (M + q) log M)，空间复杂度 O(M)。其中 n 和 M 分别是数组 nums 的长度和最大值，而 q 是查询的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3312.Sorted%20GCD%20Pair%20Queries/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] gcdValues(int[] nums, long[] queries) {
                int mx = Arrays.stream(nums).max().getAsInt();
                int[] cnt = new int[mx + 1];
                long[] cntG = new long[mx + 1];
                for (int x : nums) {
                    ++cnt[x];
                }
                for (int i = mx; i > 0; --i) {
                    int v = 0;
                    for (int j = i; j <= mx; j += i) {
                        v += cnt[j];
                        cntG[i] -= cntG[j];
                    }
                    cntG[i] += 1L * v * (v - 1) / 2;
                }
                for (int i = 2; i <= mx; ++i) {
                    cntG[i] += cntG[i - 1];
                }
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    ans[i] = search(cntG, queries[i]);
                }
                return ans;
            }

            private int search(long[] nums, long x) {
                int n = nums.length;
                int l = 0, r = n;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = l + r >> 1;
                    if (nums[mid] > x) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、前缀和
     * 时间 O(n · √{max(nums)})，空间 O(max(nums))
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3312.%20Sorted%20GCD%20Pair%20Queries
     */
    public static class Method2 {
        public static class Solution {
          public int[] gcdValues(int[] nums, long[] queries) {
            int maxNum = Arrays.stream(nums).max().getAsInt();
            int[] ans = new int[queries.length];
            // countDivisor[d] := the number of `nums` having `num % d == 0`
            int[] countDivisor = new int[maxNum + 1];
            // countGcdPair[g] := the number of pairs having gcd == g
            long[] countGcdPair = new long[maxNum + 1];
            // prefixCountGcdPair[g] := the number of pairs having gcd <= g
            long[] prefixCountGcdPair = new long[maxNum + 1];

            for (final int num : nums)
              for (int i = 1; i * i <= num; ++i)
                if (num % i == 0) {
                  ++countDivisor[i];
                  if (i != num / i)
                    ++countDivisor[num / i];
                }

            for (int gcd = maxNum; gcd >= 1; --gcd) {
              // There are C(countDivisor[gcd], 2) pairs that have a common divisor
              // that's a multiple of `gcd` (including the one that equals to `gcd`).
              // So, substract the multiples of `gcd` to have the number of pairs with a
              // gcd that's exactly `gcd`.
              countGcdPair[gcd] = (long) countDivisor[gcd] * (countDivisor[gcd] - 1) / 2;
              for (int largerGcd = 2 * gcd; largerGcd <= maxNum; largerGcd += gcd)
                countGcdPair[gcd] -= countGcdPair[largerGcd];
            }

            for (int gcd = 1; gcd <= maxNum; ++gcd)
              prefixCountGcdPair[gcd] = prefixCountGcdPair[gcd - 1] + countGcdPair[gcd];

            for (int i = 0; i < queries.length; ++i)
              ans[i] = getNthGcdPair(queries[i], prefixCountGcdPair);

            return ans;
          }

          // Returns the `query`-th gcd pair.
          private int getNthGcdPair(long query, long[] prefixCountGcdPair) {
            int l = 1;
            // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int r = prefixCountGcdPair.length - 1;
            while (l < r) {
              int m = (l + r) / 2;
              if (prefixCountGcdPair[m] < query + 1)
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
              else
                r = m;
            }
            return l;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3312, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3312,\"name\":\"gcdValues\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,4],[0,2,2]],\"expected\":[1,2,2]},{\"inputs\":[[4,4,2,1],[5,3,1,0]],\"expected\":[4,2,1,1]},{\"inputs\":[[2,2],[0,0]],\"expected\":[2,2]}]}";
}
