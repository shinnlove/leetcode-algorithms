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
 * LeetCode 219 · 存在重复元素 II / Contains Duplicate II · Easy
 * 配套笔记  ../LT_0219_数组与哈希_存在重复元素_II.md
 * 增加下标距离限制，维护最近出现位置。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1],3] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #135
 * https://leetcode.cn/problems/contains-duplicate-ii/
 * 哈希表、哈希集合、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0219.Contains%20Duplicate%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contains-duplicate-ii.md
 */
public class LT0219ContainsDuplicateII {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        return new Method1.Solution().containsNearbyDuplicate(nums, k);
    }

    public boolean containsNearbyDuplicateV2(int[] nums, int k) {
        return new Method2.Solution().containsNearbyDuplicate(nums, k);
    }

    public boolean containsNearbyDuplicateV3(int[] nums, int k) {
        return new Method3.Solution().containsNearbyDuplicate(nums, k);
    }

    /**
     * 解法 1 · 哈希表
     * 除值相等外，还要求下标差不超过 $k$。排序会打乱下标，需额外记录位置。 哈希表保存每个值最近一次出现的下标，扫到相同值时检查间距即可。 我们用一个哈希表 $d$ 存放最近遍历到的数以及对应的下标。 遍历数组 $nums$，对于当前遍历到的元素 $nums[i]$，如果在哈希表中存在，并且下标与当前元素的下标之差不超过 $k$，则返回 $true$，否则将当前元素加入哈希表中。 遍历结束后，返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0219.Contains%20Duplicate%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean containsNearbyDuplicate(int[] nums, int k) {
                Map<Integer, Integer> d = new HashMap<>();
                for (int i = 0; i < nums.length; ++i) {
                    // 1. 查 d 时，键 nums[i] 不存在就按 -1000000 处理。仅读取默认值不会向表里插入新键。
                    if (i - d.getOrDefault(nums[i], -1000000) <= k) {
                        return true;
                    }
                    // 2. 样例 1 中，观察本行执行后 d 的变化（节选）  {1:0} → {1:0,2:1} → {1:0,2:1,3:2}。
                    d.put(nums[i], i);
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * We only need to check for duplicates within a sliding window of size `k`. Using a hash set, we maintain exactly the elements in the current window. If a new element already exists in the set, we found a duplicate within distance `k`. We slide the window by removing the leftmost element when the window exceeds size `k`.
     * 时间: O(n) 空间: O(min(n, k))
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contains-duplicate-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean containsNearbyDuplicate(int[] nums, int k) {
                Set<Integer> window = new HashSet<>();
                int L = 0;

                for (int R = 0; R < nums.length; R++) {
                    if (R - L > k) {
                        window.remove(nums[L]);
                        L++;
                    }
                    if (window.contains(nums[R])) {
                        return true;
                    }
                    // 样例 1 中，观察本行执行后 window 的变化（节选）  [1] → [1,2] → [1,2,3]。
                    window.add(nums[R]);
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest approach is to check every pair of elements. For each element, we look at all elements within distance `k` and check if any of them are equal. This guarantees finding a duplicate if one exists within the required distance.
     * 时间: O(n * min(n, k)) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contains-duplicate-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean containsNearbyDuplicate(int[] nums, int k) {
                for (int L = 0; L < nums.length; L++) {
                    for (int R = L + 1; R < Math.min(nums.length, L + k + 1); R++) {
                        if (nums[L] == nums[R]) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(219, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":219,\"name\":\"containsNearbyDuplicate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1],3],\"expected\":true},{\"inputs\":[[1,0,1,1],1],\"expected\":true},{\"inputs\":[[1,2,3,1,2,3],2],\"expected\":false}]}";
}
