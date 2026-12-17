package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;
import java.awt.Point;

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
 * LeetCode 962 · 最大宽度坡 / Maximum Width Ramp · Medium
 * 配套笔记  ../LT_0962_栈与队列_最大宽度坡.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,0,8,2,1,5]] → 4
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #649
 * https://leetcode.cn/problems/maximum-width-ramp/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0962.Maximum%20Width%20Ramp/README.md
 */
public class LT0962MaximumWidthRamp {
    public int maxWidthRamp(int[] nums) {
        return new Method1.Solution().maxWidthRamp(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 求最宽的 $i<j$ 且 $nums[i]≤ nums[j]$。枚举所有对为平方级。可作为左端的下标必须构成从左开始的严格递减序列，否则更左且更小的值更优。单调栈记下这些候选，再从右往左用 $j$ 弹出能构成坡的栈顶，宽度取最大。 根据题意，我们可以发现，所有可能的 $nums[i]$ 所构成的子序列一定是单调递减的。为什么呢？我们不妨用反证法证明一下。 假设存在 $i_1<i_2$，并且 $nums[i_1]≤nums[i_2]$，那么实际上 $nums[i_2]$ 一定不可能是一个候选值，因为 $nums[i_1]$ 更靠左，会是一个更优的值。因此 $nums[i]$ 所构成的子序列一定单调递减，并且 $i$ 一定是从 0 开始。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0962.Maximum%20Width%20Ramp/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxWidthRamp(int[] nums) {
                // 求最宽的 i<j 且 nums[i]\le nums[j]。枚举所有对为平方级。可作为左端的下标必须构成从左开始的严格递减序列，否则更左且更小的值更优。单调栈记下这些候选，再从右往左用 j 弹出能构成坡的栈顶，宽度取最大。
                int n = nums.length;
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (stk.isEmpty() || nums[stk.peek()] > nums[i]) {
                        // 1. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1,0]。
                        stk.push(i);
                    }
                }
                int ans = 0;
                for (int i = n - 1; i >= 0; --i) {
                    // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                        ans = Math.max(ans, i - stk.pop());
                    }
                    if (stk.isEmpty()) {
                        break;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0962_maximum_width_ramp/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxWidthRamp(int[] nums) {
                int m = nums.length;
                int[] dp = new int[m];
                int minInd = 0;
                int ramp = 0;
                for (int i = 0; i < m; i++) {
                    // 1. 样例 1 中，观察本行执行后 prInd 的变化（节选）  0 → 0 → 1 → 1。
                    int prInd = minInd;
                    while (prInd > 0 && nums[i] >= nums[dp[prInd]]) {
                        prInd = dp[prInd];
                    }
                    dp[i] = prInd;
                    if (nums[i] >= nums[prInd]) {
                        // 2. ramp 是滚动维护的历史最大值。新候选 i - prInd 不能改进时保留原值。
                        ramp = Math.max(ramp, i - prInd);
                    }
                    minInd = nums[i] < nums[minInd] ? i : minInd;
                }
                return ramp;
            }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/java/962_Maximum_Width_Ramp.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxWidthRamp(int[] A) {
                int N = A.length;
                Integer[] B = new Integer[N];
                for (int i = 0; i < N; ++i)
                    B[i] = i;
                // Sort index based on value
                Arrays.sort(B, (i, j) -> ((Integer) A[i]).compareTo(A[j]));

                int ans = 0;
                int m = N;
                for (int i: B) {
                    // ans 是滚动维护的历史最大值。新候选 i - m 不能改进时保留原值。
                    ans = Math.max(ans, i - m);
                    m = Math.min(m, i);
                }
                return ans;
            }

            /*public int maxWidthRamp(int[] A) {
                int N = A.length;

                int ans = 0;
                List<Point> candidates = new ArrayList();
                candidates.add(new Point(A[N-1], N-1));

                // candidates: i's decreasing, by increasing value of A[i]
                for (int i = N-2; i >= 0; --i) {
                    // Find largest j in candidates with A[j] >= A[i]
                    int lo = 0, hi = candidates.size();
                    while (lo < hi) {
                        int mi = lo + (hi - lo) / 2;
                        if (candidates.get(mi).x < A[i])
                            lo = mi + 1;
                        else
                            hi = mi;
                    }
                    if (lo < candidates.size()) {
                        int j = candidates.get(lo).y;
                        ans = Math.max(ans, j - i);
                    } else {
                        candidates.add(new Point(A[i], i));
                    }
                }
                return ans;
            }*/

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(962, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":962,\"name\":\"maxWidthRamp\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,0,8,2,1,5]],\"expected\":4},{\"inputs\":[[9,8,1,0,1,9,4,0,4,1]],\"expected\":7}]}";
}
