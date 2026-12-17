package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1723 · 完成所有工作的最短时间 / Find Minimum Time to Finish All Jobs · Hard
 * 配套笔记  ../LT_1723_回溯_完成所有工作的最短时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,3],3] → 3
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #935
 * https://leetcode.cn/problems/find-minimum-time-to-finish-all-jobs/
 * DFS + 剪枝
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1723.Find%20Minimum%20Time%20to%20Finish%20All%20Jobs/README.md
 */
public class LT1723FindMinimumTimeToFinishAllJobs {
    public int minimumTimeRequired(int[] jobs, int k) {
        return new Method1.Solution().minimumTimeRequired(jobs, k);
    }

    /**
     * 解法 1 · DFS + 剪枝
     * 长任务优先安排。递归把当前任务尝试分配给每名工人，用当前最好上限剪枝；工人负载相同的对称状态、空工人重复分配没有必要反复搜索。 本题与 2305. 公平分发饼干 基本一致，不同的地方仅在于 $k$ 值的大小。 剪枝优化：优化分配花费时间较大的工作，因此可以先对 $jobs$ 按照降序排列。
     * n个任务k名工人，最坏O(k^n+n log n)时间；任务排序栈O(log n)，递归和工人负载O(n+k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1723.Find%20Minimum%20Time%20to%20Finish%20All%20Jobs/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] cnt;
            private int ans;
            private int[] jobs;
            private int k;

            public int minimumTimeRequired(int[] jobs, int k) {
                // 长任务优先安排。递归把当前任务尝试分配给每名工人，用当前最好上限剪枝；工人负载相同的对称状态、空工人重复分配没有必要反复搜索。
                this.k = k;
                // 1. 直接重排 jobs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(jobs);
                for (int i = 0, j = jobs.length - 1; i < j; ++i, --j) {
                    int t = jobs[i];
                    jobs[i] = jobs[j];
                    jobs[j] = t;
                }
                this.jobs = jobs;
                cnt = new int[k];
                ans = 0x3f3f3f3f;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i == jobs.length) {
                    int mx = 0;
                    for (int v : cnt) {
                        // 2. mx 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                        mx = Math.max(mx, v);
                    }
                    // 3. ans 是滚动维护的历史最小值。新候选 mx 不能改进时保留原值。
                    ans = Math.min(ans, mx);
                    return;
                }
                for (int j = 0; j < k; ++j) {
                    if (cnt[j] + jobs[i] >= ans) {
                        continue;
                    }
                    cnt[j] += jobs[i];
                    dfs(i + 1);
                    cnt[j] -= jobs[i];
                    if (cnt[j] == 0) {
                        break;
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1723_find_minimum_time_to_finish_all_jobs/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            // 1. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int min = Integer.MAX_VALUE;

            public int minimumTimeRequired(int[] jobs, int k) {
                backtraking(jobs, jobs.length - 1, new int[k]);
                return min;
            }

            private void backtraking(int[] jobs, int j, int[] sum) {
                // 2. 样例 1 中，观察本行执行后 max 的变化（节选）  0 → 3 → 5 → 8。
                int max = getMax(sum);
                if (max >= min) {
                    return;
                }
                if (j < 0) {
                    min = max;
                    return;
                }
                for (int i = 0; i < sum.length; i++) {
                    if (i > 0 && sum[i] == sum[i - 1]) {
                        continue;
                    }
                    sum[i] += jobs[j];
                    backtraking(jobs, j - 1, sum);
                    sum[i] -= jobs[j];
                }
            }

            private int getMax(int[] sum) {
                // 3. 给 max 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int max = Integer.MIN_VALUE;
                for (int j : sum) {
                    // 4. max 是滚动维护的历史最大值。新候选 j 不能改进时保留原值。
                    max = Math.max(max, j);
                }
                return max;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1723, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1723,\"name\":\"minimumTimeRequired\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,3],3],\"expected\":3},{\"inputs\":[[1,2,4,7,8],2],\"expected\":11}]}";
}
