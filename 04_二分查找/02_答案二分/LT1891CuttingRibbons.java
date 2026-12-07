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
                    right = Math.max(right, x);
                }
                while (left < right) {
                    int mid = (left + right + 1) >>> 1;
                    int cnt = 0;
                    for (int x : ribbons) {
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
     * 代码使用递归调用。与首解相比，省去二分定位。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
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
     * 代码使用排序。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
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
                sum += num;
                max = Math.max(max, num);
            }
            if (sum < k) {
                return 0;
            } else if (sum == k) {
                return 1;
            } else {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(ribbons);
                int left = 1;
                int right = max;
                int ans = 1;
                while (left < right) {
                    int mid = left + (right - left) / 2;
                    int count = 0;
                    for (int i = ribbons.length - 1; i >= 0; i--) {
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
