package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 1287 · 有序数组中出现次数超过25%的元素 / Element Appearing More Than 25% In Sorted Array · Easy
 * 配套笔记  ../LT_1287_数组与哈希_有序数组中出现次数超过25%的元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,6,6,6,6,7,10]] → 6
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #761
 * https://leetcode.cn/problems/element-appearing-more-than-25-in-sorted-array/
 * 遍历、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1287.Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1287.%20Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array
 */
public class LT1287ElementAppearingMoreThan25InSortedArray {
    public int findSpecialInteger(int[] arr) {
        return new Method1.Solution().findSpecialInteger(arr);
    }

    public int findSpecialIntegerV2(int[] arr) {
        return new Method2.Solution().findSpecialInteger(arr);
    }

    /**
     * 解法 1 · 遍历
     * 有序数组中必有元素出现超过 $25\%$，即跨度至少 $⌊ n/4 ⌋$。若 $arr[i]=arr[i+⌊ n/4 ⌋]$，该值已覆盖足够长度。从左扫描第一次命中即可，利用有序把计数变成下标比较。 我们从头开始遍历数组 $arr$，对于每个元素 $arr[i]$，我们检查 $arr[i]$ 是否等于 $arr[i + ≤ft⌊ \frac{n}{4} \right⌋]$，其中 $n$ 是数组的长度。如果等于，那么 $arr[i]$ 就是我们要找的元素，直接返回即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1287.Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findSpecialInteger(int[] arr) {
                for (int i = 0;; ++i) {
                    if (arr[i] == (arr[i + (arr.length >> 2)])) {
                        return arr[i];
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 ，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1287.%20Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int findSpecialInteger(int[] arr) {
            final int n = arr.length;
            final int quarter = n / 4;

            for (int i = 0; i < n - quarter; ++i)
              if (arr[i] == arr[i + quarter])
                return arr[i];

            throw new IllegalArgumentException();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1287, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1287,\"name\":\"findSpecialInteger\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,6,6,6,6,7,10]],\"expected\":6},{\"inputs\":[[1,1]],\"expected\":1}]}";
}
