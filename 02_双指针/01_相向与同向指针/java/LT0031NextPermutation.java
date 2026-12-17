package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 31 · 下一个排列 / Next Permutation · Medium
 * 配套笔记  ../LT_0031_双指针_下一个排列.md
 * 找最后一个上升位置，交换后逆序后缀。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [1,3,2]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #128
 * https://leetcode.cn/problems/next-permutation/
 * 两次遍历、贪心、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0031.Next%20Permutation/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-permutation.md
 */
public class LT0031NextPermutation {
    public void nextPermutation(int[] nums) {
        new Method1.Solution().nextPermutation(nums);
    }

    public void nextPermutationV2(int[] nums) {
        new Method2.Solution().nextPermutation(nums);
    }

    public void nextPermutationV3(int[] nums) {
        new Method3.Solution().nextPermutation(nums);
    }

    /**
     * 解法 1 · 两次遍历
     * 若生成全部排列再取当前序列的后继，时间复杂度为 $O(n!)$。 $n ≤ 100$，无法通过，且题目要求原地修改、仅使用常数额外空间。 我们并不需要全集，只需字典序中紧邻的下一个。下一个排列必须严格大于当前序列，且改动应尽量靠右、幅度尽量小。 注意到，最长降序后缀已经是该段能排出的最大形态；它左侧的 $nums[i]$ 才是需要抬高的枢轴。后缀里刚好比 $nums[i]$ 大的数位于最右侧，交换后再将后缀翻成升序，改动便落在最右边。若整段均为降序，则不存在更大的排列，反转即回到最小排列。 我们先从后往前遍历数组 $nums$，找到第一个满足 $nums[i] \lt nums[i + 1]$ 的位置 $i$，那么 $nums[i]$ 就是我们需要交换的元素，而 $nums[i + 1]$ 到 $nums[n - 1]$ 的元素是一个降序序列。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0031.Next%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void nextPermutation(int[] nums) {
                // 若生成全部排列再取当前序列的后继，时间复杂度为 O(n!)。 n \le 100，无法通过，且题目要求原地修改、仅使用常数额外空间。 我们并不需要全集，只需字典序中紧邻的下一个。下一个排列必须严格大于当前序列，且改动应尽量靠右、幅度尽量小。 注意到，最长降序后缀已经是该段能排出的最大形态；它左侧的 nums[i] 才是需要抬高的枢轴。后缀里刚好比 nums[i] 大的数位于最右侧，交换后再将后缀翻成升序，改动便落在最右边。若整段均为降序，则不存在更大的排列，反转即回到最小排列。
                int n = nums.length;
                int i = n - 2;
                for (; i >= 0; --i) {
                    if (nums[i] < nums[i + 1]) {
                        break;
                    }
                }
                // 边界自测  令 i 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (i >= 0) {
                    for (int j = n - 1; j > i; --j) {
                        if (nums[j] > nums[i]) {
                            swap(nums, i, j);
                            break;
                        }
                    }
                }

                for (int j = i + 1, k = n - 1; j < k; ++j, --k) {
                    swap(nums, j, k);
                }
            }

            private void swap(int[] nums, int i, int j) {
                int t = nums[j];
                nums[j] = nums[i];
                nums[i] = t;
            }
        }
    }

    /**
     * 解法 2 · 贪心
     * To find the next lexicographically greater permutation, we need to make the smallest possible change that increases the array's value. The key insight is to find the rightmost position where we can make an increase. Scan from right to left to find the first element that is smaller than its right neighbor. This element (call it `pivot`) can be swapped with something larger to get a bigger permutation. We then find the smalle…
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-permutation.md
     */
    public static class Method2 {
        public static class Solution {
            public void nextPermutation(int[] nums) {
                int n = nums.length;
                int i = n - 2;
                while (i >= 0 && nums[i] >= nums[i + 1]) {
                    i--;
                }
                // 边界自测  令 i 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (i >= 0) {
                    int j = n - 1;
                    while (nums[j] <= nums[i]) {
                        j--;
                    }
                    swap(nums, i, j);
                }
                int l = i + 1, r = n - 1;
                while (l < r) {
                    swap(nums, l++, r--);
                }
            }

            private void swap(int[] nums, int i, int j) {
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The most straightforward approach generates all permutations of the array, sorts them in lexicographic order, finds the current permutation in that sorted list, and returns the next one. If we are at the last permutation, we wrap around to the first. This approach is extremely inefficient for large arrays since the number of permutations is n!, but it demonstrates the concept of what "next permutation" means.
     * 时间: O(n! * n) 空间: O(n! * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-permutation.md
     */
    public static class Method3 {
        public static class Solution {
            public void nextPermutation(int[] nums) {
                List<List<Integer>> perms = permute(nums.clone());
                Collections.sort(perms, (a, b) -> {
                    for (int i = 0; i < a.size(); i++) {
                        int diff = a.get(i) - b.get(i);
                        if (diff != 0) return diff;
                    }
                    return 0;
                });
                for (int i = 0; i < perms.size(); i++) {
                    List<Integer> p = perms.get(i);
                    boolean match = true;
                    for (int j = 0; j < nums.length; j++) {
                        if (p.get(j) != nums[j]) { match = false; break; }
                    }
                    if (match) {
                        List<Integer> next = perms.get((i + 1) % perms.size());
                        for (int j = 0; j < nums.length; j++) {
                            nums[j] = next.get(j);
                        }
                        return;
                    }
                }
            }

            private List<List<Integer>> permute(int[] nums) {
                List<List<Integer>> res = new ArrayList<>();
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                boolean[] used = new boolean[nums.length];
                List<Integer> path = new ArrayList<>();
                dfs(nums, used, path, res);
                return res;
            }

            private void dfs(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
                if (path.size() == nums.length) {
                    res.add(new ArrayList<>(path));
                    return;
                }
                for (int i = 0; i < nums.length; i++) {
                    if (used[i]) continue;
                    if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
                    used[i] = true;
                    // 2. 样例 1 中，观察本行执行后 path 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,3]。
                    path.add(nums[i]);
                    dfs(nums, used, path, res);
                    path.remove(path.size() - 1);
                    used[i] = false;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(31, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":31,\"name\":\"nextPermutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":[1,3,2]},{\"inputs\":[[3,2,1]],\"expected\":[1,2,3]},{\"inputs\":[[1,1,5]],\"expected\":[1,5,1]}]}";
}
