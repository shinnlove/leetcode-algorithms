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
 * LeetCode 15 · 三数之和 / 3Sum · Medium
 * 配套笔记  ../LT_0015_双指针_三数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[-1,0,1,2,-1,-4]] → [[-1,-1,2],[-1,0,1]]
 * 自测  用 [-1,-1,0,1,2] 自测。允许两个不同位置都取 −1，但同一个三元组只输出一次。
 * 02_双指针 / 01_相向与同向指针 · 全局 #14
 * https://leetcode.cn/problems/3sum/
 * 排序 + 双指针、哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0015.3Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/three-integer-sum.md
 */
public class LT00153sum {
    public List<List<Integer>> threeSum(int[] nums) {
        return new Method1.Solution().threeSum(nums);
    }

    public List<List<Integer>> threeSumV2(int[] nums) {
        return new Method2.Solution().threeSum(nums);
    }

    public List<List<Integer>> threeSumV3(int[] nums) {
        return new Method3.Solution().threeSum(nums);
    }

    /**
     * 解法 1 · 排序 + 双指针
     * 三重循环枚举后再用集合去重，时间复杂度为 $O(n^3)$。 $n ≤ 3000$，无法通过。固定一个数后，问题退化为两数之和，哈希表可以将时间降至 $O(n^2)$，但去重较繁琐，也需要额外空间。 题目并不要求三元组按原顺序返回。先将数组排序，重复元素会相邻，便于跳过；有序之后，两数之和可以用左右指针在线性时间内完成。若 $nums[i] > 0$，其后均为正数，三数之和不可能为 $0$，可以直接结束。因此排序后枚举第一个数，在右侧用双指针夹逼即可。 我们注意到，题目不要求我们按照顺序返回三元组，因此我们不妨先对数组进行排序，这样就可以方便地跳过重复的元素。 接下来，我们枚举三元组的第一个元素 $nums[i]$，其中 $0 ≤ i \lt n - 2$。
     * 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0015.3Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> threeSum(int[] nums) {
                // 三重循环枚举后再用集合去重，时间复杂度为 O(n^3)。 n \le 3000，无法通过。固定一个数后，问题退化为两数之和，哈希表可以将时间降至 O(n^2)，但去重较繁琐，也需要额外空间。 题目并不要求三元组按原顺序返回。先将数组排序，重复元素会相邻，便于跳过；有序之后，两数之和可以用左右指针在线性时间内完成。若 nums[i] > 0，其后均为正数，三数之和不可能为 0，可以直接结束。因此排序后枚举第一个数，在右侧用双指针夹逼即可。
                // 1. 排序后相等的数聚在一起，剩余两数之和也随左右指针单调变化。
                Arrays.sort(nums);
                List<List<Integer>> ans = new ArrayList<>();
                int n = nums.length;
                for (int i = 0; i < n - 2 && nums[i] <= 0; ++i) {
                    // 2. 跳过重复的第一个数。同一轮内部仍然允许选两个值相等的位置。
                    if (i > 0 && nums[i] == nums[i - 1]) {
                        continue;
                    }
                    int j = i + 1, k = n - 1;
                    while (j < k) {
                        int x = nums[i] + nums[j] + nums[k];
                        if (x < 0) {
                            ++j;
                        } else if (x > 0) {
                            --k;
                        } else {
                            ans.add(Arrays.asList(nums[i], nums[j++], nums[k--]));
                            // 3. 这个三元组已经写入，越过相等的端点才能避免重复输出。
                            while (j < k && nums[j] == nums[j - 1]) {
                                ++j;
                            }
                            while (j < k && nums[k] == nums[k + 1]) {
                                --k;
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
     * After sorting the array, we can fix two numbers and look for the third number that completes the triplet. To do this efficiently, we use a hash map that stores how many times each number appears. As we pick the first and second numbers, we temporarily reduce their counts in the map so we don't reuse them. Then we check whether the needed third value still exists in the map. Sorting also helps us skip duplicates easily so we…
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/three-integer-sum.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> threeSum(int[] nums) {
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

                        // 4. 样例 1 中，观察本行执行后 target 的变化（节选）  5 → 4 → 3 → 2。
                        int target = -(nums[i] + nums[j]);
                        if (count.getOrDefault(target, 0) > 0) {
                            res.add(Arrays.asList(nums[i], nums[j], target));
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
     * The brute-force approach simply tries every possible triplet. Since we check all combinations `(i, j, k)` with `i < j < k`, we are guaranteed to find all sets of three numbers that sum to zero. Sorting helps keep the triplets in order and makes it easier to avoid duplicates by storing them in a set.
     * 时间: O(n ^ 3) 空间: O(m), plus the space used by the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/three-integer-sum.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> threeSum(int[] nums) {
                Set<List<Integer>> res = new HashSet<>();
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length; i++) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < nums.length; j++) {
                        for (int k = j + 1; k < nums.length; k++) {
                            if (nums[i] + nums[j] + nums[k] == 0) {
                                List<Integer> tmp = Arrays.asList(nums[i], nums[j], nums[k]);
                                // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  [[-1,-1,2]] → [[-1,-1,2],[-1,0,1]] → [[-1,-1,2],[-1,0,1]]。
                                res.add(tmp);
                            }
                        }
                    }
                }
                return new ArrayList<>(res);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(15, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":15,\"name\":\"threeSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-1,0,1,2,-1,-4]],\"expected\":[[-1,-1,2],[-1,0,1]]},{\"inputs\":[[0,1,1]],\"expected\":[]},{\"inputs\":[[0,0,0]],\"expected\":[[0,0,0]]}]}";
}
