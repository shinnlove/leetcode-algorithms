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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(costs);
                int n = costs.length;
                for (int i = 0; i < n; ++i) {
                    if (coins < costs[i]) {
                        return i;
                    }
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
                    mx = Math.max(mx, cost);
                }

                int[] cnt = new int[mx + 1];
                for (int cost : costs) {
                    cnt[cost]++;
                }

                // 按照价格从低到高买
                int ans = 0;
                for (int cost = 1; cost <= mx && cost <= coins; cost++) {
                    int num = Math.min(cnt[cost], coins / cost);
                    coins -= cost * num; // 买 num 根雪糕
                    ans += num;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 完整实现位于本题的 Java 文件。返回处 `return maxIceCream` 给出了这一版最终取值的位置。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1833.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxIceCream(int[] costs, int coins) {
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            for (int cost : costs) {
                treeMap.put(cost, treeMap.getOrDefault(cost, 0) + 1);
            }
            int maxIceCream = 0;
            for (int cost : treeMap.keySet()) {
                if (cost * treeMap.get(cost) <= coins) {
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
