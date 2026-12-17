package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2587 · 重排数组以得到最大前缀分数 / Rearrange Array to Maximize Prefix Score · Medium
 * 配套笔记  ../LT_2587_贪心_重排数组以得到最大前缀分数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,-1,0,1,-3,3,-3]] → 6
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1927
 * https://leetcode.cn/problems/rearrange-array-to-maximize-prefix-score/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2587.Rearrange%20Array%20to%20Maximize%20Prefix%20Score/README.md
 */
public class LT2587RearrangeArrayToMaximizePrefixScore {
    public int maxScore(int[] nums) {
        return new Method1.Solution().maxScore(nums);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 重排数组，使严格为正的前缀和尽量多。正数应尽早出现，负数尽量靠后，故降序排列。 累加前缀，一旦和落入非正，后面只会更小，此前的个数即为答案；全程为正则答案是 $n$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2587.Rearrange%20Array%20to%20Maximize%20Prefix%20Score/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxScore(int[] nums) {
                // 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(nums);
                int n = nums.length;
                long s = 0;
                for (int i = 0; i < n; ++i) {
                    // 2. 本轮对 s 的贡献是 nums[n - i - 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[n - i - 1];
                    if (s <= 0) {
                        return i;
                    }
                }
                return n;
            }
        }
    }


    /**
     * 解法 2 · 排序、前缀和
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2587.%20Rearrange%20Array%20to%20Maximize%20Prefix%20Score
     */
    public static class Method2 {
        public static class Solution {
          public int maxScore(int[] nums) {
            long prefix = 0;

            nums = Arrays.stream(nums)
                       .boxed()
                       .sorted(Collections.reverseOrder())
                       .mapToInt(Integer::intValue)
                       .toArray();

            for (int i = 0; i < nums.length; ++i) {
              prefix += nums[i];
              // 边界自测  令 prefix 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
              if (prefix <= 0)
                return i;
            }

            return nums.length;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2587, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2587,\"name\":\"maxScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,-1,0,1,-3,3,-3]],\"expected\":6},{\"inputs\":[[-2,-3,0]],\"expected\":0}]}";
}
