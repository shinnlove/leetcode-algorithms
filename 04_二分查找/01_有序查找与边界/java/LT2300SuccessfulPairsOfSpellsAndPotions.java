package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2300 · 咒语和药水的成功对数 / Successful Pairs of Spells and Potions · Medium
 * 配套笔记  ../LT_2300_二分查找_咒语和药水的成功对数.md
 * 对每个咒语找首个合格药水。
 * 手算样例 1（参数列表 → 参考结果）  [[5,1,3],[1,2,3,4,5],7] → [4,0,3]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #308
 * https://leetcode.cn/problems/successful-pairs-of-spells-and-potions/
 * 排序 + 二分查找、排序 + 双指针、排序 + 双指针 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2300.Successful%20Pairs%20of%20Spells%20and%20Potions/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/successful-pairs-of-spells-and-potions.md
 */
public class LT2300SuccessfulPairsOfSpellsAndPotions {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        return new Method1.Solution().successfulPairs(spells, potions, success);
    }

    public int[] successfulPairsV2(int[] spells, int[] potions, long success) {
        return new Method2.Solution().successfulPairs(spells, potions, success);
    }

    public int[] successfulPairsV3(int[] spells, int[] potions, long success) {
        return new Method3.Solution().successfulPairs(spells, potions, success);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 若对每个咒语扫描全部药水，时间复杂度为 $O(nm)$。 $n, m ≤ 10^5$，无法通过。 固定咒语 $v$ 后，成功条件化为 $potions[j] ≥ \frac{success}{v}$，只取决于药水强度的单调分界。为此先将药水升序排列，再用二分定位第一瓶满足阈值的药水，其后整段后缀均可配对。每个咒语只需一次对数查找。 我们可以对药水数组进行排序，然后遍历咒语数组，对于每个咒语 $v$，利用二分查找找到第一个大于等于 $\frac{success}{v}$ 的药水，下标记为 $i$，那么药水的长度减去 $i$ 即为能跟该咒语成功组合的药水数目。
     * 时间复杂度 O((m + n) log m)，空间复杂度 O(log n)。其中 m 和 n 分别为药水数组和咒语数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2300.Successful%20Pairs%20of%20Spells%20and%20Potions/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] successfulPairs(int[] spells, int[] potions, long success) {
                // 若对每个咒语扫描全部药水，时间复杂度为 O(nm)。 n, m \le 10^5，无法通过。 固定咒语 v 后，成功条件化为 potions[j] \ge \frac{success}{v}，只取决于药水强度的单调分界。为此先将药水升序排列，再用二分定位第一瓶满足阈值的药水，其后整段后缀均可配对。每个咒语只需一次对数查找。
                // 1. 先使 potions 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(potions);
                int n = spells.length, m = potions.length;
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    int left = 0, right = m;
                    while (left < right) {
                        // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        int mid = (left + right) >> 1;
                        if ((long) spells[i] * potions[mid] >= success) {
                            // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                            right = mid;
                        } else {
                            // 4. 样例 1 中，观察本行执行后 left 的变化（节选）  1 → 3 → 5 → 2。
                            left = mid + 1;
                        }
                    }
                    ans[i] = m - left;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 双指针
     * If we sort both arrays, we can use the two pointer technique. A weaker spell needs a stronger potion to succeed, and a stronger spell needs at least as weak a potion. By processing spells in ascending order and potions in descending order, we can reuse the potion pointer position. Once a potion works for a spell, it works for all stronger spells too.
     * 时间: O(n log n + mlog m) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/successful-pairs-of-spells-and-potions.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] successfulPairs(int[] spells, int[] potions, long success) {
                int n = spells.length, m = potions.length;
                int[] S = Arrays.copyOf(spells, n);
                Map<Integer, Integer> count = new HashMap<>();
                // 1. 先把 spells 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(spells);
                Arrays.sort(potions);

                int j = m - 1;
                for (int i = 0; i < n; i++) {
                    while (j >= 0 && (long) spells[i] * potions[j] >= success) {
                        j--;
                    }
                    // 2. 样例 1 中，观察本行执行后 count 的变化（节选）  {1:0} → {1:0,3:3} → {1:0,3:3,5:4}。
                    count.put(spells[i], m - j - 1);
                }

                int[] res = new int[n];
                for (int i = 0; i < n; i++) {
                    res[i] = count.get(S[i]);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 排序 + 双指针 (优化)
     * The previous approach uses extra space to map spell values to their counts. We can avoid this by sorting indices of spells rather than the spells themselves. This way, we can directly write results to the correct positions in the output array without needing a lookup map.
     * 时间: O(n log n + mlog m) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/successful-pairs-of-spells-and-potions.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] successfulPairs(int[] spells, int[] potions, long success) {
                int n = spells.length, m = potions.length;
                Integer[] sIdx = new Integer[n];
                for (int i = 0; i < n; i++) sIdx[i] = i;

                Arrays.sort(sIdx, Comparator.comparingInt(i -> spells[i]));
                // 先把 potions 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(potions);

                int j = m - 1;
                int[] res = new int[n];
                for (int i = 0; i < n; i++) {
                    while (j >= 0 && (long) spells[sIdx[i]] * potions[j] >= success) {
                        j--;
                    }
                    res[sIdx[i]] = m - j - 1;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2300, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2300,\"name\":\"successfulPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,1,3],[1,2,3,4,5],7],\"expected\":[4,0,3]},{\"inputs\":[[3,1,2],[8,5,8],16],\"expected\":[2,0,2]}]}";
}
