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
 * LeetCode 60 · 排列序列 / Permutation Sequence · Hard
 * 配套笔记  ../LT_0060_数学与数论_排列序列.md
 * 阶乘数表示定位字典序第 K 个排列。
 * 手算样例 1（参数列表 → 参考结果）  [3,3] → "213"
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #430
 * https://leetcode.cn/problems/permutation-sequence/
 * 枚举、枚举所有候选 (回溯)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0060.Permutation%20Sequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
 */
public class LT0060PermutationSequence {
    public String getPermutation(int n, int k) {
        return new Method1.Solution().getPermutation(n, k);
    }

    public String getPermutationV2(int n, int k) {
        return new Method2.Solution().getPermutation(n, k);
    }

    /**
     * 解法 1 · 枚举
     * 第 $k$ 个排列不必先列出前面的 $k-1$ 个。若生成全部 $n!$ 种排列再按下标取值， $n ≤ 9$ 时可以枚举完，但其余排列都用不上。 确定某一位后，剩余数字的排列恰好占 $(n-i-1)!$ 种。用 $k$ 与这个块大小比较，即可知道当前位应取第几个尚未使用的数字，并一次性跳过整块。 为此从左到右填每一位，用阶乘定位、用 $vis$ 记录已用数字，时间 $O(n^2)$。 我们知道，集合 $[1,2,..n]$ 一共有 $n!$ 种排列，如果我们确定首位，那剩余位能组成的排列数量为 $(n-1)!$。 因此，我们枚举每一位 $i$，如果此时 $k$ 大于当前位置确定后的排列数量，那么我们可以直接减去这个数量；否则，说明我们找到了当前位置的数。 对于每一位 $i$，其中 $0 ≤ i \lt n$，剩余位能组成的排列数量为 $(n-i-1)!$，我们记为 $fact$。过程中已使用的数记录在 $vis$ 中。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0060.Permutation%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String getPermutation(int n, int k) {
                // 第 k 个排列不必先列出前面的 k-1 个。若生成全部 n! 种排列再按下标取值， n \le 9 时可以枚举完，但其余排列都用不上。 确定某一位后，剩余数字的排列恰好占 (n-i-1)! 种。用 k 与这个块大小比较，即可知道当前位应取第几个尚未使用的数字，并一次性跳过整块。 为此从左到右填每一位，用阶乘定位、用 vis 记录已用数字，时间 O(n^2)。
                StringBuilder ans = new StringBuilder();
                boolean[] vis = new boolean[n + 1];
                for (int i = 0; i < n; ++i) {
                    int fact = 1;
                    for (int j = 1; j < n - i; ++j) {
                        // 1. 样例 1 中，观察本行执行后 fact 的变化（节选）  1 → 2 → 1。
                        fact *= j;
                    }
                    for (int j = 1; j <= n; ++j) {
                        if (!vis[j]) {
                            // 2. 边界自测  令 k 恰好等于 fact，不会进入这一分支。若改变比较符号，最小反例是什么？
                            if (k > fact) {
                                k -= fact;
                            } else {
                                ans.append(j);
                                vis[j] = true;
                                break;
                            }
                        }
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选 (回溯)
     * 以 dfs(n, used, path) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间: O(n! * n) in the worst case (k = n!). 空间: O(n) for the recursion stack, the `used` array and the current path.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
     */
    public static class Method2 {
        public static class Solution {
            private int k;

            public String getPermutation(int n, int k) {
                this.k = k;
                StringBuilder path = new StringBuilder();
                dfs(n, new boolean[n + 1], path);
                return path.toString();
            }

            private boolean dfs(int n, boolean[] used, StringBuilder path) {
                if (path.length() == n) {
                    return --k == 0;
                }
                for (int d = 1; d <= n; d++) {
                    if (used[d]) continue;
                    used[d] = true;
                    path.append(d);
                    if (dfs(n, used, path)) return true;
                    path.deleteCharAt(path.length() - 1);
                    used[d] = false;
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 位掩码
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0060_permutation_sequence/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String getPermutation(int n, int k) {
                char[] res = new char[n];
                // We want the permutation sequence to be zero-indexed
                k = k - 1;
                // The set bits indicate the available digits
                int a = (1 << n) - 1;
                int m = 1;
                for (int i = 2; i < n; i++) {
                    // m = (n - 1)!
                    m *= i;
                }
                for (int i = 0; i < n; i++) {
                    int b = a;
                    for (int j = 0; j < k / m; j++) {
                        // 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                        b &= b - 1;
                    }
                    // b is the bit corresponding to the digit we want
                    b &= ~b + 1;
                    res[i] = (char) ('1' + Integer.bitCount(b - 1));
                    // Remove b from the set of available digits
                    a &= ~b;
                    k %= m;
                    m /= Math.max(1, n - i - 1);
                }
                return String.valueOf(res);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(60, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":60,\"name\":\"getPermutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,3],\"expected\":\"213\"},{\"inputs\":[4,9],\"expected\":\"2314\"},{\"inputs\":[3,1],\"expected\":\"123\"}]}";
}
