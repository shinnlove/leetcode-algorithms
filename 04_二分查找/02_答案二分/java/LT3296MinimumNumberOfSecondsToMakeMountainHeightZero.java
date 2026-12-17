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
 * LeetCode 3296 · 移山所需的最少秒数 / Minimum Number of Seconds to Make Mountain Height Zero · Medium
 * 配套笔记  ../LT_3296_二分查找_移山所需的最少秒数.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[2,1,1]] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1162
 * https://leetcode.cn/problems/minimum-number-of-seconds-to-make-mountain-height-zero/
 * 二分查找、最小堆模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3296.Minimum%20Number%20of%20Seconds%20to%20Make%20Mountain%20Height%20Zero/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
 */
public class LT3296MinimumNumberOfSecondsToMakeMountainHeightZero {
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        return new Method1.Solution().minNumberOfSeconds(mountainHeight, workerTimes);
    }

    public long minNumberOfSecondsV2(int mountainHeight, int[] workerTimes) {
        return new Method2.Solution().minNumberOfSeconds(mountainHeight, workerTimes);
    }

    /**
     * 解法 1 · 二分查找
     * 工人 $i$ 降低 $h$ 层耗时 $wt_i· h(h+1)/2$，可并行，求使总降低量达到 $H$ 的最短时间。 $H≤ 10^5$、工人 $10^4$，枚举时间不可行。时间越大完成量越大，可二分。 $check(t)$ 对每个工人解不等式得到其在 $t$ 内最多降低的层数并求和。二分上界取足够大的常数（如 $10^{16}$），`bisect_left` 找最小可行 $t$。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 为工人的数量，而 M 为二分查找的右边界，本题中 M = 10^{16}。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3296.Minimum%20Number%20of%20Seconds%20to%20Make%20Mountain%20Height%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int mountainHeight;
            private int[] workerTimes;

            public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
                this.mountainHeight = mountainHeight;
                this.workerTimes = workerTimes;
                long l = 1, r = (long) 1e16;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (l + r) >> 1;
                    if (check(mid)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }

            private boolean check(long t) {
                long h = 0;
                for (int wt : workerTimes) {
                    // 4. 样例 1 中，观察本行执行后 h 的变化（节选）  70710677 → 170710676 → 270710675 → 49999999。
                    h += (long) (Math.sqrt(t * 2.0 / wt + 0.25) - 0.5);
                }
                return h >= mountainHeight;
            }
        }
    }

    /**
     * 解法 2 · 最小堆模拟
     * 循环 $mountainHeight$ 次，每次选一个「工作后总用时」最短的工人，把山的高度降低 $1$。 注意工人们是同时工作的，这个算法不是贪心，是按照事件发生顺序的模拟。
     * 时间复杂度：O(mountainHeightlog n)，其中 n 是 workerTimes 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
                PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
                for (int t : workerTimes) {
                    pq.offer(new long[]{t, t, t});
                }

                long ans = 0;
                while (mountainHeight-- > 0) {
                    // 工作后总用时，当前工作（山高度降低 1）用时，workerTimes[i]
                    long[] top = pq.poll();
                    // 样例 1 中，观察本行执行后 total 的变化（节选）  1 → 1 → 2 → 3。
                    long total = top[0], cur = top[1], base = top[2];
                    ans = total; // 最后一个出堆的 total 即为答案
                    pq.offer(new long[]{total + cur + base, cur + base, base});
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 二分答案
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
                int maxT = 0;
                for (int t : workerTimes) {
                    // 1. maxT 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                    maxT = Math.max(maxT, t);
                }
                int h = (mountainHeight - 1) / workerTimes.length + 1;
                long left = 0;
                long right = (long) maxT * h * (h + 1) / 2;
                while (left + 1 < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (left + right) / 2;
                    if (check(mid, mountainHeight, workerTimes)) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right;
            }

            private boolean check(long m, int leftH, int[] workerTimes) {
                for (int t : workerTimes) {
                    // 4. 样例 1 中，观察本行执行后 leftH 的变化（节选）  3 → 1 → -1 → 4。
                    leftH -= ((int) Math.sqrt(m / t * 8 + 1) - 1) / 2;
                    if (leftH <= 0) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3296, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3296,\"name\":\"minNumberOfSeconds\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[2,1,1]],\"expected\":3},{\"inputs\":[10,[3,2,2,4]],\"expected\":12},{\"inputs\":[5,[1]],\"expected\":15}]}";
}
