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
 * LeetCode 354 · 俄罗斯套娃信封问题 / Russian Doll Envelopes · Hard
 * 11_动态规划 / 03_子序列与字符串 · 全局 #285
 * https://leetcode.cn/problems/russian-doll-envelopes/
 * 贪心 + 二分查找、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0354.Russian%20Doll%20Envelopes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/russian-doll-envelopes.md
 */
public class LT0354RussianDollEnvelopes {
    public int maxEnvelopes(int[][] envelopes) {
        return new Method1.Solution().maxEnvelopes(envelopes);
    }

    public int maxEnvelopesV2(int[][] envelopes) {
        return new Method2.Solution().maxEnvelopes(envelopes);
    }

    public int maxEnvelopesV3(int[][] envelopes) {
        return new Method3.Solution().maxEnvelopes(envelopes);
    }

    /**
     * 解法 1 · 贪心 + 二分查找
     * 套娃信封须宽高都严格更大，求最多层数。二维 LIS 若 $O(n^2)$， $n$ 达 $10^5$ 不可行。宽递增后，高上的 LIS 即答案；同宽须避免套自己。 按宽升序、同宽按高降序排序，再对高做贪心 LIS：大于末尾则追加，否则二分替换。同宽的高降序保证至多选一个。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0354.Russian%20Doll%20Envelopes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxEnvelopes(int[][] envelopes) {
                // 套娃信封须宽高都严格更大，求最多层数。二维 LIS 若 O(n^2)， n 达 10^5 不可行。宽递增后，高上的 LIS 即答案；同宽须避免套自己。 按宽升序、同宽按高降序排序，再对高做贪心 LIS：大于末尾则追加，否则二分替换。同宽的高降序保证至多选一个。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(envelopes, (a, b) -> { return a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]; });
                int n = envelopes.length;
                int[] d = new int[n + 1];
                d[1] = envelopes[0][1];
                int size = 1;
                for (int i = 1; i < n; ++i) {
                    int x = envelopes[i][1];
                    if (x > d[size]) {
                        d[++size] = x;
                    } else {
                        int left = 1, right = size;
                        while (left < right) {
                            int mid = (left + right) >> 1;
                            if (d[mid] >= x) {
                                right = mid;
                            } else {
                                left = mid + 1;
                            }
                        }
                        int p = d[left] >= x ? left : 1;
                        d[p] = x;
                    }
                }
                return size;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * This problem is essentially finding the longest chain of envelopes where each envelope strictly contains the previous one. If we sort envelopes by width, we only need to find the longest increasing subsequence (`LIS`) of heights. The trick is to sort by width ascending, but when widths are equal, sort by height descending. This prevents envelopes with the same width from being part of the same chain, since we need strictly …
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/russian-doll-envelopes.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxEnvelopes(int[][] envelopes) {
                int n = envelopes.length;
                if (n == 0) return 0;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(envelopes, (a, b) ->
                    a[0] != b[0]
                        ? Integer.compare(a[0], b[0])
                        : Integer.compare(b[1], a[1])
                );

                int[] heights = new int[n];
                for (int i = 0; i < n; i++) {
                    heights[i] = envelopes[i][1];
                }

                int[] memo = new int[n];
                Arrays.fill(memo, -1);
                int result = 0;
                for (int i = 0; i < n; i++) {
                    result = Math.max(result, dfs(heights, i, memo));
                }
                return result;
            }

            private int dfs(int[] nums, int i, int[] memo) {
                if (memo[i] != -1) return memo[i];
                int lis = 1;
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[i] < nums[j]) {
                        lis = Math.max(lis, 1 + dfs(nums, j, memo));
                    }
                }
                memo[i] = lis;
                return lis;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * Instead of using recursion, we can build the solution iteratively from right to left. For each position, we compute the length of the longest increasing subsequence starting from that position by looking at all valid successors. This bottom-up approach avoids the overhead of recursion and explicitly fills a `DP` table.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/russian-doll-envelopes.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxEnvelopes(int[][] envelopes) {
                int n = envelopes.length;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(envelopes, (a, b) ->
                    a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]
                );
                int[] heights = new int[n];
                for (int i = 0; i < n; i++) heights[i] = envelopes[i][1];
                int[] LIS = new int[n];
                Arrays.fill(LIS, 1);
                int ans = 0;
                for (int i = n - 1; i >= 0; i--) {
                    for (int j = i + 1; j < n; j++) {
                        if (heights[i] < heights[j]) {
                            LIS[i] = Math.max(LIS[i], 1 + LIS[j]);
                        }
                    }
                    ans = Math.max(ans, LIS[i]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(354, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":354,\"name\":\"maxEnvelopes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[5,4],[6,4],[6,7],[2,3]]],\"expected\":3},{\"inputs\":[[[1,1],[1,1],[1,1]]],\"expected\":1}]}";
}
