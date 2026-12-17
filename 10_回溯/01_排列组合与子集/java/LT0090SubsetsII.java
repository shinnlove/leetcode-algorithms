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
 * LeetCode 90 · 子集 II / Subsets II · Medium
 * 配套笔记  ../LT_0090_回溯_子集_II.md
 * 子集含重复值，同层去重。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2]] → [[],[1],[1,2],[1,2,2],[2],[2,2]]
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #288
 * https://leetcode.cn/problems/subsets-ii/
 * 排序 + DFS、排序 + 二进制枚举、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0090.Subsets%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subsets-ii.md
 */
public class LT0090SubsetsII {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        return new Method1.Solution().subsetsWithDup(nums);
    }

    public List<List<Integer>> subsetsWithDupV2(int[] nums) {
        return new Method2.Solution().subsetsWithDup(nums);
    }

    public List<List<Integer>> subsetsWithDupV3(int[] nums) {
        return new Method3.Solution().subsetsWithDup(nums);
    }

    /**
     * 解法 1 · 排序 + DFS
     * 与「子集」一样做选或不选的 DFS，可以直接收集全部子集。存在重复元素时，同一多重集（例如 $[1, 2]$）会出现多次。 $n ≤ 10$，子集个数本身不多，却不满足「解集不能包含重复子集」。 相同值的不同下标被当成了不同选择。先排序使相同值相邻；在「不选」的那条分支上跳过后续相等元素，每种多重集便只生成一次。 排序后的 DFS 先选 $i$，回溯后再跳过所有等于 $nums[i]$ 的位置继续。选几个相同值由递归深度决定，不会并列出两份相同子集。 我们可以先对数组 $nums$ 进行排序，方便去重。 然后，我们设计一个函数 $dfs(i)$，表示当前从第 $i$ 个元素开始搜索子集。函数 $dfs(i)$ 的执行逻辑如下： 如果 $i ≥ n$，说明已经搜索完所有元素，将当前子集加入答案数组中，递归结束。 如果 $i < n$，将第 $i$ 个元素加入子集，执行 $dfs(i + 1)$，然后将第 $i$ 个元素从子集中移除。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0090.Subsets%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] nums;

            public List<List<Integer>> subsetsWithDup(int[] nums) {
                // 与「子集」一样做选或不选的 DFS，可以直接收集全部子集。存在重复元素时，同一多重集（例如 [1, 2]）会出现多次。 n \le 10，子集个数本身不多，却不满足「解集不能包含重复子集」。 相同值的不同下标被当成了不同选择。先排序使相同值相邻；在「不选」的那条分支上跳过后续相等元素，每种多重集便只生成一次。 排序后的 DFS 先选 i，回溯后再跳过所有等于 nums[i] 的位置继续。选几个相同值由递归深度决定，不会并列出两份相同子集。
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                this.nums = nums;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i >= nums.length) {
                    // 2. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                t.add(nums[i]);
                dfs(i + 1);
                int x = t.remove(t.size() - 1);
                while (i + 1 < nums.length && nums[i + 1] == x) {
                    ++i;
                }
                dfs(i + 1);
            }
        }
    }

    /**
     * 解法 2 · 排序 + 二进制枚举
     * 方法一已经去重，但递归依赖调用栈，跳过相同值的逻辑也写在回溯里。 $n ≤ 10$，也可以直接枚举 $2^n$ 个掩码。 将「选或不选」改成二进制位： $mask$ 的第 $i$ 位表示是否选 $nums[i]$。若选了 $i$ 却没选 $i-1$、且两值相同，说明跳过了靠前的相同值，属于重复方案，应丢弃。时间同阶，写成一层循环即可。 与方法一类似，我们先对数组 $nums$ 进行排序，方便去重。 接下来，我们在 $[0, 2^n)$ 的范围内枚举一个二进制数 $mask$，其中 $mask$ 的二进制表示是一个 $n$ 位的位串，如果 $mask$ 的第 $i$ 位为 $1$，表示选择 $nums[i]$，为 $0$ 表示不选择 $nums[i]$。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0090.Subsets%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> subsetsWithDup(int[] nums) {
                // 方法一已经去重，但递归依赖调用栈，跳过相同值的逻辑也写在回溯里。 n \le 10，也可以直接枚举 2^n 个掩码。 将「选或不选」改成二进制位： mask 的第 i 位表示是否选 nums[i]。若选了 i 却没选 i-1、且两值相同，说明跳过了靠前的相同值，属于重复方案，应丢弃。时间同阶，写成一层循环即可。
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                List<List<Integer>> ans = new ArrayList<>();
                for (int mask = 0; mask < 1 << n; ++mask) {
                    List<Integer> t = new ArrayList<>();
                    boolean ok = true;
                    for (int i = 0; i < n; ++i) {
                        if ((mask >> i & 1) == 1) {
                            if (i > 0 && (mask >> (i - 1) & 1) == 0 && nums[i] == nums[i - 1]) {
                                ok = false;
                                break;
                            }
                            t.add(nums[i]);
                        }
                    }
                    if (ok) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[]] → [[],[1]] → [[],[1],[2]] → [[],[1],[2],[1,2]]。
                        ans.add(t);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * This brute-force method generates every possible subset by making a binary choice at each index: - Include the current number, or - Skip the current number. Since duplicates exist, many generated subsets may look identical. To avoid returning duplicates, we: 1. Sort the array first, so duplicates are next to each other. 2. Store each subset as a tuple inside a set, because: - Sets automatically remove duplicates. - Tuples a…
     * 时间: O(n * 2 ^n) 空间: O(2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subsets-ii.md
     */
    public static class Method3 {
        public static class Solution {
            Set<List<Integer>> res = new HashSet<>();

            public List<List<Integer>> subsetsWithDup(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                backtrack(nums, 0, new ArrayList<>());
                return new ArrayList<>(res);
            }

            private void backtrack(int[] nums, int i, List<Integer> subset) {
                if (i == nums.length) {
                    res.add(new ArrayList<>(subset));
                    return;
                }

                // 2. 样例 1 中，观察本行执行后 subset 的变化（节选）  [1] → [1,2] → [1,2,2] → [1,2]。
                subset.add(nums[i]);
                backtrack(nums, i + 1, subset);
                subset.remove(subset.size() - 1);
                backtrack(nums, i + 1, subset);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(90, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":90,\"name\":\"subsetsWithDup\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2]],\"expected\":[[],[1],[1,2],[1,2,2],[2],[2,2]]},{\"inputs\":[[0]],\"expected\":[[],[0]]}]}";
}
