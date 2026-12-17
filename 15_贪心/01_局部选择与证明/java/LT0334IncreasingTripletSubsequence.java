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
 * LeetCode 334 · 递增的三元子序列 / Increasing Triplet Subsequence · Medium
 * 配套笔记  ../LT_0334_贪心_递增的三元子序列.md
 * 维护长度一和长度二的最小末尾，是 LIS 的特例。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #187
 * https://leetcode.cn/problems/increasing-triplet-subsequence/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0334.Increasing%20Triplet%20Subsequence/README.md
 */
public class LT0334IncreasingTripletSubsequence {
    public boolean increasingTriplet(int[] nums) {
        return new Method1.Solution().increasingTriplet(nums);
    }

    /**
     * 解法 1 · 维护最小第一项和第二项
     * 判断是否存在下标递增且值严格递增的三元组。枚举中间点为 $O(n^2)$。只需知道左侧更小值与当前可接的第二小值。 维护 $mi<mid$，扫描时：大于 $mid$ 则已构成三元；否则若不大于 $mi$ 则更新 $mi$，不然更新 $mid$。 $mid$ 的原下标不必保存，因其一定出现在更小的 $mi$ 之后。
     * 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0334.Increasing%20Triplet%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean increasingTriplet(int[] nums) {
                int min = Integer.MAX_VALUE, mid = Integer.MAX_VALUE;
                for (int num : nums) {
                    // 边界自测  令 num 恰好等于 mid，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (num > mid) {
                        return true;
                    }
                    if (num <= min) {
                        min = num;
                    } else {
                        mid = num;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(334, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":334,\"name\":\"increasingTriplet\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":true},{\"inputs\":[[5,4,3,2,1]],\"expected\":false},{\"inputs\":[[2,1,5,0,4,6]],\"expected\":true}]}";
}
