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
 * LeetCode 1292 · 元素和小于等于阈值的正方形的最大边长 / Maximum Side Length of a Square with Sum Less than or Equal to Threshold · Medium
 * 配套笔记  ../LT_1292_二分查找_元素和小于等于阈值的正方形的最大边长.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,3,2,4,3,2],[1,1,3,2,4,3,2],[1,1,3,2,4,3,2]],4] → 2
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1114
 * https://leetcode.cn/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/
 * 二维前缀和 + 二分查找、前缀和、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1292.Maximum%20Side%20Length%20of%20a%20Square%20with%20Sum%20Less%20than%20or%20Equal%20to%20Threshold/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1292.%20Maximum%20Side%20Length%20of%20a%20Square%20with%20Sum%20Less%20than%20or%20Equal%20to%20Threshold
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/167/c/1292.md
 */
public class LT1292MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold {
    public int maxSideLength(int[][] mat, int threshold) {
        return new Method1.Solution().maxSideLength(mat, threshold);
    }

    public int maxSideLengthV2(int[][] mat, int threshold) {
        return new Method2.Solution().maxSideLength(mat, threshold);
    }

    public int maxSideLengthV3(int[][] mat, int threshold) {
        return new Method3.Solution().maxSideLength(mat, threshold);
    }

    /**
     * 解法 1 · 二维前缀和 + 二分查找
     * 正方形区域和随边长增大而增大（元素非负），存在单调性。 $m,n ≤ 300$，枚举边长再扫左上角若每次求和为 $O(k^2)$ 则过慢。二维前缀和使任意正方形求和 $O(1)$，再对边长二分。 判定函数枚举左上角，用前缀和比较阈值。二分找最大可行边长。
     * 时间复杂度 O(mn log min(m, n))，空间复杂度 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1292.Maximum%20Side%20Length%20of%20a%20Square%20with%20Sum%20Less%20than%20or%20Equal%20to%20Threshold/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int threshold;
            private int[][] s;

            public int maxSideLength(int[][] mat, int threshold) {
                m = mat.length;
                n = mat[0].length;
                this.threshold = threshold;
                s = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + mat[i - 1][j - 1];
                    }
                }
                int l = 0, r = Math.min(m, n);
                while (l < r) {
                    // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }

            private boolean check(int k) {
                for (int i = 0; i < m - k + 1; ++i) {
                    for (int j = 0; j < n - k + 1; ++j) {
                        if (s[i + k][j + k] - s[i][j + k] - s[i + k][j] + s[i][j] <= threshold) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * m×n 二维前缀和。每个固定边长 O(mn) 检查，二分总 O(mn log(min(m,n)+1))，表 O(mn)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1292.%20Maximum%20Side%20Length%20of%20a%20Square%20with%20Sum%20Less%20than%20or%20Equal%20to%20Threshold
     */
    public static class Method2 {
        public static class Solution {
          public int maxSideLength(int[][] mat, int threshold) {
            final int m = mat.length;
            final int n = mat[0].length;
            int ans = 0;
            int[][] prefix = new int[m + 1][n + 1];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                prefix[i + 1][j + 1] = mat[i][j] + prefix[i][j + 1] + prefix[i + 1][j] - prefix[i][j];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                for (int length = ans; length < Math.min(m - i, n - j); ++length) {
                  if (squareSum(prefix, i, j, i + length, j + length) > threshold)
                    break;
                  // ans 是滚动维护的历史最大值。新候选 length + 1 不能改进时保留原值。
                  ans = Math.max(ans, length + 1);
                }

            return ans;
          }

          private int squareSum(int[][] prefix, int r1, int c1, int r2, int c2) {
            return prefix[r2 + 1][c2 + 1] - prefix[r1][c2 + 1] - prefix[r2 + 1][c1] + prefix[r1][c1];
          }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 前置知识：【图解】一张图秒懂二维前缀和。 预处理二维前缀和后，暴力的做法是写一个三重循环： - 外面两重循环，枚举正方形的左上角 $(i,j)$。 - 最内层循环，枚举正方形的边长为 $1,2,3,\ldots$ 直到出界或者正方形元素和超过 $threshold$ 为止。在此过程中更新答案 $ans$ 的最大值。 这样做的时间复杂度是 $O(mnmin(m,n))$。 只需改一个地方，就能让算法的时间复杂度变小： - 最内层循环，从 $ans+1$ 开始枚举。 比如现在 $ans=3$，那么枚举正方形的边长为 $1,2,3$ 是毫无意义的，不会让答案变得更大。所以直接从 $ans+1=4$ 开始枚举更好。
     * 时间复杂度：O(mn)，其中 m 和 n 分别是 grid 的行数和列数。虽然我们写了个三重循环，但由于答案最大是 min(m,n)，所以最内层的 `ans++` 最多执行 min(m,n) 次，三重循环的时间复杂度为 O(mn + min(m,n)) = O(mn)。 空间复杂度：O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/167/c/1292.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxSideLength(int[][] mat, int threshold) {
                int m = mat.length;
                int n = mat[0].length;
                int[][] sum = new int[m + 1][n + 1];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        sum[i + 1][j + 1] = sum[i + 1][j] + sum[i][j + 1] - sum[i][j] + mat[i][j];
                    }
                }

                int ans = 0;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        // 边长为 ans+1 的正方形，左上角在 (i, j)，右下角在 (i+ans, j+ans)
                        while (i + ans < m && j + ans < n && query(sum, i, j, i + ans, j + ans) <= threshold) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                            ans++;
                        }
                    }
                }
                return ans;
            }

            // 返回左上角在 (r1, c1)，右下角在 (r2, c2) 的子矩阵元素和
            private int query(int[][] sum, int r1, int c1, int r2, int c2) {
                return sum[r2 + 1][c2 + 1] - sum[r2 + 1][c1] - sum[r1][c2 + 1] + sum[r1][c1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1292, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1292,\"name\":\"maxSideLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,3,2,4,3,2],[1,1,3,2,4,3,2],[1,1,3,2,4,3,2]],4],\"expected\":2},{\"inputs\":[[[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2]],1],\"expected\":0}]}";
}
