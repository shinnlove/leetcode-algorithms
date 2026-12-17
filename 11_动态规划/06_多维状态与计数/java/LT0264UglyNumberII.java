package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 264 · 丑数 II / Ugly Number II · Medium
 * 11_动态规划 / 06_多维状态与计数 · 全局 #662
 * https://leetcode.cn/problems/ugly-number-ii/
 * 优先队列（最小堆）、动态规划、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0264.Ugly%20Number%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/264.%20Ugly%20Number%20II
 */
public class LT0264UglyNumberII {
    public int nthUglyNumber(int n) {
        return new Method1.Solution().nthUglyNumber(n);
    }

    public int nthUglyNumberV2(int n) {
        return new Method2.Solution().nthUglyNumber(n);
    }

    public int nthUglyNumberV3(int n) {
        return new Method3.Solution().nthUglyNumber(n);
    }

    /**
     * 解法 1 · 优先队列（最小堆）
     * 从小到大枚举并试除判定丑数，在第 $n$ 项较大时浪费大量非丑数。丑数只由已有丑数乘 $2,3,5$ 得到。 最小堆弹出当前最小丑数，再把其乘积入堆，哈希去重，弹出 $n$ 次即第 $n$ 个。 初始时，将第一个丑数 $1$ 加入堆。每次取出堆顶元素 $x$，由于 $2x$, $3x$, $5x$ 也是丑数，因此将它们加入堆中。为了避免重复元素，可以用哈希表 $vis$ 去重。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0264.Ugly%20Number%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int nthUglyNumber(int n) {
                // 从小到大枚举并试除判定丑数，在第 n 项较大时浪费大量非丑数。丑数只由已有丑数乘 2,3,5 得到。 最小堆弹出当前最小丑数，再把其乘积入堆，哈希去重，弹出 n 次即第 n 个。
                Set<Long> vis = new HashSet<>();
                PriorityQueue<Long> q = new PriorityQueue<>();
                int[] f = new int[] {2, 3, 5};
                q.offer(1L);
                vis.add(1L);
                long ans = 0;
                while (n-- > 0) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    ans = q.poll();
                    for (int v : f) {
                        long next = ans * v;
                        if (vis.add(next)) {
                            q.offer(next);
                        }
                    }
                }
                return (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 堆与去重集合占用额外空间且带对数。用三个指针指向下一个应乘 $2,3,5$ 的丑数，每次取三者最小写入 $dp$，相等的指针一并前进以免重复。 定义数组 $dp$，其中 $dp[i-1]$ 表示第 $i$ 个丑数，那么第 $n$ 个丑数就是 $dp[n - 1]$。最小的丑数是 $1$，所以 $dp[0]=1$。 定义 $3$ 个指针 $p_2$, $p_3$ 和 $p_5$，表示下一个丑数是当前指针指向的丑数乘以对应的质因数。初始时，三个指针的值都指向 $0$。 当 $i$ 在 $[1,2..n-1]$ 范围内，我们更新 $dp[i]=min(dp[p_2] × 2, dp[p_3] × 3, dp[p_5] × 5)$，然后分别比较 $dp[i]$ 与 $dp[p_2] × 2$, $dp[p_3] × 3$, $dp[p_5] × 5$ 是否相等，若是，则对应的指针加 $1$。 最后返回 $dp[n - 1]$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0264.Ugly%20Number%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int nthUglyNumber(int n) {
                // 堆与去重集合占用额外空间且带对数。用三个指针指向下一个应乘 2,3,5 的丑数，每次取三者最小写入 dp，相等的指针一并前进以免重复。
                int[] dp = new int[n];
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[0] = 1;
                int p2 = 0, p3 = 0, p5 = 0;
                for (int i = 1; i < n; ++i) {
                    int next2 = dp[p2] * 2, next3 = dp[p3] * 3, next5 = dp[p5] * 5;
                    dp[i] = Math.min(next2, Math.min(next3, next5));
                    if (dp[i] == next2) ++p2;
                    if (dp[i] == next3) ++p3;
                    if (dp[i] == next5) ++p5;
                }
                return dp[n - 1];
            }
        }
    }

    /**
     * 解法 3 · 状态递推
     * 完整实现位于本题的 Java 文件。返回处 `return uglyNums.get(uglyNums.size() - 1)` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/264.%20Ugly%20Number%20II
     */
    public static class Method3 {
        public static class Solution {
          public int nthUglyNumber(int n) {
            List<Integer> uglyNums = new ArrayList<>();
            uglyNums.add(1);
            int i2 = 0;
            int i3 = 0;
            int i5 = 0;

            while (uglyNums.size() < n) {
              final int next2 = uglyNums.get(i2) * 2;
              final int next3 = uglyNums.get(i3) * 3;
              final int next5 = uglyNums.get(i5) * 5;
              final int next = Math.min(next2, Math.min(next3, next5));
              if (next == next2)
                ++i2;
              if (next == next3)
                ++i3;
              if (next == next5)
                ++i5;
              uglyNums.add(next);
            }

            return uglyNums.get(uglyNums.size() - 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(264, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":264,\"name\":\"nthUglyNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10],\"expected\":12},{\"inputs\":[1],\"expected\":1}]}";
}
