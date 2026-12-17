package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1545 · 找出第 N 个二进制字符串中的第 K 位 / Find Kth Bit in Nth Binary String · Medium
 * 配套笔记  ../LT_1545_字符串专项_找出第_N_个二进制字符串中的第_K_位.md
 * 手算样例 1（参数列表 → 参考结果）  [3,1] → "0"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #753
 * https://leetcode.cn/problems/find-kth-bit-in-nth-binary-string/
 * 分类讨论 + 递归、逐项迭代、递归写法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1545.Find%20Kth%20Bit%20in%20Nth%20Binary%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1545.%20Find%20Kth%20Bit%20in%20Nth%20Binary%20String
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/201/b/1545.md
 */
public class LT1545FindKthBitInNthBinaryString {
    public char findKthBit(int n, int k) {
        return new Method1.Solution().findKthBit(n, k);
    }

    public char findKthBitV2(int n, int k) {
        return new Method2.Solution().findKthBit(n, k);
    }

    public char findKthBitV3(int n, int k) {
        return new Method3.Solution().findKthBit(n, k);
    }

    /**
     * 解法 1 · 分类讨论 + 递归
     * 以 dfs(n, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * $S_n$ 由 $S_{n-1}+$「 $1$」 $+$反转取反的 $S_{n-1}$ 构成，长度 $2^n-1$。 $n≤ 20$，整串长达百万，不必真正构造。 第 $k$ 位若为 $1$ 则必是中点（ $k$ 为 $2$ 的幂）；若在左半，等于 $S_{n-1}$ 的第 $k$ 位；若在右半，等于左半对称位取反。按这三种情况递归，深度为 $n$。 我们可以发现，对于 $S_n$，其前半部分和 $S_{n-1}$ 是一样的，而后半部分是 $S_{n-1}$ 的反转取反。因此我们可以设计一个函数 $dfs(n, k)$，表示第 $n$ 个字符串的第 $k$ 位字符。答案即为 $dfs(n, k)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为题目给定的 n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1545.Find%20Kth%20Bit%20in%20Nth%20Binary%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char findKthBit(int n, int k) {
                // S_n 由 S_{n-1}+「 1」 +反转取反的 S_{n-1} 构成，长度 2^n-1。 n\le 20，整串长达百万，不必真正构造。 第 k 位若为 1 则必是中点（ k 为 2 的幂）；若在左半，等于 S_{n-1} 的第 k 位；若在右半，等于左半对称位取反。按这三种情况递归，深度为 n。
                return (char) ('0' + dfs(n, k));
            }

            private int dfs(int n, int k) {
                if (k == 1) {
                    return 0;
                }
                if ((k & (k - 1)) == 0) {
                    return 1;
                }
                int m = 1 << n;
                if (k * 2 < m - 1) {
                    return dfs(n - 1, k);
                }
                return dfs(n - 1, m - k) ^ 1;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1545.%20Find%20Kth%20Bit%20in%20Nth%20Binary%20String
     */
    public static class Method2 {
        public static class Solution {
          public char findKthBit(int n, int k) {
            if (n == 1)
              return '0';
            final int midIndex = (int) Math.pow(2, n - 1); // 1-indexed
            if (k == midIndex)
              return '1';
            // 边界自测  令 k 恰好等于 midIndex，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (k < midIndex)
              return findKthBit(n - 1, k);
            return findKthBit(n - 1, midIndex * 2 - k) == '0' ? '1' : '0';
          }
        }
    }

    /**
     * 解法 3 · 递归写法
     * 我们需要确定第 $k$ 个字符位于 $S_n$ 的左半、正中间还是右半。为此，首先要知道 $S_n$ 的长度。 用 $|s|$ 表示字符串 $s$ 的长度。根据题意，$|S_1| = 1$，$|S_n| = 2|S_{n-1}| + 1$，所以有 $$ |S_n| + 1 = 2(|S_{n-1}| + 1) $$ 所以 $\{|S_n| + 1\}$ 是个首项为 $2$，公比为 $2$ 的等比数列，得 $$ |S_n| = 2^n - 1 $$ 所以 $|S_{n-1}| = 2^{n-1} - 1$，这说明 $S_n$ 的左半是第 $1$ 个字符到第 $2^{n-1}-1$ 个字符，正中间是第 $2^{n-1}$ 个字符，右半是第 $2^{n-1} + 1$ 个字符到第 $2^n-1$ 个字符。 分类讨论： - 如果 $k < 2^{n-1}$，那么第 $k$ 个字符位于 $S_n$ 的左半，问题变成 $S_{n-1}$ 的第 $k$ 个字符。
     * 每次把问题缩为上一层，最多 n 层，时间 O(n)，递归栈 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/201/b/1545.md
     */
    public static class Method3 {
        public static class Solution {
            public char findKthBit(int n, int k) {
                if (n == 1) {
                    return '0';
                }
                if (k == 1 << (n - 1)) {
                    return '1';
                }
                if (k < 1 << (n - 1)) {
                    return findKthBit(n - 1, k);
                }
                char res = findKthBit(n - 1, (1 << n) - k);
                return (char) (res ^ 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1545, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1545,\"name\":\"findKthBit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,1],\"expected\":\"0\"},{\"inputs\":[4,11],\"expected\":\"1\"}]}";
}
