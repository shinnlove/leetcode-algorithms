package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3867 · 数对的最大公约数之和 / Sum of GCD of Formed Pairs · Medium
 * 02_双指针 / 01_相向与同向指针 · 全局 #1237
 * https://leetcode.cn/problems/sum-of-gcd-of-formed-pairs/
 * 模拟、前缀和, 排序, 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3867.Sum%20of%20GCD%20of%20Formed%20Pairs/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-gcd-of-formed-pairs.cpp
 */
public class LT3867SumOfGcdOfFormedPairs {
    public long gcdSum(int[] nums) {
        return new Method1.Solution().gcdSum(nums);
    }

    public long gcdSumV2(int[] nums) {
        return new Method2.Solution().gcdSum(nums);
    }

    /**
     * 解法 1 · 模拟
     * 先由前缀最大值构造 $prefixGcd$，排序后最小与最大配对应的 $\gcd$ 之和。 $n ≤ 10^5$，按定义做即可。 前缀最大值可在一次扫描中维护，同时算 $\gcd(nums[i],mx)$。 排序后第 $i$ 小与第 $i$ 大配对，奇数中间元丢弃。 配对次数为 $⌊ n/2 ⌋$。
     * 时间复杂度 O(n log M + n log n)，空间复杂度 O(n)。其中 n 是数组的长度，而 M 是数组中整数的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3867.Sum%20of%20GCD%20of%20Formed%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long gcdSum(int[] nums) {
                int n = nums.length;
                int[] prefixGcd = new int[n];
                int mx = 0;

                for (int i = 0; i < n; i++) {
                    int x = nums[i];
                    mx = Math.max(mx, x);
                    prefixGcd[i] = gcd(x, mx);
                }

                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(prefixGcd);

                long ans = 0;
                for (int i = 0; i < n / 2; i++) {
                    ans += gcd(prefixGcd[i], prefixGcd[n - i - 1]);
                }

                return ans;
            }

            private int gcd(int a, int b) {
                while (b != 0) {
                    int t = a % b;
                    a = b;
                    b = t;
                }
                return a;
            }
        }
    }

    /**
     * 解法 2 · 前缀和, 排序, 双指针
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(nlogr)，空间 O(n)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3801_3900/s3867_sum_of_gcd_of_formed_pairs/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long gcdSum(int[] nums) {
                int[] prefixGcd = new int[nums.length];
                int max = -1;
                for (int i = 0; i < nums.length; i++) {
                    max = Math.max(max, nums[i]);
                    prefixGcd[i] = gcd(max, nums[i]);
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(prefixGcd);
                long sum = 0;
                int i = 0;
                int j = nums.length - 1;
                while (i < j) {
                    sum += gcd(prefixGcd[i], prefixGcd[j]);
                    i++;
                    j--;
                }
                return sum;
            }

            private int gcd(int a, int b) {
                while (b != 0) {
                    int temp = b;
                    b = a % b;
                    a = temp;
                }
                return a;
            }
        }
    }


    /**
     * 解法 3 · 排序
     * 题目怎么说，我们就怎么做。把题目要求翻译成代码即可。
     * 时间复杂度：O(nlog U + nlog n)，其中 n 是 nums 的长度，U=max(nums)。计算一次 \gcd 需要 O(log U) 的时间。排序需要 O(nlog n) 的时间。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/178/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long gcdSum(int[] nums) {
                int n = nums.length;
                int[] pre = new int[n];
                int mx = 0;
                for (int i = 0; i < n; i++) {
                    int x = nums[i];
                    mx = Math.max(mx, x);
                    pre[i] = gcd(x, mx);
                }

                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(pre);
                long ans = 0;
                for (int i = 0; i < n / 2; i++) {
                    ans += gcd(pre[i], pre[n - 1 - i]);
                }
                return ans;
            }

            private int gcd(int a, int b) {
                while (a != 0) {
                    int tmp = a;
                    a = b % a;
                    b = tmp;
                }
                return b;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3867, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3867,\"name\":\"gcdSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,6,4]],\"expected\":2},{\"inputs\":[[3,6,2,8]],\"expected\":5}]}";
}
