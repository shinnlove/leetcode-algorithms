package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 2054 · 两个最好的不重叠活动 / Two Best Non-Overlapping Events · Medium
 * 配套笔记  ../LT_2054_动态规划_两个最好的不重叠活动.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3,2],[4,5,2],[2,4,3]]] → 4
 * 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
 * 11_动态规划 / 08_区间选择与分段 · 全局 #728
 * https://leetcode.cn/problems/two-best-non-overlapping-events/
 * 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2054.Two%20Best%20Non-Overlapping%20Events/README.md
 */
public class LT2054TwoBestNonOverlappingEvents {
    public int maxTwoEvents(int[][] events) {
        return new Method1.Solution().maxTwoEvents(events);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 至多选两个不相交活动，价值最大。 $n ≤ 10^5$，枚举对会平方。按开始时间排序后，某个活动之后能接的活动构成后缀，其最大价值可预处理。 $f[i]$ 为从 $i$ 起选一个活动的最大价值。枚举第一个活动，二分第一个开始时间大于其结束时间的下标，加上 $f[idx]$（也可只选一个）。 排序加二分， $O(n log n)$。 我们可以讲活动按照开始排序，然后预处理出以每个活动为作为开始的最大价值，即 $f[i]$ 表示从第 $i$ 个活动开始，到最后一个活动结束，选择其中一个活动的最大价值。 然后我们枚举每个活动，对于每个活动，我们使用二分查找找到第一个开始时间大于当前活动结束时间的活动，下标记为 $idx$，那么以当前活动为开始的最大价值就是 $f[idx]$，加上当前活动的价值，即为以当前活动为第一个活动，最终能获得的最大价值。求最大值即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为活动的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2054.Two%20Best%20Non-Overlapping%20Events/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxTwoEvents(int[][] events) {
                // 至多选两个不相交活动，价值最大。 n \le 10^5，枚举对会平方。按开始时间排序后，某个活动之后能接的活动构成后缀，其最大价值可预处理。 f[i] 为从 i 起选一个活动的最大价值。枚举第一个活动，二分第一个开始时间大于其结束时间的下标，加上 f[idx]（也可只选一个）。 排序加二分， O(n \log n)。
                Arrays.sort(events, (a, b) -> a[0] - b[0]);
                int n = events.length;
                int[] f = new int[n + 1];
                for (int i = n - 1; i >= 0; --i) {
                    // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.max(f[i + 1], events[i][2]);
                }
                int ans = 0;
                for (int[] e : events) {
                    int v = e[2];
                    int left = 0, right = n;
                    while (left < right) {
                        // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 2 → 1 → 2。
                        int mid = (left + right) >> 1;
                        if (events[mid][0] > e[1]) {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    if (left < n) {
                        v += f[left];
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, v);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2054.%20Two%20Best%20Non-Overlapping%20Events
     */
    public static class Method2 {
        public static class Solution {
          public int maxTwoEvents(int[][] events) {
            record Event(int time, int value, int isStart) {}
            int ans = 0;
            int maxValue = 0;
            Event[] evts = new Event[events.length * 2];

            for (int i = 0; i < events.length; ++i) {
              final int start = events[i][0];
              final int end = events[i][1];
              final int value = events[i][2];
              evts[i * 2] = new Event(start, value, 1);
              evts[i * 2 + 1] = new Event(end + 1, value, 0);
            }

            // 1. 直接重排 evts 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(evts, Comparator.comparingInt(Event::time).thenComparingInt(Event::isStart));

            for (Event evt : evts)
              if (evt.isStart == 1)
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, evt.value + maxValue);
              else
                // 3. maxValue 是滚动维护的历史最大值。新候选 evt.value 不能改进时保留原值。
                maxValue = Math.max(maxValue, evt.value);

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、排序
     * 设参加的第二个活动的开始时间为 $startTime$，那么第一个活动选哪个最好？ 在结束时间小于 $startTime$ 的活动中，选择价值最大的活动。 为了方便查找，先把 $events$ 按照结束时间从小到大排序。 排序后，对比如下两个活动： - 活动一：结束于 $3$ 时刻，价值 $999$。 - 活动二：结束于 $6$ 时刻，价值 $9$。 活动二的结束时间又晚，价值又小，全方面不如活动一，是垃圾数据，直接忽略。 换句话说，在遍历 $events$ 的过程中（注意 $events$ 已按照结束时间排序），只在遇到更大价值的活动时，才记录该活动。把这些活动记录到一个栈（列表）中，那么从栈底到栈顶，结束时间是递增的，价值也是递增的，非常适合二分查找。关于二分查找的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 枚举第二个活动，在单调栈中二分查找结束时间严格小于 $startTime$ 的最后一个活动，即为价值最大的第一个活动。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/64/b/2054.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxTwoEvents(int[][] events) {
                // 按照结束时间排序
                Arrays.sort(events, (a, b) -> a[1] - b[1]);

                // 从栈底到栈顶，结束时间递增，价值递增
                ArrayList<int[]> st = new ArrayList<>(); // (结束时间, 价值)
                st.add(new int[]{0, 0}); // 栈底哨兵

                int ans = 0;
                for (int[] e : events) {
                    int i = search(st, e[0]);
                    int value = e[2];
                    // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, st.get(i)[1] + value);
                    // 遇到比栈顶更大的价值，入栈
                    if (value > st.getLast()[1]) {
                        st.add(new int[]{e[1], value});
                    }
                }
                return ans;
            }

            // 返回最后一个满足 st[i][0] < target 的 i
            private int search(List<int[]> st, int target) {
                int left = -1, right = st.size();
                while (left + 1 < right) { // 开区间二分
                    int mid = left + (right - left) / 2;
                    if (st.get(mid)[0] < target) {
                        // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  0 → 0 → 1。
                        left = mid;
                    } else {
                        right = mid;
                    }
                }
                return left;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2054, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2054,\"name\":\"maxTwoEvents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3,2],[4,5,2],[2,4,3]]],\"expected\":4},{\"inputs\":[[[1,3,2],[4,5,2],[1,5,5]]],\"expected\":5},{\"inputs\":[[[1,5,3],[1,5,1],[6,6,5]]],\"expected\":8}]}";
}
