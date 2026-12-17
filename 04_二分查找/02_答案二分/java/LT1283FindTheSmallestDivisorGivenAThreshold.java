package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 1283 · 使结果不超过阈值的最小除数 / Find the Smallest Divisor Given a Threshold · Medium
 * 配套笔记  ../LT_1283_二分查找_使结果不超过阈值的最小除数.md
 * 除数越大向上取整的总和越小。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,5,9],6] → 5
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #390
 * https://leetcode.cn/problems/find-the-smallest-divisor-given-a-threshold/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1283.Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold/README.md
 */
public class LT1283FindTheSmallestDivisorGivenAThreshold {
    public int smallestDivisor(int[] nums, int threshold) {
        return new Method1.Solution().smallestDivisor(nums, threshold);
    }

    /**
     * 解法 1 · 二分查找
     * 除数越大，向上取整之和越小，存在单调性。 $n ≤ 5× 10^4$，枚举除数不可行。在 $[1,max nums]$ 上二分最小 $v$，使 $\sum ⌈ nums_i/v ⌉ ≤ threshold$。判定一遍线性扫描。 我们注意到，对于一个数字 $v$，如果将 $nums$ 中的每个数字都除以 $v$ 的结果之和小于等于 $threshold$，那么所有大于 $v$ 的值都满足条件。这存在着单调性，因此我们可以使用二分查找的方法找到最小的满足条件的 $v$。 我们定义二分查找的左边界 $l=1$, $r=max(nums)$，每次取 $mid=(l+r)/2$，计算 $nums$ 中每个数字除以 $mid$ 的结果之和 $s$，如果 $s$ 小于等于 $threshold$，那么说明 $mid$ 满足条件，我们将 $r$ 更新为 $mid$，否则将 $l$ 更新为 $mid+1$。 最后返回 $l$ 即可。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1283.Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestDivisor(int[] nums, int threshold) {
                // 除数越大，向上取整之和越小，存在单调性。 n \le 5\times 10^4，枚举除数不可行。在 [1,\max nums] 上二分最小 v，使 \sum \lceil nums_i/v \rceil \le threshold。判定一遍线性扫描。
                int l = 1, r = 1000000;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    int s = 0;
                    for (int x : nums) {
                        // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2 → 3 → 4。
                        s += (x + mid - 1) / mid;
                    }
                    if (s <= threshold) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1283.java
     */
    public static class Method2 {
        public static class Solution {

        public int smallestDivisor(int[] nums, int threshold) {

            int start = 1;
            int result = 0;
            // 1. 给 end 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int end = Integer.MAX_VALUE;
            while (start <= end) {
                // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                int middle = start + (end - start) / 2;
                if (isSumLessThanThreshold(middle, nums, threshold)) {
                    result = middle;
                    end = middle - 1;
                } else {
                    start = middle + 1;
                }
            }
            return result;
        }

        private boolean isSumLessThanThreshold(int middle, int[] nums, int threshold) {
            int sum = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] % middle == 0) {
                    sum += nums[i] / middle;
                } else {
                    // 3. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 2 → 3 → 4。
                    sum += nums[i] / middle + 1;
                }
            }
            return sum <= threshold;
        }

        }
    }


    /**
     * 解法 3 · 二分查找、双指针
     * 时间 O(nlogmax(nums))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1283.%20Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold
     */
    public static class Method3 {
        public static class Solution {
          public int smallestDivisor(int[] nums, int threshold) {
            int l = 1;
            int r = Arrays.stream(nums).max().getAsInt();

            while (l < r) {
              final int m = (l + r) / 2;
              if (sumDivision(nums, m) <= threshold)
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }

          private int sumDivision(int[] nums, int m) {
            int sum = 0;
            for (final int num : nums)
              sum += (num - 1) / m + 1;
            return sum;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1283, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1283,\"name\":\"smallestDivisor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,5,9],6],\"expected\":5},{\"inputs\":[[44,22,33,11,1],5],\"expected\":44}]}";
}
