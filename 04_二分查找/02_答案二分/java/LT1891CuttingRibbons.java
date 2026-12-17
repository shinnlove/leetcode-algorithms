package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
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
 * LeetCode 1891 · 割绳子 / Cutting Ribbons · Medium
 * 配套笔记  ../LT_1891_二分查找_割绳子.md
 * 手算样例 1（参数列表 → 参考结果）  [[9,7,5],3] → 5
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #992
 * https://leetcode.cn/problems/cutting-ribbons/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1891.Cutting%20Ribbons/README.md
 */
public class LT1891CuttingRibbons {
    public int maxLength(int[] ribbons, int k) {
        return new Method1.Solution().maxLength(ribbons, k);
    }

    /**
     * 解法 1 · 二分查找
     * 绳子只能切短，求能得到至少 $k$ 段的最大等长。长度越大段数越少，具有单调性。 对长度在 $[0,max ribbons]$ 上二分：统计 $\sum ⌊ x/mid⌋$ 是否不少于 $k$。可行则尝试更长，否则缩短。 我们发现，如果我们能够得到长度为 $x$ 的 $k$ 根绳子，那么我们一定能够得到长度为 $x - 1$ 的 $k$ 根绳子，这存在着单调性。因此，我们可以使用二分查找的方法，找到最大的长度 $x$，使得我们能够得到长度为 $x$ 的 $k$ 根绳子。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别为绳子的数量和绳子的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1891.Cutting%20Ribbons/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxLength(int[] ribbons, int k) {
                // 绳子只能切短，求能得到至少 k 段的最大等长。长度越大段数越少，具有单调性。 对长度在 [0,\max ribbons] 上二分：统计 \sum \lfloor x/mid\rfloor 是否不少于 k。可行则尝试更长，否则缩短。
                int left = 0, right = 0;
                for (int x : ribbons) {
                    // 1. right 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    right = Math.max(right, x);
                }
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right + 1) >>> 1;
                    int cnt = 0;
                    for (int x : ribbons) {
                        // 3. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 3 → 1。
                        cnt += x / mid;
                    }
                    if (cnt >= k) {
                        left = mid;
                    } else {
                        right = mid - 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、双指针
     * 时间 O(nlog(max - min))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1891.%20Cutting%20Ribbons
     */
    public static class Method2 {
        public static class Solution {
          public int maxLength(int[] ribbons, int k) {
            int l = 1;
            int r = (int) (Arrays.stream(ribbons).asLongStream().sum() / k) + 1;

            while (l < r) {
              final int m = (l + r) / 2;
              if (!isCutPossible(ribbons, m, k))
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l - 1;
          }

          private boolean isCutPossible(int[] ribbons, int length, int k) {
            int count = 0;
            for (final int ribbon : ribbons)
              count += ribbon / length;
            return count >= k;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1891.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * My completely original solution on 1/27/2022.
         */
        public int maxLength(int[] ribbons, int k) {
            long sum = 0L;
            int max = ribbons[0];
            for (int num : ribbons) {
                // 1. 本轮对 sum 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += num;
                max = Math.max(max, num);
            }
            if (sum < k) {
                return 0;
            } else if (sum == k) {
                return 1;
            } else {
                // 2. 先把 ribbons 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(ribbons);
                int left = 1;
                int right = max;
                int ans = 1;
                while (left < right) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = left + (right - left) / 2;
                    int count = 0;
                    for (int i = ribbons.length - 1; i >= 0; i--) {
                        // 4. 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2 → 3 → 1。
                        count += ribbons[i] / mid;
                        if (count >= k) {
                            ans = Math.max(ans, mid);
                            break;
                        }
                    }
                    if (count < k) {
                        right = mid - 1;
                    } else {
                        left = mid + 1;
                    }
                }
                int count = 0;
                for (int i = ribbons.length - 1; i >= 0; i--) {
                    count += ribbons[i] / left;
                    if (count >= k) {
                        ans = Math.max(ans, left);
                        return ans;
                    }
                }
                return ans;
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1891, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1891,\"name\":\"maxLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9,7,5],3],\"expected\":5},{\"inputs\":[[7,5,9],4],\"expected\":4},{\"inputs\":[[5,7,9],22],\"expected\":0}]}";
}
