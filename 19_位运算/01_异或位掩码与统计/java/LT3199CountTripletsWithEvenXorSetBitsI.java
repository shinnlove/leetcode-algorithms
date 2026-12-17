package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 3199 · 用偶数异或设置位计数三元组 I / Count Triplets with Even XOR Set Bits I · Easy
 * 配套笔记  ../LT_3199_位运算_用偶数异或设置位计数三元组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1],[2],[3]] → 1
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1970
 * https://leetcode.cn/problems/count-triplets-with-even-xor-set-bits-i/
 * 位运算、哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3199.Count%20Triplets%20with%20Even%20XOR%20Set%20Bits%20I/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
 */
public class LT3199CountTripletsWithEvenXorSetBitsI {
    public int tripletCount(int[] a, int[] b, int[] c) {
        return new Method1.Solution().tripletCount(a, b, c);
    }

    public int tripletCountV2(int[] a, int[] b, int[] c) {
        return new Method2.Solution().tripletCount(a, b, c);
    }

    public int tripletCountV3(int[] a, int[] b, int[] c) {
        return new Method3.Solution().tripletCount(a, b, c);
    }

    /**
     * 解法 1 · 位运算
     * 统计 $a_i\oplus b_j\oplus c_k$ 的置位数为偶数的三元组。三重循环在长度同为 $n$ 时是 $O(n^3)$。 异或的置位数奇偶等于三个数各自置位数奇偶之和的奇偶，只需 $0/1$ 两个桶。 分别统计三个数组的 $bit\_count\bmod 2$，再枚举 $i,j,k\in\{0,1\}$，当 $i+j+k$ 为偶数时累加桶的乘积。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 a、 b、 c 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3199.Count%20Triplets%20with%20Even%20XOR%20Set%20Bits%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int tripletCount(int[] a, int[] b, int[] c) {
                int[] cnt1 = new int[2];
                int[] cnt2 = new int[2];
                int[] cnt3 = new int[2];
                for (int x : a) {
                    ++cnt1[Integer.bitCount(x) & 1];
                }
                for (int x : b) {
                    ++cnt2[Integer.bitCount(x) & 1];
                }
                for (int x : c) {
                    ++cnt3[Integer.bitCount(x) & 1];
                }
                int ans = 0;
                for (int i = 0; i < 2; ++i) {
                    for (int j = 0; j < 2; ++j) {
                        for (int k = 0; k < 2; ++k) {
                            if ((i + j + k) % 2 == 0) {
                                // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 0 → 1。
                                ans += cnt1[i] * cnt2[j] * cnt3[k];
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * 时间: O(n + d ^ 3 log m) 空间: O(d)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
     */
    public static class Method2 {
        public static class Solution {
            public int tripletCount(int[] a, int[] b, int[] c) {
                Map<Integer, Integer> countA = count(a), countB = count(b), countC = count(c);
                int res = 0;
                for (Map.Entry<Integer, Integer> ea : countA.entrySet()) {
                    for (Map.Entry<Integer, Integer> eb : countB.entrySet()) {
                        for (Map.Entry<Integer, Integer> ec : countC.entrySet()) {
                            int xor = ea.getKey() ^ eb.getKey() ^ ec.getKey();
                            if (Integer.bitCount(xor) % 2 == 0) {
                                res += ea.getValue() * eb.getValue() * ec.getValue();
                            }
                        }
                    }
                }
                return res;
            }

            private Map<Integer, Integer> count(int[] arr) {
                Map<Integer, Integer> map = new HashMap<>();
                for (int x : arr) {
                    // 查 map 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(x, map.getOrDefault(x, 0) + 1);
                }
                return map;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * 时间: O(n ^ 3 log m) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
     */
    public static class Method3 {
        public static class Solution {
            public int tripletCount(int[] a, int[] b, int[] c) {
                int res = 0;
                for (int x : a) {
                    for (int y : b) {
                        for (int z : c) {
                            if (Integer.bitCount(x ^ y ^ z) % 2 == 0) {
                                res++;
                            }
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3199, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3199,\"name\":\"tripletCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1],[2],[3]],\"expected\":1},{\"inputs\":[[1,1],[2,3],[1,5]],\"expected\":4}]}";
}
