package com.shinnlove.springall.algorithm.leetcode.sorting_21.sort;
import java.util.Arrays;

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
 * LeetCode 164 · 最大间距 / Maximum Gap · Medium
 * 21_排序与分治 / 01_排序实现与比较器 · 全局 #461
 * https://leetcode.cn/problems/maximum-gap/
 * 桶排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0164.Maximum%20Gap/README.md
 */
public class LT0164MaximumGap {
    public int maximumGap(int[] nums) {
        return new Method1.Solution().maximumGap(nums);
    }

    /**
     * 解法 1 · 桶排序
     * 求排序后相邻元素的最大差，要求线性时间。比较排序是 $O(n log n)$， $n≤ 10^5$。相邻差的最大值至少是 $(max-min)/(n-1)$，以该值为桶宽做桶排序：同一桶内的差小于这个下界，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。每个桶只记最小与最大。 假设数组 $nums$ 有 $n$ 个元素，所有元素从小到大依次是 $nums_0$ 到 $nums_{n - 1}$，最大间距是 $maxGap$。考虑数组中的最大元素和最小元素之差。 $$ nums_{n - 1} - nums_0 = \sum_{i = 1}^{n - 1} (nums_i - nums_{i - 1}) ≤{maxGap} × (n - 1) $$ 因此 $maxGap ≥ \dfrac{nums_{n - 1} - nums_0}{n - 1}$，即最大间距至少为 $\dfrac{nums_{n - 1} - nums_0}{n - 1}$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0164.Maximum%20Gap/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumGap(int[] nums) {
                // 求排序后相邻元素的最大差，要求线性时间。比较排序是 O(n \log n)， n\le 10^5。相邻差的最大值至少是 (max-min)/(n-1)，以该值为桶宽做桶排序：同一桶内的差小于这个下界，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。每个桶只记最小与最大。
                int n = nums.length;
                if (n < 2) {
                    return 0;
                }
                int inf = 0x3f3f3f3f;
                int mi = inf, mx = -inf;
                for (int v : nums) {
                    mi = Math.min(mi, v);
                    mx = Math.max(mx, v);
                }
                int bucketSize = Math.max(1, (mx - mi) / (n - 1));
                int bucketCount = (mx - mi) / bucketSize + 1;
                int[][] buckets = new int[bucketCount][2];
                for (int[] bucket : buckets) {
                    bucket[0] = inf;
                    bucket[1] = -inf;
                }
                for (int v : nums) {
                    int i = (v - mi) / bucketSize;
                    buckets[i][0] = Math.min(buckets[i][0], v);
                    buckets[i][1] = Math.max(buckets[i][1], v);
                }
                int prev = inf;
                int ans = 0;
                for (int[] bucket : buckets) {
                    if (bucket[0] > bucket[1]) {
                        continue;
                    }
                    ans = Math.max(ans, bucket[0] - prev);
                    prev = bucket[1];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0164_maximum_gap/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maximumGap(int[] nums) {
                if (nums.length < 2) {
                    return 0;
                }
                int ret = Integer.MIN_VALUE;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length - 1; i++) {
                    if ((nums[i + 1] - nums[i]) > ret) {
                        ret = (nums[i + 1] - nums[i]);
                    }
                }
                return ret;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(164, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":164,\"name\":\"maximumGap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,9,1]],\"expected\":3},{\"inputs\":[[10]],\"expected\":0}]}";
}
