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
 * LeetCode 3440 · 重新安排会议得到最多空余时间 II / Reschedule Meetings for Maximum Free Time II · Medium
 * 配套笔记  ../LT_3440_贪心_重新安排会议得到最多空余时间_II.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[1,3],[2,5]] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1333
 * https://leetcode.cn/problems/reschedule-meetings-for-maximum-free-time-ii/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3440.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20II/README.md
 */
public class LT3440RescheduleMeetingsForMaximumFreeTimeIi {
    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        return new Method1.Solution().maxFreeTime(eventTime, startTime, endTime);
    }

    /**
     * 解法 1 · 贪心
     * 与 I 不同，这里只能移动一个会议，且必须放进某段已有空闲（不能与其它会议重叠）。 $n≤ 10^5$，需线性处理。 若会议 $i$ 只在原地左右平移，空闲为 $r_i-l_i-w_i$。若它能整段搬进左侧或右侧的某段空闲，则原来占据的 $[l_i,r_i]$ 整段空出。 预处理 $pre[i]$、 $suf[i]$ 为左右两侧的最大空闲。枚举被搬走的会议 $i$，能搬则答案取 $r_i-l_i$，否则取 $r_i-l_i-w_i$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为会议的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3440.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
                int n = startTime.length;
                int[] pre = new int[n];
                int[] suf = new int[n];

                pre[0] = startTime[0];
                suf[n - 1] = eventTime - endTime[n - 1];

                for (int i = 1; i < n; i++) {
                    pre[i] = Math.max(pre[i - 1], startTime[i] - endTime[i - 1]);
                }

                for (int i = n - 2; i >= 0; i--) {
                    suf[i] = Math.max(suf[i + 1], startTime[i + 1] - endTime[i]);
                }

                int ans = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 2。
                    int l = (i == 0) ? 0 : endTime[i - 1];
                    int r = (i == n - 1) ? eventTime : startTime[i + 1];
                    int w = endTime[i] - startTime[i];
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, r - l - w);

                    if (i > 0 && pre[i - 1] >= w) {
                        ans = Math.max(ans, r - l);
                    } else if (i + 1 < n && suf[i + 1] >= w) {
                        ans = Math.max(ans, r - l);
                    }
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3440, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3440,\"name\":\"maxFreeTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[1,3],[2,5]],\"expected\":2},{\"inputs\":[10,[0,7,9],[1,8,10]],\"expected\":7},{\"inputs\":[10,[0,3,7,9],[1,4,8,10]],\"expected\":6},{\"inputs\":[5,[0,1,2,3,4],[1,2,3,4,5]],\"expected\":0}]}";
}
