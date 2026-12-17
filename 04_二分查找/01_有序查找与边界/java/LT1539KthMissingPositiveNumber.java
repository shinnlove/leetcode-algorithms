package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 1539 · 第 k 个缺失的正整数 / Kth Missing Positive Number · Easy
 * 配套笔记  ../LT_1539_二分查找_第_k_个缺失的正整数.md
 * 下标与值的差表示缺失数量。
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,4,7,11],5] → 9
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #225
 * https://leetcode.cn/problems/kth-missing-positive-number/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1539.Kth%20Missing%20Positive%20Number/README.md
 */
public class LT1539KthMissingPositiveNumber {
    public int findKthPositive(int[] arr, int k) {
        return new Method1.Solution().findKthPositive(arr, k);
    }

    /**
     * 解法 1 · 二分查找
     * 有序正数组中求第 $k$ 个缺失正整数。线性扫描在 $n$ 与 $k$ 同阶时可行，但缺失个数 $arr[i]-i-1$ 随 $i$ 单调，适合二分。 若 $arr[0]>k$，答案就是 $k$。否则二分第一个「缺失数 $≥ k$」的位置 $left$，其左侧 $arr[left-1]$ 处已缺失 $arr[left-1]-(left-1)-1$ 个，再向后补 $k$ 与该值的差即可。 arr[i]-(i+1) 是到当前位置为止缺少的正整数数量。找该数量第一次达到 k 的位置，再由前一位置与剩余缺失数计算答案；也可化简为 left+k。
     * 时间 O(log n)，辅助空间 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1539.Kth%20Missing%20Positive%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findKthPositive(int[] arr, int k) {
                if (arr[0] > k) {
                    return k;
                }
                int left = 0, right = arr.length;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (arr[mid] - mid - 1 >= k) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return arr[left - 1] + k - (arr[left - 1] - (left - 1) - 1);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 线性补缺 O(n)；按缺失个数二分 O(log n)，均可只用 O(1) 指针空间。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1539_kth_missing_positive_number/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findKthPositive(int[] arr, int k) {
                int missed = 0;
                for (int i = 0; i < arr.length; i++) {
                    if (i == 0) {
                        missed += arr[0] - 1;
                        // 1. 边界自测  令 missed 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                        if (missed >= k) {
                            return k;
                        }
                    } else {
                        // 2. 样例 1 中，观察本行执行后 missed 的变化（节选）  1 → 1 → 3 → 6。
                        missed += arr[i] - arr[i - 1] - 1;
                        if (missed >= k) {
                            missed -= arr[i] - arr[i - 1] - 1;
                            int result = arr[i - 1];
                            while (missed++ < k) {
                                result++;
                            }
                            return result;
                        }
                    }
                }
                int result = arr[arr.length - 1];
                while (missed++ < k) {
                    result++;
                }
                return result;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * 线性补缺 O(n)；按缺失个数二分 O(log n)，均可只用 O(1) 指针空间。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1539.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Space: O(n)
         * Time: O(n)
         */
        public int findKthPositive(int[] arr, int k) {
            Set<Integer> set = new HashSet<>();
            int max = 0;
            for (int i : arr) {
                set.add(i);
                // 1. max 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
                max = Math.max(max, i);
            }
            int missed = 0;
            for (int i = 1; i <= max; i++) {
                if (!set.contains(i)) {
                    // 2. 样例 1 中，观察本行执行后 missed 的变化（节选）  1 → 2 → 3 → 4。
                    missed++;
                }
                if (missed == k) {
                    return i;
                }
            }
            while (missed++ < k) {
                max++;
            }
            return max;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1539, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1539,\"name\":\"findKthPositive\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,4,7,11],5],\"expected\":9},{\"inputs\":[[1,2,3,4],2],\"expected\":6}]}";
}
