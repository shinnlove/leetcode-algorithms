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
 * LeetCode 454 · 四数相加 II / 4Sum II · Medium
 * 配套笔记  ../LT_0454_数组与哈希_四数相加_II.md
 * 四个数组拆成两组，对两两和做频数匹配。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2],[-2,-1],[-1,2],[0,2]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #920
 * https://leetcode.cn/problems/4sum-ii/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0454.4Sum%20II/README.md
 */
public class LT04544sumII {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        return new Method1.Solution().fourSumCount(nums1, nums2, nums3, nums4);
    }

    /**
     * 解法 1 · 哈希表
     * 四重循环是 $O(n^4)$， $n≤ 200$ 不可行。和为 $0$ 可拆成两对： $(a+b)+(c+d)=0$。 哈希表统计 $nums1,nums2$ 所有两两和的次数，再枚举 $c,d$ 累加 $cnt[-(c+d)]$。 两两枚举是 $O(n^2)$，把四元组查找变成哈希查询。 我们可以将数组 $nums1$ 和 $nums2$ 中的元素 $a$ 和 $b$ 相加，将所有可能的和存储在哈希表 $cnt$ 中，其中键为两数之和，值为两数之和出现的次数。 然后我们遍历数组 $nums3$ 和 $nums4$ 中的元素 $c$ 和 $d$，令 $c+d$ 为目标值，那么答案即为 $cnt[-(c+d)]$ 的累加和。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0454.4Sum%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
                // 四重循环是 O(n^4)， n\le 200 不可行。和为 0 可拆成两对： (a+b)+(c+d)=0。 哈希表统计 nums1,nums2 所有两两和的次数，再枚举 c,d 累加 cnt[-(c+d)]。 两两枚举是 O(n^2)，把四元组查找变成哈希查询。
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int a : nums1) {
                    for (int b : nums2) {
                        // 1. cnt 用 a + b 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(a + b, 1, Integer::sum);
                    }
                }
                int ans = 0;
                for (int c : nums3) {
                    for (int d : nums4) {
                        // 2. 查 cnt 时，键 -(c + d) 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        ans += cnt.getOrDefault(-(c + d), 0);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(454, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":454,\"name\":\"fourSumCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2],[-2,-1],[-1,2],[0,2]],\"expected\":2},{\"inputs\":[[0],[0],[0],[0]],\"expected\":1}]}";
}
