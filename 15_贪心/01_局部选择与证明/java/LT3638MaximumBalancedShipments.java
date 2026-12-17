package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 3638 · 平衡装运的最大数量 / Maximum Balanced Shipments · Medium
 * 配套笔记  ../LT_3638_贪心_平衡装运的最大数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,1,4,3]] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1842
 * https://leetcode.cn/problems/maximum-balanced-shipments/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3638.Maximum%20Balanced%20Shipments/README.md
 */
public class LT3638MaximumBalancedShipments {
    public int maxBalancedShipments(int[] weight) {
        return new Method1.Solution().maxBalancedShipments(weight);
    }

    /**
     * 解法 1 · 贪心
     * 平衡装运要求最后一件严格小于该段最大值。装运越多越好，且分段互不重叠、保持原序。 贪心尽早截断：维护当前段最大值，一旦出现比它小的 $x$，即可在此处结束一段并清空最大值。 尽早截断把后面的元素留给后续装运，不会减少段数。一次遍历即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3638.Maximum%20Balanced%20Shipments/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxBalancedShipments(int[] weight) {
                int ans = 0;
                int mx = 0;
                for (int x : weight) {
                    // mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                    if (x < mx) {
                        ++ans;
                        mx = 0;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3638, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3638,\"name\":\"maxBalancedShipments\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,1,4,3]],\"expected\":2},{\"inputs\":[[4,4]],\"expected\":0}]}";
}
