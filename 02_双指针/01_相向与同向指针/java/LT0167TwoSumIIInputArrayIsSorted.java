package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.Arrays;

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
 * LeetCode 167 · 两数之和 II - 输入有序数组 / Two Sum II - Input Array Is Sorted · Medium
 * 02_双指针 / 01_相向与同向指针 · 全局 #105
 * https://leetcode.cn/problems/two-sum-ii-input-array-is-sorted/
 * 二分查找、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0167.Two%20Sum%20II%20-%20Input%20Array%20Is%20Sorted/README.md
 */
public class LT0167TwoSumIIInputArrayIsSorted {
    public int[] twoSum(int[] numbers, int target) {
        return new Method1.Solution().twoSum(numbers, target);
    }

    public int[] twoSumV2(int[] numbers, int target) {
        return new Method2.Solution().twoSum(numbers, target);
    }

    /**
     * 解法 1 · 二分查找
     * 有序数组上的两数之和，下标从 $1$ 计，恰好一对答案。哈希表是 $O(n)$ 空间。对每个 $numbers[i]$ 在右侧二分 $target-numbers[i]$， $n≤ 3× 10^4$，时间 $O(n log n)$，空间 $O(1)$。 我们注意到数组按照非递减顺序排列，因此对于每个 $numbers[i]$，可以通过二分查找的方式找到 $target - numbers[i]$ 的位置，如果存在，那么返回 $[i + 1, j + 1]$ 即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组 numbers 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0167.Two%20Sum%20II%20-%20Input%20Array%20Is%20Sorted/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] twoSum(int[] numbers, int target) {
                // 有序数组上的两数之和，下标从 1 计，恰好一对答案。哈希表是 O(n) 空间。对每个 numbers[i] 在右侧二分 target-numbers[i]， n\le 3\times 10^4，时间 O(n \log n)，空间 O(1)。
                for (int i = 0, n = numbers.length;; ++i) {
                    int x = target - numbers[i];
                    int l = i + 1, r = n - 1;
                    while (l < r) {
                        int mid = (l + r) >> 1;
                        if (numbers[mid] >= x) {
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }
                    if (numbers[l] == x) {
                        return new int[] {i + 1, l + 1};
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 方法一每个左端点都要二分。两端指针相向：和偏小则左指针右移，偏大则右指针左移。有序性保证不会漏掉唯一解，时间降为 $O(n)$。 我们定义两个指针 $i$ 和 $j$，分别指向数组的第一个元素和最后一个元素。每次计算 $numbers[i] + numbers[j]$，如果和等于目标值，那么返回 $[i + 1, j + 1]$ 即可。如果和小于目标值，那么将 $i$ 右移一位，如果和大于目标值，那么将 $j$ 左移一位。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 numbers 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0167.Two%20Sum%20II%20-%20Input%20Array%20Is%20Sorted/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] twoSum(int[] numbers, int target) {
                // 方法一每个左端点都要二分。两端指针相向：和偏小则左指针右移，偏大则右指针左移。有序性保证不会漏掉唯一解，时间降为 O(n)。
                for (int i = 0, j = numbers.length - 1;;) {
                    int x = numbers[i] + numbers[j];
                    if (x == target) {
                        return new int[] {i + 1, j + 1};
                    }
                    if (x < target) {
                        ++i;
                    } else {
                        --j;
                    }
                }
            }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针
     * 代码使用递归调用。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 有序双指针 O(n) 时间、O(1) 空间；对每个数二分补数 O(n log n)；哈希补数期望 O(n) 时间、O(n) 空间。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_167.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Time: O(nlogn)
         */
        public int[] twoSum(int[] numbers, int target) {
            for (int i = 0; i < numbers.length - 1; i++) {
                int index =
                        exists(
                                Arrays.copyOfRange(numbers, i + 1, numbers.length),
                                target - numbers[i]);
                if (index >= 0) {
                    return new int[] {i + 1, index + 2 + i};
                }
            }
            return null;
        }

        private int exists(int[] nums, int target) {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return nums[left] == target ? left : (right >= 0 && nums[right] == target) ? right : -1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(167, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":167,\"name\":\"twoSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,7,11,15],9],\"expected\":[1,2]},{\"inputs\":[[2,3,4],6],\"expected\":[1,3]},{\"inputs\":[[-1,0],-1],\"expected\":[1,2]}]}";
}
