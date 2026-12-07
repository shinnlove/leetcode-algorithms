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
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                List<List<Integer>> ans = new ArrayList<>();
                int n = nums.length;
                for (int i = 0; i < n - 2 && nums[i] <= 0; ++i) {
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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                List<List<Integer>> res = new ArrayList<>();
                for (int i = 0; i < nums.length; i++) {
                    count.put(nums[i], count.get(nums[i]) - 1);
                    if (i > 0 && nums[i] == nums[i - 1]) continue;

                    for (int j = i + 1; j < nums.length; j++) {
                        count.put(nums[j], count.get(nums[j]) - 1);
                        if (j > i + 1 && nums[j] == nums[j - 1]) continue;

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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length; i++) {
                    for (int j = i + 1; j < nums.length; j++) {
                        for (int k = j + 1; k < nums.length; k++) {
                            if (nums[i] + nums[j] + nums[k] == 0) {
                                List<Integer> tmp = Arrays.asList(nums[i], nums[j], nums[k]);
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
