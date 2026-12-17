package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;
import java.util.Arrays;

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
 * LeetCode 1655 · 分配重复整数 / Distribute Repeating Integers · Hard
 * 配套笔记  ../LT_1655_动态规划_分配重复整数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2]] → false
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1986
 * https://leetcode.cn/problems/distribute-repeating-integers/
 * 状态压缩动态规划 + 子集枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1655.Distribute%20Repeating%20Integers/README.md
 */
public class LT1655DistributeRepeatingIntegers {
    public boolean canDistribute(int[] nums, int[] quantity) {
        return new Method1.Solution().canDistribute(nums, quantity);
    }

    /**
     * 解法 1 · 状态压缩动态规划 + 子集枚举
     * 顾客至多 $10$ 人，每种数的存量要完整分给若干顾客。子集分配可用 $2^m$ 表示谁已被满足。 先把频次收成 $arr$，并预处理顾客子集的需求之和 $s[j]$。 $f[i][j]$ 表示前 $i$ 种数字能否满足顾客集合 $j$。 枚举 $j$ 的子集 $k$ 分给第 $i$ 种数，当 $s[k]≤ arr[i]$ 且剩余集合已被前 $i-1$ 种满足时转移。答案是 $f[n-1][2^m-1]$。
     * 时间复杂度 O(n 3^m)，空间复杂度 O(n 2^m)。其中 n 是数组 nums 中不同整数的个数；而 m 是数组 quantity 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1655.Distribute%20Repeating%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canDistribute(int[] nums, int[] quantity) {
                int m = quantity.length;
                int[] s = new int[1 << m];
                for (int i = 1; i < 1 << m; ++i) {
                    for (int j = 0; j < m; ++j) {
                        if ((i >> j & 1) != 0) {
                            // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                            s[i] = s[i ^ (1 << j)] + quantity[j];
                            break;
                        }
                    }
                }
                Map<Integer, Integer> cnt = new HashMap<>(50);
                for (int x : nums) {
                    // 2. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                int n = cnt.size();
                int[] arr = new int[n];
                int i = 0;
                for (int x : cnt.values()) {
                    arr[i++] = x;
                }
                boolean[][] f = new boolean[n][1 << m];
                for (i = 0; i < n; ++i) {
                    f[i][0] = true;
                }
                for (i = 0; i < n; ++i) {
                    for (int j = 1; j < 1 << m; ++j) {
                        if (i > 0 && f[i - 1][j]) {
                            f[i][j] = true;
                            continue;
                        }
                        for (int k = j; k > 0; k = (k - 1) & j) {
                            boolean ok1 = i == 0 ? j == k : f[i - 1][j ^ k];
                            boolean ok2 = s[k] <= arr[i];
                            if (ok1 && ok2) {
                                f[i][j] = true;
                                break;
                            }
                        }
                    }
                }
                return f[n - 1][(1 << m) - 1];
            }
        }
    }


    /**
     * 解法 2 · 动态规划、哈希计数、位运算
     * 时间 O(50 · 3^m)，空间 O(50 · 2^m)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1655.%20Distribute%20Repeating%20Integers
     */
    public static class Method2 {
        public static class Solution {
          public boolean canDistribute(int[] nums, int[] quantity) {
            List<Integer> freqs = getFreqs(nums);
            // validDistribution[i][j] := true if it's possible to distribute the i-th
            // freq into a subset of quantity represented by the bitmask j
            boolean[][] validDistribution = getValidDistribution(freqs, quantity);
            final int n = freqs.size();
            final int m = quantity.length;
            final int maxMask = 1 << m;
            // dp[i][j] := true if it's possible to distribute freqs[i..n), where j is
            // the bitmask of the selected quantity
            boolean[][] dp = new boolean[n + 1][maxMask];
            dp[n][maxMask - 1] = true;

            for (int i = n - 1; i >= 0; --i)
              for (int mask = 0; mask < maxMask; ++mask) {
                dp[i][mask] = dp[i + 1][mask];
                final int availableMask = ~mask & (maxMask - 1);
                for (int submask = availableMask; submask > 0; submask = (submask - 1) & availableMask)
                  if (validDistribution[i][submask])
                    dp[i][mask] = dp[i][mask] || dp[i + 1][mask | submask];
              }

            // 1. 需要交出的状态是 dp[0][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[0][0];
          }

          private List<Integer> getFreqs(int[] nums) {
            List<Integer> freqs = new ArrayList<>();
            Map<Integer, Integer> count = new HashMap<>();
            for (final int num : nums)
              // 2. count 用 num 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(num, 1, Integer::sum);
            return new ArrayList<>(count.values());
          }

          boolean[][] getValidDistribution(List<Integer> freqs, int[] quantity) {
            final int maxMask = 1 << quantity.length;
            boolean[][] validDistribution = new boolean[freqs.size()][maxMask];
            for (int i = 0; i < freqs.size(); ++i)
              for (int mask = 0; mask < maxMask; ++mask)
                if (freqs.get(i) >= getQuantitySum(quantity, mask))
                  validDistribution[i][mask] = true;
            return validDistribution;
          }

          // Returns the sum of the selected quantity represented by `mask`.
          int getQuantitySum(int[] quantity, int mask) {
            int sum = 0;
            for (int i = 0; i < quantity.length; ++i)
              if ((mask >> i & 1) == 1)
                // 3. 本轮对 sum 的贡献是 quantity[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += quantity[i];
            return sum;
          }
        }
    }

    /**
     * 解法 3 · 排序、递归
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1655_distribute_repeating_integers/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public boolean canDistribute(int[] nums, int[] quantity) {
                int[] counter = count(nums);
                // 1. 直接重排 quantity 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(quantity);
                return dfs(counter, quantity, quantity.length - 1);
            }

            private boolean dfs(int[] counter, int[] quantity, int quantityId) {
                if (quantityId < 0) {
                    return true;
                }
                for (int i = 0; i < counter.length; i++) {
                    if (i > 0 && counter[i] == counter[i - 1]) {
                        continue;
                    }
                    if (counter[i] >= quantity[quantityId]) {
                        counter[i] -= quantity[quantityId];
                        if (dfs(counter, quantity, quantityId - 1)) {
                            return true;
                        }
                        counter[i] += quantity[quantityId];
                    }
                }
                return false;
            }

            private int[] count(int[] nums) {
                int[] counter = new int[1001];
                for (int n : nums) {
                    counter[n]++;
                }
                // 2. 直接重排 counter 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(counter);
                return Arrays.copyOfRange(counter, counter.length - 50, counter.length);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1655, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1655,\"name\":\"canDistribute\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],[2]],\"expected\":false},{\"inputs\":[[1,2,3,3],[2]],\"expected\":true},{\"inputs\":[[1,1,2,2],[2,2]],\"expected\":true}]}";
}
