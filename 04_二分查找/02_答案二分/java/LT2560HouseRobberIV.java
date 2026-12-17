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
 * LeetCode 2560 · 打家劫舍 IV / House Robber IV · Medium
 * 配套笔记  ../LT_2560_二分查找_打家劫舍_IV.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5,9],2] → 5
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #570
 * https://leetcode.cn/problems/house-robber-iv/
 * 二分查找 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2560.House%20Robber%20IV/README.md
 */
public class LT2560HouseRobberIV {
    public int minCapability(int[] nums, int k) {
        return new Method1.Solution().minCapability(nums, k);
    }

    /**
     * 解法 1 · 二分查找 + 贪心
     * 能力定义为所偷房屋金额的最大值，房屋不能相邻，要偷至少 $k$ 间并最小化该能力。枚举子集在 $n≤ 10^5$ 下不可行。 能力 $x$ 越大越容易凑满 $k$ 间，故对 $x$ 二分。检验时从左到右贪心：金额不超过 $x$ 且与上一间不相邻就偷，能偷满 $k$ 则 $x$ 可行。 $bisect\_left$ 给出最小可行能力。 题目求的是窃贼的最小窃取能力，我们可以二分枚举窃贼的窃取能力，对于枚举的能力 $x$，我们可以通过贪心的方式判断窃贼是否能够窃取至少 $k$ 间房屋，具体地，我们从左到右遍历数组，对于当前遍历到的房屋 $i$，如果 $nums[i] ≤ x$ 且 $i$ 与上一个窃取的房屋的下标之差大于 $1$，则窃贼可以窃取房屋 $i$，否则窃贼不能窃取房屋 $i$。
     * 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums 的长度和数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2560.House%20Robber%20IV/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCapability(int[] nums, int k) {
                // 能力定义为所偷房屋金额的最大值，房屋不能相邻，要偷至少 k 间并最小化该能力。枚举子集在 n\le 10^5 下不可行。 能力 x 越大越容易凑满 k 间，故对 x 二分。检验时从左到右贪心：金额不超过 x 且与上一间不相邻就偷，能偷满 k 则 x 可行。 bisect\_left 给出最小可行能力。
                int left = 0, right = (int) 1e9;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (f(nums, mid) >= k) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }

            private int f(int[] nums, int x) {
                int cnt = 0, j = -2;
                for (int i = 0; i < nums.length; ++i) {
                    if (nums[i] > x || i == j + 1) {
                        continue;
                    }
                    ++cnt;
                    j = i;
                }
                return cnt;
            }
        }
    }


    /**
     * 解法 2 · 二分+动态规划
     * 说，有个小偷公司，给小偷定的 KPI 是偷至少 $k$ 间房子，要求偷的房子不能相邻。 张三作为其中的一个小偷，他不想偷太多，否则一不小心就「数额巨大」，这可太刑了。所以张三计划，在他偷过的房子中，偷走的最大金额要尽量地小。 这个最小值是多少呢？ 给定数组 $nums$，从中选择一个长度至少为 $k$ 的子序列 $A$，要求 $A$ 中没有任何元素在 $nums$ 中是相邻的。 最小化 $max(A)$。 有关二分的三种写法，请看【基础算法精讲 04】。本文采用开区间写法。 看到「最大化最小值」或者「最小化最大值」就要想到二分答案，这是一个固定的套路。 对于本题，「偷走的最大金额」越小，能偷的房子就越少，反之越多。例如 $nums=[1,4,2,3]$，在最大金额为 $2$ 时，$nums$ 中只有 $1$ 和 $2$ 是可以偷的；在最大金额为 $4$ 时，$nums$ 中 $1,2,3,4$ 都可以偷。
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/331/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minCapability(int[] nums, int k) {
                int left = 0, right = 0;
                for (int x : nums) {
                    // 1. right 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    right = Math.max(right, x);
                }
                while (left + 1 < right) { // 开区间写法
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (check(nums, k, mid)) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right;
            }

            private boolean check(int[] nums, int k, int mx) {
                int f0 = 0, f1 = 0;
                for (int x : nums) {
                    if (x > mx) {
                        f0 = f1;
                    } else {
                        int tmp = f1;
                        // 4. 样例 1 中，观察本行执行后 f1 的变化（节选）  1 → 1 → 1 → 1。
                        f1 = Math.max(f1, f0 + 1);
                        f0 = tmp;
                    }
                }
                return f1 >= k;
            }
        }
    }


    /**
     * 解法 3 · 二分查找
     * 与首解相比，省去二分定位。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 时间 O(log (max(nums) - min(nums)))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2560.%20House%20Robber%20IV
     */
    public static class Method3 {
        public static class Solution {
          public int minCapability(int[] nums, int k) {
            int l = Arrays.stream(nums).min().getAsInt();
            int r = Arrays.stream(nums).max().getAsInt();

            while (l < r) {
              final int m = (l + r) / 2;
              if (numStolenHouses(nums, m) >= k)
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }

          private int numStolenHouses(int[] nums, int capacity) {
            int stolenHouses = 0;
            for (int i = 0; i < nums.length; ++i)
              if (nums[i] <= capacity) {
                ++stolenHouses;
                ++i;
              }
            return stolenHouses;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2560, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2560,\"name\":\"minCapability\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5,9],2],\"expected\":5},{\"inputs\":[[2,7,9,3,1],2],\"expected\":2}]}";
}
