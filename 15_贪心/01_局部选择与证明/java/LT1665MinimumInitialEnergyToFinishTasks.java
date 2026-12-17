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
 * LeetCode 1665 · 完成所有任务的最少初始能量 / Minimum Initial Energy to Finish Tasks · Hard
 * 15_贪心 / 01_局部选择与证明 · 全局 #1407
 * https://leetcode.cn/problems/minimum-initial-energy-to-finish-tasks/
 * 贪心 + 自定义排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1665.Minimum%20Initial%20Energy%20to%20Finish%20Tasks/README.md
 */
public class LT1665MinimumInitialEnergyToFinishTasks {
    public int minimumEffort(int[][] tasks) {
        return new Method1.Solution().minimumEffort(tasks);
    }

    /**
     * 解法 1 · 贪心 + 自定义排序
     * 每项任务有实际消耗 $a_i$ 与门槛 $m_i$，顺序可任选，求最小初始能量。 $n$ 达 $10^5$，应确定最优次序再一次扫描。 完成最后一项时， $E-\sum_{i<n}a_i ≥ m_n$，整理后发现应让最后一项的 $m-a$ 尽量小，即按 $a-m$ 升序排列。 排序后若当前能量不足门槛则补齐，再减去 $a$，累计补齐量即答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为任务数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1665.Minimum%20Initial%20Energy%20to%20Finish%20Tasks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumEffort(int[][] tasks) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(tasks, (a, b) -> a[0] - b[0] - (a[1] - b[1]));
                int ans = 0, cur = 0;
                for (var task : tasks) {
                    int a = task[0], m = task[1];
                    if (cur < m) {
                        ans += m - cur;
                        cur = m;
                    }
                    cur -= a;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1665, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1665,\"name\":\"minimumEffort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,4],[4,8]]],\"expected\":8},{\"inputs\":[[[1,3],[2,4],[10,11],[10,12],[8,9]]],\"expected\":32},{\"inputs\":[[[1,7],[2,8],[3,9],[4,10],[5,11],[6,12]]],\"expected\":27}]}";
}
