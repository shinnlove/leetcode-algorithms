package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 1925 · 统计平方和三元组的数目 / Count Square Sum Triples · Easy
 * 配套笔记  ../LT_1925_数学与数论_统计平方和三元组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → 2
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1272
 * https://leetcode.cn/problems/count-square-sum-triples/
 * 枚举、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1925.Count%20Square%20Sum%20Triples/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1925.%20Count%20Square%20Sum%20Triples
 */
public class LT1925CountSquareSumTriples {
    public int countTriples(int n) {
        return new Method1.Solution().countTriples(n);
    }

    public int countTriplesV2(int n) {
        return new Method2.Solution().countTriples(n);
    }

    /**
     * 解法 1 · 枚举
     * $n$ 通常不超过 $250$，枚举 $a,b$ 再检验 $a^2+b^2$ 是否为不超过 $n$ 的完全平方，次数为 $O(n^2)$，可以接受。 对每个数对取整数平方根 $c$，若 $c· c$ 还原且 $c≤ n$ 则计入。 $a$、 $b$ 独立枚举，故 $(a,b,c)$ 与 $(b,a,c)$ 均统计。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1925.Count%20Square%20Sum%20Triples/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countTriples(int n) {
                int ans = 0;
                for (int a = 1; a < n; a++) {
                    for (int b = 1; b < n; b++) {
                        int x = a * a + b * b;
                        int c = (int) Math.sqrt(x);
                        if (c <= n && c * c == x) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                            ans++;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1925.%20Count%20Square%20Sum%20Triples
     */
    public static class Method2 {
        public static class Solution {
          public int countTriples(int n) {
            int ans = 0;
            Set<Integer> squared = new HashSet<>();

            for (int i = 1; i <= n; ++i)
              squared.add(i * i);

            for (final int a : squared)
              for (final int b : squared)
                if (squared.contains(a + b))
                  ++ans;

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1925, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1925,\"name\":\"countTriples\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":2},{\"inputs\":[10],\"expected\":4}]}";
}
