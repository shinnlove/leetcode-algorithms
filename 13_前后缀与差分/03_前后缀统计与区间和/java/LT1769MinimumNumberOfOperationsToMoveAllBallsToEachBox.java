package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 1769 · 移动所有球到每个盒子所需的最小操作数 / Minimum Number of Operations to Move All Balls to Each Box · Medium
 * 配套笔记  ../LT_1769_前后缀与差分_移动所有球到每个盒子所需的最小操作数.md
 * 手算样例 1（参数列表 → 参考结果）  ["110"] → [1,1,3]
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #650
 * https://leetcode.cn/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/
 * 前缀和、前缀和（空间优化）、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1769.Minimum%20Number%20of%20Operations%20to%20Move%20All%20Balls%20to%20Each%20Box/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-move-all-balls-to-each-box.md
 */
public class LT1769MinimumNumberOfOperationsToMoveAllBallsToEachBox {
    public int[] minOperations(String boxes) {
        return new Method1.Solution().minOperations(boxes);
    }

    public int[] minOperationsV2(String boxes) {
        return new Method2.Solution().minOperations(boxes);
    }

    public int[] minOperationsV3(String boxes) {
        return new Method3.Solution().minOperations(boxes);
    }

    /**
     * 解法 1 · 前缀和
     * 把所有球移到盒子 $i$ 的代价是各球下标与 $i$ 的距离之和。 $n≤ 2000$，对每个 $i$ 扫全部球可行，但可线性完成。 左（右）侧代价可由相邻位置递推：多一个左侧球，整体代价增加该球数。预处理 $left[i]$ 与 $right[i]$ 后相加。 我们可以预处理出每个位置 $i$ 左边的小球移动到 $i$ 的操作数，记为 $left[i]$；每个位置 $i$ 右边的小球移动到 $i$ 的操作数，记为 $right[i]$。那么答案数组的第 $i$ 个元素就是 $left[i] + right[i]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 boxes 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1769.Minimum%20Number%20of%20Operations%20to%20Move%20All%20Balls%20to%20Each%20Box/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] minOperations(String boxes) {
                // 把所有球移到盒子 i 的代价是各球下标与 i 的距离之和。 n\le 2000，对每个 i 扫全部球可行，但可线性完成。 左（右）侧代价可由相邻位置递推：多一个左侧球，整体代价增加该球数。预处理 left[i] 与 right[i] 后相加。
                int n = boxes.length();
                int[] left = new int[n];
                int[] right = new int[n];
                for (int i = 1, cnt = 0; i < n; ++i) {
                    if (boxes.charAt(i - 1) == '1') {
                        ++cnt;
                    }
                    left[i] = left[i - 1] + cnt;
                }
                for (int i = n - 2, cnt = 0; i >= 0; --i) {
                    if (boxes.charAt(i + 1) == '1') {
                        ++cnt;
                    }
                    right[i] = right[i + 1] + cnt;
                }
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = left[i] + right[i];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和（空间优化）
     * 方法一的左右数组只依赖前一格，可去掉额外数组：从左到右、再从右到左把递推值累加进 $ans$，额外空间降为常数。 方法一中 $left[i]$ 和 $right[i]$ 只依赖前一个位置，因此可以去掉这两个数组，从左到右、再从右到左各扫一遍，把结果累加到答案数组 $ans$ 上。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 boxes 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1769.Minimum%20Number%20of%20Operations%20to%20Move%20All%20Balls%20to%20Each%20Box/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] minOperations(String boxes) {
                // 方法一的左右数组只依赖前一格，可去掉额外数组：从左到右、再从右到左把递推值累加进 ans，额外空间降为常数。
                int n = boxes.length();
                int[] ans = new int[n];
                for (int i = 1, cnt = 0; i < n; ++i) {
                    if (boxes.charAt(i - 1) == '1') {
                        ++cnt;
                    }
                    ans[i] = ans[i - 1] + cnt;
                }
                for (int i = n - 2, cnt = 0, s = 0; i >= 0; --i) {
                    if (boxes.charAt(i + 1) == '1') {
                        ++cnt;
                    }
                    // 本轮对 s 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += cnt;
                    ans[i] += s;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * For each box position, we want to know the total number of moves needed to bring all balls to that position. A move shifts a ball one position left or right. The cost to move a ball from position `i` to position `pos` is simply the absolute difference `|pos - i|`. We can compute this directly by iterating through all boxes for each target position and summing up the distances from each `ball`.
     * 时间: O(n ^ 2) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-move-all-balls-to-each-box.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] minOperations(String boxes) {
                int n = boxes.length();
                int[] res = new int[n];

                for (int pos = 0; pos < n; pos++) {
                    for (int i = 0; i < n; i++) {
                        if (boxes.charAt(i) == '1') {
                            res[pos] += Math.abs(pos - i);
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1769, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1769,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"110\"],\"expected\":[1,1,3]},{\"inputs\":[\"001011\"],\"expected\":[11,8,5,4,3,4]}]}";
}
