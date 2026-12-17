package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 873 · 最长的斐波那契子序列的长度 / Length of Longest Fibonacci Subsequence · Medium
 * 配套笔记  ../LT_0873_动态规划_最长的斐波那契子序列的长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8]] → 5
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1088
 * https://leetcode.cn/problems/length-of-longest-fibonacci-subsequence/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0873.Length%20of%20Longest%20Fibonacci%20Subsequence/README.md
 */
public class LT0873LengthOfLongestFibonacciSubsequence {
    public int lenLongestFibSubseq(int[] arr) {
        return new Method1.Solution().lenLongestFibSubseq(arr);
    }

    /**
     * 解法 1 · 动态规划
     * 在严格递增数组中找最长斐波那契子序列。 $n≤ 1000$，枚举前两项再向后跳可行，但对同一对结尾会重复。 令 $f[i][j]$ 为以 $arr[j],arr[i]$ 结尾的最长长度。若 $arr[i]-arr[j]$ 出现在 $j$ 之前，则可接在那对后面。长度至少为 $3$ 才更新答案。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0873.Length%20of%20Longest%20Fibonacci%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lenLongestFibSubseq(int[] arr) {
                int n = arr.length;
                int[][] f = new int[n][n];
                Map<Integer, Integer> d = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 d 的变化（节选）  {1:0} → {1:0,2:1} → {1:0,2:1,3:2} → {1:0,2:1,3:2,4:3}。
                    d.put(arr[i], i);
                    for (int j = 0; j < i; ++j) {
                        f[i][j] = 2;
                    }
                }
                int ans = 0;
                for (int i = 2; i < n; ++i) {
                    for (int j = 1; j < i; ++j) {
                        int t = arr[i] - arr[j];
                        Integer k = d.get(t);
                        if (k != null && k < j) {
                            // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i][j], f[j][k] + 1);
                            ans = Math.max(ans, f[i][j]);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划、双指针
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0873_length_of_longest_fibonacci_subsequence/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int lenLongestFibSubseq(int[] arr) {
                if (arr == null || arr.length < 3) {
                    return 0;
                }
                int len = arr.length;
                int[][] dp = new int[len][len];
                int ans = 0;
                for (int i = 2; i < len; i++) {
                    int left = 0;
                    // 1. 样例 1 中，观察本行执行后 right 的变化（节选）  1 → 2 → 3 → 4。
                    int right = i - 1;
                    while (left < right) {
                        if (arr[left] + arr[right] < arr[i]) {
                            left++;
                        } else if (arr[left] + arr[right] > arr[i]) {
                            right--;
                        } else {
                            // dp[right][i] = Math.max(dp[right][i], dp[left][right] + 1);
                            dp[right][i] = dp[left][right] + 1;
                            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, dp[right][i]);
                            left++;
                            right--;
                        }
                    }
                }
                return ans > 0 ? ans + 2 : 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(873, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":873,\"name\":\"lenLongestFibSubseq\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7,8]],\"expected\":5},{\"inputs\":[[1,3,7,11,12,14,18]],\"expected\":3}]}";
}
