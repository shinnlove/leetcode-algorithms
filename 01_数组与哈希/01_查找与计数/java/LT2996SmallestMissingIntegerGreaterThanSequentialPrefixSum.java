package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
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
 * LeetCode 2996 · 大于等于顺序前缀和的最小缺失整数 / Smallest Missing Integer Greater Than Sequential Prefix Sum · Easy
 * 配套笔记  ../LT_2996_数组与哈希_大于等于顺序前缀和的最小缺失整数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,5]] → 6
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #946
 * https://leetcode.cn/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2996.Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum/README.md
 */
public class LT2996SmallestMissingIntegerGreaterThanSequentialPrefixSum {
    public int missingInteger(int[] nums) {
        return new Method1.Solution().missingInteger(nums);
    }

    /**
     * 解法 1 · 模拟
     * 最长顺序前缀是从下标 $0$ 起的连续递增段，其和为 $s$，再找不在数组中的最小 $≥ s$ 的整数。 $n ≤ 50$，先扫描前缀和，再用集合判断 $s,s+1,\ldots$ 是否出现。 值域很小，线性递增即可碰到缺口。 我们先求出数组 $nums$ 的最长顺序前缀和 $s$，然后从 $s$ 开始枚举整数 $x$，如果 $x$ 不在数组 $nums$ 中，那么 $x$ 就是答案。 由于题目中 $nums[i] ≤ 50$，我们可以用一个长度为 $51$ 的数组（或者哈希表）来记录数组中出现过的整数，从而快速判断一个整数是否在数组 $nums$ 中。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组元素的上限，本题中 M = 51。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2996.Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int missingInteger(int[] nums) {
                int s = nums[0];
                for (int j = 1; j < nums.length && nums[j] == nums[j - 1] + 1; ++j) {
                    // 本轮对 s 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[j];
                }
                final int m = 51;
                boolean[] st = new boolean[m];
                for (int x : nums) {
                    st[x] = true;
                }
                while (s < m && st[s]) {
                    ++s;
                }
                return s;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 遍历 $nums$，寻找最长前缀。在此过程中累加遍历过的元素，得到 $s$。 找到最长前缀后，反复把 $s$ 增加 $1$，直到 $s$ 不在 $nums$ 中。可以用哈希集合保存 $nums$ 中的元素，从而快速判断元素是否在 $nums$ 中。 返回 $s$。
     * 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/121/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int missingInteger(int[] nums) {
                int sum = nums[0];
                for (int i = 1; i < nums.length && nums[i] == nums[i - 1] + 1; i++) {
                    // 1. 本轮对 sum 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += nums[i];
                }

                Set<Integer> set = new HashSet<>();
                for (int num : nums) {
                    // 2. 样例 1 中，观察本行执行后 set 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3]。
                    set.add(num);
                }
                while (set.contains(sum)) { // 至多循环 n 次，例如 1324567
                    sum++;
                }
                return sum;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2996_smallest_missing_integer_greater_than_sequential_prefix_sum/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int missingInteger(int[] nums) {
                int n = nums.length;
                int sum = nums[0];
                for (int i = 1; i < n; i++) {
                    if (nums[i] == nums[i - 1] + 1) {
                        // 1. 样例 1 中，观察本行执行后 sum 的变化（节选）  3 → 6。
                        sum = sum + nums[i];
                    } else {
                        break;
                    }
                }
                // 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int no : nums) {
                    if (no == sum) {
                        sum++;
                    }
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2996, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2996,\"name\":\"missingInteger\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2,5]],\"expected\":6},{\"inputs\":[[3,4,5,1,12,14,13]],\"expected\":15}]}";
}
