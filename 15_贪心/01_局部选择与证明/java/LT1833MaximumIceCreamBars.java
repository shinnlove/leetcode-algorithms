package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.TreeMap;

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
 * LeetCode 1833 · 雪糕的最大数量 / Maximum Ice Cream Bars · Medium
 * 配套笔记  ../LT_1833_贪心_雪糕的最大数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,4,1],7] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1345
 * https://leetcode.cn/problems/maximum-ice-cream-bars/
 * 贪心 + 排序、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1833.Maximum%20Ice%20Cream%20Bars/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/237/b/1833.md
 */
public class LT1833MaximumIceCreamBars {
    public int maxIceCream(int[] costs, int coins) {
        return new Method1.Solution().maxIceCream(costs, coins);
    }

    public int maxIceCreamV2(int[] costs, int coins) {
        return new Method2.Solution().maxIceCream(costs, coins);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 预算固定，买尽可能多支雪糕，顺序不限。若优先买贵的，数量一定不会更多。 按价格升序购买，直到下一支超过剩余硬币。排序后一次扫描即得最大支数。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 costs 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1833.Maximum%20Ice%20Cream%20Bars/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxIceCream(int[] costs, int coins) {
                // 1. 先确定 costs 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(costs);
                int n = costs.length;
                for (int i = 0; i < n; ++i) {
                    if (coins < costs[i]) {
                        return i;
                    }
                    // 2. 样例 1 中，观察本行执行后 coins 的变化（节选）  6 → 5 → 3 → 0。
                    coins -= costs[i];
                }
                return n;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $costs$ 的长度。 - 空间复杂度：$O(1)$。忽略排序的栈开销。
     * 时间复杂度：O(n + U)，其中 n 是 costs 的长度，U=max(costs)。 空间复杂度：O(U)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/237/b/1833.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxIceCream(int[] costs, int coins) {
                int mx = 0;
                for (int cost : costs) {
                    // 1. mx 是滚动维护的历史最大值。新候选 cost 不能改进时保留原值。
                    mx = Math.max(mx, cost);
                }

                int[] cnt = new int[mx + 1];
                for (int cost : costs) {
                    // 2. cnt 以 cost 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[cost]++;
                }

                // 按照价格从低到高买
                int ans = 0;
                for (int cost = 1; cost <= mx && cost <= coins; cost++) {
                    // 3. 样例 1 中，观察本行执行后 num 的变化（节选）  2 → 1 → 1。
                    int num = Math.min(cnt[cost], coins / cost);
                    coins -= cost * num; // 买 num 根雪糕
                    // 4. 本轮对 ans 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += num;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1833.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxIceCream(int[] costs, int coins) {
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            for (int cost : costs) {
                // 1. 查 treeMap 时，键 cost 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                treeMap.put(cost, treeMap.getOrDefault(cost, 0) + 1);
            }
            int maxIceCream = 0;
            for (int cost : treeMap.keySet()) {
                if (cost * treeMap.get(cost) <= coins) {
                    // 2. 样例 1 中，观察本行执行后 maxIceCream 的变化（节选）  2 → 3 → 4。
                    maxIceCream += treeMap.get(cost);
                    coins -= cost * treeMap.get(cost);
                } else {
                    while (coins > 0 && coins - cost >= 0) {
                        coins -= cost;
                        maxIceCream++;
                    }
                    break;
                }
            }
            return maxIceCream;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1833, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1833,\"name\":\"maxIceCream\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,4,1],7],\"expected\":4},{\"inputs\":[[10,6,8,7,7,8],5],\"expected\":0},{\"inputs\":[[1,6,3,1,2,5],20],\"expected\":6}]}";
}
