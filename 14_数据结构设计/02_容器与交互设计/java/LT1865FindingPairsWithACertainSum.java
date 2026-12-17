package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1865 · 找出和为指定值的下标对 / Finding Pairs With a Certain Sum · Medium
 * 配套笔记  ../LT_1865_数据结构设计_找出和为指定值的下标对.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1030
 * https://leetcode.cn/problems/finding-pairs-with-a-certain-sum/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1865.Finding%20Pairs%20With%20a%20Certain%20Sum/README.md
 */
public class LT1865FindingPairsWithACertainSum {
    /**
     * 解法 1 · 哈希表
     * 要支持修改 $nums2$ 的一个元素，并查询 $nums1[i]+nums2[j]=tot$ 的对数。 $nums2$ 很长，每次查询双层枚举不可行。 $nums1$ 长度不超过 $10^3$，对其枚举即可。用哈希表维护 $nums2$ 的频次： $count$ 对每个 $x\in nums1$ 累加 $cnt[tot-x]$； $add$ 时先减旧值再加新值。 我们注意到，数组 $nums1$ 的长度不超过 ${10}^3$，数组 $nums2$ 的长度达到 ${10}^5$，因此，如果直接暴力枚举所有下标对 $(i, j)$，计算 $nums1[i] + nums2[j]$ 是否等于指定值 $tot$，那么会超出时间限制。 能否只枚举长度较短的数组 $nums1$ 呢？答案是可以的。
     * 时间复杂度 O(nq)，空间复杂度 O(m)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度，而 q 是调用 count 方法的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1865.Finding%20Pairs%20With%20a%20Certain%20Sum/README.md
     */
    public static class Method1 {
        public static class FindSumPairs {
            private int[] nums1;
            private int[] nums2;
            private Map<Integer, Integer> cnt = new HashMap<>();

            public FindSumPairs(int[] nums1, int[] nums2) {
                this.nums1 = nums1;
                this.nums2 = nums2;
                for (int x : nums2) {
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
            }

            public void add(int index, int val) {
                // 要支持修改 nums2 的一个元素，并查询 nums1[i]+nums2[j]=tot 的对数。 nums2 很长，每次查询双层枚举不可行。 nums1 长度不超过 10^3，对其枚举即可。用哈希表维护 nums2 的频次： count 对每个 x\in nums1 累加 cnt[tot-x]； add 时先减旧值再加新值。
                cnt.merge(nums2[index], -1, Integer::sum);
                nums2[index] += val;
                // 2. cnt 用 nums2[index] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                cnt.merge(nums2[index], 1, Integer::sum);
            }

            public int count(int tot) {
                int ans = 0;
                for (int x : nums1) {
                    // 3. 查 cnt 时，键 tot - x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans += cnt.getOrDefault(tot - x, 0);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1865, new Class<?>[]{Method1.FindSumPairs.class}, CASES);
    }

    private static final String CASES = "{\"id\":1865,\"name\":\"FindSumPairs\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"FindSumPairs\",\"count\",\"add\",\"count\",\"count\",\"add\",\"add\",\"count\"],[[[1,1,2,2,2,3],[1,4,5,2,5,4]],[7],[3,2],[8],[4],[0,1],[1,1],[7]]],\"expected\":[null,8,null,2,1,null,null,11]}]}";
}
