package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;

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
 * LeetCode 3719 · 最长平衡子数组 I / Longest Balanced Subarray I · Medium
 * 配套笔记  ../LT_3719_前后缀与差分_最长平衡子数组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,4,3]] → 4
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1393
 * https://leetcode.cn/problems/longest-balanced-subarray-i/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3719.Longest%20Balanced%20Subarray%20I/README.md
 */
public class LT3719LongestBalancedSubarrayI {
    public int longestBalanced(int[] nums) {
        return new Method1.Solution().longestBalanced(nums);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 平衡只统计不同偶数与不同奇数的个数，重复值不应重复计数。约束允许 $O(n^2)$：固定左端点向右扫描，用集合记录已出现值，仅在首次出现时更新奇偶计数。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3719.Longest%20Balanced%20Subarray%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestBalanced(int[] nums) {
                int n = nums.length;
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    Set<Integer> vis = new HashSet<>();
                    int[] cnt = new int[2];
                    for (int j = i; j < n; ++j) {
                        if (vis.add(nums[j])) {
                            // 1. cnt 以 nums[j] & 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                            ++cnt[nums[j] & 1];
                        }
                        if (cnt[0] == cnt[1]) {
                            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, j - i + 1);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3719_longest_balanced_subarray_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int longestBalanced(int[] nums) {
                int n = nums.length;
                int maxVal = 0;
                for (int v : nums) {
                    // 1. 边界自测  令 v 恰好等于 maxVal，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (v > maxVal) {
                        maxVal = v;
                    }
                }
                int[] evenMark = new int[maxVal + 1];
                int[] oddMark = new int[maxVal + 1];
                int stampEven = 0;
                int stampOdd = 0;
                int ans = 0;
                for (int i = 0; i < n; i++) {
                    if (n - i <= ans) {
                        break;
                    }
                    stampEven++;
                    stampOdd++;
                    int distinctEven = 0;
                    int distinctOdd = 0;
                    for (int j = i; j < n; j++) {
                        int v = nums[j];
                        if ((v & 1) == 0) {
                            if (evenMark[v] != stampEven) {
                                evenMark[v] = stampEven;
                                // 2. 样例 1 中，观察本行执行后 distinctEven 的变化（节选）  1 → 2。
                                distinctEven++;
                            }
                        } else {
                            if (oddMark[v] != stampOdd) {
                                oddMark[v] = stampOdd;
                                distinctOdd++;
                            }
                        }
                        if (distinctEven == distinctOdd) {
                            int len = j - i + 1;
                            if (len > ans) {
                                ans = len;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3719, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3719,\"name\":\"longestBalanced\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,4,3]],\"expected\":4},{\"inputs\":[[3,2,2,5,4]],\"expected\":5},{\"inputs\":[[1,2,3,2]],\"expected\":3}]}";
}
