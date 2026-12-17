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
 * LeetCode 1534 · 统计好三元组 / Count Good Triplets · Easy
 * 配套笔记  ../LT_1534_数组与哈希_统计好三元组.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,0,1,1,9,7],7,2,3] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #977
 * https://leetcode.cn/problems/count-good-triplets/
 * 枚举、回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1534.Count%20Good%20Triplets/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1534.%20Count%20Good%20Triplets
 */
public class LT1534CountGoodTriplets {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        return new Method1.Solution().countGoodTriplets(arr, a, b, c);
    }

    public int countGoodTripletsV2(int[] arr, int a, int b, int c) {
        return new Method2.Solution().countGoodTriplets(arr, a, b, c);
    }

    /**
     * 解法 1 · 枚举
     * 统计满足三组绝对值约束的下标三元组。 $n≤ 100$，三重循环约 $10^6$ 次比较，足以通过。 按 $i<j<k$ 枚举即可直接套用三个不等式，不必预处理。约束彼此独立，没有值得再换数据结构的单调性。
     * 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1534.Count%20Good%20Triplets/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countGoodTriplets(int[] arr, int a, int b, int c) {
                int n = arr.length;
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        for (int k = j + 1; k < n; ++k) {
                            if (Math.abs(arr[i] - arr[j]) <= a && Math.abs(arr[j] - arr[k]) <= b
                                && Math.abs(arr[i] - arr[k]) <= c) {
                                ++ans;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 回溯
     * 时间 O(n^3)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1534.%20Count%20Good%20Triplets
     */
    public static class Method2 {
        public static class Solution {
          public int countGoodTriplets(int[] arr, int a, int b, int c) {
            int ans = 0;
            for (int i = 0; i < arr.length; ++i)
              // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
              for (int j = i + 1; j < arr.length; ++j)
                for (int k = j + 1; k < arr.length; ++k)
                  if (Math.abs(arr[i] - arr[j]) <= a && //
                      Math.abs(arr[j] - arr[k]) <= b && //
                      Math.abs(arr[i] - arr[k]) <= c)
                    ++ans;
            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1534, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1534,\"name\":\"countGoodTriplets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,0,1,1,9,7],7,2,3],\"expected\":4},{\"inputs\":[[1,1,2,2,3],0,0,1],\"expected\":0}]}";
}
