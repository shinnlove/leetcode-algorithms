package com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations;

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
 * LeetCode 39 · 组合总和 / Combination Sum · Medium
 * 配套笔记  ../LT_0039_回溯_组合总和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,6,7],7] → [[2,2,3],[7]]
 * 自测  候选数可以重复选择，排列顺序却不产生新答案。固定选择次序可以避免 [2,3] 和 [3,2] 重复。
 * 10_回溯 / 01_排列组合与子集 · 全局 #48
 * https://leetcode.cn/problems/combination-sum/
 * 排序 + 剪枝 + 回溯、排序 + 剪枝 + 回溯（写法二）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0039.Combination%20Sum/README.md
 */
public class LT0039CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return new Method1.Solution().combinationSum(candidates, target);
    }

    public List<List<Integer>> combinationSumV2(int[] candidates, int target) {
        return new Method2.Solution().combinationSum(candidates, target);
    }

    /**
     * 解法 1 · 排序 + 剪枝 + 回溯
     * 对每个数无限次选用或不选，搜完所有和为 $target$ 的序列，在 $n ≤ 30$、 $target ≤ 40$ 时，若不剪枝会搜出大量超过目标和的路径，且不同顺序会被当成不同组合。 组合与顺序无关，同一组数只应出现一次。因此先排序，搜索时只从当前下标向右选取，避免排列重复。排序后若剩余 $s$ 已小于 $candidates[i]$，其后元素更大，整支可以停止。 $dfs(i, s)$ 从 $i$ 起枚举 $j$，递归仍从 $j$ 开始，表示该数还能再用。 我们可以先对数组进行排序，方便剪枝。 接下来，我们设计一个函数 $dfs(i, s)$，表示从下标 $i$ 开始搜索，且剩余目标值为 $s$，其中 $i$ 和 $s$ 都是非负整数，当前搜索路径为 $t$，答案为 $ans$。 在函数 $dfs(i, s)$ 中，我们先判断 $s$ 是否为 $0$，如果是，则将当前搜索路径 $t$ 加入答案 $ans$ 中，然后返回。
     * 时间复杂度 O(2^n n)，空间复杂度 O(n)。其中 n 为数组 candidates 的长度。由于剪枝，实际的时间复杂度要远小于 O(2^n n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0039.Combination%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] candidates;

            public List<List<Integer>> combinationSum(int[] candidates, int target) {
                // 对每个数无限次选用或不选，搜完所有和为 target 的序列，在 n \le 30、 target \le 40 时，若不剪枝会搜出大量超过目标和的路径，且不同顺序会被当成不同组合。 组合与顺序无关，同一组数只应出现一次。因此先排序，搜索时只从当前下标向右选取，避免排列重复。排序后若剩余 s 已小于 candidates[i]，其后元素更大，整支可以停止。 dfs(i, s) 从 i 起枚举 j，递归仍从 j 开始，表示该数还能再用。
                // 1. 直接重排 candidates 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(candidates);
                this.candidates = candidates;
                dfs(0, target);
                return ans;
            }

            private void dfs(int i, int s) {
                if (s == 0) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[2,2,3]] → [[2,2,3],[7]]。
                    ans.add(new ArrayList(t));
                    return;
                }
                if (s < candidates[i]) {
                    return;
                }
                for (int j = i; j < candidates.length; ++j) {
                    t.add(candidates[j]);
                    dfs(j, s - candidates[j]);
                    t.remove(t.size() - 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 排序 + 剪枝 + 回溯（写法二）
     * 方法一用循环枚举「下一个选谁」，已经剪枝正确，搜索树是多叉的。我们也可以对当前位置做选或不选：不选则下标变为 $i+1$，选则留在 $i$（允许重复使用当前数）。搜索树形状不同，答案相同，只是实现换成二叉树展开。 我们也可以将函数 $dfs(i, s)$ 的实现逻辑改为另一种写法。在函数 $dfs(i, s)$ 中，我们先判断 $s$ 是否为 $0$，如果是，则将当前搜索路径 $t$ 加入答案 $ans$ 中，然后返回。如果 $i ≥ n$ 或者 $s \lt candidates[i]$，路径不合法，直接返回。否则，我们考虑两种情况，一种是不选当前下标的元素，即递归调用函数 $dfs(i + 1, s)$，另一种是选当前下标的元素，即递归调用函数 $dfs(i, s - candidates[i])$。
     * 时间复杂度 O(2^n n)，空间复杂度 O(n)。其中 n 为数组 candidates 的长度。由于剪枝，实际的时间复杂度要远小于 O(2^n n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0039.Combination%20Sum/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] candidates;

            public List<List<Integer>> combinationSum(int[] candidates, int target) {
                // 方法一用循环枚举「下一个选谁」，已经剪枝正确，搜索树是多叉的。我们也可以对当前位置做选或不选：不选则下标变为 i+1，选则留在 i（允许重复使用当前数）。搜索树形状不同，答案相同，只是实现换成二叉树展开。
                // 1. 直接重排 candidates 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(candidates);
                this.candidates = candidates;
                dfs(0, target);
                return ans;
            }

            private void dfs(int i, int s) {
                if (s == 0) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[7]] → [[7],[2,2,3]]。
                    ans.add(new ArrayList(t));
                    return;
                }
                if (i >= candidates.length || s < candidates[i]) {
                    return;
                }
                dfs(i + 1, s);
                t.add(candidates[i]);
                dfs(i, s - candidates[i]);
                t.remove(t.size() - 1);
            }
        }
    }


    /**
     * 解法 3 · 回溯
     * We want to build all combinations of numbers that add up to the target. Each number can be used multiple times, so at every index we have two choices: 1. Include the current number - stay at the same index (because we can reuse it). 2. Skip the current number - move to the next index. We explore all possible choices using backtracking. Whenever the running total equals the target, we store that combination. If the total bec…
     * 时间: O(2 ^ \frac{t}{m}) 空间: O(\frac{t}{m})
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-target-sum.md
     */
    public static class Method3 {
        public static class Solution {
            List<List<Integer>> res;
            public List<List<Integer>> combinationSum(int[] nums, int target) {
                res = new ArrayList<List<Integer>>();
                List<Integer> cur = new ArrayList();
                backtrack(nums, target, cur, 0);
                return res;
            }

            public void backtrack(int[] nums, int target, List<Integer> cur, int i) {
                if (target == 0) {
                    res.add(new ArrayList(cur));
                    return;
                }
                if (target < 0 || i >= nums.length) {
                    return;
                }

                // 样例 1 中，观察本行执行后 cur 的变化（节选）  [2] → [2,2] → [2,2,2] → [2,2,2,2]。
                cur.add(nums[i]);
                backtrack(nums, target - nums[i], cur, i);
                cur.remove(cur.size() - 1);
                backtrack(nums, target, cur, i + 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(39, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":39,\"name\":\"combinationSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,6,7],7],\"expected\":[[2,2,3],[7]]},{\"inputs\":[[2,3,5],8],\"expected\":[[2,2,2,2],[2,3,3],[3,5]]},{\"inputs\":[[2],1],\"expected\":[]}]}";
}
