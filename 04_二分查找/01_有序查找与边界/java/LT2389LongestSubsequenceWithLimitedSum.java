package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.TreeMap;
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
 * LeetCode 2389 · 和有限的最长子序列 / Longest Subsequence With Limited Sum · Easy
 * 配套笔记  ../LT_2389_二分查找_和有限的最长子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,5,2,1],[3,10,21]] → [2,3,4]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1127
 * https://leetcode.cn/problems/longest-subsequence-with-limited-sum/
 * 排序 + 前缀和 + 二分查找、排序 + 离线查询 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
 */
public class LT2389LongestSubsequenceWithLimitedSum {
    public int[] answerQueries(int[] nums, int[] queries) {
        return new Method1.Solution().answerQueries(nums, queries);
    }

    public int[] answerQueriesV2(int[] nums, int[] queries) {
        return new Method2.Solution().answerQueries(nums, queries);
    }

    /**
     * 解法 1 · 排序 + 前缀和 + 二分查找
     * 子序列和不超过查询值且尽量长，应取最小的若干元素。 $n,m ≤ 1000$，排序后前缀和即可。 升序后前缀 $s[j]$ 是选 $j+1$ 个最小元的和。对每个查询二分第一个超过上限的位置，下标即最大长度。
     * 时间复杂度 O((n + m) log n)，空间复杂度 O(n) 或 O(log n)。其中 n 和 m 分别是数组 nums 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] answerQueries(int[] nums, int[] queries) {
                // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                for (int i = 1; i < nums.length; ++i) {
                    nums[i] += nums[i - 1];
                }
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int j = Arrays.binarySearch(nums, queries[i] + 1);
                    ans[i] = j < 0 ? -j - 1 : j;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 离线查询 + 双指针
     * 方法一对每个查询独立二分。查询离线按上限排序后，双指针只向前加元素，总时间在排序之外变为线性。
     * 时间复杂度 O(n log n + m)，空间复杂度 O(m)。其中 n 和 m 分别是数组 nums 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] answerQueries(int[] nums, int[] queries) {
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int m = queries.length;
                Integer[] idx = new Integer[m];
                for (int i = 0; i < m; ++i) {
                    idx[i] = i;
                }
                Arrays.sort(idx, (i, j) -> queries[i] - queries[j]);
                int[] ans = new int[m];
                int s = 0, j = 0;
                for (int i : idx) {
                    while (j < nums.length && s + nums[j] <= queries[i]) {
                        // 2. 本轮对 s 的贡献是 nums[j++]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += nums[j++];
                    }
                    ans[i] = j;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2389.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * My completely original solution, not sure why it's labeled EASY, IMHO, it should be a soft MEDIUM.
         */
        public int[] answerQueries(int[] nums, int[] queries) {
            TreeMap<Integer, Integer> map = new TreeMap<>();
            int total = 0;
            for (int num : nums) {
                // 1. 查 map 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(num, map.getOrDefault(num, 0) + 1);
                total += num;
            }
            int[] answer = new int[queries.length];
            for (int i = 0; i < queries.length; i++) {
                int sum = total;
                int len = nums.length;
                TreeMap<Integer, Integer> copy = new TreeMap<>(map);
                if (sum <= queries[i]) {
                    answer[i] = len;
                } else {
                    do {
                        // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  7 → 3 → 7。
                        sum -= copy.lastKey();
                        len--;
                        if (sum <= queries[i]) {
                            answer[i] = len;
                            break;
                        }
                        Map.Entry<Integer, Integer> lastEntry = copy.pollLastEntry();
                        if (lastEntry.getValue() > 1) {
                            copy.put(lastEntry.getKey(), lastEntry.getValue() - 1);
                        }
                    } while (sum > queries[i]);
                }
            }
            return answer;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2389, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2389,\"name\":\"answerQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,5,2,1],[3,10,21]],\"expected\":[2,3,4]},{\"inputs\":[[2,3,4,5],[1]],\"expected\":[0]}]}";
}
