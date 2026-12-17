package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 350 · 两个数组的交集 II / Intersection of Two Arrays II · Easy
 * 配套笔记  ../LT_0350_数组与哈希_两个数组的交集_II.md
 * 交集保留重复次数，用计数抵消。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1],[2,2]] → [2,2]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #455
 * https://leetcode.cn/problems/intersection-of-two-arrays-ii/
 * 哈希表、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0350.Intersection%20of%20Two%20Arrays%20II/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/intersection-of-two-arrays-ii.cpp
 */
public class LT0350IntersectionOfTwoArraysII {
    public int[] intersect(int[] nums1, int[] nums2) {
        return new Method1.Solution().intersect(nums1, nums2);
    }

    public int[] intersectV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().intersect(nums1, nums2);
    }

    /**
     * 解法 1 · 哈希表
     * 交集须保留出现次数，取两边的较小频次。相对 349，不能去重到一次。 统计 $nums1$ 的频次，扫 $nums2$：尚有余额则写入答案并减一。输出长度等于各值 $min$ 次数之和。 我们可以用一个哈希表 $cnt$ 统计数组 $nums1$ 中每个元素出现的次数，然后遍历数组 $nums2$，如果元素 $x$ 在 $cnt$ 中，并且 $x$ 的出现次数大于 $0$，那么将 $x$ 加入答案，然后将 $x$ 的出现次数减一。 遍历结束后，返回答案数组即可。
     * 时间复杂度 O(m + n)，空间复杂度 O(m)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0350.Intersection%20of%20Two%20Arrays%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] intersect(int[] nums1, int[] nums2) {
                int[] cnt = new int[1001];
                for (int x : nums1) {
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                List<Integer> ans = new ArrayList<>();
                for (int x : nums2) {
                    if (cnt[x]-- > 0) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [2] → [2,2]。
                        ans.add(x);
                    }
                }
                return ans.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(m + n)，空间 O(min(m, n))
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_350.java
     */
    public static class Method2 {
        public static class Solution {
        public int[] intersect(int[] nums1, int[] nums2) {
            // 1. 直接重排 nums1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(nums1);
            Arrays.sort(nums2);
            int i = 0;
            int j = 0;
            List<Integer> list = new ArrayList<>();
            while (i < nums1.length && j < nums2.length) {
                if (nums1[i] == nums2[j]) {
                    // 2. 样例 1 中，观察本行执行后 list 的变化（节选）  [2] → [2,2]。
                    list.add(nums1[i]);
                    i++;
                    j++;
                } else if (nums1[i] < nums2[j]) {
                    i++;
                } else {
                    j++;
                }
            }
            return list.stream().mapToInt(k -> k).toArray();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(350, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":350,\"name\":\"intersect\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,1],[2,2]],\"expected\":[2,2]},{\"inputs\":[[4,9,5],[9,4,9,8,4]],\"expected\":[4,9]}]}";
}
