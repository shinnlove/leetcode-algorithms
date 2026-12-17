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
 * LeetCode 275 · H 指数 II / H-Index II · Medium
 * 配套笔记  ../LT_0275_二分查找_H_指数_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,3,5,6]] → 3
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1453
 * https://leetcode.cn/problems/h-index-ii/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md
 */
public class LT0275HIndexIi {
    public int hIndex(int[] citations) {
        return new Method1.Solution().hIndex(citations);
    }

    /**
     * 解法 1 · 二分查找
     * 数组已升序，上一题的排序可以省去。 $citations[n-h]≥ h$ 当且仅当 $h$ 可行，对 $h$ 二分即可在对数时间内得到最大 $h$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int hIndex(int[] citations) {
                int n = citations.length;
                int left = 0, right = n;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (citations[mid] >= n - mid) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return n - left;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(275, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":275,\"name\":\"hIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,3,5,6]],\"expected\":3},{\"inputs\":[[1,2,100]],\"expected\":2}]}";
}
