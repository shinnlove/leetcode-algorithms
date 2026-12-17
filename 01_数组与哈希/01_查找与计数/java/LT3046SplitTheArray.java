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
 * LeetCode 3046 · 分割数组 / Split the Array · Easy
 * 配套笔记  ../LT_3046_数组与哈希_分割数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,4]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1307
 * https://leetcode.cn/problems/split-the-array/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3046.Split%20the%20Array/README.md
 */
public class LT3046SplitTheArray {
    public boolean isPossibleToSplit(int[] nums) {
        return new Method1.Solution().isPossibleToSplit(nums);
    }

    /**
     * 解法 1 · 计数
     * 把数组分成两个等长子集，各自元素互异。 $n ≤ 100$。 每个值最多出现两次，才能分别放进两个子集；出现三次则必在某一侧重复。 因此只需看最大频次是否小于 $3$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3046.Split%20the%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPossibleToSplit(int[] nums) {
                int[] cnt = new int[101];
                for (int x : nums) {
                    if (++cnt[x] >= 3) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/386/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPossibleToSplit(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    // cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    if (cnt.merge(x, 1, Integer::sum) > 2) { // ++cnt[x] > 2
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3046, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3046,\"name\":\"isPossibleToSplit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2,2,3,4]],\"expected\":true},{\"inputs\":[[1,1,1,1]],\"expected\":false}]}";
}
