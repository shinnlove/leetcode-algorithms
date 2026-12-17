package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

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
 * LeetCode 826 · 安排工作以达到最大收益 / Most Profit Assigning Work · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #699
 * https://leetcode.cn/problems/most-profit-assigning-work/
 * 排序 + 双指针、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
 */
public class LT0826MostProfitAssigningWork {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        return new Method1.Solution().maxProfitAssignment(difficulty, profit, worker);
    }

    public int maxProfitAssignmentV2(int[] difficulty, int[] profit, int[] worker) {
        return new Method2.Solution().maxProfitAssignment(difficulty, profit, worker);
    }

    /**
     * 解法 1 · 排序 + 双指针
     * 每个工人只能做难度不超过其能力的工作，并取其中利润最大者。 $n,m≤ 10^4$，对每个工人扫描全部工作偏慢。 将工人与工作分别按能力、难度排序后双指针推进：能力单调不减，可维护当前可达的最大利润。每个工人 $O(1)$ 取该最大值。 我们可以将工作按照能力升序排列，然后将工作按照难度升序排列。 然后我们遍历工人，对于每个工人，我们找出他能完成的工作中收益最大的那个，然后将这个收益加到答案中。
     * 时间复杂度 O(n log n + m log m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 profit 和 worker 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
                // 每个工人只能做难度不超过其能力的工作，并取其中利润最大者。 n,m\le 10^4，对每个工人扫描全部工作偏慢。 将工人与工作分别按能力、难度排序后双指针推进：能力单调不减，可维护当前可达的最大利润。每个工人 O(1) 取该最大值。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(worker);
                int n = profit.length;
                int[][] jobs = new int[n][0];
                for (int i = 0; i < n; ++i) {
                    jobs[i] = new int[] {difficulty[i], profit[i]};
                }
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                Arrays.sort(jobs, (a, b) -> a[0] - b[0]);
                int ans = 0, mx = 0, i = 0;
                for (int w : worker) {
                    while (i < n && jobs[i][0] <= w) {
                        mx = Math.max(mx, jobs[i++][1]);
                    }
                    ans += mx;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 双指针需要排序。难度上限为 $10^5$，也可用数组 $f[d]$ 记录难度恰为 $d$ 的最大利润，再前缀取最大值，得到「能力不超过 $i$ 时的最佳利润」。 每个工人直接查表，省去对工人排序，适合难度范围不大的情形。 我们不妨记 $m = max(difficulty)$，定义一个长度为 $m + 1$ 的数组 $f$，其中 $f[i]$ 表示难度小于等于 $i$ 的工作中收益的最大值，初始时 $f[i] = 0$。 然后我们遍历工作，对于每个工作 $(d, p)$，我们更新 $f[d] = max(f[d], p)$。 接下来，我们从 $1$ 到 $m$ 遍历，对于每个 $i$，我们更新 $f[i] = max(f[i], f[i - 1])$。 最后，我们遍历工人，对于每个工人 $w$，我们将 $f[min(w, m)]$ 加到答案中。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 profit 的长度，而 M 是数组 difficulty 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
                // 双指针需要排序。难度上限为 10^5，也可用数组 f[d] 记录难度恰为 d 的最大利润，再前缀取最大值，得到「能力不超过 i 时的最佳利润」。 每个工人直接查表，省去对工人排序，适合难度范围不大的情形。
                int m = Arrays.stream(difficulty).max().getAsInt();
                int[] f = new int[m + 1];
                int n = profit.length;
                for (int i = 0; i < n; ++i) {
                    int d = difficulty[i];
                    f[d] = Math.max(f[d], profit[i]);
                }
                for (int i = 1; i <= m; ++i) {
                    f[i] = Math.max(f[i], f[i - 1]);
                }
                int ans = 0;
                for (int w : worker) {
                    ans += f[Math.min(w, m)];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、排序
     * 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_826.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
            List<int[]> jobs = new ArrayList<>();
            for (int i = 0; i < difficulty.length; i++) {
                jobs.add(new int[] {difficulty[i], profit[i]});
            }
            // sort by difficulty level
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Collections.sort(jobs, (a, b) -> a[0] - b[0]);

            // update the profit values: because a later (with more difficult) job must be able to
            // handle a prior job, so we take the more profitable one
            // this makes this jobs list in non-decreasing order in both dimensions
            for (int i = 0; i < jobs.size() - 1; i++) {
                jobs.get(i + 1)[1] = Math.max(jobs.get(i)[1], jobs.get(i + 1)[1]);
            }

            int maxProfit = 0;
            for (int ability : worker) {
                maxProfit += binarySearch(ability, jobs);
            }
            return maxProfit;
        }

        private int binarySearch(int ability, List<int[]> jobs) {
            int left = 0;
            int right = jobs.size() - 1;
            int maxProfit = 0;
            // it's important to use <= here so we don't miss a possible element
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (ability >= jobs.get(mid)[0]) {
                    maxProfit = Math.max(jobs.get(mid)[1], maxProfit);
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return maxProfit;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(826, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":826,\"name\":\"maxProfitAssignment\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,6,8,10],[10,20,30,40,50],[4,5,6,7]],\"expected\":100},{\"inputs\":[[85,47,57],[24,66,99],[40,25,25]],\"expected\":0}]}";
}
