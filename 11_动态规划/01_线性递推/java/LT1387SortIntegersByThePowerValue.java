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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums, (a, b) -> {
                    int fa = f(a), fb = f(b);
                    return fa == fb ? a - b : fa - fb;
                });
                return nums[k - 1];
            }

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
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr, Comparator.comparing(a -> a[1]));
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
