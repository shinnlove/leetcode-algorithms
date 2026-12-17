package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.Arrays;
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
 * LeetCode 719 · 找出第 K 小的数对距离 / Find K-th Smallest Pair Distance · Hard
 * 配套笔记  ../LT_0719_二分查找_找出第_K_小的数对距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,1],1] → 0
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1167
 * https://leetcode.cn/problems/find-k-th-smallest-pair-distance/
 * 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0719.Find%20K-th%20Smallest%20Pair%20Distance/README.md
 */
public class LT0719FindKThSmallestPairDistance {
    public int smallestDistancePair(int[] nums, int k) {
        return new Method1.Solution().smallestDistancePair(nums, k);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 数对距离的第 $k$ 小。 $n≤ 10^4$，枚举全部 $O(n^2)$ 对再排序超出限制。距离取值在 $[0, max-min]$，具有单调性：不大于 $d$ 的对数随 $d$ 增大而不减。 因此可以对距离二分，判定「有多少对数对距离 $≤ d$」。数组排序后，对每个右端点 $b$，左端最小合法值是 $b-d$，用二分找到下界即可在 $O(n log n)$ 内数完。 在 $[0, nums[-1]-nums[0]]$ 上二分最小的 $d$ 使得计数 $≥ k$，即为第 $k$ 小距离。
     * 时间复杂度 O(n log n log m)。其中 n 表示 nums 的长度， m 表示 nums 中两个数的最大差值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0719.Find%20K-th%20Smallest%20Pair%20Distance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestDistancePair(int[] nums, int k) {
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int left = 0, right = nums[nums.length - 1] - nums[0];
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (count(mid, nums) >= k) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }

            private int count(int dist, int[] nums) {
                int cnt = 0;
                for (int i = 0; i < nums.length; ++i) {
                    int left = 0, right = i;
                    while (left < right) {
                        int mid = (left + right) >> 1;
                        int target = nums[i] - dist;
                        if (nums[mid] >= target) {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    // 4. 样例 1 中，观察本行执行后 cnt 的变化（节选）  0 → 1 → 1 → 0。
                    cnt += i - left;
                }
                return cnt;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_719.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * This brute force solution results in TLE of course.
         */
        public int smallestDistancePair(int[] nums, int k) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> a - b);
            for (int i = 0; i < nums.length - 1; i++) {
                // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < nums.length; j++) {
                    minHeap.offer(Math.abs(nums[j] - nums[i]));
                }
            }

            int result = 0;
            while (k-- > 0) {
                result = minHeap.poll();
            }
            return result;
        }

        }
    }

    /**
     * 解法 3 · 优先队列、双指针、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_719.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://leetcode.com/articles/find-k-th-smallest-pair-distance/#approach-3-binary-search-sliding-window-accepted
         */
        public int smallestDistancePair(int[] nums, int k) {
            // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
            Arrays.sort(nums);
            int lo = 0;
            int hi = nums[nums.length - 1] - nums[0];
            while (lo < hi) {
                // 2. 样例 1 中，观察本行执行后 mi 的变化（节选）  1 → 0。
                int mi = (lo + hi) / 2;
                int count = 0;
                int left = 0;
                for (int right = 0; right < nums.length; ++right) {
                    while (nums[right] - nums[left] > mi) {
                        left++;
                    }
                    // 3. 本轮对 count 的贡献是 right - left。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += right - left;
                }
                // count = number of pairs with distance <= mi
                if (count >= k) {
                    hi = mi;
                } else {
                    lo = mi + 1;
                }
            }
            return lo;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(719, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":719,\"name\":\"smallestDistancePair\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1],1],\"expected\":0},{\"inputs\":[[1,1,1],2],\"expected\":0},{\"inputs\":[[1,6,1],3],\"expected\":5}]}";
}
