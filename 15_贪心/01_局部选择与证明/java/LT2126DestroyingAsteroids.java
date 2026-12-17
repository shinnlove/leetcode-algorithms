package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Arrays;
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
 * LeetCode 2126 · 摧毁小行星 / Destroying Asteroids · Medium
 * 配套笔记  ../LT_2126_贪心_摧毁小行星.md
 * 手算样例 1（参数列表 → 参考结果）  [10,[3,9,19,5,21]] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1945
 * https://leetcode.cn/problems/destroying-asteroids/
 * 排序 + 贪心、优化前
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2126.Destroying%20Asteroids/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/274/c/2126.md
 */
public class LT2126DestroyingAsteroids {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        return new Method1.Solution().asteroidsDestroyed(mass, asteroids);
    }

    public boolean asteroidsDestroyedV2(int mass, int[] asteroids) {
        return new Method2.Solution().asteroidsDestroyed(mass, asteroids);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 行星可吸收质量不超过自身的小行星并增加质量。若先打大的，可能因当前质量不足而失败，即使较小的本可先被吸收。质量总和与顺序都影响可行性。 先吸收较小者只会让质量单调变大，不会阻碍之后对更大者的比较，因而按质量升序贪心是安全的。 $n≤ 10^5$，排序后一次扫描即可。 将 $asteroids$ 排序，若途中出现 $mass<x$ 则失败，否则把 $x$ 加入 $mass$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是小行星的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2126.Destroying%20Asteroids/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean asteroidsDestroyed(int mass, int[] asteroids) {
                // 先确定 asteroids 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(asteroids);
                long m = mass;
                for (int x : asteroids) {
                    if (m < x) {
                        return false;
                    }
                    m += x;
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/274/c/2126.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean asteroidsDestroyed(int mass, int[] asteroids) {
                int mx = 0;
                for (int x : asteroids) {
                    // mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                }
    
                int maxWidth = 32 - Integer.numberOfLeadingZeros(mx);
                long[] sum = new long[maxWidth];
                int[] mn = new int[maxWidth];
                Arrays.fill(mn, Integer.MAX_VALUE);

                for (int x : asteroids) {
                    int i = 31 - Integer.numberOfLeadingZeros(x); // x 的二进制长度减一
                    sum[i] += x;
                    mn[i] = Math.min(mn[i], x);
                }

                long m = mass;
                for (int i = 0; i < maxWidth; i++) {
                    if (mn[i] == Integer.MAX_VALUE) {
                        continue;
                    }
                    if (m < mn[i]) { // 无法摧毁这组的任意小行星
                        return false;
                    }
                    m += sum[i]; // 获得这组小行星的质量
                }
                return true;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针、哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2126.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean asteroidsDestroyed(int mass, int[] asteroids) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int a : asteroids) {
                // 1. 查 map 时，键 a 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(a, map.getOrDefault(a, 0) + 1);
            }
            int[] nums = new int[map.keySet().size()];
            int i = 0;
            for (int key : map.keySet()) {
                nums[i++] = key;
            }
            // 2. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
            Arrays.sort(nums);
            int startIndex = 0;
            long sum = mass;
            int upToIndex = binarySearch(sum, nums, startIndex, nums.length - 1);
            while (upToIndex < nums.length) {
                for (i = startIndex; i <= upToIndex; i++) {
                    sum += (long) map.get(nums[i]) * nums[i];
                }
                if (upToIndex == nums.length - 1) {
                    return true;
                }
                startIndex = upToIndex + 1;
                upToIndex = binarySearch(sum, nums, startIndex, nums.length - 1);
                if (startIndex > upToIndex) {
                    return false;
                }
            }
            return true;
        }

        private int binarySearch(long sum, int[] nums, int left, int right) {
            while (left < right) {
                // 3. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 3 → 3。
                int mid = left + (right - left) / 2;
                if (nums[mid] < sum) {
                    left = mid + 1;
                } else if (nums[mid] > sum) {
                    right = mid - 1;
                } else {
                    return mid;
                }
            }
            return right < nums.length && nums[right] <= sum ? right : left - 1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2126, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2126,\"name\":\"asteroidsDestroyed\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,[3,9,19,5,21]],\"expected\":true},{\"inputs\":[5,[4,9,23,4]],\"expected\":false}]}";
}
