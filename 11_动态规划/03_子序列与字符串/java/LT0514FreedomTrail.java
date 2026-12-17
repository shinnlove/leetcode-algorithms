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
 * LeetCode 514 · 自由之路 / Freedom Trail · Hard
 * 配套笔记  ../LT_0514_动态规划_自由之路.md
 * 手算样例 1（参数列表 → 参考结果）  ["godding","gd"] → 4
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1909
 * https://leetcode.cn/problems/freedom-trail/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0514.Freedom%20Trail/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/freedom-trail.md
 */
public class LT0514FreedomTrail {
    public int findRotateSteps(String ring, String key) {
        return new Method1.Solution().findRotateSteps(ring, key);
    }

    public int findRotateStepsV2(String ring, String key) {
        return new Method2.Solution().findRotateSteps(ring, key);
    }

    public int findRotateStepsV3(String ring, String key) {
        return new Method3.Solution().findRotateSteps(ring, key);
    }

    /**
     * 解法 1 · 动态规划
     * 转盘每次转到 $key$ 的下一个字符，可顺时可逆时，还要按确认键。若对每个字符枚举所有环上位置，朴素搜索分支随 `|key|` 增长。 设 $f[i][j]$ 为拼出 $key$ 前 $i+1$ 个字符且指针停在 $j$ 的最少步数。同一字符的候选位置可预处理。从上一字符的位置转移到当前位置，代价是环上较短弧长再加一次确认。最后在 $key$ 末字符的所有位置上取最小即可。
     * 时间复杂度 O(mn^2)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 key 和 ring 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0514.Freedom%20Trail/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findRotateSteps(String ring, String key) {
                int m = key.length(), n = ring.length();
                List<Integer>[] pos = new List[26];
                Arrays.setAll(pos, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    int j = ring.charAt(i) - 'a';
                    pos[j].add(i);
                }
                int[][] f = new int[m][n];
                for (var g : f) {
                    Arrays.fill(g, 1 << 30);
                }
                for (int j : pos[key.charAt(0) - 'a']) {
                    // 1. 写入 f[0][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[0][j] = Math.min(j, n - j) + 1;
                }
                for (int i = 1; i < m; ++i) {
                    for (int j : pos[key.charAt(i) - 'a']) {
                        for (int k : pos[key.charAt(i - 1) - 'a']) {
                            // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(
                                f[i][j], f[i - 1][k] + Math.min(Math.abs(j - k), n - Math.abs(j - k)) + 1);
                        }
                    }
                }
                int ans = 1 << 30;
                for (int j : pos[key.charAt(m - 1) - 'a']) {
                    // 3. ans 是滚动维护的历史最小值。新候选 f[m - 1][j] 不能改进时保留原值。
                    ans = Math.min(ans, f[m - 1][j]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * Imagine a circular dial with letters. To spell a word, we rotate the dial to align each required letter with the top position, then press a button. The challenge is finding the minimum total rotations. For each character in the key, we might have multiple positions on the ring that match. From our current position, we can rotate clockwise or counterclockwise to reach any matching position. We try all possibilities recursive…
     * 时间: O(n ^ m) 空间: O(m) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/freedom-trail.md
     */
    public static class Method2 {
        public static class Solution {
            public int findRotateSteps(String ring, String key) {
                return dfs(0, 0, ring, key);
            }

            private int dfs(int r, int k, String ring, String key) {
                if (k == key.length()) return 0;

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int i = 0; i < ring.length(); i++) {
                    if (ring.charAt(i) == key.charAt(k)) {
                        // 2. 样例 1 中，观察本行执行后 minDist 的变化（节选）  0 → 2 → 3 → 1。
                        int minDist = Math.min(Math.abs(r - i), ring.length() - Math.abs(r - i));
                        res = Math.min(res, minDist + 1 + dfs(i, k + 1, ring, key));
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The plain recursion has overlapping subproblems. From the same ring position trying to match the same key index, we always get the same answer. Adding memoization avoids recomputing these states. The state is defined by two parameters: current ring position and current key index. There are at most `n * m` unique states, where `n` is the `ring` length and `m` is the `key` length.
     * 时间: O(n ^ 2 * m) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/freedom-trail.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int findRotateSteps(String ring, String key) {
                int n = ring.length();
                int m = key.length();
                dp = new int[n][m];
                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }
                return dfs(0, 0, ring, key);
            }

            private int dfs(int r, int k, String ring, String key) {
                if (k == key.length()) return 0;
                if (dp[r][k] != -1) return dp[r][k];

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int i = 0; i < ring.length(); i++) {
                    if (ring.charAt(i) == key.charAt(k)) {
                        // 2. 样例 1 中，观察本行执行后 minDist 的变化（节选）  0 → 2 → 3 → 1。
                        int minDist = Math.min(Math.abs(r - i), ring.length() - Math.abs(r - i));
                        res = Math.min(res, minDist + 1 + dfs(i, k + 1, ring, key));
                    }
                }

                dp[r][k] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(514, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":514,\"name\":\"findRotateSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"godding\",\"gd\"],\"expected\":4},{\"inputs\":[\"godding\",\"godding\"],\"expected\":13}]}";
}
