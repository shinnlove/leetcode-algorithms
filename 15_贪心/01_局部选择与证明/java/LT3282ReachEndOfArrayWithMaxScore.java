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
 * LeetCode 3282 · 到达数组末尾的最大得分 / Reach End of Array With Max Score · Medium
 * 配套笔记  ../LT_3282_贪心_到达数组末尾的最大得分.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,1,5]] → 7
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1813
 * https://leetcode.cn/problems/reach-end-of-array-with-max-score/
 * 贪心、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3282.Reach%20End%20of%20Array%20With%20Max%20Score/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3282.%20Reach%20End%20of%20Array%20With%20Max%20Score
 */
public class LT3282ReachEndOfArrayWithMaxScore {
    public long findMaximumScore(List<Integer> nums) {
        return new Method1.Solution().findMaximumScore(nums);
    }

    public long findMaximumScoreV2(List<Integer> nums) {
        return new Method2.Solution().findMaximumScore(nums);
    }

    /**
     * 解法 1 · 贪心
     * 从 $i$ 跳到 $j$ 得 $(j-i)× nums[i]$，可理解为中间每走一格都加上 $nums[i]$。 $n≤ 10^5$，若某次跳到更小的 $nums[j]$ 再出发，中间那些格用 $nums[i]$ 计价更优，故不应跳到更小值。 维护从左到当前的最大值 $mx$，对除终点外的每一格累加 $mx$。等价于总是在「历史最大」上停留到必须离开。线性。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3282.Reach%20End%20of%20Array%20With%20Max%20Score/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long findMaximumScore(List<Integer> nums) {
                long ans = 0;
                int mx = 0;
                for (int i = 0; i + 1 < nums.size(); ++i) {
                    // mx 是滚动维护的历史最大值。新候选 nums.get(i) 不能改进时保留原值。
                    mx = Math.max(mx, nums.get(i));
                    ans += mx;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3282.%20Reach%20End%20of%20Array%20With%20Max%20Score
     */
    public static class Method2 {
        public static class Solution {
          // Similar to 3205. Maximum Array Hopping Score I
          public long findMaximumScore(List<Integer> nums) {
            // The optimal jump is the nearest index j > i s.t. nums[j] > nums[i].
            long ans = 0;
            int mx = 0;

            for (final int num : nums) {
              // 本轮对 ans 的贡献是 mx。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += mx;
              mx = Math.max(mx, num);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3282, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3282,\"name\":\"findMaximumScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1,5]],\"expected\":7},{\"inputs\":[[4,3,1,3,2]],\"expected\":16}]}";
}
