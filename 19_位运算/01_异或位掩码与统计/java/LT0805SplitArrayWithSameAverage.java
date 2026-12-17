package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 805 · 数组的均值分割 / Split Array With Same Average · Hard
 * 配套笔记  ../LT_0805_位运算_数组的均值分割.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8]] → true
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1553
 * https://leetcode.cn/problems/split-array-with-same-average/
 * 折半查找 + 二进制枚举、回溯、记忆化 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0805.Split%20Array%20With%20Same%20Average/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-with-same-average.md
 */
public class LT0805SplitArrayWithSameAverage {
    public boolean splitArraySameAverage(int[] nums) {
        return new Method1.Solution().splitArraySameAverage(nums);
    }

    public boolean splitArraySameAverageV2(int[] nums) {
        return new Method2.Solution().splitArraySameAverage(nums);
    }

    public boolean splitArraySameAverageV3(int[] nums) {
        return new Method3.Solution().splitArraySameAverage(nums);
    }

    /**
     * 解法 1 · 折半查找 + 二进制枚举
     * 将数组分成两个非空子集且平均值相等，等价于存在大小为 $k$ 的子集其和为 $k· avg$。 $n≤ 30$ 时 $2^n$ 枚举偏慢，但折半后每半约 $15$ 个数，二进制枚举可接受。 先把每个数变为 $n· a_i-S$，则目标转化为「存在非空真子集其和为 $0$」。左半子集和放入集合，右半枚举时若自身为 $0$ 或相反数已在左半出现（且不是全集对全集），即可判定。
     * 数组 nums 的长度范围为 [1, 30]，如果我们使用暴力枚举子数组的方法，时间复杂度为 O(2^n)，会超时。我们可以使用折半查找的方法，将时间复杂度降低到 O(2^{n/2})。 时间复杂度 O(n 2^{\frac{n}{2}})，空间复杂度 O(2^{\frac{n}{2}})。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0805.Split%20Array%20With%20Same%20Average/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean splitArraySameAverage(int[] nums) {
                int n = nums.length;
                if (n == 1) {
                    return false;
                }
                int s = Arrays.stream(nums).sum();
                for (int i = 0; i < n; ++i) {
                    nums[i] = nums[i] * n - s;
                }
                int m = n >> 1;
                Set<Integer> vis = new HashSet<>();
                for (int i = 1; i < 1 << m; ++i) {
                    int t = 0;
                    for (int j = 0; j < m; ++j) {
                        // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                        if (((i >> j) & 1) == 1) {
                            t += nums[j];
                        }
                    }
                    if (t == 0) {
                        return true;
                    }
                    // 2. 样例 1 中，观察本行执行后 vis 的变化（节选）  [-28] → [-20,-28] → [-20,-28,-48] → [-20,-28,-12,-48]。
                    vis.add(t);
                }
                for (int i = 1; i < 1 << (n - m); ++i) {
                    int t = 0;
                    for (int j = 0; j < (n - m); ++j) {
                        if (((i >> j) & 1) == 1) {
                            t += nums[m + j];
                        }
                    }
                    if (t == 0 || (i != (1 << (n - m)) - 1) && vis.contains(-t)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 回溯
     * We need to check if we can partition the array into two non-empty groups with equal averages. The naive approach is to try all possible ways to assign each element to group A or group B. For each complete assignment, we verify if both groups are non-empty and have the same average. Two groups have equal averages when `sum(A) * len(B) == sum(B) * len(A)`.
     * 时间: O(n * 2 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-with-same-average.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean splitArraySameAverage(int[] nums) {
                return backtrack(nums, 0, new ArrayList<>(), new ArrayList<>());
            }

            private boolean backtrack(int[] nums, int i, List<Integer> A, List<Integer> B) {
                if (i == nums.length) {
                    if (A.isEmpty() || B.isEmpty()) return false;
                    int sumA = A.stream().mapToInt(x -> x).sum();
                    int sumB = B.stream().mapToInt(x -> x).sum();
                    return sumA * B.size() == sumB * A.size();
                }

                // 样例 1 中，观察本行执行后 A 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                A.add(nums[i]);
                if (backtrack(nums, i + 1, A, B)) return true;
                A.remove(A.size() - 1);

                B.add(nums[i]);
                boolean res = backtrack(nums, i + 1, A, B);
                B.remove(B.size() - 1);

                return res;
            }
        }
    }

    /**
     * 解法 3 · 记忆化 (优化)
     * 以 dfs(i + 1, a, s) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * For two groups to have the same average as the whole array, we need: `sum(A) / len(A) = total / n`. This means `sum(A) = len(A) * total / n`. We only need to find a subset `A` of size `a` (where `1 <= a <= n/2`) with sum exactly `a * total / n`. This sum must be an integer, so we only check sizes where `a * total` is divisible by `n`.
     * 时间: O(n ^ 2 * s) 空间: O(n ^ 2 * s)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-with-same-average.md
     */
    public static class Method3 {
        public static class Solution {
            int[] nums;
            int n, total;
            Map<String, Boolean> memo;

            public boolean splitArraySameAverage(int[] nums) {
                this.nums = nums;
                this.n = nums.length;
                this.total = 0;
                for (int num : nums) total += num;
                this.memo = new HashMap<>();

                // len(A) = a, len(B) = b, let a <= b
                // avg(A) = avg(B)
                // sum(A) / a = sum(B) / b = sum(nums) / n
                // sum(A) / a = avg => sum(A) = a * avg
                // sum(A) = a * sum(nums) / n
                // Find if any subset exists with a * sum(nums) / n
                // a is in the range [1, (n//2)]

                for (int a = 1; a <= n / 2; a++) {
                    if ((total * a) % n == 0) {
                        if (dfs(0, a, (total * a) / n)) return true;
                    }
                }
                return false;
            }

            private boolean dfs(int i, int a, int s) {
                // 样例 1 中，观察本行执行后 key 的变化（节选）  "0,2,9" → "1,2,9" → "2,2,9" → "3,2,9"。
                String key = i + "," + a + "," + s;
                if (memo.containsKey(key)) return memo.get(key);
                if (a == 0) return s == 0;
                if (i == n || a < 0 || s < 0) return false;
                boolean res = dfs(i + 1, a, s) || dfs(i + 1, a - 1, s - nums[i]);
                memo.put(key, res);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(805, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":805,\"name\":\"splitArraySameAverage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7,8]],\"expected\":true},{\"inputs\":[[3,1]],\"expected\":false}]}";
}
