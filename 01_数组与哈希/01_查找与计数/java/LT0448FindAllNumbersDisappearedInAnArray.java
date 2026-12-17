package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 448 · 找到所有数组中消失的数字 / Find All Numbers Disappeared in an Array · Easy
 * 配套笔记  ../LT_0448_数组与哈希_找到所有数组中消失的数字.md
 * 值域为 1..n，可标记对应下标。
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,2,7,8,2,3,1]] → [5,6]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #384
 * https://leetcode.cn/problems/find-all-numbers-disappeared-in-an-array/
 * 数组或哈希表、原地修改、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0448.Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-numbers-disappeared-in-an-array.md
 */
public class LT0448FindAllNumbersDisappearedInAnArray {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        return new Method1.Solution().findDisappearedNumbers(nums);
    }

    public List<Integer> findDisappearedNumbersV2(int[] nums) {
        return new Method2.Solution().findDisappearedNumbers(nums);
    }

    public List<Integer> findDisappearedNumbersV3(int[] nums) {
        return new Method3.Solution().findDisappearedNumbers(nums);
    }

    /**
     * 解法 1 · 数组或哈希表
     * 先从 s[x] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 值域为 $[1,n]$，缺的是集合差。哈希集合记录出现过的数，再扫一遍 $1..n$。线性时间，额外 $O(n)$ 空间。 进阶要求常数空间，这一解先保证正确。 我们可以使用数组或哈希表记录数组中的数字，然后遍历 `[1, n]` 区间内的数字，若数字不存在于数组或哈希表中，则说明数组中缺失该数字，将其添加到结果列表中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0448.Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findDisappearedNumbers(int[] nums) {
                int n = nums.length;
                boolean[] s = new boolean[n + 1];
                for (int x : nums) {
                    s[x] = true;
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 1; i <= n; i++) {
                    if (!s[i]) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [5] → [5,6]。
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 原地修改
     * 方法一多用一个集合。值 $x$ 可以把下标 $|x|-1$ 标成负数表示「出现过」，最后仍为正的位置 $i$ 对应缺失的 $i+1$。取绝对值再标记，避免把已标记的值再当正下标。 我们可以遍历数组 $nums$，将 $|nums[i]|-1$ 位置的数字标记为负数，表示数组 $nums[i]$ 出现过。最后遍历数组 $nums$，若 $nums[i]$ 为正数，则说明数组中缺失 $i+1$，将其添加到结果列表中。 遍历结束后，返回结果列表即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0448.Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> findDisappearedNumbers(int[] nums) {
                int n = nums.length;
                for (int x : nums) {
                    int i = Math.abs(x) - 1;
                    if (nums[i] > 0) {
                        nums[i] *= -1;
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    if (nums[i] > 0) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [5] → [5,6]。
                        ans.add(i + 1);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * After sorting, we can use a two-pointer technique to find missing numbers. We iterate through numbers `1` to `n` and use a pointer to track our position in the sorted array. If the current number is not found at the pointer position, it must be missing.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-numbers-disappeared-in-an-array.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> findDisappearedNumbers(int[] nums) {
                int n = nums.length;
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);

                List<Integer> res = new ArrayList<>();
                int idx = 0;
                for (int num = 1; num <= n; num++) {
                    while (idx < n && nums[idx] < num) {
                        // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  1 → 2 → 3 → 4。
                        idx++;
                    }
                    if (idx == n || nums[idx] > num) {
                        res.add(num);
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(448, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":448,\"name\":\"findDisappearedNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,2,7,8,2,3,1]],\"expected\":[5,6]},{\"inputs\":[[1,1]],\"expected\":[2]}]}";
}
