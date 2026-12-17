package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Arrays;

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
 * LeetCode 954 · 二倍数对数组 / Array of Doubled Pairs · Medium
 * 配套笔记  ../LT_0954_数组与哈希_二倍数对数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,3,6]] → false
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1783
 * https://leetcode.cn/problems/array-of-doubled-pairs/
 * 哈希表 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0954.Array%20of%20Doubled%20Pairs/README.md
 */
public class LT0954ArrayOfDoubledPairs {
    public boolean canReorderDoubled(int[] arr) {
        return new Method1.Solution().canReorderDoubled(arr);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 把数组重排成每项都是前一项的两倍。 $0$ 只能与 $0$ 配对，奇数个则失败。其余应按绝对值从小到大匹配：较小的 $x$ 必须能在 $2x$ 上找到足够次数，否则大数可能已被更小的数占用。计数表记录剩余次数。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0954.Array%20of%20Doubled%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canReorderDoubled(int[] arr) {
                Map<Integer, Integer> freq = new HashMap<>();
                for (int v : arr) {
                    // 1. 查 freq 时，键 v 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    freq.put(v, freq.getOrDefault(v, 0) + 1);
                }
                // 2. 查 freq 时，键 0 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                if ((freq.getOrDefault(0, 0) & 1) != 0) {
                    return false;
                }
                List<Integer> keys = new ArrayList<>(freq.keySet());
                keys.sort(Comparator.comparingInt(Math::abs));
                for (int k : keys) {
                    // 3. 查 freq 时，键 k << 1 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if (freq.getOrDefault(k << 1, 0) < freq.get(k)) {
                        return false;
                    }
                    freq.put(k << 1, freq.getOrDefault(k << 1, 0) - freq.get(k));
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0954_array_of_doubled_pairs/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean canReorderDoubled(int[] arr) {
                int max = Math.max(0, Arrays.stream(arr).max().getAsInt());
                int min = Math.min(0, Arrays.stream(arr).min().getAsInt());
                int[] positive = new int[max + 1];
                int[] negative = new int[-min + 1];
                for (int a : arr) {
                    if (a < 0) {
                        // 1. negative 以 -a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        negative[-a]++;
                    } else {
                        // 2. positive 以 a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        positive[a]++;
                    }
                }
                if (positive[0] % 2 != 0) {
                    return false;
                }
                return validateFrequencies(positive, max) && validateFrequencies(negative, -min);
            }

            private boolean validateFrequencies(int[] frequencies, int limit) {
                for (int i = 0; i <= limit; i++) {
                    if (frequencies[i] == 0) {
                        continue;
                    }
                    if (2 * i > limit || frequencies[2 * i] < frequencies[i]) {
                        return false;
                    }
                    frequencies[2 * i] -= frequencies[i];
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(954, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":954,\"name\":\"canReorderDoubled\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,3,6]],\"expected\":false},{\"inputs\":[[2,1,2,6]],\"expected\":false},{\"inputs\":[[4,-2,2,-4]],\"expected\":true}]}";
}
