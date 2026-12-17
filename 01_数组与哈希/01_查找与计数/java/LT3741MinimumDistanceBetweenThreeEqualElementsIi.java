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
 * LeetCode 3741 · 三个相等元素之间的最小距离 II / Minimum Distance Between Three Equal Elements II · Medium
 * 配套笔记  ../LT_3741_数组与哈希_三个相等元素之间的最小距离_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,1,3]] → 6
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1938
 * https://leetcode.cn/problems/minimum-distance-between-three-equal-elements-ii/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3741.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20II/README.md
 */
public class LT3741MinimumDistanceBetweenThreeEqualElementsIi {
    public int minimumDistance(int[] nums) {
        return new Method1.Solution().minimumDistance(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 与上一题同一公式，只是 $n$ 到了 $10^5$。相邻三项仍然最优，按值分组后线性扫描每条下标列表即可，不必枚举所有三元组。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3741.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumDistance(int[] nums) {
                int n = nums.length;
                Map<Integer, List<Integer>> g = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    g.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
                }
                final int inf = 1 << 30;
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = inf;
                for (var ls : g.values()) {
                    int m = ls.size();
                    for (int h = 0; h < m - 2; ++h) {
                        int i = ls.get(h);
                        int k = ls.get(h + 2);
                        int t = (k - i) * 2;
                        // 2. ans 是滚动维护的历史最小值。新候选 t 不能改进时保留原值。
                        ans = Math.min(ans, t);
                    }
                }
                return ans == inf ? -1 : ans;
            }
        }
    }


    /**
     * 解法 2 · 滚动状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3741_minimum_distance_between_three_equal_elements_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumDistance(int[] nums) {
                int n = nums.length;
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                int[] prev1 = new int[n + 1];
                int[] prev2 = new int[n + 1];
                for (int i = 0; i < n + 1; i++) {
                    prev1[i] = prev2[i] = -1;
                }
                for (int i = 0; i < n; i++) {
                    // 2. 样例 1 中，观察本行执行后 value 的变化（节选）  1 → 2 → 1 → 1。
                    int value = nums[i];
                    if (prev2[value] != -1) {
                        // 3. ans 是滚动维护的历史最小值。新候选 (i - prev2[value]) 不能改进时保留原值。
                        ans = Math.min(ans, (i - prev2[value]));
                    }
                    prev2[value] = prev1[value];
                    prev1[value] = i;
                }
                if (ans < 100002) {
                    return ans * 2;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3741, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3741,\"name\":\"minimumDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,1,3]],\"expected\":6},{\"inputs\":[[1,1,2,3,2,1,2]],\"expected\":8},{\"inputs\":[[1]],\"expected\":-1}]}";
}
