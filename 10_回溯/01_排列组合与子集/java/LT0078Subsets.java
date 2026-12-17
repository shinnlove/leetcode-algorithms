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
 * LeetCode 78 · 子集 / Subsets · Medium
 * 配套笔记  ../LT_0078_回溯_子集.md
 * 子集每个元素选或不选。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #85
 * https://leetcode.cn/problems/subsets/
 * DFS(回溯)、二进制枚举、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0078.Subsets/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subsets.md
 */
public class LT0078Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        return new Method1.Solution().subsets(nums);
    }

    public List<List<Integer>> subsetsV2(int[] nums) {
        return new Method2.Solution().subsets(nums);
    }

    public List<List<Integer>> subsetsV3(int[] nums) {
        return new Method3.Solution().subsets(nums);
    }

    /**
     * 解法 1 · DFS(回溯)
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每个元素只有选与不选两种可能，子集共 $2^n$ 个。 $n ≤ 10$，全部列出即可。 递归可以按元素下标展开这棵决策树：从下标 $i$ 出发，先不选 $nums[i]$，再选中并回溯弹出。当 $i = n$ 时将当前路径拷入答案。题目保证元素互不相同，因此不会产生重复子集。 我们设计一个函数 $dfs(i)$，表示从数组的第 $i$ 个元素开始搜索所有子集。函数 $dfs(i)$ 的执行逻辑如下： - 如果 $i=n$，表示当前已经搜索结束，将当前得到的子集 $t$ 加入答案数组 $ans$ 中，然后返回； - 否则，我们可以选择不选择当前元素，直接执行 $dfs(i+1)$；也可以选择当前元素，即把当前元素 $nums[i]$ 加入子集 $t$，然后执行 $dfs(i+1)$，注意要在执行 $dfs(i+1)$ 以后再将 $nums[i]$ 从子集 $t$ 中移除（回溯）。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 为数组的长度。一共有 2^n 个子集，每个子集需要 O(n) 的时间来构造。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0078.Subsets/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] nums;

            public List<List<Integer>> subsets(int[] nums) {
                // 每个元素只有选与不选两种可能，子集共 2^n 个。 n \le 10，全部列出即可。 递归可以按元素下标展开这棵决策树：从下标 i 出发，先不选 nums[i]，再选中并回溯弹出。当 i = n 时将当前路径拷入答案。题目保证元素互不相同，因此不会产生重复子集。
                this.nums = nums;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i == nums.length) {
                    // 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                dfs(i + 1);
                t.add(nums[i]);
                dfs(i + 1);
                t.remove(t.size() - 1);
            }
        }
    }

    /**
     * 解法 2 · 二进制枚举
     * 方法一依靠递归栈把「选 / 不选」展开，调用开销与递归深度均为 $O(n)$。 $n$ 很小，也可以把每个子集对应成 $[0, 2^n)$ 中的一个掩码：第 $i$ 位为 $1$ 则收入 $nums[i]$。少一层函数调用，时间复杂度同为 $O(n 2^n)$。 我们也可以使用二进制枚举的方法得到所有的子集。 我们可以使用 $2^n$ 个二进制数来表示 $n$ 个元素的所有子集，对于当前二进制数 $mask$，如果第 $i$ 位为 $1$，表示选择了第 $i$ 个元素，否则表示不选择第 $i$ 个元素。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 为数组的长度。一共有 2^n 个子集，每个子集需要 O(n) 的时间来构造。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0078.Subsets/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> subsets(int[] nums) {
                // 方法一依靠递归栈把「选 / 不选」展开，调用开销与递归深度均为 O(n)。 n 很小，也可以把每个子集对应成 [0, 2^n) 中的一个掩码：第 i 位为 1 则收入 nums[i]。少一层函数调用，时间复杂度同为 O(n 2^n)。
                int n = nums.length;
                List<List<Integer>> ans = new ArrayList<>();
                for (int mask = 0; mask < 1 << n; ++mask) {
                    List<Integer> t = new ArrayList<>();
                    for (int i = 0; i < n; ++i) {
                        if (((mask >> i) & 1) == 1) {
                            t.add(nums[i]);
                        }
                    }
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[]] → [[],[1]] → [[],[1],[2]] → [[],[1],[2],[1,2]]。
                    ans.add(t);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 位运算
     * Start with just one subset: the empty set `[]`. For every number in the array, we take all the subsets we have so far and create new subsets by adding the current number to each of them. Example: - Start: `[[]]` - Add `1` → `[[], [1]]` - Add `2` → `[[], [1], [2], [1,2]]` - Add `3` → `[[], [1], [2], [1,2], [3], [1,3], [2,3], [1,2,3]]` Each step doubles the number of subsets.
     * 时间: O(n * 2 ^ n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subsets.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> subsets(int[] nums) {
                List<List<Integer>> res = new ArrayList<>();
                res.add(new ArrayList<>());

                for (int num : nums) {
                    // 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2 → 4。
                    int size = res.size();
                    for (int i = 0; i < size; i++) {
                        List<Integer> subset = new ArrayList<>(res.get(i));
                        subset.add(num);
                        res.add(subset);
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(78, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":78,\"name\":\"subsets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]},{\"inputs\":[[0]],\"expected\":[[],[0]]}]}";
}
