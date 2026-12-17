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
 * LeetCode 2294 · 划分数组使最大差为 K / Partition Array Such That Maximum Difference Is K · Medium
 * 配套笔记  ../LT_2294_贪心_划分数组使最大差为_K.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,1,2,5],2] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1295
 * https://leetcode.cn/problems/partition-array-such-that-maximum-difference-is-k/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2294.Partition%20Array%20Such%20That%20Maximum%20Difference%20Is%20K/README.md
 */
public class LT2294PartitionArraySuchThatMaximumDifferenceIsK {
    public int partitionArray(int[] nums, int k) {
        return new Method1.Solution().partitionArray(nums, k);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 划分的是子序列而非子数组，同一段只需 $max-min≤ k$。 $n ≤ 10^5$，应先排序：相邻值最容易放在同一段。一段从当前最小值 $a$ 开始，遇到 $b-a>k$ 就必须新开一段并把 $a$ 换成 $b$。 排序后一遍扫描，初始段数为 $1$。段数最少，因为每段都尽量向右延伸。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2294.Partition%20Array%20Such%20That%20Maximum%20Difference%20Is%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int partitionArray(int[] nums, int k) {
                // 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(nums);
                int ans = 1, a = nums[0];
                for (int b : nums) {
                    if (b - a > k) {
                        a = b;
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2294, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2294,\"name\":\"partitionArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,1,2,5],2],\"expected\":2},{\"inputs\":[[1,2,3],1],\"expected\":2},{\"inputs\":[[2,2,4,5],0],\"expected\":3}]}";
}
