package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 923 · 三数之和的多种可能 / 3Sum With Multiplicity · Medium
 * 配套笔记  ../LT_0923_双指针_三数之和的多种可能.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,3,4,4,5,5],8] → 20
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1078
 * https://leetcode.cn/problems/3sum-with-multiplicity/
 * 计数 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0923.3Sum%20With%20Multiplicity/README.md
 */
public class LT09233sumWithMultiplicity {
    public int threeSumMulti(int[] arr, int target) {
        return new Method1.Solution().threeSumMulti(arr, target);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 求三元组之和等于 $target$ 的方案数，值域 $[0,100]$， $n≤ 3000$。枚举三个下标为立方级，偏紧。先计数，再枚举 $i<j$，第三个数 $c=target-a-b$ 必须在 $j$ 之后。 枚举 $j$ 时先把当前 $b$ 从计数中减掉，再用表 $O(1)$ 取右侧 $c$ 的个数。
     * 时间复杂度 O(n^2)，空间复杂度 O(C)。其中 n 为数组 arr 的长度，而 C 为数组 arr 中元素的最大值，本题中 C = 100。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0923.3Sum%20With%20Multiplicity/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int threeSumMulti(int[] arr, int target) {
                final int mod = (int) 1e9 + 7;
                int[] cnt = new int[101];
                for (int x : arr) {
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                int n = arr.length;
                int ans = 0;
                for (int j = 0; j < n; ++j) {
                    // 2. cnt 以 arr[j] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    --cnt[arr[j]];
                    for (int i = 0; i < j; ++i) {
                        int c = target - arr[i] - arr[j];
                        if (c >= 0 && c < cnt.length) {
                            // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 4 → 6。
                            ans = (ans + cnt[c]) % mod;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/923.%203Sum%20With%20Multiplicity
     */
    public static class Method2 {
        public static class Solution {
          public int threeSumMulti(int[] arr, int target) {
            final int MOD = 1_000_000_007;
            int ans = 0;
            Map<Integer, Integer> count = new HashMap<>();

            for (final int a : arr)
              // count 用 a 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(a, 1, Integer::sum);

            for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
              final int i = entry.getKey();
              final int x = entry.getValue();
              for (Map.Entry<Integer, Integer> entry2 : count.entrySet()) {
                final int j = entry2.getKey();
                final int y = entry2.getValue();
                final int k = target - i - j;
                if (!count.containsKey(k))
                  continue;
                if (i == j && j == k)
                  ans = (int) ((ans + (long) x * (x - 1) * (x - 2) / 6) % MOD);
                else if (i == j && j != k)
                  ans = (int) ((ans + (long) x * (x - 1) / 2 * count.get(k)) % MOD);
                else if (i < j && j < k)
                  ans = (int) ((ans + (long) x * y * count.get(k)) % MOD);
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(923, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":923,\"name\":\"threeSumMulti\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2,2,3,3,4,4,5,5],8],\"expected\":20},{\"inputs\":[[1,1,2,2,2,2],5],\"expected\":12}]}";
}
