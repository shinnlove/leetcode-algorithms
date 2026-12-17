package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1031 · 两个无重叠子数组的最大和 / Maximum Sum of Two Non-Overlapping Subarrays · Medium
 * 配套笔记  ../LT_1031_滑动窗口_两个无重叠子数组的最大和.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,6,5,2,2,5,1,9,4],1,2] → 20
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1349
 * https://leetcode.cn/problems/maximum-sum-of-two-non-overlapping-subarrays/
 * 前缀和 + 枚举、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1031.Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1031.%20Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays
 */
public class LT1031MaximumSumOfTwoNonOverlappingSubarrays {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        return new Method1.Solution().maxSumTwoNoOverlap(nums, firstLen, secondLen);
    }

    public int maxSumTwoNoOverlapV2(int[] nums, int firstLen, int secondLen) {
        return new Method2.Solution().maxSumTwoNoOverlap(nums, firstLen, secondLen);
    }

    /**
     * 解法 1 · 前缀和 + 枚举
     * 枚举两段的左右端点需要 $O(n^2)$，长度 $n≤ 1000$ 偏紧。固定其中一段后，另一段的最优位置只取决于它左侧（或右侧）定长窗口的最大和。 前缀和使任意定长窗口的和可在 $O(1)$ 取出。分「长为 $firstLen$ 的段在左」与「长为 $secondLen$ 的段在左」两种情形，扫右段左端点时用变量 $t$ 维护左侧窗口的历史最大和。 两种情形各扫一遍，取较大者。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1031.Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
                int n = nums.length;
                int[] s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                int ans = 0;
                for (int i = firstLen, t = 0; i + secondLen - 1 < n; ++i) {
                    // 1. t 是滚动维护的历史最大值。新候选 s[i] - s[i - firstLen] 不能改进时保留原值。
                    t = Math.max(t, s[i] - s[i - firstLen]);
                    ans = Math.max(ans, t + s[i + secondLen] - s[i]);
                }
                for (int i = secondLen, t = 0; i + firstLen - 1 < n; ++i) {
                    // 2. t 是滚动维护的历史最大值。新候选 s[i] - s[i - secondLen] 不能改进时保留原值。
                    t = Math.max(t, s[i] - s[i - secondLen]);
                    ans = Math.max(ans, t + s[i + firstLen] - s[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 前缀或分组累计使每个元素只处理常数次。总时间 O(n)，数组型预处理 O(n) 空间，若滚动保存可更低。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1031.%20Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays
     */
    public static class Method2 {
        public static class Solution {
          public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
            return Math.max(helper(nums, firstLen, secondLen), helper(nums, secondLen, firstLen));
          }

          private int helper(int[] nums, int l, int r) {
            final int n = nums.length;
            int[] left = new int[n];
            int sum = 0;

            for (int i = 0; i < n; ++i) {
              // 1. 本轮对 sum 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
              sum += nums[i];
              if (i >= l)
                sum -= nums[i - l];
              if (i >= l - 1)
                left[i] = i > 0 ? Math.max(left[i - 1], sum) : sum;
            }

            int[] right = new int[n];
            sum = 0;

            for (int i = n - 1; i >= 0; --i) {
              // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  4 → 13 → 14 → 15。
              sum += nums[i];
              if (i <= n - r - 1)
                sum -= nums[i + r];
              if (i <= n - r)
                right[i] = i < n - 1 ? Math.max(right[i + 1], sum) : sum;
            }

            int ans = 0;

            for (int i = 0; i < n - 1; ++i)
              // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, left[i] + right[i + 1]);

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1031, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1031,\"name\":\"maxSumTwoNoOverlap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,6,5,2,2,5,1,9,4],1,2],\"expected\":20},{\"inputs\":[[3,8,1,3,2,1,8,9,0],3,2],\"expected\":29},{\"inputs\":[[2,1,5,6,0,9,5,0,3,8],4,3],\"expected\":31}]}";
}
