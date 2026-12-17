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
 * LeetCode 565 · 数组嵌套 / Array Nesting · Medium
 * 配套笔记  ../LT_0565_数组与哈希_数组嵌套.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,0,3,1,6,2]] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1848
 * https://leetcode.cn/problems/array-nesting/
 * 图、原地标记
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0565.Array%20Nesting/README.md
 */
public class LT0565ArrayNesting {
    public int arrayNesting(int[] nums) {
        return new Method1.Solution().arrayNesting(nums);
    }

    public int arrayNestingV2(int[] nums) {
        return new Method2.Solution().arrayNesting(nums);
    }

    /**
     * 解法 1 · 图
     * $A[i]$ 指向 $A[A[i]]$，形成若干互不相交的环。套的长度就是环长。从每个下标走环即可，但同一环不要重复走。 访问数组标记走过的下标；从尚未访问的起点沿指针走一圈并计数。环不相交，因此每个下标至多访问一次，最长环即答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0565.Array%20Nesting/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int arrayNesting(int[] nums) {
                int n = nums.length;
                boolean[] vis = new boolean[n];
                int res = 0;
                for (int i = 0; i < n; i++) {
                    if (vis[i]) {
                        continue;
                    }
                    // 1. 样例 1 中，观察本行执行后 cur 的变化（节选）  5 → 4 → 3。
                    int cur = nums[i], m = 1;
                    vis[cur] = true;
                    while (nums[cur] != nums[i]) {
                        cur = nums[cur];
                        m++;
                        vis[cur] = true;
                    }
                    // 2. res 是滚动维护的历史最大值。新候选 m 不能改进时保留原值。
                    res = Math.max(res, m);
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 原地标记
     * 方法一额外用了 $O(n)$ 访问数组。值域恰为 $[0,n-1]$，可用哨兵 $n$ 原地标记已访问。 沿环把经过的 $nums[i]$ 写成 $n$，同时计数。遇到 $n$ 说明此位置已属于算过的环。空间降为常数，语义与方法一相同。
     * 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0565.Array%20Nesting/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int arrayNesting(int[] nums) {
                int ans = 0, n = nums.length;
                for (int i = 0; i < n; ++i) {
                    int cnt = 0;
                    int j = i;
                    while (nums[j] < n) {
                        int k = nums[j];
                        nums[j] = n;
                        j = k;
                        ++cnt;
                    }
                    // ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                    ans = Math.max(ans, cnt);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(565, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":565,\"name\":\"arrayNesting\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,0,3,1,6,2]],\"expected\":4}]}";
}
