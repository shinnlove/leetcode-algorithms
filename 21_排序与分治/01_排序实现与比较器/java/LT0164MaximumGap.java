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
 * 配套笔记  ../LT_0164_排序与分治_最大间距.md
 * 利用最大间距下界设计桶，答案来自桶间。
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,9,1]] → 3
 * 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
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
                    // 1. mi 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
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
                // 2. 给 prev 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int prev = inf;
                int ans = 0;
                for (int[] bucket : buckets) {
                    if (bucket[0] > bucket[1]) {
                        continue;
                    }
                    // 3. ans 是滚动维护的历史最大值。新候选 bucket[0] - prev 不能改进时保留原值。
                    ans = Math.max(ans, bucket[0] - prev);
                    prev = bucket[1];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0164_maximum_gap/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maximumGap(int[] nums) {
                if (nums.length < 2) {
                    return 0;
                }
                // 1. 给 ret 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ret = Integer.MIN_VALUE;
                // 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length - 1; i++) {
                    if ((nums[i + 1] - nums[i]) > ret) {
                        // 3. 样例 1 中，观察本行执行后 ret 的变化（节选）  2 → 3。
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
