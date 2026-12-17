package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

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
 * LeetCode 3645 · 最优激活顺序得到的最大总和 / Maximum Total from Optimal Activation Order · Medium
 * 配套笔记  ../LT_3645_双指针_最优激活顺序得到的最大总和.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,8],[2,1,3]] → 16
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1215
 * https://leetcode.cn/problems/maximum-total-from-optimal-activation-order/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3645.Maximum%20Total%20from%20Optimal%20Activation%20Order/README.md
 */
public class LT3645MaximumTotalFromOptimalActivationOrder {
    public long maxTotal(int[] value, int[] limit) {
        return new Method1.Solution().maxTotal(value, limit);
    }

    /**
     * 解法 1 · 排序与哈希计数
     * 激活一个元素会占用一个「额度」 $limit$，且同时处于激活状态的个数不能超过该额度。同类 $limit$ 互相竞争。 按 $limit$ 分组后，一组内至多保留 $limit$ 个最大价值：额度就是组的容量。 各组独立，排序后取后缀 $lim$ 个求和。不同额度之间没有交叉约束。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3645.Maximum%20Total%20from%20Optimal%20Activation%20Order/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxTotal(int[] value, int[] limit) {
                Map<Integer, List<Integer>> g = new HashMap<>();
                for (int i = 0; i < value.length; ++i) {
                    g.computeIfAbsent(limit[i], k -> new ArrayList<>()).add(value[i]);
                }
                long ans = 0;
                for (var e : g.entrySet()) {
                    // 1. 样例 1 中，观察本行执行后 lim 的变化（节选）  1 → 2 → 3。
                    int lim = e.getKey();
                    var vs = e.getValue();
                    vs.sort((a, b) -> b - a);
                    for (int i = 0; i < Math.min(lim, vs.size()); ++i) {
                        // 2. 本轮对 ans 的贡献是 vs.get(i)。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += vs.get(i);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 与首解相比，省去散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3645_maximum_total_from_optimal_activation_order/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            public long maxTotal(int[] value, int[] limit) {
                int n = value.length;
                List<Integer>[] groups = new ArrayList[n + 1];
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  2 → 1 → 3。
                    int l = limit[i];
                    if (groups[l] == null) {
                        groups[l] = new ArrayList<>();
                    }
                    groups[l].add(value[i]);
                }
                long total = 0;
                for (int l = 1; l <= n; l++) {
                    List<Integer> list = groups[l];
                    if (list == null) {
                        continue;
                    }
                    list.sort(Collections.reverseOrder());
                    int cap = Math.min(l, list.size());
                    for (int i = 0; i < cap; i++) {
                        // 2. 本轮对 total 的贡献是 list.get(i)。手推时保留累加前后的两个值，检查是否多算了一次。
                        total += list.get(i);
                    }
                }
                return total;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3645, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3645,\"name\":\"maxTotal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,8],[2,1,3]],\"expected\":16},{\"inputs\":[[4,2,6],[1,1,1]],\"expected\":6},{\"inputs\":[[4,1,5,2],[3,3,2,3]],\"expected\":12}]}";
}
