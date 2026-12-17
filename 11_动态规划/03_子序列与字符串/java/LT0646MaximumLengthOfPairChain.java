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
 * LeetCode 646 · 最长数对链 / Maximum Length of Pair Chain · Medium
 * 11_动态规划 / 03_子序列与字符串 · 全局 #991
 * https://leetcode.cn/problems/maximum-length-of-pair-chain/
 * 排序 + 贪心、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0646.Maximum%20Length%20of%20Pair%20Chain/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
 */
public class LT0646MaximumLengthOfPairChain {
    public int findLongestChain(int[][] pairs) {
        return new Method1.Solution().findLongestChain(pairs);
    }

    public int findLongestChainV2(int[][] pairs) {
        return new Method2.Solution().findLongestChain(pairs);
    }

    public int findLongestChainV3(int[][] pairs) {
        return new Method3.Solution().findLongestChain(pairs);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 数对链要求严格递增，类似最长递增子序列，DP 为 $O(n^2)$，对数可达 $10^3$ 以上时希望更快。 按右端点排序后，能接就接：右端越小越容易再接后面的对。一次扫描即得多条链的最大长度。 我们将所有数对按照第二个数的升序排序，用一个变量 $pre$ 维护已经选择的数对的第二个数的最大值。 遍历排序后的数对，如果当前数对的第一个数大于 $pre$，那么我们可以贪心地选择当前数对，答案加一，并将 $pre$ 更新为当前数对的第二个数。 遍历结束后，返回答案即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数对的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0646.Maximum%20Length%20of%20Pair%20Chain/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLongestChain(int[][] pairs) {
                // 数对链要求严格递增，类似最长递增子序列，DP 为 O(n^2)，对数可达 10^3 以上时希望更快。 按右端点排序后，能接就接：右端越小越容易再接后面的对。一次扫描即得多条链的最大长度。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
                int ans = 0, pre = Integer.MIN_VALUE;
                for (int[] p : pairs) {
                    if (pre < p[0]) {
                        ++ans;
                        pre = p[1];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems since we may reach the same state `(i, j)` through different paths. By caching results in a 2D array, we avoid redundant computation. Each state represents the maximum chain length achievable starting from index `i` when the last included pair was at index `j`.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] dp;

            public int findLongestChain(int[][] pairs) {
                int n = pairs.length;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
                dp = new int[n][n + 1];

                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }

                return dfs(pairs, 0, -1, n);
            }

            private int dfs(int[][] pairs, int i, int j, int n) {
                if (i == n) {
                    return 0;
                }
                if (dp[i][j + 1] != -1) {
                    return dp[i][j + 1];
                }

                int res = dfs(pairs, i + 1, j, n);
                if (j == -1 || pairs[j][1] < pairs[i][0]) {
                    res = Math.max(res, 1 + dfs(pairs, i + 1, i, n));
                }

                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[i][j + 1] = res;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * We can build the solution iteratively. For each pair, we look at all previous pairs and find the longest chain that can be extended by the current pair. After sorting by end values, `dp[i]` represents the longest chain ending at pair `i`.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
     */
    public static class Method3 {
        public static class Solution {
            public int findLongestChain(int[][] pairs) {
                int n = pairs.length;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
                int[] dp = new int[n];
                Arrays.fill(dp, 1);

                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < i; j++) {
                        if (pairs[j][1] < pairs[i][0]) {
                            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                            dp[i] = Math.max(dp[i], dp[j] + 1);
                        }
                    }
                }

                return Arrays.stream(dp).max().getAsInt();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(646, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":646,\"name\":\"findLongestChain\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,3],[3,4]]],\"expected\":2},{\"inputs\":[[[1,2],[7,8],[4,5]]],\"expected\":3}]}";
}
