package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.Set;
import java.util.HashSet;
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
 * LeetCode 1679 · K 和数对的最大数目 / Max Number of K-Sum Pairs · Medium
 * 配套笔记  ../LT_1679_双指针_K_和数对的最大数目.md
 * 每个数只能使用一次，匹配后扣减频次。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],5] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #224
 * https://leetcode.cn/problems/max-number-of-k-sum-pairs/
 * 排序、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1679.Max%20Number%20of%20K-Sum%20Pairs/README.md
 */
public class LT1679MaxNumberOfKSumPairs {
    public int maxOperations(int[] nums, int k) {
        return new Method1.Solution().maxOperations(nums, k);
    }

    public int maxOperationsV2(int[] nums, int k) {
        return new Method2.Solution().maxOperations(nums, k);
    }

    /**
     * 解法 1 · 排序
     * 每对数字之和为 $k$ 且每个数只用一次，求最多对数。 $n$ 达 $10^5$，排序后两指针：和等于 $k$ 则配一对，偏大收右，偏小抬左。 我们对 $nums$ 进行排序。然后 $l$, $r$ 分别指向 $nums$ 首尾元素，判断两整数之和 $s$ 与 $k$ 的大小关系。 - 若 $s = k$，说明找到了两个整数，满足和为 $k$，答案加一，然后 $l$, $r$ 向中间移动； - 若 $s \gt k$，则 $r$ 指针向左移动； - 若 $s \lt k$，则 $l$ 指针向右移动； - 继续循环判断，直至 $l ≥ r$。 循环结束，返回答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1679.Max%20Number%20of%20K-Sum%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxOperations(int[] nums, int k) {
                // 每对数字之和为 k 且每个数只用一次，求最多对数。 n 达 10^5，排序后两指针：和等于 k 则配一对，偏大收右，偏小抬左。
                // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int l = 0, r = nums.length - 1;
                int ans = 0;
                while (l < r) {
                    int s = nums[l] + nums[r];
                    if (s == k) {
                        ++ans;
                        ++l;
                        --r;
                    } else if (s > k) {
                        --r;
                    } else {
                        ++l;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * 方法一需要排序。哈希表记录尚未配对的频次：遇到 $x$ 若 $k-x$ 仍有剩余则配掉，否则把 $x$ 入库，线性时间。 我们使用哈希表 $cnt$ 记录当前剩余整数及其出现的次数。 遍历 $nums$，对于当前整数 $x$，判断 $k - x$ 是否在 $cnt$ 中，若存在，则说明找到了两个整数，满足和为 $k$，答案加一，然后将 $k - x$ 的出现次数减一；否则，将 $x$ 的出现次数加一。 遍历结束，返回答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1679.Max%20Number%20of%20K-Sum%20Pairs/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxOperations(int[] nums, int k) {
                // 方法一需要排序。哈希表记录尚未配对的频次：遇到 x 若 k-x 仍有剩余则配掉，否则把 x 入库，线性时间。
                Map<Integer, Integer> cnt = new HashMap<>();
                int ans = 0;
                for (int x : nums) {
                    if (cnt.containsKey(k - x)) {
                        ++ans;
                        if (cnt.merge(k - x, -1, Integer::sum) == 0) {
                            // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  {1:1} → {}。
                            cnt.remove(k - x);
                        }
                    } else {
                        // 2. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(x, 1, Integer::sum);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1679.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxOperations(int[] nums, int k) {
            Map<Integer, Integer> map = new HashMap<>();
            int ops = 0;
            for (int num : nums) {
                if (map.containsKey(k - num)) {
                    // 1. 样例 1 中，观察本行执行后 map 的变化（节选）  {1:1,2:0} → {1:0}。
                    map.put(k - num, map.get(k - num) - 1);
                    ops++;
                    if (map.get(k - num) == 0) {
                        map.remove(k - num);
                    }
                } else {
                    // 2. 查 map 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }
            }
            return ops;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1679, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1679,\"name\":\"maxOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],5],\"expected\":2},{\"inputs\":[[3,1,3,4,3],6],\"expected\":1}]}";
}
