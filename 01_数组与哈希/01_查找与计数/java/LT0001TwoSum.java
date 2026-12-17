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
 * LeetCode 1 · 两数之和 / Two Sum · Easy
 * 配套笔记  ../LT_0001_数组与哈希_两数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,7,11,15],9] → [0,1]
 * 自测  [3,3] 的目标是 6。若查到的是自身下标，这一对仍然无效。试一试把补数查询移到写入之前。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1
 * https://leetcode.cn/problems/two-sum/
 * 单遍哈希、带原下标排序与相向双指针、枚举下标对
 * https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
 * 本版编写 · 排序与双指针对照
 */
public class LT0001TwoSum {
    public int[] twoSum(int[] nums, int target) {
        return new Method1.Solution().twoSum(nums, target);
    }

    public int[] twoSumV2(int[] nums, int target) {
        return new Method2.Solution().twoSum(nums, target);
    }

    public int[] twoSumV3(int[] nums, int target) {
        return new Method3.Solution().twoSum(nums, target);
    }

    /**
     * 解法 1 · 单遍哈希
     * 先查询左侧前缀中的补数，再记录当前下标。查表时当前下标尚未入表，所以相等值也需要两个位置。
     * 时间均摊 O(n)，空间 O(n)。
     * 参考 https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
     */
    public static class Method1 {
        public static class Solution {
            public int[] twoSum(int[] nums, int target) {
                // 1. seen 把已读数值映射到一个可用的原下标，题目要返回位置。
                Map<Integer, Integer> seen = new HashMap<>();
                for (int right = 0; right < nums.length; right++) {
                    // 只查询左侧前缀，因此相等的数可以配对，同一个下标不能用两次。
                    Integer left = seen.get(target - nums[right]);
                    if (left != null) return new int[]{left, right};
                    // 2. 写在查询之后，保证当前元素无法和自己配对。
                    seen.put(nums[right], right);
                }
                throw new IllegalArgumentException("No pair");
            }
        }
    }

    /**
     * 解法 2 · 带原下标排序与相向双指针
     * 先建立数值和下标的对。若最小值与最大值之和仍偏小，可排除左端与任何更小值的组合。
     * 时间 O(n log n)，空间 O(n)。
     * 本版编写 · 排序与双指针对照
     */
    public static class Method2 {
        public static class Solution {
            public int[] twoSum(int[] nums, int target) {
                int[][] sorted = new int[nums.length][2];
                for (int i = 0; i < nums.length; i++) sorted[i] = new int[]{nums[i], i};
                // 1. 按值排序，保留成对的原下标供最后返回。
                Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
                for (int lo = 0, hi = sorted.length - 1; lo < hi;) {
                    long total = (long) sorted[lo][0] + sorted[hi][0];
                    // 2. 命中时返回原数组位置。排序后的左右游标不一定等于原位置。
                    if (total == target) return new int[]{sorted[lo][1], sorted[hi][1]};
                    // 总和太小，lo 与比 hi 更小的数也不能配对，可以排除整行。
                    if (total < target) lo++; else hi--;
                }
                throw new IllegalArgumentException("No pair");
            }
        }
    }

    /**
     * 解法 3 · 枚举下标对
     * 依次固定左下标，只检查更靠右的位置，每个无序下标对仅出现一次。
     * 时间 O(n²)，空间 O(1)。
     * 参考 https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
     */
    public static class Method3 {
        public static class Solution {
            public int[] twoSum(int[] nums, int target) {
                for (int i = 0; i < nums.length; i++) {
                    // j 从 i+1 起步，每个无序下标对恰好检查一次。
                    for (int j = i + 1; j < nums.length; j++) {
                        if ((long) nums[i] + nums[j] == target) return new int[]{i, j};
                    }
                }
                throw new IllegalArgumentException("No pair");
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1,\"name\":\"twoSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,7,11,15],9],\"expected\":[0,1]},{\"inputs\":[[3,2,4],6],\"expected\":[1,2]},{\"inputs\":[[3,3],6],\"expected\":[0,1]},{\"inputs\":[[3,3],6],\"expected\":[0,1]},{\"inputs\":[[-3,4,3,90],0],\"expected\":[0,2]}]}";
}
