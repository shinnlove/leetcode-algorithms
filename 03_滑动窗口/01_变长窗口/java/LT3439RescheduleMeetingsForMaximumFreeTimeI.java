package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 3439 · 重新安排会议得到最多空余时间 I / Reschedule Meetings for Maximum Free Time I · Medium
 * 配套笔记  ../LT_3439_滑动窗口_重新安排会议得到最多空余时间_I.md
 * 手算样例 1（参数列表 → 参考结果）  [5,1,[1,3],[2,5]] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #773
 * https://leetcode.cn/problems/reschedule-meetings-for-maximum-free-time-i/
 * 滑动窗口、滑动窗口（空间优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3439.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20I/README.md
 */
public class LT3439RescheduleMeetingsForMaximumFreeTimeI {
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        return new Method1.Solution().maxFreeTime(eventTime, k, startTime, endTime);
    }

    public int maxFreeTimeV2(int eventTime, int k, int[] startTime, int[] endTime) {
        return new Method2.Solution().maxFreeTime(eventTime, k, startTime, endTime);
    }

    /**
     * 解法 1 · 滑动窗口
     * 会议已按时间排好且互不重叠。重排至多 $k$ 个会议，等价于把它们挤到一边，从而合并两侧的空闲段。 $n≤ 10^5$，不能枚举被移动的子集。相邻空闲段有 $n+1$ 个，移动 $k$ 个会议最多把连续 $k+1$ 段空闲拼在一起。 先算出各空闲长度放入 $nums$，再对长度为 $k+1$ 的窗口求和取最大。窗口和即一次合法重排能得到的最长空闲。 题目相当于把相邻的空闲时间段合并成一个更长的空闲时间段。一共有 $n + 1$ 个空闲时间段，分别是： - 第一个空闲时间段是从活动开始到第一个会议开始的时间段； - 中间的 $n - 1$ 个空闲时间段是相邻两个会议之间的时间段； - 最后一个空闲时间段是最后一个会议结束到活动结束的时间段。 题目最多可以重新安排 $k$ 个会议，等价于最多可以合并 $k + 1$ 个空闲时间段。我们需要找到这 $k + 1$ 个空闲时间段的最大长度。 我们可以将这些空闲时间段的长度存储在一个数组中 $nums$ 中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是会议的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3439.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
                // 会议已按时间排好且互不重叠。重排至多 k 个会议，等价于把它们挤到一边，从而合并两侧的空闲段。 n\le 10^5，不能枚举被移动的子集。相邻空闲段有 n+1 个，移动 k 个会议最多把连续 k+1 段空闲拼在一起。 先算出各空闲长度放入 nums，再对长度为 k+1 的窗口求和取最大。窗口和即一次合法重排能得到的最长空闲。
                int n = endTime.length;
                int[] nums = new int[n + 1];
                nums[0] = startTime[0];
                for (int i = 1; i < n; ++i) {
                    nums[i] = startTime[i] - endTime[i - 1];
                }
                nums[n] = eventTime - endTime[n - 1];
                int ans = 0, s = 0;
                for (int i = 0; i <= n; ++i) {
                    // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[i];
                    if (i >= k) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, s);
                        s -= nums[i - k];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口（空间优化）
     * 方法一已经在线性时间内得到正确窗口和，但额外数组保存了全部空闲长度。 第 $i$ 段空闲由端点公式直接算出，不必预先存下。 用 $f(i)$ 在滑动窗口中即时取值，空间降为 $O(1)$，时间和结论与方法一相同。 在方法一中，我们使用了一个数组来存储空闲时间段的长度。实际上，我们不需要存储整个数组，可以用一个函数 $f(i)$ 来表示第 $i$ 个空闲时间段的长度。这样可以节省空间。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是会议的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3439.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20I/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
                // 方法一已经在线性时间内得到正确窗口和，但额外数组保存了全部空闲长度。 第 i 段空闲由端点公式直接算出，不必预先存下。 用 f(i) 在滑动窗口中即时取值，空间降为 O(1)，时间和结论与方法一相同。
                int n = endTime.length;
                IntUnaryOperator f = i -> {
                    if (i == 0) {
                        return startTime[0];
                    }
                    if (i == n) {
                        return eventTime - endTime[n - 1];
                    }
                    return startTime[i] - endTime[i - 1];
                };
                int ans = 0, s = 0;
                for (int i = 0; i <= n; i++) {
                    // 1. 本轮对 s 的贡献是 f.applyAsInt(i)。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += f.applyAsInt(i);
                    if (i >= k) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, s);
                        s -= f.applyAsInt(i - k);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3439, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3439,\"name\":\"maxFreeTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,1,[1,3],[2,5]],\"expected\":2},{\"inputs\":[10,1,[0,2,9],[1,4,10]],\"expected\":6},{\"inputs\":[5,2,[0,1,2,3,4],[1,2,3,4,5]],\"expected\":0}]}";
}
