package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1871 · 跳跃游戏 VII / Jump Game VII · Medium
 * 配套笔记  ../LT_1871_滑动窗口_跳跃游戏_VII.md
 * 手算样例 1（参数列表 → 参考结果）  ["011010",2,3] → true
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #627
 * https://leetcode.cn/problems/jump-game-vii/
 * 前缀和 + 动态规划、广度优先搜索、动态规划 (滑动窗口)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1871.Jump%20Game%20VII/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-vii.md
 */
public class LT1871JumpGameVII {
    public boolean canReach(String s, int minJump, int maxJump) {
        return new Method1.Solution().canReach(s, minJump, maxJump);
    }

    public boolean canReachV2(String s, int minJump, int maxJump) {
        return new Method2.Solution().canReach(s, minJump, maxJump);
    }

    public boolean canReachV3(String s, int minJump, int maxJump) {
        return new Method3.Solution().canReach(s, minJump, maxJump);
    }

    /**
     * 解法 1 · 前缀和 + 动态规划
     * 从 $0$ 起只能跳到距离在 $[minJump,maxJump]$ 内的 `'0'`，问能否到达末尾。 $n≤ 10^5$，对每个位置再扫跳跃区间会超时。 $f[i]$ 表示 $i$ 可达，当且仅当 $s[i]='0'$ 且区间 $[i-maxJump,i-minJump]$ 中存在可达点。用 $f$ 的前缀和在 $O(1)$ 内查询该区间，从左到右更新即可。 我们定义一个长度为 $n+1$ 的前缀和数组 $pre$，其中 $pre[i]$ 表示 $s$ 的前 $i$ 个位置中能够到达的个数。定义一个长度为 $n$ 的布尔数组 $f$，其中 $f[i]$ 表示 $s[i]$ 是否能够到达。初始时 $pre[1] = 1$，而 $f[0] = true$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1871.Jump%20Game%20VII/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canReach(String s, int minJump, int maxJump) {
                // 从 0 起只能跳到距离在 [minJump,maxJump] 内的 '0'，问能否到达末尾。 n\le 10^5，对每个位置再扫跳跃区间会超时。 f[i] 表示 i 可达，当且仅当 s[i]='0' 且区间 [i-maxJump,i-minJump] 中存在可达点。用 f 的前缀和在 O(1) 内查询该区间，从左到右更新即可。
                int n = s.length();
                int[] pre = new int[n + 1];
                pre[1] = 1;
                boolean[] f = new boolean[n];
                f[0] = true;
                for (int i = 1; i < n; ++i) {
                    if (s.charAt(i) == '0') {
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 2。
                        int l = Math.max(0, i - maxJump);
                        int r = i - minJump;
                        f[i] = l <= r && pre[r + 1] - pre[l] > 0;
                    }
                    pre[i + 1] = pre[i] + (f[i] ? 1 : 0);
                }
                return f[n - 1];
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * BFS naturally explores positions level by level, where each level represents positions reachable in one jump. The key optimization is tracking the farthest index we've already processed. When processing position `i`, we only need to check new positions starting from `max(i + minJump, farthest + 1)` to avoid revisiting positions already added to the queue.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-vii.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canReach(String s, int minJump, int maxJump) {
                Queue<Integer> q = new LinkedList<>();
                q.add(0);
                int farthest = 0;
                int n = s.length();

                while (!q.isEmpty()) {
                    int i = q.poll();
                    // 样例 1 中，观察本行执行后 start 的变化（节选）  2 → 5。
                    int start = Math.max(i + minJump, farthest + 1);

                    for (int j = start; j < Math.min(i + maxJump + 1, n); j++) {
                        if (s.charAt(j) == '0') {
                            q.add(j);
                            if (j == n - 1) {
                                return true;
                            }
                        }
                    }
                    farthest = i + maxJump;
                }

                return false;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (滑动窗口)
     * Position `i` is reachable if any position in `[i - maxJump, i - minJump]` is reachable (and `s[i] == '0'`). Instead of checking all positions in this range for each `i`, we maintain a running count of reachable positions within the window. As we move forward, we add newly entering positions to the count and remove positions that exit the window.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-vii.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canReach(String s, int minJump, int maxJump) {
                int n = s.length();
                if (s.charAt(n - 1) == '1') {
                    return false;
                }

                boolean[] dp = new boolean[n];
                dp[0] = true;
                int cnt = 0;

                for (int i = 1; i < n; i++) {
                    if (i >= minJump && dp[i - minJump]) {
                        cnt++;
                    }
                    if (i > maxJump && dp[i - maxJump - 1]) {
                        cnt--;
                    }
                    if (cnt > 0 && s.charAt(i) == '0') {
                        dp[i] = true;
                    }
                }

                return dp[n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1871, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1871,\"name\":\"canReach\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"011010\",2,3],\"expected\":true},{\"inputs\":[\"01101110\",2,3],\"expected\":false}]}";
}
