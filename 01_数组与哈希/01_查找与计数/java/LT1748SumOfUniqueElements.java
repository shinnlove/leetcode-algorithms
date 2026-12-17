package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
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
 * LeetCode 1748 · 唯一元素的和 / Sum of Unique Elements · Easy
 * 配套笔记  ../LT_1748_数组与哈希_唯一元素的和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2]] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #840
 * https://leetcode.cn/problems/sum-of-unique-elements/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1748.Sum%20of%20Unique%20Elements/README.md
 */
public class LT1748SumOfUniqueElements {
    public int sumOfUnique(int[] nums) {
        return new Method1.Solution().sumOfUnique(nums);
    }

    /**
     * 解法 1 · 计数
     * 只把恰好出现一次的元素求和。值域与长度均不超过 $100$，计数后筛频次为 $1$ 的键即可。
     * 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 m 分别是数组 nums 的长度和 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1748.Sum%20of%20Unique%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumOfUnique(int[] nums) {
                int[] cnt = new int[101];
                for (int x : nums) {
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                int ans = 0;
                for (int x = 0; x < 101; ++x) {
                    if (cnt[x] == 1) {
                        // 2. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += x;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1748_sum_of_unique_elements/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int sumOfUnique(int[] nums) {
                Map<Integer, Integer> map = new HashMap<>();
                int sum = 0;
                for (int num : nums) {
                    // 1. 查 map 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }
                for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                    if (entry.getValue() == 1) {
                        // 2. 本轮对 sum 的贡献是 entry.getKey()。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += entry.getKey();
                    }
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1748, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1748,\"name\":\"sumOfUnique\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2]],\"expected\":4},{\"inputs\":[[1,1,1,1,1]],\"expected\":0},{\"inputs\":[[1,2,3,4,5]],\"expected\":15}]}";
}
