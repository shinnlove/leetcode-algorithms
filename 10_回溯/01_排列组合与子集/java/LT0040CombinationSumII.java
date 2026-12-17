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
 * LeetCode 40 · 组合总和 II / Combination Sum II · Medium
 * 配套笔记  ../LT_0040_回溯_组合总和_II.md
 * 每个位置只能用一次，且需要重复值去重。
 * 手算样例 1（参数列表 → 参考结果）  [[10,1,2,7,6,1,5],8] → [[1,1,6],[1,2,5],[1,7],[2,6]]
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #264
 * https://leetcode.cn/problems/combination-sum-ii/
 * 排序 + 剪枝 + 回溯、排序 + 剪枝 + 回溯（写法二）、回溯 (哈希表)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0040.Combination%20Sum%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-target-sum-ii.md
 */
public class LT0040CombinationSumII {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        return new Method1.Solution().combinationSum2(candidates, target);
    }

    public List<List<Integer>> combinationSum2V2(int[] candidates, int target) {
        return new Method2.Solution().combinationSum2(candidates, target);
    }

    public List<List<Integer>> combinationSum2V3(int[] nums, int target) {
        return new Method3.Solution().combinationSum2(nums, target);
    }

    /**
     * 解法 1 · 排序 + 剪枝 + 回溯
     * 与上一题不同，每个数只能使用一次，且 $candidates$ 中含有重复值。若不处理重复，同一组数会按不同下标组合被搜索多次。 $n ≤ 100$、 $target ≤ 30$，更需要剪枝。 因此先排序，使相同数字相邻。同一层中若 $j \gt i$ 且值与前一个相同，说明该值已经作为本层选择搜索过，可以直接跳过。递归改为 $dfs(j+1, \ldots)$，表示该下标用过就不能再用；若剩余 $s$ 小于当前值，则整支停止。 我们可以先对数组进行排序，方便剪枝以及跳过重复的数字。 接下来，我们设计一个函数 $dfs(i, s)$，表示从下标 $i$ 开始搜索，且剩余目标值为 $s$，其中 $i$ 和 $s$ 都是非负整数，当前搜索路径为 $t$，答案为 $ans$。 在函数 $dfs(i, s)$ 中，我们先判断 $s$ 是否为 $0$，如果是，则将当前搜索路径 $t$ 加入答案 $ans$ 中，然后返回。
     * 时间复杂度 O(2^n n)，空间复杂度 O(n)。其中 n 为数组 candidates 的长度。由于剪枝，实际的时间复杂度要远小于 O(2^n n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0040.Combination%20Sum%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] candidates;

            public List<List<Integer>> combinationSum2(int[] candidates, int target) {
                // 与上一题不同，每个数只能使用一次，且 candidates 中含有重复值。若不处理重复，同一组数会按不同下标组合被搜索多次。 n \le 100、 target \le 30，更需要剪枝。 因此先排序，使相同数字相邻。同一层中若 j \gt i 且值与前一个相同，说明该值已经作为本层选择搜索过，可以直接跳过。递归改为 dfs(j+1, \ldots)，表示该下标用过就不能再用；若剩余 s 小于当前值，则整支停止。
                // 1. 直接重排 candidates 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(candidates);
                this.candidates = candidates;
                dfs(0, target);
                return ans;
            }

            private void dfs(int i, int s) {
                if (s == 0) {
                    // 2. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                if (i >= candidates.length || s < candidates[i]) {
                    return;
                }
                for (int j = i; j < candidates.length; ++j) {
                    if (j > i && candidates[j] == candidates[j - 1]) {
                        continue;
                    }
                    t.add(candidates[j]);
                    dfs(j + 1, s - candidates[j]);
                    t.remove(t.size() - 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 排序 + 剪枝 + 回溯（写法二）
     * 方法一已经在循环中跳过同层重复值，去重与多叉枚举写在同一层。我们也可以改成选或不选：选当前 $x$ 则下标加一；不选则一次跳过整段等于 $x$ 的数，避免同一组合被不同下标复现。复杂度不变，只是把去重写到「不选」那一支。 我们也可以将函数 $dfs(i, s)$ 的实现逻辑改为另一种写法。如果我们选择当前数字，那么我们将当前数字加入搜索路径 $t$ 中，然后递归调用函数 $dfs(i + 1, s - candidates[i])$，然后将当前数字从搜索路径 $t$ 中移除。如果我们不选择当前数字，那么我们可以跳过与当前数字相同的所有数字，然后递归调用函数 $dfs(j, s)$，其中 $j$ 为第一个与当前数字不同的数字的下标。
     * 时间复杂度 O(2^n n)，空间复杂度 O(n)。其中 n 为数组 candidates 的长度。由于剪枝，实际的时间复杂度要远小于 O(2^n n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0040.Combination%20Sum%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] candidates;

            public List<List<Integer>> combinationSum2(int[] candidates, int target) {
                // 方法一已经在循环中跳过同层重复值，去重与多叉枚举写在同一层。我们也可以改成选或不选：选当前 x 则下标加一；不选则一次跳过整段等于 x 的数，避免同一组合被不同下标复现。复杂度不变，只是把去重写到「不选」那一支。
                // 1. 直接重排 candidates 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(candidates);
                this.candidates = candidates;
                dfs(0, target);
                return ans;
            }

            private void dfs(int i, int s) {
                if (s == 0) {
                    // 2. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                if (i >= candidates.length || s < candidates[i]) {
                    return;
                }
                int x = candidates[i];
                t.add(x);
                dfs(i + 1, s - x);
                t.remove(t.size() - 1);
                while (i < candidates.length && candidates[i] == x) {
                    ++i;
                }
                dfs(i, s);
            }
        }
    }

    /**
     * 解法 3 · 回溯 (哈希表)
     * Instead of sorting and skipping duplicates, this method uses a frequency map that stores how many times each number appears. Example: If input is `[1,1,2,2,2,3]`, we convert it into: - Unique list: `[1, 2, 3]` - Count map: `{1: 2, 2: 3, 3: 1}` Now each number can be chosen up to its allowed count, and we explore combinations using backtracking. This avoids duplicates because we never pick the same number more times than it …
     * 时间: O(n * 2 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-target-sum-ii.md
     */
    public static class Method3 {
        public static class Solution {
            List<List<Integer>> res = new ArrayList<>();
            Map<Integer, Integer> count = new HashMap<>();

            public List<List<Integer>> combinationSum2(int[] nums, int target) {
                List<Integer> cur = new ArrayList<>();
                List<Integer> A = new ArrayList<>();

                for (int num : nums) {
                    if (!count.containsKey(num)) {
                        // 1. 样例 1 中，观察本行执行后 A 的变化（节选）  [10] → [10,1] → [10,1,2] → [10,1,2,7]。
                        A.add(num);
                    }
                    // 2. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }
                backtrack(A, target, cur, 0);
                return res;
            }

            private void backtrack(List<Integer> nums, int target, List<Integer> cur, int i) {
                if (target == 0) {
                    // 3. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    res.add(new ArrayList<>(cur));
                    return;
                }
                if (target < 0 || i >= nums.size()) {
                    return;
                }

                if (count.get(nums.get(i)) > 0) {
                    cur.add(nums.get(i));
                    count.put(nums.get(i), count.get(nums.get(i)) - 1);
                    backtrack(nums, target - nums.get(i), cur, i);
                    count.put(nums.get(i), count.get(nums.get(i)) + 1);
                    cur.remove(cur.size() - 1);
                }

                backtrack(nums, target, cur, i + 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(40, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":40,\"name\":\"combinationSum2\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,1,2,7,6,1,5],8],\"expected\":[[1,1,6],[1,2,5],[1,7],[2,6]]},{\"inputs\":[[2,5,2,1,2],5],\"expected\":[[1,2,2],[5]]}]}";
}
