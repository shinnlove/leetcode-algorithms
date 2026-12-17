package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3404 · 统计特殊子序列的数目 / Count Special Subsequences · Medium
 * 配套笔记  ../LT_3404_数组与哈希_统计特殊子序列的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,3,6,1]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1903
 * https://leetcode.cn/problems/count-special-subsequences/
 * 题解实现、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3404.Count%20Special%20Subsequences/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3404.%20Count%20Special%20Subsequences
 */
public class LT3404CountSpecialSubsequences {
    public long numberOfSubsequences(int[] nums) {
        return new Method1.Solution().numberOfSubsequences(nums);
    }

    public long numberOfSubsequencesV2(int[] nums) {
        return new Method2.Solution().numberOfSubsequences(nums);
    }

    /**
     * 解法 1 · 哈希计数与位运算
     * 特殊子序列要求下标满足间隔条件，且 $a/b=c/d$。直接四重枚举在 $n≤ 1000$ 时为 $O(n^4)$，不可行；即使枚举两对端点也需避免重复的比例判断。 比例相等等价于约分后的有序对相同。若先固定右侧对 $(c,d)$ 的约分结果，再查左侧对 $(a,b)$，则每次查询为 $O(1)$。 为此先统计所有合法 $(r,s)$ 的约分键 $(⌊ d/g⌋,⌊ c/g⌋)$。随后按 $q$ 从左向右扫描：用已有计数回答以 $q$ 为第二元的询问，再把将要越过的 $(c,d)$ 从计数中删去，保证 $p<q<r<s$ 的间隔。
     * 按间隔顺序累计比例。枚举 O(n²) 对，若用 gcd 约分另乘 O(log M)，M 为最大输入值。散列表最多 O(n²) 项。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3404.Count%20Special%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long numberOfSubsequences(int[] nums) {
                int n = nums.length;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int r = 4; r < n - 2; ++r) {
                    int c = nums[r];
                    for (int s = r + 2; s < n; ++s) {
                        int d = nums[s];
                        int g = gcd(c, d);
                        // 1. cnt 用 ((d / g) << 12) | (c / g) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(((d / g) << 12) | (c / g), 1, Integer::sum);
                    }
                }
                long ans = 0;
                for (int q = 2; q < n - 4; ++q) {
                    int b = nums[q];
                    for (int p = 0; p < q - 1; ++p) {
                        int a = nums[p];
                        int g = gcd(a, b);
                        // 2. 查 cnt 时，键 ((a / g) << 12) | (b / g) 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        ans += cnt.getOrDefault(((a / g) << 12) | (b / g), 0);
                    }
                    int c = nums[q + 2];
                    for (int s = q + 4; s < n; ++s) {
                        int d = nums[s];
                        int g = gcd(c, d);
                        cnt.merge(((d / g) << 12) | (c / g), -1, Integer::sum);
                    }
                }
                return ans;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2 · max(nums))，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3404.%20Count%20Special%20Subsequences
     */
    public static class Method2 {
        public static class Solution {
          public long numberOfSubsequences(int[] nums) {
            final int n = nums.length;
            final int mx = Arrays.stream(nums).max().getAsInt();
            long ans = 0;
            int[][] count = new int[mx + 1][mx + 1];

            // nums[p] * nums[r] == nums[q] * nums[s]
            // nums[p] / nums[q] == nums[s] / nums[r]
            for (int r = 4; r <= n - 1 - 2; ++r) {
              final int q = r - 2;
              for (int p = 0; p <= q - 2; ++p) {
                final int g = gcd(nums[p], nums[q]);
                // count 以 nums[p] / g][nums[q] / g 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[nums[p] / g][nums[q] / g];
              }
              for (int s = r + 2; s < n; ++s) {
                final int g = gcd(nums[s], nums[r]);
                ans += count[nums[s] / g][nums[r] / g];
              }
            }

            return ans;
          }

          private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
          }
        }
    }


    /**
     * 解法 3 · 枚举右，维护左
     * - 时间复杂度：$O(n^2log U)$，其中 $n$ 是 $nums$ 的长度，$U=max(nums)$。计算一次 GCD 需要 $O(log U)$ 的时间。 - 空间复杂度：$O(min(n^2,U^2))$。由欧拉函数的平均值 $\dfrac{6}{\pi^2}$ 可知，互质数对是很常见的。在 $[1,U]$ 中任选两个数，可以组成 $O(U^2)$ 个不同的最简分数。所以最简分数的个数并不少，总体来说是 $O(min(n^2,U^2))$ 的，这决定了哈希表的大小。 推荐先完成两个数的版本：1512. 好数对的数目。 在枚举右边的 $c$ 和 $d$ 的同时，用哈希表维护左边的 $\dfrac{a}{b}$ 的个数。 本题由于数据范围只有 $[1,1000]$，在这个范围内比较分数是否相等，是无误的，所以也可以直接用浮点数计算。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/430/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long numberOfSubsequences(int[] nums) {
                int n = nums.length;
                long ans = 0;
                Map<Float, Integer> cnt = new HashMap<>();
                // 枚举 b 和 c
                for (int i = 4; i < n - 2; i++) {
                    // 增量式更新，本轮循环只需枚举 b=nums[i-2] 这一个数
                    // 至于更前面的 b，已经在前面的循环中添加到 cnt 中了，不能重复添加
                    float b = nums[i - 2];
                    // 枚举 a
                    for (int j = 0; j < i - 3; j++) {
                        // 1. cnt 用 nums[j] / b 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(nums[j] / b, 1, Integer::sum);
                    }

                    float c = nums[i];
                    // 枚举 d
                    for (int j = i + 2; j < n; j++) {
                        // 2. 查 cnt 时，键 nums[j] / c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        ans += cnt.getOrDefault(nums[j] / c, 0);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3404, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3404,\"name\":\"numberOfSubsequences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,3,6,1]],\"expected\":1},{\"inputs\":[[3,4,3,4,3,4,3,4]],\"expected\":3}]}";
}
