package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 3737 · 统计主要元素子数组数目 I / Count Subarrays With Majority Element I · Medium
 * 配套笔记  ../LT_3737_高级查询数据结构_统计主要元素子数组数目_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3],2] → 5
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #869
 * https://leetcode.cn/problems/count-subarrays-with-majority-element-i/
 * 枚举、优化前
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3737.Count%20Subarrays%20With%20Majority%20Element%20I/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/169/d/README.md
 */
public class LT3737CountSubarraysWithMajorityElementI {
    public int countMajoritySubarrays(int[] nums, int target) {
        return new Method1.Solution().countMajoritySubarrays(nums, target);
    }

    /**
     * 解法 1 · 枚举
     * 主要元素要求 $target$ 的次数严格大于长度的一半。约束允许枚举全部子数组：固定左端点向右扫描并维护 $target$ 的出现次数，用 $2·cnt>len$ 判定。 我们可以枚举所有子数组，并维护一个计数器 $cnt$ 来记录子数组中 $target$ 出现的次数，然后判断 $target$ 是否为该子数组的主要元素。 具体地，我们枚举子数组的起始位置 $i$，范围为 $[0, n-1]$，然后枚举子数组的结束位置 $j$，范围为 $[i, n-1]$。对于每个子数组 $nums[i..j]$，我们更新计数器 $cnt$。如果 $cnt × 2 > j - i + 1$，说明 $target$ 是该子数组的主要元素，我们将答案加 $1$。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3737.Count%20Subarrays%20With%20Majority%20Element%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countMajoritySubarrays(int[] nums, int target) {
                // 主要元素要求 target 的次数严格大于长度的一半。约束允许枚举全部子数组：固定左端点向右扫描并维护 target 的出现次数，用 2\cdotcnt>len 判定。
                int n = nums.length;
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int cnt = 0;
                    for (int j = i; j < n; ++j) {
                        // 样例 1 中，观察本行执行后 cnt 的变化（节选）  0 → 1 → 2 → 2。
                        cnt += nums[j] == target ? 1 : 0;
                        if (cnt * 2 > j - i + 1) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3737, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3737,\"name\":\"countMajoritySubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,3],2],\"expected\":5},{\"inputs\":[[1,1,1,1],1],\"expected\":10},{\"inputs\":[[1,2,3],4],\"expected\":0}]}";
}
