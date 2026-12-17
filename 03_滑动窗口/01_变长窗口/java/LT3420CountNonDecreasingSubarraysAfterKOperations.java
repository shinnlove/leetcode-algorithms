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
 * LeetCode 3420 · 统计 K 次操作以内得到非递减子数组的数目 / Count Non-Decreasing Subarrays After K Operations · Hard
 * 配套笔记  ../LT_3420_滑动窗口_统计_K_次操作以内得到非递减子数组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,3,1,2,4,4],7] → 17
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1837
 * https://leetcode.cn/problems/count-non-decreasing-subarrays-after-k-operations/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3420.Count%20Non-Decreasing%20Subarrays%20After%20K%20Operations/README.md
 */
public class LT3420CountNonDecreasingSubarraysAfterKOperations {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        return new Method1.Solution().countNonDecreasingSubarrays(nums, k);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 一次操作把某个元素加一。要把子数组变成非递减，等价于把每个位置抬到它左侧的前缀最大值，代价为各处抬升量之和。 $n≤ 10^5$，不能对每个子数组重算。 子数组越长，所需代价单调不减。因此对每个右端，存在最远的左端使得代价 $≤ k$。 用单调栈维护「作为前缀最大」的一段段贡献，滑动左端弹出过期段并退回代价。对每个右端累加合法左端个数，即答案。
     * 窗口两端单调，队列节点均摊进出各一次。时间 O(n)，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3420.Count%20Non-Decreasing%20Subarrays%20After%20K%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countNonDecreasingSubarrays(int[] nums, int k) {
                int n = nums.length;
                Deque<Integer> q = new ArrayDeque<>();
                long ans = 0;
                long cost = 0;
                int r = n - 1;
                for (int l = n - 1; l >= 0; --l) {
                    int x = nums[l];
                    while (!q.isEmpty() && nums[q.peekLast()] <= x) {
                        // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  5 → 2 → 3 → 1。
                        int s = q.pollLast();
                        int end = q.isEmpty() ? r + 1 : q.peekLast();
                        cost += (long) (end - s) * (x - nums[s]);
                    }
                    q.offerLast(l);
                    while (cost > k) {
                        cost -= nums[q.peekFirst()] - nums[r];
                        if (q.peekFirst() == r) {
                            q.pollFirst();
                        }
                        --r;
                    }
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans += r - l + 1;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 从左到右滑窗
     * 题目要求把子数组操作成递增的（允许相等），这可以贪心地做，具体操作方法见 3402 题的题解。 由于子数组越长，操作次数越多，有单调性，可以用 滑动窗口【基础算法精讲 03】解决。 我们需要知道窗口内的最大值，即 239. 滑动窗口最大值，原理请看 单调队列【基础算法精讲 27】。 右端点元素 $x$ 进入窗口后，设窗口内的最大值为 $mx$，那么操作次数增加了 $$ mx-x $$ 本题的难点。 例如 $nums=[6,3,1,2,4,1,4]$，现在窗口内的数为 $[6,3,1,2,4,1]$，这些数都变成 $6$。如果 $6$ 离开了窗口，那么 $[3,1,2,4,1]$ 会变成 $[3,3,3,4,4]$，每个数的操作次数都会变少。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long countNonDecreasingSubarrays(int[] nums, int k) {
                int n = nums.length;
                List<Integer>[] g = new ArrayList[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                int[] posR = new int[n];
                Arrays.fill(posR, n);
                Deque<Integer> st = new ArrayDeque<>();
                for (int i = 0; i < n; i++) {
                    int x = nums[i];
                    while (!st.isEmpty() && x >= nums[st.peek()]) {
                        posR[st.pop()] = i;
                    }
                    // 循环结束后，栈顶就是左侧 > x 的最近元素了
                    if (!st.isEmpty()) {
                        g[st.peek()].add(i);
                    }
                    // 1. 样例 1 中，观察本行执行后 st 的变化（节选）  [0] → [1,0] → [2,1,0] → [3,1,0]。
                    st.push(i);
                }

                long ans = 0;
                int cnt = 0;
                int l = 0; // 窗口左端点
                Deque<Integer> q = new ArrayDeque<>(); // 单调队列维护最大值
                for (int r = 0; r < n; r++) { // 窗口右端点
                    int x = nums[r];
                    // x 进入窗口
                    while (!q.isEmpty() && nums[q.peekLast()] <= x) {
                        q.pollLast(); // 维护 q 的单调性
                    }
                    q.addLast(r);

                    // 由于队首到队尾单调递减，所以窗口最大值就是队首
                    cnt += nums[q.peekFirst()] - x;

                    // 操作次数太多，缩小窗口
                    while (cnt > k) {
                        int out = nums[l]; // 离开窗口的元素
                        for (int i : g[l]) {
                            if (i > r) {
                                break;
                            }
                            cnt -= (out - nums[i]) * (Math.min(posR[i], r + 1) - i);
                        }
                        l++;

                        // 队首已经离开窗口了
                        if (!q.isEmpty() && q.peekFirst() < l) {
                            q.pollFirst();
                        }
                    }

                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans += r - l + 1;
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3420, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3420,\"name\":\"countNonDecreasingSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,3,1,2,4,4],7],\"expected\":17},{\"inputs\":[[6,3,1,3,6],4],\"expected\":12}]}";
}
