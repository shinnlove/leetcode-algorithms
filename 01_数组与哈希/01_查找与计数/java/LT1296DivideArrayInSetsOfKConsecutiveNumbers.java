package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.TreeSet;
import java.util.Set;
import java.util.PriorityQueue;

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
 * LeetCode 1296 · 划分数组为连续数字的集合 / Divide Array in Sets of K Consecutive Numbers · Medium
 * 配套笔记  ../LT_1296_数组与哈希_划分数组为连续数字的集合.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,4,4,5,6],4] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1442
 * https://leetcode.cn/problems/divide-array-in-sets-of-k-consecutive-numbers/
 * 哈希表 + 排序、有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1296.Divide%20Array%20in%20Sets%20of%20K%20Consecutive%20Numbers/README.md
 */
public class LT1296DivideArrayInSetsOfKConsecutiveNumbers {
    public boolean isPossibleDivide(int[] nums, int k) {
        return new Method1.Solution().isPossibleDivide(nums, k);
    }

    public boolean isPossibleDivideV2(int[] nums, int k) {
        return new Method2.Solution().isPossibleDivide(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 要把数组分成若干长度为 $k$ 的连续段。长度不能被 $k$ 整除则无解。 $n ≤ 10^5$，从最小剩余值开始贪心取 $k$ 个连续数：若某值次数不够则失败。 计数后按值排序扫描，遇到仍有剩余的 $x$ 就对 $[x,x+k)$ 各减一。排序保证每次从当前最小缺口开始，避免打乱后续段。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1296.Divide%20Array%20in%20Sets%20of%20K%20Consecutive%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPossibleDivide(int[] nums, int k) {
                if (nums.length % k != 0) {
                    return false;
                }
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    // 2. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                for (int x : nums) {
                    // 3. 查 cnt 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if (cnt.getOrDefault(x, 0) > 0) {
                        for (int y = x; y < x + k; ++y) {
                            if (cnt.merge(y, -1, Integer::sum) < 0) {
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 有序集合
     * 方法一排序整阵并反复查哈希。有序字典按键维护剩余次数，每次取最小键开新段，次数降到零则删除。不必对重复元素排序，取最小是 $O(log n)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1296.Divide%20Array%20in%20Sets%20of%20K%20Consecutive%20Numbers/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPossibleDivide(int[] nums, int k) {
                if (nums.length % k != 0) {
                    return false;
                }
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                for (int x : nums) {
                    // 1. tm 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    tm.merge(x, 1, Integer::sum);
                }
                while (!tm.isEmpty()) {
                    int x = tm.firstKey();
                    for (int y = x; y < x + k; ++y) {
                        int t = tm.merge(y, -1, Integer::sum);
                        if (t < 0) {
                            return false;
                        }
                        if (t == 0) {
                            // 2. 样例 1 中，观察本行执行后 tm 的变化（节选）  {3:2,4:2,5:1,6:1} → {4:1,5:1,6:1} → {5:1,6:1} → {6:1}。
                            tm.remove(y);
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1296, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1296,\"name\":\"isPossibleDivide\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,3,4,4,5,6],4],\"expected\":true},{\"inputs\":[[3,2,1,2,3,4,3,4,5,9,10,11],3],\"expected\":true},{\"inputs\":[[1,2,3,4],3],\"expected\":false}]}";
}
