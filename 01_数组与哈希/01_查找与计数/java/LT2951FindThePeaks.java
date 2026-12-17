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
 * LeetCode 2951 · 找出峰值 / Find the Peaks · Easy
 * 配套笔记  ../LT_2951_数组与哈希_找出峰值.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,4]] → []
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1534
 * https://leetcode.cn/problems/find-the-peaks/
 * 直接遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2951.Find%20the%20Peaks/README.md
 */
public class LT2951FindThePeaks {
    public List<Integer> findPeaks(int[] mountain) {
        return new Method1.Solution().findPeaks(mountain);
    }

    /**
     * 解法 1 · 直接遍历
     * 峰值定义为两侧都严格更小的内部下标。 $n ≤ 100$，从 $1$ 扫到 $n-2$ 比较三元组即可。 两端依题意不是峰值，无需特判边界以外的情况。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2951.Find%20the%20Peaks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findPeaks(int[] mountain) {
                List<Integer> ans = new ArrayList<>();
                for (int i = 1; i < mountain.length - 1; ++i) {
                    if (mountain[i - 1] < mountain[i] && mountain[i + 1] < mountain[i]) {
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2951, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2951,\"name\":\"findPeaks\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,4]],\"expected\":[]},{\"inputs\":[[1,4,3,8,5]],\"expected\":[1,3]}]}";
}
