package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;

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
 * LeetCode 643 · 子数组最大平均数 I / Maximum Average Subarray I · Easy
 * 配套笔记  ../LT_0643_滑动窗口_子数组最大平均数_I.md
 * 固定 k 个元素维护和。
 * 手算样例 1（参数列表 → 参考结果）  [[1,12,-5,-6,50,3],4] → 12.75
 * 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
 * 03_滑动窗口 / 02_定长窗口 · 全局 #146
 * https://leetcode.cn/problems/maximum-average-subarray-i/
 * 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0643.Maximum%20Average%20Subarray%20I/README.md
 */
public class LT0643MaximumAverageSubarrayI {
    public double findMaxAverage(int[] nums, int k) {
        return new Method1.Solution().findMaxAverage(nums, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 定长 $k$ 子数组的最大平均值等价于最大和。每次重算窗口是 $O(nk)$， $n$ 可达 $10^5$。 维护长度为 $k$ 的滑动和，右端加入、左端减去，记录最大和再除以 $k$。 我们维护一个长度为 $k$ 的滑动窗口，每次计算窗口内的和 $s$，取最大的和 $s$ 作为答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0643.Maximum%20Average%20Subarray%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double findMaxAverage(int[] nums, int k) {
                int s = 0;
                for (int i = 0; i < k; ++i) {
                    // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[i];
                }
                int ans = s;
                for (int i = k; i < nums.length; ++i) {
                    // 2. 本轮对 s 的贡献是 (nums[i] - nums[i - k])。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += (nums[i] - nums[i - k]);
                    ans = Math.max(ans, s);
                }
                return ans * 1.0 / k;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(643, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":643,\"name\":\"findMaxAverage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,12,-5,-6,50,3],4],\"expected\":12.75},{\"inputs\":[[5],1],\"expected\":5.0},{\"inputs\":[[5,-5,-5],1],\"expected\":5.0},{\"inputs\":[[-5,-1,3],3],\"expected\":-1.0},{\"inputs\":[[5,-3,2],2],\"expected\":1.0},{\"inputs\":[[0,0,-1,-5],1],\"expected\":0.0},{\"inputs\":[[3,-3,3,4,-1],2],\"expected\":3.5},{\"inputs\":[[5,-5,1,4,-3,1],1],\"expected\":5.0},{\"inputs\":[[4,-1,-3,-3,0],3],\"expected\":0.0},{\"inputs\":[[-1],1],\"expected\":-1.0},{\"inputs\":[[5,-5,5,1,3,4],1],\"expected\":5.0},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0],7],\"expected\":0.2857142857142857},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5],3],\"expected\":0.6666666666666666},{\"inputs\":[[2,-4,1,0,-4,-4,3],3],\"expected\":-0.3333333333333333},{\"inputs\":[[3,-5,-2,3,-4,0,2],6],\"expected\":-0.8333333333333334},{\"inputs\":[[3,3,5,2,2,-5,-2],6],\"expected\":1.6666666666666667},{\"inputs\":[[-3,5],2],\"expected\":1.0},{\"inputs\":[[5,1,-2,5,-1,-1],2],\"expected\":3.0},{\"inputs\":[[1,5,5,2,-4,1,-3],6],\"expected\":1.6666666666666667},{\"inputs\":[[1,4,5,5],3],\"expected\":4.666666666666667},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1],2],\"expected\":4.0},{\"inputs\":[[1,3,4,4,-1,2],5],\"expected\":2.4},{\"inputs\":[[4,0,0,3],1],\"expected\":4.0},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3],8],\"expected\":-0.875},{\"inputs\":[[-2,4,3,-2,1,4],5],\"expected\":2.0},{\"inputs\":[[1,0,-3,-4,1,-5,2],1],\"expected\":2.0},{\"inputs\":[[3,-4,5,-5,5],4],\"expected\":0.25},{\"inputs\":[[-1,-4,-4,-5,3],5],\"expected\":-2.2},{\"inputs\":[[-3,1,1,0],3],\"expected\":0.6666666666666666},{\"inputs\":[[4,0],1],\"expected\":4.0},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3],8],\"expected\":2.125},{\"inputs\":[[-3,5,-5,-5,-4,5],3],\"expected\":-1.0},{\"inputs\":[[-4,2,1,-2,4],1],\"expected\":4.0},{\"inputs\":[[1,1,0,3,3,4,-5],6],\"expected\":2.0}]}";
}
