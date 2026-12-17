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
 * 配套笔记  ../LT_0826_贪心_安排工作以达到最大收益.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,6,8,10],[10,20,30,40,50],[4,5,6,7]] → 100
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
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
                // 1. 先把 worker 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(worker);
                int n = profit.length;
                int[][] jobs = new int[n][0];
                for (int i = 0; i < n; ++i) {
                    jobs[i] = new int[] {difficulty[i], profit[i]};
                }
                Arrays.sort(jobs, (a, b) -> a[0] - b[0]);
                int ans = 0, mx = 0, i = 0;
                for (int w : worker) {
                    while (i < n && jobs[i][0] <= w) {
                        // 2. mx 是滚动维护的历史最大值。新候选 jobs[i++][1] 不能改进时保留原值。
                        mx = Math.max(mx, jobs[i++][1]);
                    }
                    // 3. 本轮对 ans 的贡献是 mx。手推时保留累加前后的两个值，检查是否多算了一次。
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
                    // 1. 写入 f[d] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[d] = Math.max(f[d], profit[i]);
                }
                for (int i = 1; i <= m; ++i) {
                    // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.max(f[i], f[i - 1]);
                }
                int ans = 0;
                for (int w : worker) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  20 → 40 → 70 → 100。
                    ans += f[Math.min(w, m)];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、排序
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
            // 1. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int right = jobs.size() - 1;
            int maxProfit = 0;
            // it's important to use <= here so we don't miss a possible element
            while (left <= right) {
                // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 0 → 1 → 2。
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
