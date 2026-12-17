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
 * LeetCode 1394 · 找出数组中的幸运数 / Find Lucky Integer in an Array · Easy
 * 配套笔记  ../LT_1394_数组与哈希_找出数组中的幸运数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,3,4]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #940
 * https://leetcode.cn/problems/find-lucky-integer-in-an-array/
 * 计数、排序、Negative Marking
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1394.Find%20Lucky%20Integer%20in%20an%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-lucky-integer-in-an-array.md
 */
public class LT1394FindLuckyIntegerInAnArray {
    public int findLucky(int[] arr) {
        return new Method1.Solution().findLucky(arr);
    }

    public int findLuckyV2(int[] arr) {
        return new Method2.Solution().findLucky(arr);
    }

    public int findLuckyV3(int[] arr) {
        return new Method3.Solution().findLucky(arr);
    }

    /**
     * 解法 1 · 计数
     * 幸运数是出现次数等于自身的值，求最大者。计数后遍历键值对，留下 $x=v$ 的最大 $x$，没有则 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1394.Find%20Lucky%20Integer%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLucky(int[] arr) {
                int[] cnt = new int[501];
                for (int x : arr) {
                    // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                for (int x = cnt.length - 1; x > 0; --x) {
                    if (x == cnt[x]) {
                        return x;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * After sorting, identical numbers are grouped together. By traversing from right to left, we can count consecutive occurrences of each number. The first lucky integer we find (scanning from largest to smallest) is guaranteed to be the largest.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-lucky-integer-in-an-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int findLucky(int[] arr) {
                // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                int streak = 0;

                for (int i = arr.length - 1; i >= 0; i--) {
                    // 2. 样例 1 中，观察本行执行后 streak 的变化（节选）  1 → 1 → 1 → 2。
                    streak++;
                    if (i == 0 || arr[i] != arr[i - 1]) {
                        if (arr[i] == streak) {
                            return arr[i];
                        }
                        streak = 0;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · Negative Marking
     * If we can modify the input array, we can use it as a frequency counter without extra space. For a number `num`, we use index `num - 1` to store its frequency by making that position negative and decrementing it. After processing, a position `i` with value `-x` means the number `i + 1` appeared `x` times.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-lucky-integer-in-an-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int findLucky(int[] arr) {
                int n = arr.length;
                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 prev 的变化（节选）  0 → 1 → 2 → 3。
                    int prev = i, num = arr[i];
                    while (0 < num && num <= n) {
                        int nxt = arr[num - 1];
                        arr[num - 1] = Math.min(0, arr[num - 1]) - 1;
                        if (num - 1 <= i || num - 1 == prev) break;
                        prev = num - 1;
                        num = nxt;
                    }
                }

                for (int i = n - 1; i >= 0; i--) {
                    if (-arr[i] == i + 1) return i + 1;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1394, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1394,\"name\":\"findLucky\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,3,4]],\"expected\":2},{\"inputs\":[[1,2,2,3,3,3]],\"expected\":3},{\"inputs\":[[2,2,2,3,3]],\"expected\":-1},{\"inputs\":[[5]],\"expected\":-1},{\"inputs\":[[7,7,7,7,7,7,7]],\"expected\":7}]}";
}
