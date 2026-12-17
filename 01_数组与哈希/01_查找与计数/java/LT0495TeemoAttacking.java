package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 495 · 提莫攻击 / Teemo Attacking · Easy
 * 配套笔记  ../LT_0495_数组与哈希_提莫攻击.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4],2] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1499
 * https://leetcode.cn/problems/teemo-attacking/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0495.Teemo%20Attacking/README.md
 */
public class LT0495TeemoAttacking {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        return new Method1.Solution().findPoisonedDuration(timeSeries, duration);
    }

    /**
     * 解法 1 · 一次遍历
     * 每次攻击刷新中毒，持续时间 $duration$，重叠只算一次。模拟每个时刻过慢。 最后一次攻击一定贡献完整 $duration$。相邻两次间隔若小于 $duration$，前一次只贡献间隔，否则贡献完整时长。 按相邻差取 $min(duration,b-a)$，一次遍历覆盖所有重叠。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 timeSeries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0495.Teemo%20Attacking/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findPoisonedDuration(int[] timeSeries, int duration) {
                int n = timeSeries.length;
                int ans = duration;
                for (int i = 1; i < n; ++i) {
                    ans += Math.min(duration, timeSeries[i] - timeSeries[i - 1]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(495, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":495,\"name\":\"findPoisonedDuration\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4],2],\"expected\":4},{\"inputs\":[[1,2],2],\"expected\":3}]}";
}
