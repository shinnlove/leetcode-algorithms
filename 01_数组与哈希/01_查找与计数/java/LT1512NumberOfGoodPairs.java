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
 * LeetCode 1512 · 好数对的数目 / Number of Good Pairs · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #541
 * https://leetcode.cn/problems/number-of-good-pairs/
 * 计数、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1512.Number%20of%20Good%20Pairs/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-pairs.md
 */
public class LT1512NumberOfGoodPairs {
    public int numIdenticalPairs(int[] nums) {
        return new Method1.Solution().numIdenticalPairs(nums);
    }

    public int numIdenticalPairsV2(int[] nums) {
        return new Method2.Solution().numIdenticalPairs(nums);
    }

    /**
     * 解法 1 · 计数
     * 统计满足 $i<j$ 且 $nums[i]=nums[j]$ 的下标对。双重循环在 $n≤ 100$ 时可通过，但每次都回头扫描相同值。 对当前 $x$ 而言，它能与此前出现的每一个 $x$ 各组成一对。用计数器记录已扫过的频次，遇到 $x$ 时先把已有次数加入答案再自增，一次遍历即可。 遍历数组，对于每个元素 $x$，计算 $x$ 之前有多少个元素与其相等，即为 $x$ 与之前元素组成的好数对的数目。遍历完数组后，即可得到答案。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为数组长度，而 C 为数组中元素的取值范围。本题中 C = 101。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1512.Number%20of%20Good%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numIdenticalPairs(int[] nums) {
                int ans = 0;
                int[] cnt = new int[101];
                for (int x : nums) {
                    ans += cnt[x]++;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A good pair is defined as a pair `(i, j)` where `i < j` and `nums[i] == nums[j]`. The simplest approach is to check every possible pair of indices and count those that satisfy both conditions.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-pairs.md
     */
    public static class Method2 {
        public static class Solution {
            public int numIdenticalPairs(int[] nums) {
                int res = 0;
                for (int i = 0; i < nums.length; i++) {
                    for (int j = i + 1; j < nums.length; j++) {
                        if (nums[i] == nums[j]) {
                            res++;
                        }
                    }
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 哈希表 (数学)
     * If a value appears `c` times, the number of good pairs using that value equals the number of ways to choose 2 indices from `c` positions, which is `c * (c - 1) / 2`. We can count frequencies first, then sum up the pairs for each value.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-pairs.md
     */
    public static class Method3 {
        public static class Solution {
            public int numIdenticalPairs(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                int res = 0;
                for (int num : nums) {
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }
                for (int c : count.values()) {
                    res += c * (c - 1) / 2;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1512, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1512,\"name\":\"numIdenticalPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1,1,3]],\"expected\":4},{\"inputs\":[[1,1,1,1]],\"expected\":6},{\"inputs\":[[1,2,3]],\"expected\":0}]}";
}
