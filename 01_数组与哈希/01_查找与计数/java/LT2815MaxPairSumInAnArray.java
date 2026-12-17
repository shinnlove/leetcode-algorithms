package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Collections;
import java.util.List;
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
 * LeetCode 2815 · 数组中的最大数对和 / Max Pair Sum in an Array · Easy
 * 配套笔记  ../LT_2815_数组与哈希_数组中的最大数对和.md
 * 手算样例 1（参数列表 → 参考结果）  [[51,71,17,24,42]] → 88
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1577
 * https://leetcode.cn/problems/max-pair-sum-in-an-array/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2815.Max%20Pair%20Sum%20in%20an%20Array/README.md
 */
public class LT2815MaxPairSumInAnArray {
    public int maxSum(int[] nums) {
        return new Method1.Solution().maxSum(nums);
    }

    /**
     * 解法 1 · 枚举
     * $n≤ 100$，枚举所有数对并比较十进制最大数位即可判断是否合法。无需先按最大数位分组再取最大的两个数。
     * 时间复杂度 O(n^2 log M)。其中 n 是数组的长度，而 M 是数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2815.Max%20Pair%20Sum%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSum(int[] nums) {
                int ans = -1;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        int v = nums[i] + nums[j];
                        if (ans < v && f(nums[i]) == f(nums[j])) {
                            ans = v;
                        }
                    }
                }
                return ans;
            }

            private int f(int x) {
                int y = 0;
                for (; x > 0; x /= 10) {
                    // 2. y 是滚动维护的历史最大值。新候选 x % 10 不能改进时保留原值。
                    y = Math.max(y, x % 10);
                }
                return y;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希表、队列
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2801_2900/s2815_max_pair_sum_in_an_array/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxSum(int[] nums) {
                // what we'll return
                int maxSum = -1;
                Map<Integer, PriorityQueue<Integer>> maximumDigitToNumber = new HashMap<>();
                for (int i = 1; i <= 9; ++i) {
                    // 1. 样例 1 中，观察本行执行后 maximumDigitToNumber 的变化（节选）  {1:[]} → {1:[],2:[]} → {1:[],2:[],3:[]} → {1:[],2:[],3:[],4:[]}。
                    maximumDigitToNumber.put(i, new PriorityQueue<>(Comparator.reverseOrder()));
                }
                for (int n : nums) {
                    maximumDigitToNumber.get(getMaximumDigit(n)).add(n);
                }
                for (Map.Entry<Integer, PriorityQueue<Integer>> me : maximumDigitToNumber.entrySet()) {
                    if (me.getValue().size() <= 1) {
                        continue;
                    }
                    int sum = me.getValue().poll() + me.getValue().poll();
                    // 2. maxSum 是滚动维护的历史最大值。新候选 sum 不能改进时保留原值。
                    maxSum = Math.max(maxSum, sum);
                }
                return maxSum;
            }

            private int getMaximumDigit(int n) {
                int maxDigit = 1;
                for (int nMod10 = n % 10; n > 0; n /= 10, nMod10 = n % 10) {
                    // 3. maxDigit 是滚动维护的历史最大值。新候选 nMod10 不能改进时保留原值。
                    maxDigit = Math.max(maxDigit, nMod10);
                }
                return maxDigit;
            }
        }
    }

    /**
     * 解法 3 · 哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2815.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxSum(int[] nums) {
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                // 1. 样例 1 中，观察本行执行后 biggestDigit 的变化（节选）  5 → 7 → 7 → 4。
                int biggestDigit = getBiggestDigit(nums[i]);
                List<Integer> list = map.getOrDefault(biggestDigit, new ArrayList<>());
                list.add(nums[i]);
                map.put(biggestDigit, list);
            }
            int maxSum = -1;
            for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                List<Integer> list = entry.getValue();
                if (list.size() > 1) {
                    Collections.sort(list);
                    maxSum =
                            Math.max(maxSum, list.get(list.size() - 1) + list.get(list.size() - 2));
                }
            }
            return maxSum;
        }

        private int getBiggestDigit(int num) {
            int biggestDigit = 0;
            while (num != 0) {
                // 2. biggestDigit 是滚动维护的历史最大值。新候选 num % 10 不能改进时保留原值。
                biggestDigit = Math.max(biggestDigit, num % 10);
                num /= 10;
            }
            return biggestDigit;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2815, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2815,\"name\":\"maxSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[51,71,17,24,42]],\"expected\":88},{\"inputs\":[[1,2,3,4]],\"expected\":-1}]}";
}
