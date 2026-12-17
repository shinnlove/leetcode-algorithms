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
 * LeetCode 349 · 两个数组的交集 / Intersection of Two Arrays · Easy
 * 配套笔记  ../LT_0349_数组与哈希_两个数组的交集.md
 * 交集只保留不同值。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1],[2,2]] → [2]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #253
 * https://leetcode.cn/problems/intersection-of-two-arrays/
 * 哈希表或数组、排序 + 双指针、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0349.Intersection%20of%20Two%20Arrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-arrays.md
 */
public class LT0349IntersectionOfTwoArrays {
    public int[] intersection(int[] nums1, int[] nums2) {
        return new Method1.Solution().intersection(nums1, nums2);
    }

    public int[] intersectionV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().intersection(nums1, nums2);
    }

    public int[] intersectionV3(int[] nums1, int[] nums2) {
        return new Method3.Solution().intersection(nums1, nums2);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 先从 s[x] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 两数组的去重交集。双重循环配对数为 $O(nm)$。值域或哈希可 $O(1)$ 查询。 把一边放入集合，扫另一边并在命中后删除以免重复。代码直接求两集合之交。 我们先用哈希表或者一个长度为 $1001$ 的数组 $s$ 记录数组 $nums1$ 中出现的元素，然后遍历数组 $nums2$ 中每个元素，如果元素 $x$ 在 $s$ 中，那么将 $x$ 加入答案，并且从 $s$ 中移除 $x$。 遍历结束后，返回答案数组即可。
     * 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0349.Intersection%20of%20Two%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] intersection(int[] nums1, int[] nums2) {
                boolean[] s = new boolean[1001];
                for (int x : nums1) {
                    s[x] = true;
                }
                List<Integer> ans = new ArrayList<>();
                for (int x : nums2) {
                    if (s[x]) {
                        ans.add(x);
                        s[x] = false;
                    }
                }
                return ans.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    /**
     * 解法 2 · 排序 + 双指针
     * By sorting both arrays, we can use two pointers to efficiently find common elements. We advance the pointer pointing to the smaller element. When both pointers point to equal elements, we found an intersection. We skip duplicates to ensure each element appears only once in the result.
     * 时间: O(n log n + m log m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-arrays.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] intersection(int[] nums1, int[] nums2) {
                // 先把 nums1 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums1);
                Arrays.sort(nums2);

                List<Integer> res = new ArrayList<>();
                int i = 0, j = 0;

                while (i < nums1.length && j < nums2.length) {
                    while (j < nums2.length && nums2[j] < nums1[i]) {
                        j++;
                    }
                    if (j < nums2.length) {
                        if (nums1[i] == nums2[j]) {
                            res.add(nums1[i]);
                        }
                        i++;
                        while (i < nums1.length && nums1[i] == nums1[i - 1]) {
                            i++;
                        }
                    }
                }

                return res.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * We use a hash map to track which elements from `nums1` we have seen. We mark each element with value `1`. When iterating through `nums2`, if we find a marked element, we add it to the result and set its value to `0` to prevent duplicates.
     * 时间: O(n + m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-arrays.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] intersection(int[] nums1, int[] nums2) {
                Map<Integer, Integer> seen = new HashMap<>();
                for (int num : nums1) {
                    // 1. 样例 1 中，观察本行执行后 seen 的变化（节选）  {1:1} → {1:1,2:1} → {1:1,2:1} → {1:1,2:1}。
                    seen.put(num, 1);
                }

                List<Integer> res = new ArrayList<>();
                for (int num : nums2) {
                    // 2. 查 seen 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if (seen.getOrDefault(num, 0) == 1) {
                        seen.put(num, 0);
                        res.add(num);
                    }
                }

                return res.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(349, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":349,\"name\":\"intersection\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,1],[2,2]],\"expected\":[2]},{\"inputs\":[[4,9,5],[9,4,9,8,4]],\"expected\":[9,4]}]}";
}
