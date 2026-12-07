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
 * LeetCode 2870 · 使数组为空的最少操作次数 / Minimum Number of Operations to Make Array Empty · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1173
 * https://leetcode.cn/problems/minimum-number-of-operations-to-make-array-empty/
 * 哈希表 + 贪心、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2870.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Empty/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-empty.md
 */
public class LT2870MinimumNumberOfOperationsToMakeArrayEmpty {
    public int minOperations(int[] nums) {
        return new Method1.Solution().minOperations(nums);
    }

    public int minOperationsV2(int[] nums) {
        return new Method2.Solution().minOperations(nums);
    }

    public int minOperationsV3(int[] nums) {
        return new Method3.Solution().minOperations(nums);
    }

    /**
     * 解法 1 · 哈希表 + 贪心
     * 每次删除 $2$ 或 $3$ 个相同元素。对每种值的次数 $c$，若 $c=1$ 则不可能删完；否则最少次数为 $⌈ c/3⌉$，即 $(c+2)//3$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2870.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Empty/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    // count.put(num, count.getOrDefault(num, 0) + 1);
                    count.merge(num, 1, Integer::sum);
                }
                int ans = 0;
                for (int c : count.values()) {
                    if (c < 2) {
                        return -1;
                    }
                    int r = c % 3;
                    int d = c / 3;
                    switch (r) {
                        case (0) -> {
                            ans += d;
                        }
                        default -> {
                            ans += d + 1;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We can only delete elements in groups of 2 or 3, and all elements in a group must be identical. This means we need to count the frequency of each element and figure out how to reduce each frequency to zero using the minimum number of deletions. For any `count`, we try both options: subtract 2 or subtract 3, and recursively solve for the remaining `count`. If we reach exactly `0`, we are done. If we go negative, that path is…
     * 时间: O(n * 2 ^ m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-empty.md
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                int res = 0;
                for (int cnt : count.values()) {
                    int op = dfs(cnt);
                    if (op == Integer.MAX_VALUE) {
                        return -1;
                    }
                    res += op;
                }

                return res;
            }

            private int dfs(int cur) {
                if (cur < 0) {
                    return Integer.MAX_VALUE;
                }
                if (cur == 0) {
                    return 0;
                }

                int ops = Math.min(dfs(cur - 2), dfs(cur - 3));
                return ops == Integer.MAX_VALUE ? ops : 1 + ops;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems. When computing the minimum operations for a `count`, we may revisit the same `count` multiple times. By caching results, we avoid redundant computation and make the solution efficient.
     * 时间: O(n + m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-empty.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<Integer, Integer> cache;

            public int minOperations(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                cache = new HashMap<>();
                int res = 0;
                for (int cnt : count.values()) {
                    int op = dfs(cnt);
                    if (op == Integer.MAX_VALUE) {
                        return -1;
                    }
                    res += op;
                }

                return res;
            }

            private int dfs(int cur) {
                if (cur < 0) {
                    return Integer.MAX_VALUE;
                }
                if (cur == 2 || cur == 3) {
                    return 1;
                }
                if (cache.containsKey(cur)) {
                    return cache.get(cur);
                }

                int res = Math.min(dfs(cur - 2), dfs(cur - 3));
                cache.put(cur, res == Integer.MAX_VALUE ? res : res + 1);
                return cache.get(cur);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2870, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2870,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,3,2,2,4,2,3,4]],\"expected\":4},{\"inputs\":[[2,1,2,2,3,3]],\"expected\":-1}]}";
}
