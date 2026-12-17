package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 2141 · 同时运行 N 台电脑的最长时间 / Maximum Running Time of N Computers · Hard
 * 配套笔记  ../LT_2141_二分查找_同时运行_N_台电脑的最长时间.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[3,3,3]] → 4
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1053
 * https://leetcode.cn/problems/maximum-running-time-of-n-computers/
 * 二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2141.Maximum%20Running%20Time%20of%20N%20Computers/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2141.%20Maximum%20Running%20Time%20of%20N%20Computers
 */
public class LT2141MaximumRunningTimeOfNComputers {
    public long maxRunTime(int n, int[] batteries) {
        return new Method1.Solution().maxRunTime(n, batteries);
    }

    public long maxRunTimeV2(int n, int[] batteries) {
        return new Method2.Solution().maxRunTime(n, batteries);
    }

    /**
     * 解法 1 · 二分查找
     * 若能同时运行 $t$ 分钟，则也能运行更短时间，具有单调性。 $t$ 的上界为电量总和，枚举 $t$ 不可行。 一块电池对时长 $t$ 的有效贡献至多为 $t$（同一时刻只能供一台），因此当且仅当 $\sum_i min(b_i,t)≥ n· t$ 时可行。在 $[0,\sum b_i]$ 上二分 $t$。 每次用线性扫描验证中间值，取最大可行 $t$。 我们注意到，如果我们可以让 $n$ 台电脑同时运行 $t$ 分钟，那么我们也可以让 $n$ 台电脑同时运行 $t' ≤ t$ 分钟，这存在着单调性。因此，我们可以使用二分查找的方法找到最大的 $t$。 我们定义二分查找的左边界 $l=0$，右边界 $r=\sum_{i=0}^{n-1} batteries[i]$。每次二分查找的过程中，我们使用一个变量 $mid$ 表示当前的中间值，即 $mid = (l + r + 1) >> 1$。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 M 为所有电池的电量之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2141.Maximum%20Running%20Time%20of%20N%20Computers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxRunTime(int n, int[] batteries) {
                // 若能同时运行 t 分钟，则也能运行更短时间，具有单调性。 t 的上界为电量总和，枚举 t 不可行。 一块电池对时长 t 的有效贡献至多为 t（同一时刻只能供一台），因此当且仅当 \sum_i \min(b_i,t)\ge n\cdot t 时可行。在 [0,\sum b_i] 上二分 t。 每次用线性扫描验证中间值，取最大可行 t。
                long l = 0, r = 0;
                for (int x : batteries) {
                    // 1. 样例 1 中，观察本行执行后 r 的变化（节选）  3 → 6 → 9。
                    r += x;
                }
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (l + r + 1) >> 1;
                    long s = 0;
                    for (int x : batteries) {
                        s += Math.min(mid, x);
                    }
                    if (s >= n * mid) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2141.%20Maximum%20Running%20Time%20of%20N%20Computers
     */
    public static class Method2 {
        public static class Solution {
          public long maxRunTime(int n, int[] batteries) {
            long sum = Arrays.stream(batteries).asLongStream().sum();

            // 先使 batteries 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(batteries);

            // The maximum battery is greater than the average, so it can last forever.
            // Reduce the problem from size n to size n - 1.
            int i = batteries.length - 1;
            while (batteries[i] > sum / n) {
              sum -= batteries[i--];
              --n;
            }

            // If the maximum battery <= average running time, it won't be waste, and so
            // do smaller batteries.
            return sum / n;
          }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2141_maximum_running_time_of_n_computers/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private boolean isPossibeToRun(int n, int[] batteries, long avgTime) {
                long duration = 0;
                for (long ele : batteries) {
                    duration += Math.min(ele, avgTime);
                }
                return avgTime * n <= duration;
            }

            public long maxRunTime(int n, int[] batteries) {
                long startTime = 0;
                long sum = 0;
                long ans = 0;
                for (long ele : batteries) {
                    // 1. 本轮对 sum 的贡献是 ele。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += ele;
                }
                long endTime = sum;
                while (startTime <= endTime) {
                    // 2. 样例 1 中，观察本行执行后 avgTime 的变化（节选）  4 → 7 → 5。
                    long avgTime = (startTime + endTime) / 2;
                    if (isPossibeToRun(n, batteries, avgTime)) {
                        ans = avgTime;
                        startTime = avgTime + 1;
                    } else {
                        endTime = avgTime - 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2141, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2141,\"name\":\"maxRunTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[3,3,3]],\"expected\":4},{\"inputs\":[2,[1,1,1,1]],\"expected\":2}]}";
}
