package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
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
 * LeetCode 1460 · 通过翻转子数组使两个数组相等 / Make Two Arrays Equal by Reversing Subarrays · Easy
 * 配套笔记  ../LT_1460_数组与哈希_通过翻转子数组使两个数组相等.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,4,1,3]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1900
 * https://leetcode.cn/problems/make-two-arrays-equal-by-reversing-subarrays/
 * 排序、计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
 */
public class LT1460MakeTwoArraysEqualByReversingSubarrays {
    public boolean canBeEqual(int[] target, int[] arr) {
        return new Method1.Solution().canBeEqual(target, arr);
    }

    public boolean canBeEqualV2(int[] target, int[] arr) {
        return new Method2.Solution().canBeEqual(target, arr);
    }

    /**
     * 解法 1 · 排序
     * 任意子数组翻转等价于可以任意重排。 $n≤ 1000$，两数组排序后相等当且仅当能互变。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canBeEqual(int[] target, int[] arr) {
                // 直接重排 target 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(target);
                Arrays.sort(arr);
                return Arrays.equals(target, arr);
            }
        }
    }

    /**
     * 解法 2 · 计数
     * 方法一花费 $O(n log n)$。值域仅为 $1$～ $1000$，比较频次即可，线性判定。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 arr 的长度，而 M 是数组元素的范围，本题中 M = 1001。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canBeEqual(int[] target, int[] arr) {
                int[] cnt1 = new int[1001];
                int[] cnt2 = new int[1001];
                for (int v : target) {
                    // 1. cnt1 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt1[v];
                }
                for (int v : arr) {
                    // 2. cnt2 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt2[v];
                }
                return Arrays.equals(cnt1, cnt2);
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1460.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean canBeEqual(int[] target, int[] arr) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int num : target) {
                // 查 map 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
            for (int num : arr) {
                map.put(num, map.getOrDefault(num, 0) - 1);
            }
            for (int key : map.keySet()) {
                if (map.get(key) != 0) {
                    return false;
                }
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1460, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1460,\"name\":\"canBeEqual\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],[2,4,1,3]],\"expected\":true},{\"inputs\":[[7],[7]],\"expected\":true},{\"inputs\":[[3,7,9],[3,7,11]],\"expected\":false}]}";
}
