package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 2210 · 统计数组中峰和谷的数量 / Count Hills and Valleys in an Array · Easy
 * 配套笔记  ../LT_2210_数组与哈希_统计数组中峰和谷的数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,1,1,6,5]] → 3
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #646
 * https://leetcode.cn/problems/count-hills-and-valleys-in-an-array/
 * 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2210.Count%20Hills%20and%20Valleys%20in%20an%20Array/README.md
 */
public class LT2210CountHillsAndValleysInAnArray {
    public int countHillValley(int[] nums) {
        return new Method1.Solution().countHillValley(nums);
    }

    /**
     * 解法 1 · 遍历
     * 峰谷定义依赖「最近的不相等邻居」，连续相等段应视为同一高度。 $n ≤ 100$，即使对每个 $i$ 向两侧找最近不同值也能通过，但会重复扫描平台。 从左到右走时，上一个已经结算过的不同高度位置可以用指针 $j$ 记住。若 $nums[i] = nums[i+1]$，说明仍在平台内部，跳过；否则用 $nums[j]$ 与 $nums[i+1]$ 判断 $i$ 是否严格高于或低于两侧，再把 $j$ 更新为 $i$。一遍线性扫描即可数出峰谷。 我们初始化一个指针 $j$ 指向下标 $0$ 的位置，然后在 $[1, n-1]$ 的范围内遍历数组。对于每一个位置 $i$： - 如果 $nums[i] = nums[i+1]$，则跳过。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2210.Count%20Hills%20and%20Valleys%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countHillValley(int[] nums) {
                int ans = 0, j = 0;
                for (int i = 1; i < nums.length - 1; ++i) {
                    if (nums[i] == nums[i + 1]) {
                        continue;
                    }
                    if (nums[i] > nums[j] && nums[i] > nums[i + 1]) {
                        ++ans;
                    }
                    if (nums[i] < nums[j] && nums[i] < nums[i + 1]) {
                        ++ans;
                    }
                    j = i;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2210, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2210,\"name\":\"countHillValley\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,1,1,6,5]],\"expected\":3},{\"inputs\":[[6,6,5,5,4,1]],\"expected\":0}]}";
}
