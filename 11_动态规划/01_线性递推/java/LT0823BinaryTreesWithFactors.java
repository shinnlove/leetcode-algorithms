package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.Arrays;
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
 * LeetCode 823 · 带因子的二叉树 / Binary Trees With Factors · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #1560
 * https://leetcode.cn/problems/binary-trees-with-factors/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0823.Binary%20Trees%20With%20Factors/README.md
 */
public class LT0823BinaryTreesWithFactors {
    public int numFactoredBinaryTrees(int[] arr) {
        return new Method1.Solution().numFactoredBinaryTrees(arr);
    }

    /**
     * 解法 1 · 动态规划
     * 以数组中的数为结点、且孩子之积等于父结点，统计可构成的带标号二叉树。数组长度 $≤ 1000$，值互不相同，应按值从小到大构造，以便孩子先于父亲算完。 令 $f[i]$ 为以 $arr[i]$ 为根的方案数，枚举左孩子 $b$，若 $a/b$ 也在数组中则累加 $f[b]· f[c]$。每个结点至少有一种单结点树，最后对 $f$ 求和取模。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0823.Binary%20Trees%20With%20Factors/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numFactoredBinaryTrees(int[] arr) {
                final int mod = (int) 1e9 + 7;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr);
                int n = arr.length;
                long[] f = new long[n];
                Arrays.fill(f, 1);
                Map<Integer, Integer> idx = new HashMap<>(n);
                for (int i = 0; i < n; ++i) {
                    idx.put(arr[i], i);
                }
                for (int i = 0; i < n; ++i) {
                    int a = arr[i];
                    for (int j = 0; j < i; ++j) {
                        int b = arr[j];
                        if (a % b == 0) {
                            int c = a / b;
                            if (idx.containsKey(c)) {
                                int k = idx.get(c);
                                f[i] = (f[i] + f[j] * f[k]) % mod;
                            }
                        }
                    }
                }
                long ans = 0;
                for (long v : f) {
                    ans = (ans + v) % mod;
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划、哈希表、排序、递归
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0823_binary_trees_with_factors/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private Map<Integer, Long> dp = new HashMap<>();
            private Map<Integer, Integer> nums = new HashMap<>();
            private static final int MOD = (int) 1e9 + 7;

            public int numFactoredBinaryTrees(int[] arr) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr);
                for (int i = 0; i < arr.length; i++) {
                    nums.put(arr[i], i);
                }
                long ans = 0;
                for (int i = arr.length - 1; i >= 0; i--) {
                    ans = (ans % MOD + recursion(arr, arr[i], i) % MOD) % MOD;
                }
                return (int) ans;
            }

            private long recursion(int[] arr, int v, int idx) {
                if (dp.containsKey(v)) {
                    return dp.get(v);
                }
                long ret = 1;
                for (int i = 0; i < idx; i++) {
                    int child = arr[i];
                    if (v % child == 0 && nums.containsKey(v / child)) {
                        ret +=
                                (recursion(arr, child, nums.get(arr[i]))
                                                % MOD
                                                * recursion(arr, v / child, nums.get(v / child))
                                                % MOD)
                                        % MOD;
                    }
                }
                dp.put(v, ret);
                return ret;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(823, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":823,\"name\":\"numFactoredBinaryTrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4]],\"expected\":3},{\"inputs\":[[2,4,5,10]],\"expected\":7}]}";
}
