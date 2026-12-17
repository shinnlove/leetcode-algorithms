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
 * LeetCode 16 · 最接近的三数之和 / 3Sum Closest · Medium
 * 配套笔记  ../LT_0016_双指针_最接近的三数之和.md
 * 目标改为距离最小，保留当前最优和。
 * 手算样例 1（参数列表 → 参考结果）  [[-1,2,1,-4],1] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #203
 * https://leetcode.cn/problems/3sum-closest/
 * 排序 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0016.3Sum%20Closest/README.md
 */
public class LT00163sumClosest {
    public int threeSumClosest(int[] nums, int target) {
        return new Method1.Solution().threeSumClosest(nums, target);
    }

    /**
     * 解法 1 · 排序 + 双指针
     * 若枚举所有三元组并记录与 $target$ 最接近的和，时间复杂度为 $O(n^3)$。 $n ≤ 1000$，无法通过。 固定一个数后，问题退化为在剩余数组中找两个数，使其和最接近给定值。我们并不需要全部三元组，只要最接近 $target$ 的那个和。将数组排序后：若当前和偏大，只能缩小右端；若偏小，只能增大左端；若恰好等于 $target$，已经是最优。 因此枚举第一个数，在右侧用双指针按与 $target$ 的大小夹逼，并维护最小偏差。题目保证答案唯一，不必处理重复。 我们将数组排序，然后遍历数组，对于每个元素 $nums[i]$，我们使用指针 $j$ 和 $k$ 分别指向 $i+1$ 和 $n-1$，计算三数之和，如果三数之和等于 $target$，则直接返回 $target$，否则根据与 $target$ 的差值更新答案。如果三数之和大于 $target$，则将 $k$ 向左移动一位，否则将 $j$ 向右移动一位。
     * 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0016.3Sum%20Closest/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int threeSumClosest(int[] nums, int target) {
                // 若枚举所有三元组并记录与 target 最接近的和，时间复杂度为 O(n^3)。 n \le 1000，无法通过。 固定一个数后，问题退化为在剩余数组中找两个数，使其和最接近给定值。我们并不需要全部三元组，只要最接近 target 的那个和。将数组排序后：若当前和偏大，只能缩小右端；若偏小，只能增大左端；若恰好等于 target，已经是最优。 因此枚举第一个数，在右侧用双指针按与 target 的大小夹逼，并维护最小偏差。题目保证答案唯一，不必处理重复。
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int ans = 1 << 30;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    int j = i + 1, k = n - 1;
                    while (j < k) {
                        int t = nums[i] + nums[j] + nums[k];
                        if (t == target) {
                            return t;
                        }
                        if (Math.abs(t - target) < Math.abs(ans - target)) {
                            // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  -3 → -1 → 2。
                            ans = t;
                        }
                        if (t > target) {
                            --k;
                        } else {
                            ++j;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 先排序，固定一项用双指针 O(n²)，每次对剩余范围二分的版本可达 O(n²log n)。排序工作空间保守 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0016_3sum_closest/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int threeSumClosest(int[] nums, int target) {
                if (nums == null || nums.length < 3) {
                    return 0;
                }
                if (nums.length == 3) {
                    return nums[0] + nums[1] + nums[2];
                }
                // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int n = nums.length;
                int sum = nums[0] + nums[1] + nums[2];
                for (int i = 0; i < n - 2; i++) {
                    if (nums[i] + nums[n - 1] + nums[n - 2] < target) {
                        sum = nums[i] + nums[n - 1] + nums[n - 2];
                        continue;
                    }
                    if (nums[i] + nums[i + 1] + nums[i + 2] > target) {
                        int temp = nums[i] + nums[i + 1] + nums[i + 2];
                        return lessGap(sum, temp, target);
                    }
                    int j = i + 1;
                    int k = n - 1;
                    while (j < k) {
                        int temp = nums[i] + nums[j] + nums[k];
                        if (temp == target) {
                            return target;
                        }
                        if (temp < target) {
                            j++;
                        } else {
                            k--;
                        }
                        sum = lessGap(sum, temp, target);
                    }
                }
                return sum;
            }

            private int lessGap(int sum, int temp, int target) {
                return Math.abs(sum - target) < Math.abs(temp - target) ? sum : temp;
            }
        }
    }


    /**
     * 解法 3 · 双指针、排序
     * 与首解相比，省去位集合。 更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 先排序，固定一项用双指针 O(n²)，每次对剩余范围二分的版本可达 O(n²log n)。排序工作空间保守 O(n)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/06-two-pointers/2-Importance/0016-3sum-closest/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public int threeSumClosest(int[] nums, int target) {
                int len = nums.length;
                // 初始化，因为找最小值，因此把初始值设置成实数的最大值
                int diff = Integer.MAX_VALUE;
                int res = nums[0] + nums[1] + nums[len - 1];
                // 排序是前提，很关键
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                // len - 3、len - 2、len - 1

                for (int i = 0; i < len - 2; i++) {
                    // 常见的剪枝操作，这里可以排除重复的情况
                    if (i > 0 && nums[i] == nums[i - 1]) {
                        continue;
                    }

                    // 双指针：指针对撞
                    int left = i + 1;
                    int right = len - 1;

                    while (left < right) {
                        // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  -3 → -1 → 2。
                        int sum = nums[i] + nums[left] + nums[right];

                        // 不管是变小还是变大，尝试的作用是让 sum 与 target 更接近
                        // 即 s 与 target 的绝对值之差越来越小
                        if (sum > target) {
                            // 如果大了，尝试右边界收缩一格，让 target 变小
                            right--;
                        } else if (sum < target) {
                            // 如果小了，尝试左边界收缩一格，让 target 变大
                            left++;
                        } else {
                            // 如果已经等于 target 的话, 肯定是最接近的，根据题目要求，返回这三个数的和
                            assert sum == target;
                            return target;
                        }

                        if (Math.abs(sum - target) < diff) {
                            diff = Math.abs(sum - target);
                            res = sum;
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(16, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":16,\"name\":\"threeSumClosest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-1,2,1,-4],1],\"expected\":2},{\"inputs\":[[0,0,0],1],\"expected\":0}]}";
}
