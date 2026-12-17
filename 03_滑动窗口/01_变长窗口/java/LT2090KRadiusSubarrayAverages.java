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
 * LeetCode 2090 · 半径为 k 的子数组平均值 / K Radius Subarray Averages · Medium
 * 配套笔记  ../LT_2090_滑动窗口_半径为_k_的子数组平均值.md
 * 手算样例 1（参数列表 → 参考结果）  [[7,4,3,9,1,8,5,2,6],3] → [-1,-1,-1,5,4,4,-1,-1,-1]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1582
 * https://leetcode.cn/problems/k-radius-subarray-averages/
 * 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2090.K%20Radius%20Subarray%20Averages/README.md
 */
public class LT2090KRadiusSubarrayAverages {
    public int[] getAverages(int[] nums, int k) {
        return new Method1.Solution().getAverages(nums, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 窗口长度固定为 $2k+1$，两端不足则答案为 $-1$。 $n ≤ 10^5$，滑动维护窗口和。 右端进入、左端离开，中心下标为 $i-k$，整除得到平均值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2090.K%20Radius%20Subarray%20Averages/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] getAverages(int[] nums, int k) {
                int n = nums.length;
                int[] ans = new int[n];
                Arrays.fill(ans, -1);
                long s = 0;
                for (int i = 0; i < n; ++i) {
                    // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[i];
                    if (i >= k * 2) {
                        ans[i - k] = (int) (s / (k * 2 + 1));
                        // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  30 → 28 → 31。
                        s -= nums[i - k * 2];
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前后缀
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2090.java
     */
    public static class Method2 {
        public static class Solution {
        public int[] getAverages(int[] nums, int k) {
            if (k == 0) {
                return nums;
            }
            long[] preSums = new long[nums.length];
            preSums[0] = nums[0];
            for (int i = 1; i < nums.length; i++) {
                preSums[i] = preSums[i - 1] + nums[i];
            }
            int[] ans = new int[nums.length];
            for (int i = 0; i < nums.length; i++) {
                if (i - k < 0) {
                    ans[i] = -1;
                } else if (i + k >= nums.length) {
                    ans[i] = -1;
                } else {
                    if (i - k == 0) {
                        ans[i] = (int) (preSums[i + k] / (2 * k + 1));
                    } else {
                        ans[i] = (int) ((preSums[i + k] - preSums[i - k - 1]) / (2 * k + 1));
                    }
                }
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2090, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2090,\"name\":\"getAverages\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,4,3,9,1,8,5,2,6],3],\"expected\":[-1,-1,-1,5,4,4,-1,-1,-1]},{\"inputs\":[[100000],0],\"expected\":[100000]},{\"inputs\":[[8],100000],\"expected\":[-1]}]}";
}
