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
                    int mid = (left + right) >> 1;
                    if (arr[mid] - mid - 1 >= k) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return arr[left - 1] + k - (arr[left - 1] - (left - 1) - 1);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return result` 给出了这一版最终取值的位置。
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
                        if (missed >= k) {
                            return k;
                        }
                    } else {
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
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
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
                max = Math.max(max, i);
            }
            int missed = 0;
            for (int i = 1; i <= max; i++) {
                if (!set.contains(i)) {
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
