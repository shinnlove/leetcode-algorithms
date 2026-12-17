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
 * LeetCode 287 · 寻找重复数 / Find the Duplicate Number · Medium
 * 配套笔记  ../LT_0287_双指针_寻找重复数.md
 * 数组值映射成下一下标，迁移环入口算法。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,4,2,2]] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #109
 * https://leetcode.cn/problems/find-the-duplicate-number/
 * 二分查找、排序、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0287.Find%20the%20Duplicate%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-integer.md
 */
public class LT0287FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        return new Method1.Solution().findDuplicate(nums);
    }

    public int findDuplicateV2(int[] nums) {
        return new Method2.Solution().findDuplicate(nums);
    }

    public int findDuplicateV3(int[] nums) {
        return new Method3.Solution().findDuplicate(nums);
    }

    /**
     * 解法 1 · 二分查找
     * 不能改数组且只用常数空间，排序或哈希都不符合。抽屉原理： $[1,x]$ 中若出现次数大于 $x$，则重复值落在该段。 对值域二分，统计 $≤ mid$ 的个数，大于 $mid$ 则答案在左侧，否则在右侧。 我们可以发现，如果 $[1,..x]$ 中的数字个数大于 $x$，那么重复的数字一定在 $[1,..x]$ 中，否则重复的数字一定在 $[x+1,..n]$ 中。 因此，我们可以二分枚举 $x$，每次判断 $[1,..x]$ 中的数字个数是否大于 $x$，从而确定重复的数字在哪个区间中，进而缩小区间范围，直到找到重复的数字。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0287.Find%20the%20Duplicate%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findDuplicate(int[] nums) {
                // 不能改数组且只用常数空间，排序或哈希都不符合。抽屉原理： [1,x] 中若出现次数大于 x，则重复值落在该段。 对值域二分，统计 \le mid 的个数，大于 mid 则答案在左侧，否则在右侧。
                int l = 0, r = nums.length - 1;
                // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (l < r) {
                    int mid = (l + r) >> 1;
                    int cnt = 0;
                    for (int v : nums) {
                        if (v <= mid) {
                            ++cnt;
                        }
                    }
                    if (cnt > mid) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * If we sort the array, any duplicate numbers will appear next to each other. So after sorting, we just scan once and check if any two consecutive elements are equal. The first equal pair we find is the duplicate.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-integer.md
     */
    public static class Method2 {
        public static class Solution {
            public int findDuplicate(int[] nums) {
                // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length - 1; i++) {
                    if (nums[i] == nums[i + 1]) {
                        return nums[i];
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * We can detect duplicates by remembering which numbers we have already seen. As we scan the array, each new number is checked: - If it's not in the set, we add it. - If it is already in the set, that number must be the duplicate. A set gives constant-time lookup, so this approach is simple and efficient.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-integer.md
     */
    public static class Method3 {
        public static class Solution {
            public int findDuplicate(int[] nums) {
                Set<Integer> seen = new HashSet<>();
                for (int num : nums) {
                    if (seen.contains(num)) {
                        return num;
                    }
                    // 样例 1 中，观察本行执行后 seen 的变化（节选）  [1] → [1,3] → [1,3,4] → [1,2,3,4]。
                    seen.add(num);
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(287, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":287,\"name\":\"findDuplicate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4,2,2]],\"expected\":2},{\"inputs\":[[3,1,3,4,2]],\"expected\":3},{\"inputs\":[[3,3,3,3,3]],\"expected\":3}]}";
}
