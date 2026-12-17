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
 * LeetCode 3396 · 使数组元素互不相同所需的最少操作次数 / Minimum Number of Operations to Make Elements in Array Distinct · Easy
 * 配套笔记  ../LT_3396_数组与哈希_使数组元素互不相同所需的最少操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,2,3,3,5,7]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1037
 * https://leetcode.cn/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/
 * 哈希表 + 倒序遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3396.Minimum%20Number%20of%20Operations%20to%20Make%20Elements%20in%20Array%20Distinct/README.md
 */
public class LT3396MinimumNumberOfOperationsToMakeElementsInArrayDistinct {
    public int minimumOperations(int[] nums) {
        return new Method1.Solution().minimumOperations(nums);
    }

    /**
     * 解法 1 · 哈希表 + 倒序遍历
     * 每次删掉最前面 $3$ 个元素，直到剩余部分互不相同。 $n ≤ 100$，倒序找「最长的无重复后缀」。 从右往左把元素放入集合，一旦遇到重复，下标 $0..i$ 都必须删掉，操作次数为 $⌊ i/3 ⌋+1$。 若一直无重复，则一次都不必做。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3396.Minimum%20Number%20of%20Operations%20to%20Make%20Elements%20in%20Array%20Distinct/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumOperations(int[] nums) {
                Set<Integer> s = new HashSet<>();
                for (int i = nums.length - 1; i >= 0; --i) {
                    if (!s.add(nums[i])) {
                        return i / 3 + 1;
                    }
                }
                return 0;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3396_minimum_number_of_operations_to_make_elements_in_array_distinct/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumOperations(int[] nums) {
                Map<Integer, Integer> map = new HashMap<>();
                int dupct = 0;
                for (int num : nums) {
                    // 1. 查 map 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(num, map.getOrDefault(num, 0) + 1);
                    if (map.get(num) == 2) {
                        // 2. 样例 1 中，观察本行执行后 dupct 的变化（节选）  1 → 2。
                        dupct++;
                    }
                }
                int n = nums.length;
                int i = 0;
                int op = 0;
                while (dupct > 0) {
                    op++;
                    int limit = Math.min(n, i + 3);
                    for (; i < limit; i++) {
                        int val = map.get(nums[i]);
                        if (val == 2) {
                            dupct--;
                        }
                        map.put(nums[i], val - 1);
                    }
                }
                return op;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3396, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3396,\"name\":\"minimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,2,3,3,5,7]],\"expected\":2},{\"inputs\":[[4,5,6,4,4]],\"expected\":2},{\"inputs\":[[6,7,8,9]],\"expected\":0}]}";
}
