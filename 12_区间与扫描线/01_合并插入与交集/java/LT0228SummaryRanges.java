package com.shinnlove.springall.algorithm.leetcode.interval_12.merge;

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
 * LeetCode 228 · 汇总区间 / Summary Ranges · Easy
 * 配套笔记  ../LT_0228_区间与扫描线_汇总区间.md
 * 整数连续段压缩为区间字符串。
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2,4,5,7]] → ["0->2","4->5","7"]
 * 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
 * 12_区间与扫描线 / 01_合并插入与交集 · 全局 #178
 * https://leetcode.cn/problems/summary-ranges/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0228.Summary%20Ranges/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/228.%20Summary%20Ranges
 */
public class LT0228SummaryRanges {
    public List<String> summaryRanges(int[] nums) {
        return new Method1.Solution().summaryRanges(nums);
    }

    public List<String> summaryRangesV2(int[] nums) {
        return new Method2.Solution().summaryRanges(nums);
    }

    /**
     * 解法 1 · 双指针
     * 数组已有序且无重复，连续段即相邻差为 $1$ 的最长区间。一次扫描即可切分。 双指针 $i,j$ 标出一段，直到 $nums[j+1]\neq nums[j]+1$，再格式化为单点或 $a{\to}b$。 我们可以用双指针 $i$ 和 $j$ 找出每个区间的左右端点。 遍历数组，当 $j + 1 < n$ 且 $nums[j + 1] = nums[j] + 1$ 时，指针 $j$ 向右移动，否则区间 $[i, j]$ 已经找到，将其加入答案，然后将指针 $i$ 移动到 $j + 1$ 的位置，继续寻找下一个区间。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0228.Summary%20Ranges/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> summaryRanges(int[] nums) {
                List<String> ans = new ArrayList<>();
                for (int i = 0, j, n = nums.length; i < n; i = j + 1) {
                    j = i;
                    while (j + 1 < n && nums[j + 1] == nums[j] + 1) {
                        ++j;
                    }
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["0->2"] → ["0->2","4->5"] → ["0->2","4->5","7"]。
                    ans.add(f(nums, i, j));
                }
                return ans;
            }

            private String f(int[] nums, int i, int j) {
                return i == j ? nums[i] + "" : String.format("%d->%d", nums[i], nums[j]);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/228.%20Summary%20Ranges
     */
    public static class Method2 {
        public static class Solution {
          public List<String> summaryRanges(int[] nums) {
            List<String> ans = new ArrayList<>();

            for (int i = 0; i < nums.length; ++i) {
              final int begin = nums[i];
              while (i + 1 < nums.length && nums[i] == nums[i + 1] - 1)
                ++i;
              final int end = nums[i];
              if (begin == end)
                ans.add("" + begin);
              else
                ans.add("" + begin + "->" + end);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(228, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":228,\"name\":\"summaryRanges\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2,4,5,7]],\"expected\":[\"0->2\",\"4->5\",\"7\"]},{\"inputs\":[[0,2,3,4,6,8,9]],\"expected\":[\"0\",\"2->4\",\"6\",\"8->9\"]}]}";
}
