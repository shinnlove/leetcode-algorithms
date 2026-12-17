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
 * LeetCode 47 · 全排列 II / Permutations II · Medium
 * 配套笔记  ../LT_0047_回溯_全排列_II.md
 * 输入可重复，排序后跳过同层等值分支。
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2]] → [[1,1,2],[1,2,1],[2,1,1]]
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #309
 * https://leetcode.cn/problems/permutations-ii/
 * 排序 + 回溯、回溯 (哈希集合)、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0047.Permutations%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations-ii.md
 */
public class LT0047PermutationsII {
    public List<List<Integer>> permuteUnique(int[] nums) {
        return new Method1.Solution().permuteUnique(nums);
    }

    public List<List<Integer>> permuteUniqueV2(int[] nums) {
        return new Method2.Solution().permuteUnique(nums);
    }

    public List<List<Integer>> permuteUniqueV3(int[] nums) {
        return new Method3.Solution().permuteUnique(nums);
    }

    /**
     * 解法 1 · 排序 + 回溯
     * 若直接套上一题的回溯，再用集合去除重复结果，当 $n ≤ 8$ 且数组含相同数字时，搜索树会被复制多份，事后去重既慢又费空间。 两个相同的数在同一层交换顺序，得到的仍是同一个排列。因此相同值在同一层只应被选择一次。 为此先让相等的数相邻，并在同一层跳过「前一个相同值尚未使用」的情况。每个位置上每种值只展开一次，生成的都是不重复排列。 我们可以先对数组进行排序，这样就可以将重复的数字放在一起，方便我们进行去重。 然后，我们设计一个函数 $dfs(i)$，表示当前需要填写第 $i$ 个位置的数。函数的具体实现如下： - 如果 $i = n$，说明我们已经填写完毕，将当前排列加入答案数组中，然后返回。 - 否则，我们枚举第 $i$ 个位置的数 $nums[j]$，其中 $j$ 的范围是 $[0, n - 1]$。我们需要保证 $nums[j]$ 没有被使用过，并且与前面枚举的数不同，这样才能保证当前排列不重复。
     * 时间复杂度 O(nn!)，空间复杂度 O(n)。其中 n 是数组的长度。需要进行 n! 次枚举，每次枚举需要 O(n) 的时间来判断是否重复。另外，我们需要一个标记数组来标记每个位置是否被使用过，因此空间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0047.Permutations%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int[] nums;
            private boolean[] vis;

            public List<List<Integer>> permuteUnique(int[] nums) {
                // 若直接套上一题的回溯，再用集合去除重复结果，当 n \le 8 且数组含相同数字时，搜索树会被复制多份，事后去重既慢又费空间。 两个相同的数在同一层交换顺序，得到的仍是同一个排列。因此相同值在同一层只应被选择一次。 为此先让相等的数相邻，并在同一层跳过「前一个相同值尚未使用」的情况。每个位置上每种值只展开一次，生成的都是不重复排列。
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                this.nums = nums;
                vis = new boolean[nums.length];
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i == nums.length) {
                    // 2. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                for (int j = 0; j < nums.length; ++j) {
                    if (vis[j] || (j > 0 && nums[j] == nums[j - 1] && !vis[j - 1])) {
                        continue;
                    }
                    t.add(nums[j]);
                    // 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[j] = true;
                    dfs(i + 1);
                    vis[j] = false;
                    t.remove(t.size() - 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 回溯 (哈希集合)
     * Since the input array may contain duplicates, generating all permutations naively would produce duplicate results. One straightforward way to handle this is to generate all permutations using standard backtracking and store them in a hash set, which automatically filters out duplicates. We mark elements as "used" by temporarily replacing them with a sentinel value, ensuring each element is used exactly once per permutation.
     * 时间: O(n! * n) 空间: O(n! * n) for the hash set.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations-ii.md
     */
    public static class Method2 {
        public static class Solution {
            private Set<List<Integer>> res;

            public List<List<Integer>> permuteUnique(int[] nums) {
                res = new HashSet<>();
                List<Integer> perm = new ArrayList<>();
                backtrack(nums, perm);
                return new ArrayList<>(res);
            }

            private void backtrack(int[] nums, List<Integer> perm) {
                if (perm.size() == nums.length) {
                    res.add(new ArrayList<>(perm));
                    return;
                }

                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] != Integer.MIN_VALUE) {
                        int temp = nums[i];
                        // 样例 1 中，观察本行执行后 perm 的变化（节选）  [1] → [1,1] → [1,1,2] → [1,2]。
                        perm.add(nums[i]);
                        nums[i] = Integer.MIN_VALUE;
                        backtrack(nums, perm);
                        nums[i] = temp;
                        perm.remove(perm.size() - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 排序与位运算
     * This approach uses the "next permutation" algorithm to iterate through all permutations in lexicographic order. Starting from the smallest permutation (sorted array), we repeatedly find the next lexicographically larger permutation until we cycle back to the beginning. Since we generate permutations in strict order, duplicates in the input naturally produce unique permutations without extra handling.
     * 时间: O(n! * n) 空间: O(n! * n) for the output list.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> permuteUnique(int[] nums) {
                int n = nums.length;
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                List<List<Integer>> res = new ArrayList<>();
                res.add(toList(nums));

                while (true) {
                    int i = n - 2;
                    while (i >= 0 && nums[i] >= nums[i + 1]) i--;

                    if (i < 0) break;

                    int j = n - 1;
                    while (nums[j] <= nums[i]) j--;

                    swap(nums, i, j);
                    reverse(nums, i + 1, n - 1);
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[1,1,2],[1,2,1]] → [[1,1,2],[1,2,1],[2,1,1]]。
                    res.add(toList(nums));
                }

                return res;
            }

            private void reverse(int[] nums, int l, int r) {
                while (l < r) {
                    swap(nums, l++, r--);
                }
            }

            private void swap(int[] nums, int i, int j) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }

            private List<Integer> toList(int[] nums) {
                List<Integer> list = new ArrayList<>();
                for (int num : nums) list.add(num);
                return list;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(47, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":47,\"name\":\"permuteUnique\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2]],\"expected\":[[1,1,2],[1,2,1],[2,1,1]]},{\"inputs\":[[1,2,3]],\"expected\":[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]}]}";
}
