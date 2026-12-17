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
 * LeetCode 3583 · 统计特殊三元组 / Count Special Triplets · Medium
 * 配套笔记  ../LT_3583_数组与哈希_统计特殊三元组.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,3,6]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1473
 * https://leetcode.cn/problems/count-special-triplets/
 * 枚举中间数字 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3583.Count%20Special%20Triplets/README.md
 */
public class LT3583CountSpecialTriplets {
    public int specialTriplets(int[] nums) {
        return new Method1.Solution().specialTriplets(nums);
    }

    /**
     * 解法 1 · 枚举中间数字 + 哈希表
     * 特殊三元组满足 $nums[i]=nums[k]=2· nums[j]$。枚举两端为 $O(n^2)$；改为枚举中间 $j$，左右 $2x$ 的出现次数之积即贡献。 先把全体计入 $right$，从左扫 $x$：先从右侧减去当前，累加 $left[2x]·right[2x]$，再把 $x$ 加入左侧。模 $10^9+7$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3583.Count%20Special%20Triplets/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int specialTriplets(int[] nums) {
                Map<Integer, Integer> left = new HashMap<>();
                Map<Integer, Integer> right = new HashMap<>();
                for (int x : nums) {
                    // 1. right 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    right.merge(x, 1, Integer::sum);
                }
                long ans = 0;
                final int mod = (int) 1e9 + 7;
                for (int x : nums) {
                    right.merge(x, -1, Integer::sum);
                    // 2. 查 left 时，键 x * 2 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans = (ans + 1L * left.getOrDefault(x * 2, 0) * right.getOrDefault(x * 2, 0) % mod)
                        % mod;
                    // 3. left 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    left.merge(x, 1, Integer::sum);
                }
                return (int) ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3583, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3583,\"name\":\"specialTriplets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,3,6]],\"expected\":1},{\"inputs\":[[0,1,0,0]],\"expected\":1},{\"inputs\":[[8,4,2,8,4]],\"expected\":2}]}";
}
