package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1387 · 将整数按权重排序 / Sort Integers by The Power Value · Medium
 * 配套笔记  ../LT_1387_动态规划_将整数按权重排序.md
 * 手算样例 1（参数列表 → 参考结果）  [12,15,2] → 13
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1947
 * https://leetcode.cn/problems/sort-integers-by-the-power-value/
 * 自定义排序、动态规划、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1387.Sort%20Integers%20by%20The%20Power%20Value/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-integers-by-the-power-value.cpp
 */
public class LT1387SortIntegersByThePowerValue {
    public int getKth(int lo, int hi, int k) {
        return new Method1.Solution().getKth(lo, hi, k);
    }

    public int getKthV2(int lo, int hi, int k) {
        return new Method2.Solution().getKth(lo, hi, k);
    }

    /**
     * 解法 1 · 自定义排序
     * 区间 $[lo,hi]$ 按「变成 $1$ 的步数」排序，步数相同按数值，取第 $k$ 个。区间长度不超过 $1000$，直接对每个数模拟 Collatz 步数即可；记忆化避免重复计算。自定义键 $f$ 后取下标 $k-1$。
     * 时间复杂度 O(n × M log n)，空间复杂度 O(n)。其中 n 是区间 [lo, hi] 内的数字个数，而 M 是 f(x) 的最大值，本题中 M 最大为 178。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1387.Sort%20Integers%20by%20The%20Power%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getKth(int lo, int hi, int k) {
                Integer[] nums = new Integer[hi - lo + 1];
                for (int i = lo; i <= hi; ++i) {
                    nums[i - lo] = i;
                }
                Arrays.sort(nums, (a, b) -> {
                    // 1. 样例 1 中，观察本行执行后 fa 的变化（节选）  9 → 17 → 17。
                    int fa = f(a), fb = f(b);
                    return fa == fb ? a - b : fa - fb;
                });
                // 2. 需要交出的状态是 nums[k - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return nums[k - 1];
            }

            // 3. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            private int f(int x) {
                int ans = 0;
                for (; x != 1; ++ans) {
                    if (x % 2 == 0) {
                        x /= 2;
                    } else {
                        x = x * 3 + 1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划、排序
     * 时间 O(nlogn)，空间 O(n)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1387_sort_integers_by_the_power_value/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private Map<Integer, Integer> cacheMap;

            public int getKth(int lo, int hi, int k) {
                this.cacheMap = new HashMap<>();
                this.cacheMap.put(1, 0);
                int[][] arr = new int[hi - lo + 1][2];
                for (int i = 0; i < arr.length; i++) {
                    arr[i][0] = lo + i;
                    arr[i][1] = getStepCount(lo + i);
                }
                Arrays.sort(arr, Comparator.comparing(a -> a[1]));
                // 1. 需要交出的状态是 arr[k - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return arr[k - 1][0];
            }

            private int getStepCount(int val) {
                if (cacheMap.containsKey(val)) {
                    return cacheMap.get(val);
                }
                int step;
                if (val % 2 == 0) {
                    // even
                    step = 1 + getStepCount(val / 2);
                } else {
                    step = 1 + getStepCount(3 * val + 1);
                }
                // 2. 样例 1 中，观察本行执行后 cacheMap 的变化（节选）  {1:0,2:1} → {1:0,2:1,4:2} → {1:0,2:1,4:2,8:3}。
                cacheMap.put(val, step);
                return step;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1387, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1387,\"name\":\"getKth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,15,2],\"expected\":13},{\"inputs\":[7,11,4],\"expected\":7}]}";
}
