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
 * LeetCode 2442 · 反转之后不同整数的数目 / Count Number of Distinct Integers After Reverse Operations · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1481
 * https://leetcode.cn/problems/count-number-of-distinct-integers-after-reverse-operations/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2442.Count%20Number%20of%20Distinct%20Integers%20After%20Reverse%20Operations/README.md
 */
public class LT2442CountNumberOfDistinctIntegersAfterReverseOperations {
    public int countDistinctIntegers(int[] nums) {
        return new Method1.Solution().countDistinctIntegers(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 每个原数及其数位反转都要计入集合。 $n ≤ 10^5$、数值 $≤ 10^6$，反转可按字符串倒置。先把原数组放入集合，再逐个插入反转结果，大小即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2442.Count%20Number%20of%20Distinct%20Integers%20After%20Reverse%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countDistinctIntegers(int[] nums) {
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    s.add(x);
                }
                for (int x : nums) {
                    int y = 0;
                    while (x > 0) {
                        y = y * 10 + x % 10;
                        x /= 10;
                    }
                    s.add(y);
                }
                return s.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2442, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2442,\"name\":\"countDistinctIntegers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,13,10,12,31]],\"expected\":6},{\"inputs\":[[2,2,2]],\"expected\":1}]}";
}
