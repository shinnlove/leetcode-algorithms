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
 * LeetCode 1497 · 检查数组对是否可以被 k 整除 / Check If Array Pairs Are Divisible by k · Medium
 * 配套笔记  ../LT_1497_数组与哈希_检查数组对是否可以被_k_整除.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,10,6,7,8,9],5] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1017
 * https://leetcode.cn/problems/check-if-array-pairs-are-divisible-by-k/
 * 统计余数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1497.Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1497.%20Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k
 */
public class LT1497CheckIfArrayPairsAreDivisibleByK {
    public boolean canArrange(int[] arr, int k) {
        return new Method1.Solution().canArrange(arr, k);
    }

    public boolean canArrangeV2(int[] arr, int k) {
        return new Method2.Solution().canArrange(arr, k);
    }

    /**
     * 解法 1 · 统计余数
     * 两数之和能被 $k$ 整除当且仅当余数之和为 $0$ 或 $k$。 $n≤ 10^5$，统计 $x\bmod k$ 的频次：余数 $0$ 必须成对，其余 $i$ 与 $k-i$ 个数须相等（ $k$ 为偶数时 $k/2$ 亦须成对，等式同样覆盖）。 两个数 $a$ 和 $b$ 的和能被 $k$ 整除，当且仅当这两个数分别对 $k$ 取模的结果之和能被 $k$ 整除。 因此，我们可以统计数组中每个数对 $k$ 取模的结果，即余数，记录在数组 $cnt$ 中。然后我们遍历数组 $cnt$，对于范围在 $[1,..k-1]$ 的每个数 $i$，如果 $cnt[i]$ 和 $cnt[k-i]$ 的值不相等，说明无法将数组中的数字分为 $n/2$ 对，使得每对数字的和都能被 $k$ 整除。如果 $cnt[0]$ 的值不是偶数，也说明无法将数组中的数字分为 $n/2$ 对，使得每对数字的和都能被 $k$ 整除。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1497.Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canArrange(int[] arr, int k) {
                // 两数之和能被 k 整除当且仅当余数之和为 0 或 k。 n\le 10^5，统计 x\bmod k 的频次：余数 0 必须成对，其余 i 与 k-i 个数须相等（ k 为偶数时 k/2 亦须成对，等式同样覆盖）。
                int[] cnt = new int[k];
                for (int x : arr) {
                    // cnt 以 (x % k + k) % k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[(x % k + k) % k];
                }
                for (int i = 1; i < k; ++i) {
                    if (cnt[i] != cnt[k - i]) {
                        return false;
                    }
                }
                return cnt[0] % 2 == 0;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1497.%20Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k
     */
    public static class Method2 {
        public static class Solution {
          public boolean canArrange(int[] arr, int k) {
            int[] count = new int[k];

            for (int a : arr) {
              a %= k;
              // count 以 a < 0 ? a + k : a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[a < 0 ? a + k : a];
            }

            if (count[0] % 2 != 0)
              return false;

            for (int i = 1; i <= k / 2; i++)
              if (count[i] != count[k - i])
                return false;

            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1497, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1497,\"name\":\"canArrange\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,10,6,7,8,9],5],\"expected\":true},{\"inputs\":[[1,2,3,4,5,6],7],\"expected\":true},{\"inputs\":[[1,2,3,4,5,6],10],\"expected\":false}]}";
}
