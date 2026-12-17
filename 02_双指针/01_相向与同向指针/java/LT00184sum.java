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
 * LeetCode 18 · 四数之和 / 4Sum · Medium
 * 配套笔记  ../LT_0018_双指针_四数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,-1,0,-2,2],0] → [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #256
 * https://leetcode.cn/problems/4sum/
 * 排序 + 双指针、哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0018.4Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/4sum.md
 */
public class LT00184sum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        return new Method1.Solution().fourSum(nums, target);
    }

    public List<List<Integer>> fourSumV2(int[] nums, int target) {
        return new Method2.Solution().fourSum(nums, target);
    }

    public List<List<Integer>> fourSumV3(int[] nums, int target) {
        return new Method3.Solution().fourSum(nums, target);
    }

    /**
     * 解法 1 · 排序 + 双指针
     * 四重循环枚举后再用集合去重，时间复杂度为 $O(n^4)$。 $n ≤ 200$，难以通过。固定前两个数之后，问题退化为两数之和，哈希表可以将内层降至线性，但去重较繁琐，也需要额外空间。 题目要求四元组不重复，并不限定原顺序。先将数组排序，重复元素会相邻，枚举 $i$、 $j$ 时跳过相同值即可；有序之后，剩下的两数之和可以用左右指针在线性时间内完成。因此排序后两层枚举前两个数，在右侧用双指针夹逼，时间降至 $O(n^3)$。 我们注意到，题目中要求找到不重复的四元组，那么我们可以先对数组进行排序，这样就可以方便地跳过重复的元素。 接下来，我们枚举四元组的前两个元素 $nums[i]$ 和 $nums[j]$，其中 $i \lt j$，在枚举的过程中，我们跳过重复的 $nums[i]$ 和 $nums[j]$。
     * 时间复杂度 O(n^3)，空间复杂度 O(log n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0018.4Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> fourSum(int[] nums, int target) {
                // 四重循环枚举后再用集合去重，时间复杂度为 O(n^4)。 n \le 200，难以通过。固定前两个数之后，问题退化为两数之和，哈希表可以将内层降至线性，但去重较繁琐，也需要额外空间。 题目要求四元组不重复，并不限定原顺序。先将数组排序，重复元素会相邻，枚举 i、 j 时跳过相同值即可；有序之后，剩下的两数之和可以用左右指针在线性时间内完成。因此排序后两层枚举前两个数，在右侧用双指针夹逼，时间降至 O(n^3)。
                int n = nums.length;
                List<List<Integer>> ans = new ArrayList<>();
                if (n < 4) {
                    return ans;
                }
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                for (int i = 0; i < n - 3; ++i) {
                    if (i > 0 && nums[i] == nums[i - 1]) {
                        continue;
                    }
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n - 2; ++j) {
                        if (j > i + 1 && nums[j] == nums[j - 1]) {
                            continue;
                        }
                        int k = j + 1, l = n - 1;
                        while (k < l) {
                            long x = (long) nums[i] + nums[j] + nums[k] + nums[l];
                            if (x < target) {
                                ++k;
                            } else if (x > target) {
                                --l;
                            } else {
                                ans.add(Arrays.asList(nums[i], nums[j], nums[k++], nums[l--]));
                                while (k < l && nums[k] == nums[k - 1]) {
                                    ++k;
                                }
                                while (k < l && nums[l] == nums[l + 1]) {
                                    --l;
                                }
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * We can reduce one loop by using a hash map. After sorting, we fix the first three elements with nested loops and use the hash map to check if the fourth element exists. The hash map stores the count of each number, and we decrement counts as we iterate to avoid using the same element twice. This reduces complexity from O(n^4) to O(n^3) while still handling duplicates by skipping consecutive equal elements.
     * 时间: O(n ^ 3) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/4sum.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> fourSum(int[] nums, int target) {
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    // 2. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }
                List<List<Integer>> res = new ArrayList<>();

                for (int i = 0; i < nums.length; i++) {
                    count.put(nums[i], count.get(nums[i]) - 1);
                    if (i > 0 && nums[i] == nums[i - 1]) continue;

                    // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < nums.length; j++) {
                        count.put(nums[j], count.get(nums[j]) - 1);
                        if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                        for (int k = j + 1; k < nums.length; k++) {
                            count.put(nums[k], count.get(nums[k]) - 1);
                            if (k > j + 1 && nums[k] == nums[k - 1]) continue;

                            // 4. 样例 1 中，观察本行执行后 fourth 的变化（节选）  3 → 2 → 1 → 2。
                            long fourth = target - (nums[i] + nums[j] + 0L + nums[k]);
                            if (fourth > Integer.MAX_VALUE || fourth < Integer.MIN_VALUE) {
                                continue;
                            }
                            if (count.getOrDefault((int) fourth, 0) > 0) {
                                res.add(Arrays.asList(nums[i], nums[j], nums[k], (int) fourth));
                            }
                        }

                        for (int k = j + 1; k < nums.length; k++) {
                            count.put(nums[k], count.get(nums[k]) + 1);
                        }
                    }

                    for (int j = i + 1; j < nums.length; j++) {
                        count.put(nums[j], count.get(nums[j]) + 1);
                    }
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest approach is to try all possible combinations of four distinct elements and check if their sum equals the target. To avoid duplicate quadruplets, we first sort the array and use a set to store unique results. While this guarantees correctness, checking every combination of four elements is extremely slow for larger inputs.
     * 时间: O(n ^ 4) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/4sum.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> fourSum(int[] nums, int target) {
                int n = nums.length;
                // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                Set<List<Integer>> res = new HashSet<>();

                for (int a = 0; a < n; a++) {
                    for (int b = a + 1; b < n; b++) {
                        for (int c = b + 1; c < n; c++) {
                            for (int d = c + 1; d < n; d++) {
                                if (nums[a] + nums[b] + 0L + nums[c] + nums[d] == target) {
                                    res.add(Arrays.asList(nums[a], nums[b], nums[c], nums[d]));
                                }
                            }
                        }
                    }
                }

                return new ArrayList<>(res);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(18, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":18,\"name\":\"fourSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,-1,0,-2,2],0],\"expected\":[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]},{\"inputs\":[[2,2,2,2,2],8],\"expected\":[[2,2,2,2]]}]}";
}
