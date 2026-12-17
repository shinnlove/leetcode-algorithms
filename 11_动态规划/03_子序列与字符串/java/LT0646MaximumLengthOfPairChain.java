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
 * 配套笔记  ../LT_0646_动态规划_最长数对链.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[3,4]]] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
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
                Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
                int ans = 0, pre = Integer.MIN_VALUE;
                for (int[] p : pairs) {
                    // 1. 边界自测  令 pre 恰好等于 p[0]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (pre < p[0]) {
                        ++ans;
                        // 2. 样例 1 中，观察本行执行后 pre 的变化（节选）  2 → 4。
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
                    // 1. 需要交出的状态是 dp[i][j + 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i][j + 1];
                }

                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 0 → 1。
                int res = dfs(pairs, i + 1, j, n);
                if (j == -1 || pairs[j][1] < pairs[i][0]) {
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, 1 + dfs(pairs, i + 1, i, n));
                }

                dp[i][j + 1] = res;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * We can build the solution iteratively. For each pair, we look at all previous pairs and find the longest chain that can be extended by the current pair. After sorting by end values, `dp[i]` represents the longest chain ending at pair `i`.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
     */
    public static class Method3 {
        public static class Solution {
            public int findLongestChain(int[][] pairs) {
                int n = pairs.length;
                Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
                int[] dp = new int[n];
                Arrays.fill(dp, 1);

                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < i; j++) {
                        if (pairs[j][1] < pairs[i][0]) {
                            // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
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
