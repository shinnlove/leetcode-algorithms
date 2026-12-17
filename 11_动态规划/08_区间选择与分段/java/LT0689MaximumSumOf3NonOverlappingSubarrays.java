package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 689 · 三个无重叠子数组的最大和 / Maximum Sum of 3 Non-Overlapping Subarrays · Hard
 * 配套笔记  ../LT_0689_动态规划_三个无重叠子数组的最大和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,2,6,7,5,1],2] → [0,3,5]
 * 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
 * 11_动态规划 / 08_区间选择与分段 · 全局 #544
 * https://leetcode.cn/problems/maximum-sum-of-3-non-overlapping-subarrays/
 * 滑动窗口、预处理前后缀 + 枚举中间子数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0689.Maximum%20Sum%20of%203%20Non-Overlapping%20Subarrays/README.md
 */
public class LT0689MaximumSumOf3NonOverlappingSubarrays {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        return new Method1.Solution().maxSumOfThreeSubarrays(nums, k);
    }

    public int[] maxSumOfThreeSubarraysV2(int[] nums, int k) {
        return new Method2.Solution().maxSumOfThreeSubarrays(nums, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 三个长度为 $k$、互不重叠的子数组要总和最大，并返回字典序最小的起点。枚举三个起点是立方级。 三个定长窗口同步右移：维护「目前最好的第一段」以及「最好的前两段」，再与当前第三段相加。窗口顺序保证不重叠且起点偏左。 滑动窗口，枚举第三个子数组的位置，同时维护前两个无重叠子数组的最大和及其位置。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0689.Maximum%20Sum%20of%203%20Non-Overlapping%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
                // 三个长度为 k、互不重叠的子数组要总和最大，并返回字典序最小的起点。枚举三个起点是立方级。 三个定长窗口同步右移：维护「目前最好的第一段」以及「最好的前两段」，再与当前第三段相加。窗口顺序保证不重叠且起点偏左。
                int[] ans = new int[3];
                int s = 0, s1 = 0, s2 = 0, s3 = 0;
                int mx1 = 0, mx12 = 0;
                int idx1 = 0, idx121 = 0, idx122 = 0;
                for (int i = k * 2; i < nums.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 s1 的变化（节选）  1 → 3 → 3 → 3。
                    s1 += nums[i - k * 2];
                    s2 += nums[i - k];
                    s3 += nums[i];
                    if (i >= k * 3 - 1) {
                        // 2. 边界自测  令 s1 恰好等于 mx1，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (s1 > mx1) {
                            mx1 = s1;
                            idx1 = i - k * 3 + 1;
                        }
                        if (mx1 + s2 > mx12) {
                            mx12 = mx1 + s2;
                            idx121 = idx1;
                            idx122 = i - k * 2 + 1;
                        }
                        if (mx12 + s3 > s) {
                            s = mx12 + s3;
                            ans = new int[] {idx121, idx122, i - k + 1};
                        }
                        s1 -= nums[i - k * 3 + 1];
                        s2 -= nums[i - k * 2 + 1];
                        s3 -= nums[i - k + 1];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 预处理前后缀 + 枚举中间子数组
     * 滑动窗口把三端捆在一起，实现要紧。也可预处理：前缀和加 $pre[i]$（左侧最佳 $k$ 段）与 $suf[i]$（右侧最佳 $k$ 段），再枚举中间段起点，和与下标一次取出。 我们可以预处理得到数组 $nums$ 的前缀和数组 $s$，其中 $s[i] = \sum_{j=0}^{i-1} nums[j]$，那么对于任意的 $i$， $j$， $s[j] - s[i]$ 就是子数组 $[i, j)$ 的和。 接下来，我们使用动态规划的方法，维护两个长度为 $n$ 的数组 $pre$ 和 $suf$，其中 $pre[i]$ 表示 $[0, i]$ 范围内长度为 $k$ 的子数组的最大和及其起始位置， $suf[i]$ 表示 $[i, n)$ 范围内长度为 $k$ 的子数组的最大和及其起始位置。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0689.Maximum%20Sum%20of%203%20Non-Overlapping%20Subarrays/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
                // 滑动窗口把三端捆在一起，实现要紧。也可预处理：前缀和加 pre[i]（左侧最佳 k 段）与 suf[i]（右侧最佳 k 段），再枚举中间段起点，和与下标一次取出。
                int n = nums.length;
                int[] s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                int[][] pre = new int[n][0];
                int[][] suf = new int[n][0];
                for (int i = 0, t = 0, idx = 0; i < n - k + 1; ++i) {
                    int cur = s[i + k] - s[i];
                    // 1. 边界自测  令 cur 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (cur > t) {
                        pre[i + k - 1] = new int[] {cur, i};
                        t = cur;
                        // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → 3 → 4。
                        idx = i;
                    } else {
                        pre[i + k - 1] = new int[] {t, idx};
                    }
                }
                for (int i = n - k, t = 0, idx = 0; i >= 0; --i) {
                    int cur = s[i + k] - s[i];
                    if (cur >= t) {
                        suf[i] = new int[] {cur, i};
                        t = cur;
                        idx = i;
                    } else {
                        suf[i] = new int[] {t, idx};
                    }
                }
                int[] ans = new int[0];
                for (int i = k, t = 0; i < n - 2 * k + 1; ++i) {
                    int cur = s[i + k] - s[i] + pre[i - 1][0] + suf[i + k][0];
                    if (cur > t) {
                        ans = new int[] {pre[i - 1][1], i, suf[i + k][1]};
                        t = cur;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(689, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":689,\"name\":\"maxSumOfThreeSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,2,6,7,5,1],2],\"expected\":[0,3,5]},{\"inputs\":[[1,2,1,2,1,2,1,2,1],2],\"expected\":[0,2,4]}]}";
}
