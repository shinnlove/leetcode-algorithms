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
                    y = Math.max(y, x % 10);
                }
                return y;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希表、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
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
                    maximumDigitToNumber.put(i, new PriorityQueue<>(Comparator.reverseOrder()));
                }
                for (int n : nums) {
                    maximumDigitToNumber.get(getMaximumDigit(n)).add(n);
                }
                for (Map.Entry<Integer, PriorityQueue<Integer>> me : maximumDigitToNumber.entrySet()) {
                    if (me.getValue().size() <= 1) {
                        continue;
                    }
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    int sum = me.getValue().poll() + me.getValue().poll();
                    maxSum = Math.max(maxSum, sum);
                }
                return maxSum;
            }

            private int getMaximumDigit(int n) {
                int maxDigit = 1;
                for (int nMod10 = n % 10; n > 0; n /= 10, nMod10 = n % 10) {
                    maxDigit = Math.max(maxDigit, nMod10);
                }
                return maxDigit;
            }
        }
    }

    /**
     * 解法 3 · 哈希表、排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2815.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxSum(int[] nums) {
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int biggestDigit = getBiggestDigit(nums[i]);
                List<Integer> list = map.getOrDefault(biggestDigit, new ArrayList<>());
                list.add(nums[i]);
                map.put(biggestDigit, list);
            }
            int maxSum = -1;
            for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                List<Integer> list = entry.getValue();
                if (list.size() > 1) {
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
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
