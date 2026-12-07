package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 3507 · 移除最小数对使数组有序 I / Minimum Pair Removal to Sort Array I · Easy
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #539
 * https://leetcode.cn/problems/minimum-pair-removal-to-sort-array-i/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3507.Minimum%20Pair%20Removal%20to%20Sort%20Array%20I/README.md
 */
public class LT3507MinimumPairRemovalToSortArrayI {
    public int minimumPairRemoval(int[] nums) {
        return new Method1.Solution().minimumPairRemoval(nums);
    }

    /**
     * 解法 1 · 模拟
     * $n ≤ 50$，每次将相邻和最小的一对合并，操作次数不超过 $n-1$。直接模拟：每轮扫描相邻和、替换并删除右侧元素，直到数组非递减。 无需维护更复杂的结构；平方级扫描已落在约束之内。 我们定义一个函数 $is\_non\_decreasing(a)$，用于判断数组 $a$ 是否为非递减数组。 我们使用一个循环，直到数组 $arr$ 为非递减数组为止。在每次循环中，我们找到数组 $arr$ 中相邻元素对的和的最小值，并记录该对的左边元素的下标 $k$。然后，我们将该对的和替换左边的元素，并删除右边的元素。最后，我们返回操作的次数。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3507.Minimum%20Pair%20Removal%20to%20Sort%20Array%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumPairRemoval(int[] nums) {
                List<Integer> arr = new ArrayList<>();
                for (int x : nums) {
                    arr.add(x);
                }
                int ans = 0;
                while (!isNonDecreasing(arr)) {
                    int k = 0;
                    int s = arr.get(0) + arr.get(1);
                    for (int i = 1; i < arr.size() - 1; ++i) {
                        int t = arr.get(i) + arr.get(i + 1);
                        if (s > t) {
                            s = t;
                            k = i;
                        }
                    }
                    arr.set(k, s);
                    arr.remove(k + 1);
                    ++ans;
                }
                return ans;
            }

            private boolean isNonDecreasing(List<Integer> arr) {
                for (int i = 1; i < arr.size(); ++i) {
                    if (arr.get(i) < arr.get(i - 1)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return true` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3507_minimum_pair_removal_to_sort_array_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumPairRemoval(int[] nums) {
                int operations = 0;
                while (!isNonDecreasing(nums)) {
                    int minSum = Integer.MAX_VALUE;
                    int index = 0;
                    // Find the leftmost pair with minimum sum
                    for (int i = 0; i < nums.length - 1; i++) {
                        int sum = nums[i] + nums[i + 1];
                        if (sum < minSum) {
                            minSum = sum;
                            index = i;
                        }
                    }
                    // Merge the pair at index
                    int[] newNums = new int[nums.length - 1];
                    int j = 0;
                    int i = 0;
                    while (i < nums.length) {
                        if (i == index) {
                            newNums[j++] = nums[i] + nums[i + 1];
                            // Skip the next one since it's merged
                            i++;
                        } else {
                            newNums[j++] = nums[i];
                        }
                        i++;
                    }
                    nums = newNums;
                    operations++;
                }
                return operations;
            }

            private boolean isNonDecreasing(int[] nums) {
                for (int i = 1; i < nums.length; i++) {
                    if (nums[i] < nums[i - 1]) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3507, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3507,\"name\":\"minimumPairRemoval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,3,1]],\"expected\":2},{\"inputs\":[[1,2,2]],\"expected\":0}]}";
}
