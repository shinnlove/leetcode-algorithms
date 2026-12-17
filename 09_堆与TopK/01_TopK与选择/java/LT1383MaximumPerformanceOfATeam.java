package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 1383 · 最大的团队表现值 / Maximum Performance of a Team · Hard
 * 配套笔记  ../LT_1383_堆与TopK_最大的团队表现值.md
 * 手算样例 1（参数列表 → 参考结果）  [6,[2,10,3,1,5,8],[5,4,3,9,7,2],2] → 60
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1113
 * https://leetcode.cn/problems/maximum-performance-of-a-team/
 * 贪心 + 优先队列（小根堆）、枚举所有候选 (递归)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1383.Maximum%20Performance%20of%20a%20Team/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-performance-of-a-team.md
 */
public class LT1383MaximumPerformanceOfATeam {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        return new Method1.Solution().maxPerformance(n, speed, efficiency, k);
    }

    public int maxPerformanceV2(int n, int[] speed, int[] efficiency, int k) {
        return new Method2.Solution().maxPerformance(n, speed, efficiency, k);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（小根堆）
     * 至多 $k$ 人，表现值为速度和乘以效率最小值。 $n ≤ 10^5$，枚举子集不可行。按效率从高到低加入：当前效率即团队效率下界，只需在已加入的人中保留速度最大的至多 $k$ 个。小根堆在人数达到 $k$ 时弹出最慢者，同时维护速度和，用和乘当前效率更新答案。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1383.Maximum%20Performance%20of%20a%20Team/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
                int[][] t = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    t[i] = new int[] {speed[i], efficiency[i]};
                }
                Arrays.sort(t, (a, b) -> b[1] - a[1]);
                PriorityQueue<Integer> q = new PriorityQueue<>();
                long tot = 0;
                long ans = 0;
                for (var x : t) {
                    int s = x[0], e = x[1];
                    // 1. 本轮对 tot 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。
                    tot += s;
                    ans = Math.max(ans, tot * e);
                    // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,5] → [2,5] → [5,10]。
                    q.offer(s);
                    if (q.size() == k) {
                        tot -= q.poll();
                    }
                }
                return (int) (ans % MOD);
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选 (递归)
     * The simplest approach is to try all possible subsets of engineers with size at most `k`. For each subset, we compute the sum of speeds and multiply by the minimum efficiency in that subset. We track the maximum performance across all valid subsets. This works because performance is defined as (sum of speeds) \* (minimum efficiency), so we need to consider every combination to find the optimal team.
     * 时间: O(2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-performance-of-a-team.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = 1000000007;
            private int[] speed, efficiency;
            private int n;
            private long res;

            public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
                this.n = n;
                this.speed = speed;
                this.efficiency = efficiency;
                this.res = 0;

                dfs(0, k, Integer.MAX_VALUE, 0);
                return (int) (res % MOD);
            }

            private void dfs(int i, int k, int minEff, long speedSum) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = Math.max(res, speedSum * minEff);
                if (i == n || k == 0) return;

                dfs(i + 1, k, minEff, speedSum);
                dfs(i + 1, k - 1, Math.min(minEff, efficiency[i]), speedSum + speed[i]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1383, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1383,\"name\":\"maxPerformance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[2,10,3,1,5,8],[5,4,3,9,7,2],2],\"expected\":60},{\"inputs\":[6,[2,10,3,1,5,8],[5,4,3,9,7,2],3],\"expected\":68},{\"inputs\":[6,[2,10,3,1,5,8],[5,4,3,9,7,2],4],\"expected\":72}]}";
}
