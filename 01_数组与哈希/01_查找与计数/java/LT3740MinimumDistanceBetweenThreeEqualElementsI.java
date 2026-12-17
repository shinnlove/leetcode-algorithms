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
 * LeetCode 3740 · 三个相等元素之间的最小距离 I / Minimum Distance Between Three Equal Elements I · Easy
 * 配套笔记  ../LT_3740_数组与哈希_三个相等元素之间的最小距离_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,1,3]] → 6
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1835
 * https://leetcode.cn/problems/minimum-distance-between-three-equal-elements-i/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3740.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20I/README.md
 */
public class LT3740MinimumDistanceBetweenThreeEqualElementsI {
    public int minimumDistance(int[] nums) {
        return new Method1.Solution().minimumDistance(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 三元组距离在下标有序时等于 $2(k-i)$，因此同一值的最优三元组必是下标列表中相邻的三个。按值收集下标后，对每条长度至少为 $3$ 的列表滑动窗口即可； $n≤ 100$ 足够。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3740.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20I/README.md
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
     * 解法 2 · 位运算
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3740_minimum_distance_between_three_equal_elements_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumDistance(int[] nums) {
                int len = nums.length;
                int[] last2 = new int[len];
                int res = 200;
                for (int i = 0; i < len; i++) {
                    // 1. 样例 1 中，观察本行执行后 val 的变化（节选）  0 → 1 → 0 → 0。
                    int val = nums[i] - 1;
                    int pos = i + 1;
                    int pack = last2[val];
                    int old = pack & 255;
                    int cur = pack >> 8;
                    last2[val] = cur | (pos << 8);
                    if (old > 0) {
                        // 2. res 是滚动维护的历史最小值。新候选 (pos - old) << 1 不能改进时保留原值。
                        res = Math.min(res, (pos - old) << 1);
                    }
                }
                return res == 200 ? -1 : res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3740, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3740,\"name\":\"minimumDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,1,3]],\"expected\":6},{\"inputs\":[[1,1,2,3,2,1,2]],\"expected\":8},{\"inputs\":[[1]],\"expected\":-1}]}";
}
