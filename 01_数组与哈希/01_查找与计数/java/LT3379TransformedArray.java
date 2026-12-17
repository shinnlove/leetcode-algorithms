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
 * LeetCode 3379 · 转换数组 / Transformed Array · Easy
 * 配套笔记  ../LT_3379_数组与哈希_转换数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,-2,1,1]] → [1,1,1,3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1514
 * https://leetcode.cn/problems/transformed-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3379.Transformed%20Array/README.md
 */
public class LT3379TransformedArray {
    public int[] constructTransformedArray(int[] nums) {
        return new Method1.Solution().constructTransformedArray(nums);
    }

    /**
     * 解法 1 · 模拟
     * 从 $i$ 出发按 $nums[i]$ 的符号移动 $|nums[i]|$ 步（环形），写入落点的值。 $n ≤ 100$，直接算下标。 步数对 $n$ 取模时注意负数： $(i + x \bmod n + n) \bmod n$ 即可。 结果数组与原数组分离，避免覆盖尚未使用的 $nums[i]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3379.Transformed%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] constructTransformedArray(int[] nums) {
                int n = nums.length;
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = nums[(i + nums[i] % n + n) % n];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3379, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3379,\"name\":\"constructTransformedArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,-2,1,1]],\"expected\":[1,1,1,3]},{\"inputs\":[[-1,4,-1]],\"expected\":[-1,-1,4]}]}";
}
