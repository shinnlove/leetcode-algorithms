package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1868 · 两个行程编码数组的积 / Product of Two Run-Length Encoded Arrays · Medium
 * 配套笔记  ../LT_1868_双指针_两个行程编码数组的积.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,3]],[[6,3],[3,3]]] → [[6,6]]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1823
 * https://leetcode.cn/problems/product-of-two-run-length-encoded-arrays/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1868.Product%20of%20Two%20Run-Length%20Encoded%20Arrays/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1868.%20Product%20of%20Two%20Run-Length%20Encoded%20Arrays
 */
public class LT1868ProductOfTwoRunLengthEncodedArrays {
    public List<List<Integer>> findRLEArray(int[][] encoded1, int[][] encoded2) {
        return new Method1.Solution().findRLEArray(encoded1, encoded2);
    }

    public List<List<Integer>> findRLEArrayV2(int[][] encoded1, int[][] encoded2) {
        return new Method2.Solution().findRLEArray(encoded1, encoded2);
    }

    /**
     * 解法 1 · 双指针
     * 两段行程编码表示等长数组，求对应位置乘积后再压缩。若先展开再相乘，长度可达 $10^9$，无法物化。 双指针对齐两段：每次取剩余频次的较小值 $f$，产生一段乘积 $v$，能与答案末段合并则合并。同时扣减两侧频次，耗尽则推进指针。全程只扫描编码本身。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1868.Product%20of%20Two%20Run-Length%20Encoded%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> findRLEArray(int[][] encoded1, int[][] encoded2) {
                List<List<Integer>> ans = new ArrayList<>();
                int j = 0;
                for (var e : encoded1) {
                    int vi = e[0], fi = e[1];
                    // 边界自测  令 fi 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (fi > 0) {
                        int f = Math.min(fi, encoded2[j][1]);
                        int v = vi * encoded2[j][0];
                        int m = ans.size();
                        if (m > 0 && ans.get(m - 1).get(0) == v) {
                            ans.get(m - 1).set(1, ans.get(m - 1).get(1) + f);
                        } else {
                            ans.add(new ArrayList<>(List.of(v, f)));
                        }
                        fi -= f;
                        encoded2[j][1] -= f;
                        if (encoded2[j][1] == 0) {
                            ++j;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合与位运算
     * 时间 O(／encoded1／ + ／encoded2／)，空间 O(／encoded1／ + ／encoded2／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1868.%20Product%20of%20Two%20Run-Length%20Encoded%20Arrays
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> findRLEArray(int[][] encoded1, int[][] encoded2) {
            List<List<Integer>> ans = new ArrayList<>();
            int i = 0; // encoded1's index
            int j = 0; // encodes2's index

            while (i < encoded1.length && j < encoded2.length) {
              final int mult = encoded1[i][0] * encoded2[j][0];
              final int minFreq = Math.min(encoded1[i][1], encoded2[j][1]);
              if (!ans.isEmpty() && mult == ans.get(ans.size() - 1).get(0))
                ans.get(ans.size() - 1).set(1, ans.get(ans.size() - 1).get(1) + minFreq);
              else
                ans.add(Arrays.asList(mult, minFreq));
              encoded1[i][1] -= minFreq;
              encoded2[j][1] -= minFreq;
              if (encoded1[i][1] == 0)
                ++i;
              if (encoded2[j][1] == 0)
                ++j;
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 位运算
     * 时间 O(／encoded1／ + ／encoded2／)，空间 O(／encoded1／ + ／encoded2／)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1868.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Credit: https://leetcode.com/problems/product-of-two-run-length-encoded-arrays/
         */
        public List<List<Integer>> findRLEArray(int[][] encoded1, int[][] encoded2) {
            // local progress in the current intervals
            int pointer1 = 0;
            int pointer2 = 0;

            // global progress in the overall encoded arrays
            int index1 = 0;
            int index2 = 0;

            List<List<Integer>> result = new ArrayList<>();
            while (index1 < encoded1.length && index2 < encoded2.length) {
                int freq1 = encoded1[index1][1] - pointer1;
                int freq2 = encoded2[index2][1] - pointer2;
                // choose smaller one as the step size
                int freq = Math.min(freq1, freq2);

                // update the local progress in the intervals
                pointer1 += freq;
                pointer2 += freq;

                int product = encoded1[index1][0] * encoded2[index2][0];

                // 样例 1 中，观察本行执行后 size 的变化（节选）  0 → 1。
                int size = result.size();
                // if the current product is the same as the most recent one in the result,
                // concatenate it
                if (size > 0 && result.get(size - 1).get(0) == product) {
                    freq += result.get(size - 1).get(1);
                    result.remove(size - 1);
                }
                result.add(Arrays.asList(product, freq));

                // check if global progress is moving forward
                if (pointer1 == encoded1[index1][1]) {
                    index1++;
                    pointer1 = 0;
                }

                if (pointer2 == encoded2[index2][1]) {
                    index2++;
                    pointer2 = 0;
                }
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1868, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1868,\"name\":\"findRLEArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[2,3]],[[6,3],[3,3]]],\"expected\":[[6,6]]},{\"inputs\":[[[1,3],[2,1],[3,2]],[[2,3],[3,3]]],\"expected\":[[2,3],[6,1],[9,2]]}]}";
}
