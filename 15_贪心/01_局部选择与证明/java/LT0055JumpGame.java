package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 55 · 跳跃游戏 / Jump Game · Medium
 * 配套笔记  ../LT_0055_贪心_跳跃游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,1,1,4]] → true
 * 自测  能跳至多指定步数。因此只要最远覆盖范围包含末尾，就不必恰好按最大步数落在末尾。
 * 15_贪心 / 01_局部选择与证明 · 全局 #44
 * https://leetcode.cn/problems/jump-game/
 * 贪心、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0055.Jump%20Game/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game.md
 */
public class LT0055JumpGame {
    public boolean canJump(int[] nums) {
        return new Method1.Solution().canJump(nums);
    }

    public boolean canJumpV2(int[] nums) {
        return new Method2.Solution().canJump(nums);
    }

    public boolean canJumpV3(int[] nums) {
        return new Method3.Solution().canJump(nums);
    }

    /**
     * 解法 1 · 贪心
     * 题目只关心最后一个下标是否可达。从每个位置展开全部跳跃，或用动态规划判断每个下标能否到达，最坏时间均为 $O(n^2)$。 $n ≤ 10^4$ 偏紧，且不必记下中间每一步如何跳。 能到达的下标构成一段前缀：维护当前最远可达位置 $mx$，若出现 $i > mx$，则之后均不可达。 因此从左扫描，用 $i + nums[i]$ 更新 $mx$；若能扫完全部下标，终点即可达。 我们用变量 $mx$ 维护当前能够到达的最远下标，初始时 $mx = 0$。 我们从左到右遍历数组，对于遍历到的每个位置 $i$，如果 $mx \lt i$，说明当前位置无法到达，直接返回 `false`。否则，我们可以通过跳跃从位置 $i$ 到达的最远位置为 $i+nums[i]$，我们用 $i+nums[i]$ 更新 $mx$ 的值，即 $mx = max(mx, i + nums[i])$。 遍历结束，直接返回 `true`。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0055.Jump%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canJump(int[] nums) {
                // 题目只关心最后一个下标是否可达。从每个位置展开全部跳跃，或用动态规划判断每个下标能否到达，最坏时间均为 O(n^2)。 n \le 10^4 偏紧，且不必记下中间每一步如何跳。 能到达的下标构成一段前缀：维护当前最远可达位置 mx，若出现 i > mx，则之后均不可达。 因此从左扫描，用 i + nums[i] 更新 mx；若能扫完全部下标，终点即可达。
                int mx = 0;
                for (int i = 0; i < nums.length; ++i) {
                    if (mx < i) {
                        return false;
                    }
                    // mx 是滚动维护的历史最大值。新候选 i + nums[i] 不能改进时保留原值。
                    mx = Math.max(mx, i + nums[i]);
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(nums, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This problem asks whether we can reach the last index of the array starting from the first index. At every position `i`, the value `nums[i]` tells us the maximum jump length from that index. So from index `i`, we can jump to any index between `i + 1` and `i + nums[i]`. Using recursion, we try all possible jumps from the current index and see if any path eventually reaches the last index. The recursive function represents: "…
     * 时间: O(n!) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canJump(int[] nums) {
                return dfs(nums, 0);
            }

            private boolean dfs(int[] nums, int i) {
                if (i == nums.length - 1) {
                    return true;
                }
                int end = Math.min(nums.length - 1, i + nums[i]);
                // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j <= end; j++) {
                    if (dfs(nums, j)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 以 dfs(nums, 0, memo) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This problem asks whether we can reach the last index of the array starting from index `0`. At each index `i`, the value `nums[i]` tells us how far we can jump. From there, we can choose any next index within that jump range. The plain recursive approach explores all possible jumps, but it repeats the same work many times. To avoid this, we use top-down dynamic programming (memoization). The recursive function represents: "…
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canJump(int[] nums) {
                Map<Integer, Boolean> memo = new HashMap<>();
                return dfs(nums, 0, memo);
            }

            private boolean dfs(int[] nums, int i, Map<Integer, Boolean> memo) {
                if (memo.containsKey(i)) {
                    return memo.get(i);
                }
                if (i == nums.length - 1) {
                    return true;
                }
                if (nums[i] == 0) {
                    return false;
                }

                int end = Math.min(nums.length, i + nums[i] + 1);
                // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < end; j++) {
                    if (dfs(nums, j, memo)) {
                        memo.put(i, true);
                        return true;
                    }
                }
                memo.put(i, false);
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(55, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":55,\"name\":\"canJump\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,1,1,4]],\"expected\":true},{\"inputs\":[[3,2,1,0,4]],\"expected\":false},{\"inputs\":[[0]],\"expected\":true}]}";
}
