package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 1442 · 形成两个异或相等数组的三元组数目 / Count Triplets That Can Form Two Arrays of Equal XOR · Medium
 * 配套笔记  ../LT_1442_前后缀与差分_形成两个异或相等数组的三元组数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,1,6,7]] → 4
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1439
 * https://leetcode.cn/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/
 * 枚举、数学 + Bitwise XOR (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1442.Count%20Triplets%20That%20Can%20Form%20Two%20Arrays%20of%20Equal%20XOR/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-that-can-form-two-arrays-of-equal-xor.md
 */
public class LT1442CountTripletsThatCanFormTwoArraysOfEqualXor {
    public int countTriplets(int[] arr) {
        return new Method1.Solution().countTriplets(arr);
    }

    public int countTripletsV2(int[] arr) {
        return new Method2.Solution().countTriplets(arr);
    }

    /**
     * 解法 1 · 枚举
     * $a=b$ 等价于区间 $[i,k]$ 的异或为 $0$，此时 $j$ 可在 $(i,k]$ 中任取，共 $k-i$ 种。 $n≤ 300$，枚举左端 $i$ 与右端 $k$ 并维护异或前缀即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1442.Count%20Triplets%20That%20Can%20Form%20Two%20Arrays%20of%20Equal%20XOR/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countTriplets(int[] arr) {
                int ans = 0, n = arr.length;
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  2 → 3 → 1 → 6。
                    int s = arr[i];
                    for (int k = i + 1; k < n; ++k) {
                        s ^= arr[k];
                        if (s == 0) {
                            // 2. 本轮对 ans 的贡献是 k - i。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += k - i;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 数学 + Bitwise XOR (优化)
     * We can use prefix XOR to find subarrays with XOR equal to `0` in linear time. If `prefix[i] == prefix[k+1]`, then the XOR from index `i` to `k` is `0`. For each prefix value, we track how many times we have seen it and the sum of indices where it occurred. When we see the same prefix again at index `k`, the contribution to the result is `k * count - sum_of_indices`, where `count` is how many times this prefix appeared befor…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-that-can-form-two-arrays-of-equal-xor.md
     */
    public static class Method2 {
        public static class Solution {
            public int countTriplets(int[] arr) {
                int N = arr.length, res = 0, prefix = 0;
                Map<Integer, Integer> count = new HashMap<>(); // number of prefixes
                Map<Integer, Integer> indexSum = new HashMap<>(); // sum of indices with that prefix
                count.put(0, 1);

                for (int i = 0; i < N; i++) {
                    // 1. 样例 1 中，观察本行执行后 prefix 的变化（节选）  2 → 1 → 0 → 6。
                    prefix ^= arr[i];
                    if (count.containsKey(prefix)) {
                        // 2. 查 indexSum 时，键 prefix 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        res += i * count.get(prefix) - indexSum.getOrDefault(prefix, 0);
                    }
                    // 3. 查 count 时，键 prefix 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(prefix, count.getOrDefault(prefix, 0) + 1);
                    indexSum.put(prefix, indexSum.getOrDefault(prefix, 0) + i + 1);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1442, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1442,\"name\":\"countTriplets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,1,6,7]],\"expected\":4},{\"inputs\":[[1,1,1,1,1]],\"expected\":10},{\"inputs\":[[2,3]],\"expected\":0},{\"inputs\":[[1,3,5,7,9]],\"expected\":3},{\"inputs\":[[7,11,12,9,5,2,7,17,22]],\"expected\":8}]}";
}
