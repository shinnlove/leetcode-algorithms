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
 * LeetCode 1213 · 三个有序数组的交集 / Intersection of Three Sorted Arrays · Easy
 * 配套笔记  ../LT_1213_二分查找_三个有序数组的交集.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],[1,2,5,7,9],[1,3,4,5,8]] → [1,5]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1474
 * https://leetcode.cn/problems/intersection-of-three-sorted-arrays/
 * 计数、二分查找、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1213.Intersection%20of%20Three%20Sorted%20Arrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-three-sorted-arrays.md
 */
public class LT1213IntersectionOfThreeSortedArrays {
    public List<Integer> arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
        return new Method1.Solution().arraysIntersection(arr1, arr2, arr3);
    }

    public List<Integer> arraysIntersectionV2(int[] arr1, int[] arr2, int[] arr3) {
        return new Method2.Solution().arraysIntersection(arr1, arr2, arr3);
    }

    public int[] arraysIntersectionV3(int[] arr1, int[] arr2, int[] arr3) {
        return new Method3.Solution().arraysIntersection(arr1, arr2, arr3);
    }

    /**
     * 解法 1 · 计数
     * 三数组均已有序且长度不超过 $1000$，值域在 $2000$ 以内。将三个数组一并计数后，值为 $3$ 的元素即公共元素；因各数组内部元素互不相同，该计数不会被同一数组重复抬高。按 $arr1$ 的顺序输出即可保持升序。
     * 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为数组的长度和数组中数字的范围。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1213.Intersection%20of%20Three%20Sorted%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
                List<Integer> ans = new ArrayList<>();
                int[] cnt = new int[2001];
                for (int x : arr1) {
                    ++cnt[x];
                }
                for (int x : arr2) {
                    ++cnt[x];
                }
                for (int x : arr3) {
                    if (++cnt[x] == 3) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,5]。
                        ans.add(x);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 计数需要与值域成正比的额外数组。三个数组已有序，可在 $arr2$、 $arr3$ 上二分判断 $arr1$ 的每个值是否存在，额外空间降为常数，时间变为 $O(n log n)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1213.Intersection%20of%20Three%20Sorted%20Arrays/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
                List<Integer> ans = new ArrayList<>();
                for (int x : arr1) {
                    int i = Arrays.binarySearch(arr2, x);
                    int j = Arrays.binarySearch(arr3, x);
                    if (i >= 0 && j >= 0) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,5]。
                        ans.add(x);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * 时间: O(n + m + k) 空间: O(n + m + k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-three-sorted-arrays.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int[] arr : new int[][] { arr1, arr2, arr3 }) {
                    for (int num : arr) {
                        // 1. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        count.put(num, count.getOrDefault(num, 0) + 1);
                    }
                }

                List<Integer> res = new ArrayList<>();
                for (int num : arr1) {
                    if (count.get(num) == 3) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [1] → [1,5]。
                        res.add(num);
                    }
                }
                return res.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1213, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1213,\"name\":\"arraysIntersection\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],[1,2,5,7,9],[1,3,4,5,8]],\"expected\":[1,5]},{\"inputs\":[[197,418,523,876,1356],[501,880,1593,1710,1870],[521,682,1337,1395,1764]],\"expected\":[]}]}";
}
