package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 506 · 相对名次 / Relative Ranks · Easy
 * 配套笔记  ../LT_0506_排序与分治_相对名次.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1]] → ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1192
 * https://leetcode.cn/problems/relative-ranks/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0506.Relative%20Ranks/README.md
 */
public class LT0506RelativeRanks {
    public String[] findRelativeRanks(int[] score) {
        return new Method1.Solution().findRelativeRanks(score);
    }

    /**
     * 解法 1 · 排序
     * 名次由分数从高到低决定，前三名要换成奖牌字符串。直接对分数排序会丢失下标，无法写回原顺序。 为此对下标按分数降序排序，再按排名填入对应位置：前三名用固定奖牌，其余写成名次数字。一次排序即可同时得到名次与原下标。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 score 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0506.Relative%20Ranks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] findRelativeRanks(int[] score) {
                int n = score.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                Arrays.sort(idx, (i1, i2) -> score[i2] - score[i1]);
                String[] ans = new String[n];
                String[] top3 = new String[] {"Gold Medal", "Silver Medal", "Bronze Medal"};
                for (int i = 0; i < n; ++i) {
                    ans[idx[i]] = i < 3 ? top3[i] : String.valueOf(i + 1);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0506_relative_ranks/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String[] findRelativeRanks(int[] nums) {
                int[] tmp = new int[nums.length];
                System.arraycopy(nums, 0, tmp, 0, nums.length);
                // 直接重排 tmp 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(tmp);
                Map<Integer, String> rankMap = new HashMap<>();
                int len = nums.length;
                for (int i = len - 1; i >= 0; i--) {
                    if (i == len - 1) {
                        rankMap.put(tmp[i], "Gold Medal");
                    } else if (i == len - 2) {
                        rankMap.put(tmp[i], "Silver Medal");
                    } else if (i == len - 3) {
                        rankMap.put(tmp[i], "Bronze Medal");
                    } else {
                        rankMap.put(tmp[i], String.valueOf(len - i));
                    }
                }
                String[] result = new String[len];
                for (int i = 0; i < len; i++) {
                    result[i] = rankMap.get(nums[i]);
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(506, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":506,\"name\":\"findRelativeRanks\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,3,2,1]],\"expected\":[\"Gold Medal\",\"Silver Medal\",\"Bronze Medal\",\"4\",\"5\"]},{\"inputs\":[[10,3,8,9,4]],\"expected\":[\"Gold Medal\",\"5\",\"Bronze Medal\",\"Silver Medal\",\"4\"]}]}";
}
