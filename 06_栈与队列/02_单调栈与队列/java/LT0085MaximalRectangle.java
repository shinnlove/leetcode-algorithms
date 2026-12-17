package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 85 · 最大矩形 / Maximal Rectangle · Hard
 * 配套笔记  ../LT_0085_栈与队列_最大矩形.md
 * 把每一行累积高度转成柱状图问题。
 * 手算样例 1（参数列表 → 参考结果）  [[["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]] → 6
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #369
 * https://leetcode.cn/problems/maximal-rectangle/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0085.Maximal%20Rectangle/README.md
 */
public class LT0085MaximalRectangle {
    public int maximalRectangle(char[][] matrix) {
        return new Method1.Solution().maximalRectangle(matrix);
    }

    /**
     * 解法 1 · 单调栈
     * 若枚举矩形的左上、右下两个角点，再检查内部是否全为 $1$，时间复杂度为 $O(m^2 n^2)$。 $m, n ≤ 200$，无法通过。 同一片区域会被反复检查。注意到：固定底边所在行 $i$ 后，第 $j$ 列向上连续 $1$ 的个数，恰好是一根柱子的高度。因此每一行都可以化成一道「柱状图中最大的矩形」，而后者已由第 84 题用单调栈在线性时间内解决。 为此我们逐行维护 $heights[j]$：当前格为 $1$ 则高度加一，为 $0$ 则清零，再对当前直方图求最大矩形。总时间 $O(mn)$。 我们把每一行视为柱状图的底部，对每一行求柱状图的最大面积即可。 具体地，我们维护一个与矩阵列数相同的数组 $heights$，其中 $heights[j]$ 表示以当前行为底部、以第 $j$ 列为高度的柱子的高度。对于每一行，我们遍历每一列： - 如果当前元素为 '1'，则将 $heights[j]$ 加 $1$。
     * 时间复杂度 O(mn)。其中 m 表示 matrix 的行数， n 表示 matrix 的列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0085.Maximal%20Rectangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximalRectangle(char[][] matrix) {
                // 若枚举矩形的左上、右下两个角点，再检查内部是否全为 1，时间复杂度为 O(m^2 n^2)。 m, n \le 200，无法通过。 同一片区域会被反复检查。注意到：固定底边所在行 i 后，第 j 列向上连续 1 的个数，恰好是一根柱子的高度。因此每一行都可以化成一道「柱状图中最大的矩形」，而后者已由第 84 题用单调栈在线性时间内解决。 为此我们逐行维护 heights[j]：当前格为 1 则高度加一，为 0 则清零，再对当前直方图求最大矩形。总时间 O(mn)。
                int n = matrix[0].length;
                int[] heights = new int[n];
                int ans = 0;
                for (char[] row : matrix) {
                    for (int j = 0; j < n; ++j) {
                        if (row[j] == '1') {
                            heights[j] += 1;
                        } else {
                            heights[j] = 0;
                        }
                    }
                    // 1. ans 是滚动维护的历史最大值。新候选 largestRectangleArea(heights) 不能改进时保留原值。
                    ans = Math.max(ans, largestRectangleArea(heights));
                }
                return ans;
            }

            private int largestRectangleArea(int[] heights) {
                int res = 0, n = heights.length;
                Deque<Integer> stk = new ArrayDeque<>();
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(right, n);
                for (int i = 0; i < n; ++i) {
                    // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && heights[stk.peek()] >= heights[i]) {
                        right[stk.pop()] = i;
                    }
                    left[i] = stk.isEmpty() ? -1 : stk.peek();
                    // 3. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1] → [2,1] → [3]。
                    stk.push(i);
                }
                for (int i = 0; i < n; ++i) {
                    res = Math.max(res, heights[i] * (right[i] - left[i] - 1));
                }
                return res;
            }
        }
    }


    /**
     * 解法 2 · 省去双端队列、显式栈的实现
     * 与首解相比，省去双端队列、显式栈。 完整实现位于本题的 Java 文件。返回处 `return res` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0085_maximal_rectangle/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maximalRectangle(char[][] matrix) {
                /*
                 * idea: using [LC84 Largest Rectangle in Histogram]. For each row of the matrix, construct
                 * the histogram based on the current row and the previous histogram (up to the previous
                 * row), then compute the largest rectangle area using LC84.
                 */
                int m = matrix.length;
                int n;
                if (m == 0 || (n = matrix[0].length) == 0) {
                    return 0;
                }
                int i;
                int j;
                int res = 0;
                int[] heights = new int[n];
                for (i = 0; i < m; i++) {
                    for (j = 0; j < n; j++) {
                        if (matrix[i][j] == '0') {
                            heights[j] = 0;
                        } else {
                            heights[j] += 1;
                        }
                    }
                    // 1. res 是滚动维护的历史最大值。新候选 largestRectangleArea(heights) 不能改进时保留原值。
                    res = Math.max(res, largestRectangleArea(heights));
                }

                return res;
            }

            private int largestRectangleArea(int[] heights) {
                /*
                 * idea: scan and store if a[i-1]<=a[i] (increasing), then as long as a[i]<a[i-1], then we
                 * can compute the largest rectangle area with base a[j], for j<=i-1, and a[j]>a[i], which
                 * is a[j]*(i-j). And meanwhile, all these bars (a[j]'s) are already done, and thus are
                 * throwable (using pop() with a stack).
                 *
                 * <p>We can use an array nLeftGeq[] of size n to simulate a stack. nLeftGeq[i] = the number
                 * of elements to the left of [i] having value greater than or equal to a[i] (including a[i]
                 * itself). It is also the index difference between [i] and the next index on the top of the
                 * stack.
                 */
                int n = heights.length;
                if (n == 0) {
                    return 0;
                }
                int[] nLeftGeq = new int[n];
                // the number of elements to the left
                // of [i] with value >= heights[i]
                nLeftGeq[0] = 1;
                // preIdx=the index of stack.peek(), res=max area so far
                int preIdx = 0;
                int res = 0;
                for (int i = 1; i < n; i++) {
                    nLeftGeq[i] = 1;
                    // notice that preIdx = i - 1 = peek()
                    while (preIdx >= 0 && heights[i] < heights[preIdx]) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 1 → 2 → 2。
                        res = Math.max(res, heights[preIdx] * (nLeftGeq[preIdx] + i - preIdx - 1));
                        // pop()
                        nLeftGeq[i] += nLeftGeq[preIdx];
                        // peek() current top
                        preIdx = preIdx - nLeftGeq[preIdx];
                    }
                    if (preIdx >= 0 && heights[i] == heights[preIdx]) {
                        // pop()
                        nLeftGeq[i] += nLeftGeq[preIdx];
                    }
                    // otherwise nothing to do
                    preIdx = i;
                }
                // compute the rest largest rectangle areas with (indices of) bases
                // on stack
                while (preIdx >= 0 && 0 < heights[preIdx]) {
                    res = Math.max(res, heights[preIdx] * (nLeftGeq[preIdx] + n - preIdx - 1));
                    // peek() current top
                    preIdx = preIdx - nLeftGeq[preIdx];
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(85, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":85,\"name\":\"maximalRectangle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"1\",\"0\",\"1\",\"0\",\"0\"],[\"1\",\"0\",\"1\",\"1\",\"1\"],[\"1\",\"1\",\"1\",\"1\",\"1\"],[\"1\",\"0\",\"0\",\"1\",\"0\"]]],\"expected\":6},{\"inputs\":[[[\"0\"]]],\"expected\":0},{\"inputs\":[[[\"1\"]]],\"expected\":1}]}";
}
