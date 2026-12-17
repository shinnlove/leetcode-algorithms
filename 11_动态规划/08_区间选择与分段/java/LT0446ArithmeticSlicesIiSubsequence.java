package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 446 · 等差数列划分 II - 子序列 / Arithmetic Slices II - Subsequence · Hard
 * 配套笔记  ../LT_0446_动态规划_等差数列划分_II_-_子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,6,8,10]] → 7
 * 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
 * 11_动态规划 / 08_区间选择与分段 · 全局 #1573
 * https://leetcode.cn/problems/arithmetic-slices-ii-subsequence/
 * 动态规划 + 哈希表、动态规划 (自底向上)、动态规划 (Optimization) - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0446.Arithmetic%20Slices%20II%20-%20Subsequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arithmetic-slices-ii-subsequence.md
 */
public class LT0446ArithmeticSlicesIiSubsequence {
    public int numberOfArithmeticSlices(int[] nums) {
        return new Method1.Solution().numberOfArithmeticSlices(nums);
    }

    public int numberOfArithmeticSlicesV2(int[] nums) {
        return new Method2.Solution().numberOfArithmeticSlices(nums);
    }

    public int numberOfArithmeticSlicesV3(int[] nums) {
        return new Method3.Solution().numberOfArithmeticSlices(nums);
    }

    /**
     * 解法 1 · 动态规划 + 哈希表
     * 子序列不必连续，公差范围大，枚举长度至少为 $3$ 的子序列不可行。 $n≤ 1000$，可以接受 $O(n^2)$。 令 $f[i][d]$ 为以 $i$ 结尾、公差 $d$ 的弱等差子序列（至少两个元素）个数。枚举 $j<i$， $d=nums[i]-nums[j]$，已有的 $f[j][d]$ 条再接上 $nums[i]$ 就成为长度至少为 $3$ 的答案，同时 $f[i][d]$ 加上 $f[j][d]+1$（含新的数对）。 公差用哈希表而不开数组。先把 $f[j][d]$ 计入答案，再更新 $f[i][d]$，弱序列与真切片在同一次枚举中完成。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0446.Arithmetic%20Slices%20II%20-%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfArithmeticSlices(int[] nums) {
                int n = nums.length;
                Map<Long, Integer>[] f = new Map[n];
                Arrays.setAll(f, k -> new HashMap<>());
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        Long d = 1L * nums[i] - nums[j];
                        int cnt = f[j].getOrDefault(d, 0);
                        // 本轮对 ans 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += cnt;
                        f[i].merge(d, cnt + 1, Integer::sum);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自底向上)
     * Instead of recursion, we can build the solution iteratively. For each pair of indices `(i, j)` where `j < i`, we compute the difference and count how many arithmetic subsequences end at index `i` with that difference. The key insight is that `dp[i][diff]` stores the count of subsequences (of length 2 or more) ending at index `i` with the given difference. When we extend a subsequence from `j` to `i`, we add `dp[j][diff]` to…
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arithmetic-slices-ii-subsequence.md
     */
    public static class Method2 {
        public static class Solution {
            public int numberOfArithmeticSlices(int[] nums) {
                int n = nums.length;
                int res = 0;
                Map<Long, Integer>[] dp = new HashMap[n];

                for (int i = 0; i < n; i++) {
                    dp[i] = new HashMap<>();
                    for (int j = 0; j < i; j++) {
                        // 1. 样例 1 中，观察本行执行后 diff 的变化（节选）  2 → 4 → 2 → 6。
                        long diff = (long) nums[i] - nums[j];
                        int count = dp[j].getOrDefault(diff, 0);
                        dp[i].put(diff, dp[i].getOrDefault(diff, 0) + count + 1);
                        // 2. 本轮对 res 的贡献是 count。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += count;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (Optimization) - I
     * The standard DP approach stores counts for all differences at each index. However, we only need to track a difference if it could potentially extend further. If `nums[i] + diff` does not exist in the array, there is no point storing that state since no future element can continue the sequence. By checking if the next element in the sequence exists before storing, we reduce unnecessary hash map entries and improve practical …
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arithmetic-slices-ii-subsequence.md
     */
    public static class Method3 {
        public static class Solution {
            public int numberOfArithmeticSlices(int[] nums) {
                int res = 0, n = nums.length;
                Set<Integer> s = new HashSet<>();
                for (int num : nums) s.add(num);

                Map<Long, Integer>[] dp = new HashMap[n];
                for (int i = 0; i < n; i++) dp[i] = new HashMap<>();

                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < i; j++) {
                        // 1. 样例 1 中，观察本行执行后 diff 的变化（节选）  2 → 4 → 2 → 6。
                        long diff = (long) nums[i] - nums[j];
                        int cnt = dp[j].getOrDefault(diff, 0);
                        if (s.contains((int) (nums[i] + diff))) {
                            dp[i].put(diff, dp[i].getOrDefault(diff, 0) + cnt + 1);
                        }
                        // 2. 本轮对 res 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += cnt;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(446, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":446,\"name\":\"numberOfArithmeticSlices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,6,8,10]],\"expected\":7},{\"inputs\":[[7,7,7,7,7]],\"expected\":16}]}";
}
