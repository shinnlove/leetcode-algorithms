package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;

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
 * LeetCode 1356 · 根据数字二进制下 1 的数目排序 / Sort Integers by The Number of 1 Bits · Easy
 * 配套笔记  ../LT_1356_位运算_根据数字二进制下_1_的数目排序.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3,4,5,6,7,8]] → [0,1,2,4,8,3,5,6,7]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1365
 * https://leetcode.cn/problems/sort-integers-by-the-number-of-1-bits/
 * 自定义排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1356.Sort%20Integers%20by%20The%20Number%20of%201%20Bits/README.md
 */
public class LT1356SortIntegersByTheNumberOf1Bits {
    public int[] sortByBits(int[] arr) {
        return new Method1.Solution().sortByBits(arr);
    }

    /**
     * 解法 1 · 自定义排序
     * 先按二进制中 $1$ 的个数升序，个数相同再按数值升序。自定义排序键 $(x.bit\_count(), x)$ 一次比较即可同时满足两级次序。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1356.Sort%20Integers%20by%20The%20Number%20of%201%20Bits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sortByBits(int[] arr) {
                int n = arr.length;
                for (int i = 0; i < n; ++i) {
                    arr[i] += Integer.bitCount(arr[i]) * 100000;
                }
                // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                for (int i = 0; i < n; ++i) {
                    arr[i] %= 100000;
                }
                return arr;
            }
        }
    }


    /**
     * 解法 2 · 位掩码、哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1356_sort_integers_by_the_number_of_1_bits/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[] sortByBits(int[] arr) {
                Map<Integer, List<Integer>> map = new HashMap<>();
                for (int num : arr) {
                    // 样例 1 中，观察本行执行后 count 的变化（节选）  0 → 1 → 1 → 2。
                    int count = Integer.bitCount(num);
                    map.putIfAbsent(count, new ArrayList<>());
                    map.get(count).add(num);
                }
                int[] result = new int[arr.length];
                int i = 0;
                for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                    List<Integer> list = entry.getValue();
                    Collections.sort(list);
                    for (int num : list) {
                        result[i++] = num;
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1356, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1356,\"name\":\"sortByBits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2,3,4,5,6,7,8]],\"expected\":[0,1,2,4,8,3,5,6,7]},{\"inputs\":[[1024,512,256,128,64,32,16,8,4,2,1]],\"expected\":[1,2,4,8,16,32,64,128,256,512,1024]},{\"inputs\":[[10000,10000]],\"expected\":[10000,10000]},{\"inputs\":[[2,3,5,7,11,13,17,19]],\"expected\":[2,3,5,17,7,11,13,19]},{\"inputs\":[[10,100,1000,10000]],\"expected\":[10,100,10000,1000]}]}";
}
