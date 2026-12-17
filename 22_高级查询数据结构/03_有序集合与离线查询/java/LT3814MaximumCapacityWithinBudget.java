package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;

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
 * LeetCode 3814 · 预算下的最大总容量 / Maximum Capacity Within Budget · Medium
 * 配套笔记  ../LT_3814_高级查询数据结构_预算下的最大总容量.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,8,5,3],[1,5,2,7],8] → 8
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1608
 * https://leetcode.cn/problems/maximum-capacity-within-budget/
 * 排序 + 有序集合、优化前：二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3814.Maximum%20Capacity%20Within%20Budget/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/485/b/README.md
 */
public class LT3814MaximumCapacityWithinBudget {
    public int maxCapacity(int[] costs, int[] capacity, int budget) {
        return new Method1.Solution().maxCapacity(costs, capacity, budget);
    }

    public int maxCapacityV2(int[] costs, int[] capacity, int budget) {
        return new Method2.Solution().maxCapacity(costs, capacity, budget);
    }

    /**
     * 解法 1 · 排序 + 有序集合
     * 至多买两台，总成本严格小于 $budget$，求容量和最大。 $n ≤ 10^5$，枚举全部配对过慢。 单价不低于预算的机器永远无法单独购买，可先丢掉。单台最优即剩余中的最大容量。 两台时，将机器按成本排序后，对每个较便宜的 $i$，能与之配对的是成本小于 $budget-cost_i$ 的机器。该右边界随 $i$ 增大而左移。 用有序集合按容量维护当前可行的右侧机器，去掉自身后取最大容量相加。双指针收缩右端，保证对数更新。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为机器的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3814.Maximum%20Capacity%20Within%20Budget/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxCapacity(int[] costs, int[] capacity, int budget) {
                List<int[]> arr = new ArrayList<>();
                for (int k = 0; k < costs.length; k++) {
                    int a = costs[k], b = capacity[k];
                    if (a < budget) {
                        arr.add(new int[] {a, b});
                    }
                }
                if (arr.isEmpty()) {
                    return 0;
                }
                arr.sort(Comparator.comparingInt(o -> o[0]));
                TreeSet<int[]> remain = new TreeSet<>((x, y) -> {
                    if (x[0] != y[0]) {
                        return x[0] - y[0];
                    }
                    return x[1] - y[1];
                });
                for (int i = 0; i < arr.size(); i++) {
                    remain.add(new int[] {arr.get(i)[1], i});
                }
                // 1. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = arr.size() - 1;
                int ans = remain.last()[0];
                while (i < j) {
                    remain.remove(new int[] {arr.get(i)[1], i});
                    while (i < j && arr.get(i)[0] + arr.get(j)[0] >= budget) {
                        remain.remove(new int[] {arr.get(j)[1], j});
                        j--;
                    }
                    if (!remain.isEmpty()) {
                        // 2. ans 是滚动维护的历史最大值。新候选 arr.get(i)[1] + remain.last()[0] 不能改进时保留原值。
                        ans = Math.max(ans, arr.get(i)[1] + remain.last()[0]);
                    }
                    i++;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 优化前：二分查找
     * 考虑枚举其中一台机器 $i$，那么另一台机器的价格必须严格小于 $budget - costs[i]$。 如果把机器按照价格从小到大排序，那么价格小于 $budget - costs[i]$ 的机器在数组中是连续的，方便处理。我们可以在 $[0,i-1]$ 中二分查找最后一台价格小于 $budget - costs[i]$ 的机器 $j$。在 $[0,i-1]$ 中二分是为了避免选同一台机器。关于二分查找的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 然而，最后一台机器 $j$ 的容量并不是最大的，我们要计算 $[0,j]$ 中的最大容量。 这启发我们维护一个关于机器容量的前缀最大值数组 $preMax$。 具体地，定义 $preMax[j+1]$ 表示 $[0,j]$ 中的最大容量。$preMax[0]=0$ 当作哨兵。
     * 时间复杂度：O(nlog n)，其中 n 是 costs 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/485/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxCapacity(int[] costs, int[] capacity, int budget) {
                int n = costs.length;
                Integer[] idx = new Integer[n];
                for (int i = 0; i < n; i++) {
                    idx[i] = i;
                }
                Arrays.sort(idx, (i, j) -> costs[i] - costs[j]); // 按照价格从小到大排序

                int[] preMax = new int[n + 1];
                int ans = 0;
                for (int k = 0; k < n && costs[idx[k]] < budget; k++) { // 太贵的机器直接忽略
                    int i = idx[k];
                    // 二分找到第一台价格 >= budget-costs[i] 的机器，下标减一，就是最后一台价格 < budget-costs[i] 的机器
                    int j = lowerBound(idx, k, costs, budget - costs[i]);
                    // (j - 1) + 1 == j
                    ans = Math.max(ans, capacity[i] + preMax[j]); // j=0 的情况对应单选一台机器
                    preMax[k + 1] = Math.max(preMax[k], capacity[i]);
                }
                return ans;
            }

            // 原理见 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(Integer[] idx, int right, int[] costs, int target) {
                int left = -1;
                while (left + 1 < right) {
                    int mid = left + (right - left) / 2;
                    if (costs[idx[mid]] >= target) {
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right;
            }
        }
    }


    /**
     * 解法 3 · 前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3801_3900/s3814_maximum_capacity_within_budget/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxCapacity(int[] costs, int[] capacity, int budget) {
                int[] mxCap = new int[budget];
                int maxCap = 0;
                for (int i = 0; i < costs.length; i++) {
                    // 1. 样例 1 中，观察本行执行后 cost 的变化（节选）  4 → 8 → 5 → 3。
                    int cost = costs[i];
                    int cap = capacity[i];
                    if (cost >= budget) {
                        continue;
                    }
                    // 2. maxCap 是滚动维护的历史最大值。新候选 cap 不能改进时保留原值。
                    maxCap = Math.max(maxCap, cap);
                    if (cost * 2 < budget) {
                        // 3. maxCap 是滚动维护的历史最大值。新候选 mxCap[cost] + cap 不能改进时保留原值。
                        maxCap = Math.max(maxCap, mxCap[cost] + cap);
                    }
                    if (cap > mxCap[cost]) {
                        mxCap[cost] = cap;
                    }
                }
                int[] preSum = new int[budget];
                for (int i = 1; i < budget; i++) {
                    int rem = Math.min(budget - i - 1, i - 1);
                    // 4. maxCap 是滚动维护的历史最大值。新候选 mxCap[i] + preSum[rem] 不能改进时保留原值。
                    maxCap = Math.max(maxCap, mxCap[i] + preSum[rem]);
                    preSum[i] = Math.max(preSum[i - 1], mxCap[i]);
                }
                return maxCap;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3814, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3814,\"name\":\"maxCapacity\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,8,5,3],[1,5,2,7],8],\"expected\":8},{\"inputs\":[[3,5,7,4],[2,4,3,6],7],\"expected\":6},{\"inputs\":[[2,2,2],[3,5,4],5],\"expected\":9}]}";
}
