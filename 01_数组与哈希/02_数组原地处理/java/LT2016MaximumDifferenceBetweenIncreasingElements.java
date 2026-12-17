package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 2016 · 增量元素之间的最大差值 / Maximum Difference Between Increasing Elements · Easy
 * 配套笔记  ../LT_2016_数组与哈希_增量元素之间的最大差值.md
 * 手算样例 1（参数列表 → 参考结果）  [[7,1,5,4]] → 4
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #718
 * https://leetcode.cn/problems/maximum-difference-between-increasing-elements/
 * 维护前缀最小值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2016.Maximum%20Difference%20Between%20Increasing%20Elements/README.md
 */
public class LT2016MaximumDifferenceBetweenIncreasingElements {
    public int maximumDifference(int[] nums) {
        return new Method1.Solution().maximumDifference(nums);
    }

    /**
     * 解法 1 · 维护前缀最小值
     * $n ≤ 1000$，双重循环可行，但只需最大的 $nums[j]-nums[i]$（ $i<j$ 且递增）。对固定右端，最优左端就是此前的最小值。 维护前缀最小 $mi$：若当前 $x>mi$ 则更新差值，否则把 $mi$ 换成更小的 $x$。无递增对时保持 $-1$。 我们用一个变量 $mi$ 表示当前遍历到的元素中的最小值，用一个变量 $ans$ 表示最大差值，初始时 $mi$ 为 $+\infty$，而 $ans$ 为 $-1$。 遍历数组，对于当前遍历到的元素 $x$，如果 $x \gt mi$，则更新 $ans$ 为 $max(ans, x - mi)$，否则更新 $mi = x$。 遍历结束后，返回 $ans$。 遍历结束后，返回 $ans$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2016.Maximum%20Difference%20Between%20Increasing%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumDifference(int[] nums) {
                int mi = 1 << 30;
                int ans = -1;
                for (int x : nums) {
                    if (x > mi) {
                        // 1. ans 是滚动维护的历史最大值。新候选 x - mi 不能改进时保留原值。
                        ans = Math.max(ans, x - mi);
                    } else {
                        // 2. 样例 1 中，观察本行执行后 mi 的变化（节选）  7 → 1。
                        mi = x;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2016.%20Maximum%20Difference%20Between%20Increasing%20Elements
     */
    public static class Method2 {
        public static class Solution {
          public int maximumDifference(int[] nums) {
            int ans = -1;
            int mn = nums[0];

            for (int i = 1; i < nums.length; ++i) {
              if (nums[i] > mn)
                // ans 是滚动维护的历史最大值。新候选 nums[i] - mn 不能改进时保留原值。
                ans = Math.max(ans, nums[i] - mn);
              mn = Math.min(mn, nums[i]);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2016, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2016,\"name\":\"maximumDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,1,5,4]],\"expected\":4},{\"inputs\":[[9,4,3,2]],\"expected\":-1},{\"inputs\":[[1,5,2,10]],\"expected\":9}]}";
}
