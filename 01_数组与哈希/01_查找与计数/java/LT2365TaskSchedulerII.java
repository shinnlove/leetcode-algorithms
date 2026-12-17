package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 2365 · 任务调度器 II / Task Scheduler II · Medium
 * 配套笔记  ../LT_2365_数组与哈希_任务调度器_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,2,3,1],3] → 9
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #932
 * https://leetcode.cn/problems/task-scheduler-ii/
 * 哈希表 + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2365.Task%20Scheduler%20II/README.md
 */
public class LT2365TaskSchedulerII {
    public long taskSchedulerII(int[] tasks, int space) {
        return new Method1.Solution().taskSchedulerII(tasks, space);
    }

    /**
     * 解法 1 · 哈希表 + 模拟
     * 相同任务之间至少间隔 $space$ 天，任务必须按给定顺序完成。 $n ≤ 10^5$，不能真的插入空闲日模拟日历。 哈希表记下每种任务下一次允许执行的日期。当前日加一后与该日期取最大，再把下次允许日写成 $ans+space+1$。 我们可以用哈希表 $day$ 记录每个任务下一次可以被执行的时间，初始时 $day$ 中的所有值都为 $0$，用变量 $ans$ 记录当前时间。 遍历数组 $tasks$，对于每个任务 $task$，当前时间 $ans$ 加一，表示从上一次执行任务到现在已经过去了一天，如果此时 $day[task] \gt ans$，说明任务 $task$ 需要在第 $day[task]$ 天才能被执行，因此我们更新当前时间 $ans = max(ans, day[task])$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 tasks 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2365.Task%20Scheduler%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long taskSchedulerII(int[] tasks, int space) {
                // 相同任务之间至少间隔 space 天，任务必须按给定顺序完成。 n \le 10^5，不能真的插入空闲日模拟日历。 哈希表记下每种任务下一次允许执行的日期。当前日加一后与该日期取最大，再把下次允许日写成 ans+space+1。
                Map<Integer, Long> day = new HashMap<>();
                long ans = 0;
                for (int task : tasks) {
                    ++ans;
                    // ans 是滚动维护的历史最大值。新候选 day.getOrDefault(task, 0L) 不能改进时保留原值。
                    ans = Math.max(ans, day.getOrDefault(task, 0L));
                    day.put(task, ans + space + 1);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2365, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2365,\"name\":\"taskSchedulerII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,2,3,1],3],\"expected\":9},{\"inputs\":[[5,8,8,5],2],\"expected\":6}]}";
}
