package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 747 · 至少是其他数字两倍的最大数 / Largest Number At Least Twice of Others · Easy
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1706
 * https://leetcode.cn/problems/largest-number-at-least-twice-of-others/
 * 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0747.Largest%20Number%20At%20Least%20Twice%20of%20Others/README.md
 */
public class LT0747LargestNumberAtLeastTwiceOfOthers {
    public int dominantIndex(int[] nums) {
        return new Method1.Solution().dominantIndex(nums);
    }

    /**
     * 解法 1 · 遍历
     * 判断唯一最大值是否至少是其余元素的两倍。长度不超过 $50$，找出最大与次大比较即可。 最大值唯一，故只需 $x≥ 2y$。取最大的两个数，再用 $index$ 找回 $x$ 的下标。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0747.Largest%20Number%20At%20Least%20Twice%20of%20Others/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int dominantIndex(int[] nums) {
                int n = nums.length;
                int k = 0;
                for (int i = 0; i < n; ++i) {
                    if (nums[k] < nums[i]) {
                        k = i;
                    }
                }
                for (int i = 0; i < n; ++i) {
                    if (k != i && nums[k] < nums[i] * 2) {
                        return -1;
                    }
                }
                return k;
            }
        }
    }


    /**
     * 解法 2 · 哈希表、排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 排序主导，n 个元素的时间 O(n log(n+1))；计数、工作区或返回缓冲保守 O(n)。字符串比较另计字符数。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_747.java
     */
    public static class Method2 {
        public static class Solution {
        public int dominantIndex(int[] nums) {
            Map<Integer, Integer> map = new HashMap<>();
            int max;
            int secondMax;
            for (int i = 0; i < nums.length; i++) {
                map.put(nums[i], i);
            }
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(nums);
            max = nums[nums.length - 1];
            secondMax = nums[nums.length - 2];
            if (max >= 2 * secondMax) {
                return map.get(max);
            } else {
                return -1;
            }
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return -1` 给出了这一版最终取值的位置。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0747_largest_number_at_least_twice_of_others/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int dominantIndex(int[] arr) {
                if (arr.length == 1) {
                    return 0;
                }
                if (arr.length == 0) {
                    return -1;
                }

                int maxElement = Integer.MIN_VALUE;
                for (int a : arr) {
                    maxElement = Math.max(maxElement, a);
                }
                int index = findNum(maxElement, arr);

                for (int i = 0; i < arr.length; i++) {
                    if (i == index) {
                        continue;
                    }
                    if (arr[i] * 2 > maxElement) {
                        return -1;
                    }
                }

                return index;
            }

            public int findNum(int target, int[] arr) {
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == target) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(747, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":747,\"name\":\"dominantIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,1,0]],\"expected\":1},{\"inputs\":[[1,2,3,4]],\"expected\":-1}]}";
}
