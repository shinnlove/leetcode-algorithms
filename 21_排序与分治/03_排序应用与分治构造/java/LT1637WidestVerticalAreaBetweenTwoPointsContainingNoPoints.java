package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 1637 · 两点之间不包含任何点的最宽垂直区域 / Widest Vertical Area Between Two Points Containing No Points · Easy
 * 配套笔记  ../LT_1637_排序与分治_两点之间不包含任何点的最宽垂直区域.md
 * 手算样例 1（参数列表 → 参考结果）  [[[8,7],[9,9],[7,4],[9,7]]] → 1
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1575
 * https://leetcode.cn/problems/widest-vertical-area-between-two-points-containing-no-points/
 * 排序、桶排序、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/widest-vertical-area-between-two-points-containing-no-points.md
 */
public class LT1637WidestVerticalAreaBetweenTwoPointsContainingNoPoints {
    public int maxWidthOfVerticalArea(int[][] points) {
        return new Method1.Solution().maxWidthOfVerticalArea(points);
    }

    public int maxWidthOfVerticalAreaV2(int[][] points) {
        return new Method2.Solution().maxWidthOfVerticalArea(points);
    }

    public int maxWidthOfVerticalAreaV3(int[][] points) {
        return new Method3.Solution().maxWidthOfVerticalArea(points);
    }

    /**
     * 解法 1 · 排序
     * 竖直区域的宽度只取决于相邻点的横坐标之差， $n$ 达 $10^5$，按 $x$ 排序后扫一遍相邻差即可。 纵坐标不影响宽度，排序后取 $max(x_{i+1}-x_i)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxWidthOfVerticalArea(int[][] points) {
                Arrays.sort(points, (a, b) -> a[0] - b[0]);
                int ans = 0;
                for (int i = 0; i < points.length - 1; ++i) {
                    // ans 是滚动维护的历史最大值。新候选 points[i + 1][0] - points[i][0] 不能改进时保留原值。
                    ans = Math.max(ans, points[i + 1][0] - points[i][0]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 桶排序
     * 方法一排序是 $O(n log n)$。最大间隙至少为 $(max-min)/(n-1)$，用该值作桶宽时，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。 桶内维护最小、最大横坐标，线性扫桶即可，期望 $O(n)$。
     * 方法一中排序的时间复杂度为 O(n log n)，其实我们可以利用桶排序的思想，将时间复杂度降低到 O(n)。 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxWidthOfVerticalArea(int[][] points) {
                int n = points.length;
                int[] nums = new int[n];
                for (int i = 0; i < n; ++i) {
                    nums[i] = points[i][0];
                }
                final int inf = 1 << 30;
                int mi = inf, mx = -inf;
                for (int v : nums) {
                    // 1. mi 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                    mi = Math.min(mi, v);
                    mx = Math.max(mx, v);
                }
                int bucketSize = Math.max(1, (mx - mi) / (n - 1));
                int bucketCount = (mx - mi) / bucketSize + 1;
                int[][] buckets = new int[bucketCount][2];
                for (var bucket : buckets) {
                    bucket[0] = inf;
                    bucket[1] = -inf;
                }
                for (int v : nums) {
                    int i = (v - mi) / bucketSize;
                    buckets[i][0] = Math.min(buckets[i][0], v);
                    buckets[i][1] = Math.max(buckets[i][1], v);
                }
                // 2. 给 prev 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int prev = inf;
                int ans = 0;
                for (var bucket : buckets) {
                    if (bucket[0] > bucket[1]) {
                        continue;
                    }
                    // 3. ans 是滚动维护的历史最大值。新候选 bucket[0] - prev 不能改进时保留原值。
                    ans = Math.max(ans, bucket[0] - prev);
                    prev = bucket[1];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The most straightforward approach is to check every pair of points and determine if the vertical area between them contains any other points. For each pair, we compute the horizontal distance and verify that no other point lies strictly between them in the x-coordinate. This gives us the correct answer but is inefficient for large inputs.
     * 时间: O(n ^ 3) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/widest-vertical-area-between-two-points-containing-no-points.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxWidthOfVerticalArea(int[][] points) {
                int n = points.length, res = 0;

                for (int i = 1; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 x1 的变化（节选）  9 → 7 → 9。
                    int x1 = points[i][0];
                    for (int j = 0; j < i; j++) {
                        int x2 = points[j][0];
                        boolean hasPoints = false;

                        for (int k = 0; k < n; k++) {
                            if (k == i || k == j) continue;

                            int x3 = points[k][0];
                            if (x3 > Math.min(x1, x2) && x3 < Math.max(x1, x2)) {
                                hasPoints = true;
                                break;
                            }
                        }

                        if (!hasPoints) {
                            // 2. res 是滚动维护的历史最大值。新候选 Math.abs(x1 - x2) 不能改进时保留原值。
                            res = Math.max(res, Math.abs(x1 - x2));
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1637, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1637,\"name\":\"maxWidthOfVerticalArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[8,7],[9,9],[7,4],[9,7]]],\"expected\":1},{\"inputs\":[[[3,1],[9,0],[1,0],[1,4],[5,3],[8,8]]],\"expected\":3}]}";
}
