package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 3644 · 排序排列 / Maximum K to Sort a Permutation · Medium
 * 配套笔记  ../LT_3644_位运算_排序排列.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,3,2,1]] → 1
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1704
 * https://leetcode.cn/problems/maximum-k-to-sort-a-permutation/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3644.Maximum%20K%20to%20Sort%20a%20Permutation/README.md
 */
public class LT3644MaximumKToSortAPermutation {
    public int sortPermutation(int[] nums) {
        return new Method1.Solution().sortPermutation(nums);
    }

    /**
     * 解法 1 · 位运算
     * 最直接的做法是从大到小尝试 $k$，再判断错位元素能否只通过「按位与等于 $k$」的交换回到原位。 $n ≤ 10^5$，任意两个值都可能满足交换条件，显式建图已经是平方级别，枚举无法通过。 必须移动的是那些不在自身下标上的值。每个这样的值至少参与一次交换，因此 $k$ 中每一个为 $1$ 的二进制位，在该值里也必须为 $1$。可行的 $k$ 于是不能超过全体错位值的按位与。 将这个按位与仍然记作 $k$。数 $k$ 属于排列 $[0,n)$，它与任意错位值的按位与都恰好等于 $k$，故可以作为中转，把错位元素排成任意顺序。若排列已经有序，则不需要交换，答案为 $0$。 按位与的单位元是全 $1$，所以 $ans$ 从 $-1$ 开始，扫描时只并入满足 $nums[i] \ne i$ 的值。数组有序时 $ans$ 保持 $-1$，最后与 $0$ 取较大者即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3644.Maximum%20K%20to%20Sort%20a%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sortPermutation(int[] nums) {
                int ans = -1;
                for (int i = 0; i < nums.length; ++i) {
                    if (i != nums[i]) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  3 → 1。
                        ans &= nums[i];
                    }
                }
                return Math.max(ans, 0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3644, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3644,\"name\":\"sortPermutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,3,2,1]],\"expected\":1},{\"inputs\":[[0,1,3,2]],\"expected\":2},{\"inputs\":[[3,2,1,0]],\"expected\":0}]}";
}
