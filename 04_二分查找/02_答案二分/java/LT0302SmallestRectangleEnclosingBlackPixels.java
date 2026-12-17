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
 * LeetCode 302 · 包含全部黑色像素的最小矩形 / Smallest Rectangle Enclosing Black Pixels · Hard
 * 配套笔记  ../LT_0302_二分查找_包含全部黑色像素的最小矩形.md
 * 手算样例 1（参数列表 → 参考结果）  [[["0","0","1","0"],["0","1","1","0"],["0","1","0","0"]],0,2] → 6
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1882
 * https://leetcode.cn/problems/smallest-rectangle-enclosing-black-pixels/
 * 题解实现、广度优先搜索、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0302.Smallest%20Rectangle%20Enclosing%20Black%20Pixels/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
 */
public class LT0302SmallestRectangleEnclosingBlackPixels {
    public int minArea(char[][] image, int x, int y) {
        return new Method1.Solution().minArea(image, x, y);
    }

    public int minAreaV2(char[][] image, int x, int y) {
        return new Method2.Solution().minArea(image, x, y);
    }

    public int minAreaV3(char[][] image, int x, int y) {
        return new Method3.Solution().minArea(image, x, y);
    }

    /**
     * 解法 1 · 二分查找与位运算
     * 黑色像素构成一个轴对齐矩形，求包围它的最小面积。从给定黑点出发四向搜索或整图扫描均可，但 $m,n$ 较大时线性扫遍所有格子偏慢。 注意到，某一行（列）是否含黑像素关于行号（列号）呈「先无后有」或「先有后无」的单调性，且已知一点 $(x,y)$ 必在矩形内。为此对上、下、左、右四条边界分别二分：判断中位行/列是否出现 `'1'`，即可把边界收到 $O((m+n) log(mn))$ 量级，面积为高乘宽。
     * 行列各做二分，每次扫描正交方向。时间 O(m log(n+1)+n log(m+1))，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0302.Smallest%20Rectangle%20Enclosing%20Black%20Pixels/README.md
     */
    public static class Method1 {
        public static class Solution {

            public int minArea(char[][] image, int x, int y) {
                int m = image.length, n = image[0].length;
                int left = 0, right = x;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    int c = 0;
                    while (c < n && image[mid][c] == '0') {
                        ++c;
                    }
                    if (c < n) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                int u = left;
                left = x;
                right = m - 1;
                while (left < right) {
                    // 4. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 2。
                    int mid = (left + right + 1) >> 1;
                    int c = 0;
                    while (c < n && image[mid][c] == '0') {
                        ++c;
                    }
                    if (c < n) {
                        left = mid;
                    } else {
                        right = mid - 1;
                    }
                }
                int d = left;
                left = 0;
                right = y;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    int r = 0;
                    while (r < m && image[r][mid] == '0') {
                        ++r;
                    }
                    if (r < m) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                int l = left;
                left = y;
                right = n - 1;
                while (left < right) {
                    int mid = (left + right + 1) >> 1;
                    int r = 0;
                    while (r < m && image[r][mid] == '0') {
                        ++r;
                    }
                    if (r < m) {
                        left = mid;
                    } else {
                        right = mid - 1;
                    }
                }
                int r = left;
                return (d - u + 1) * (r - l + 1);
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
     */
    public static class Method2 {
        public static class Solution {
          public int minArea(char[][] image, int x, int y) {
            this.image = image;
            final int x1 = firstAnyOne(0, x, rowAllZeros);
            final int x2 = firstAllZeros(x + 1, image.length, rowAllZeros);
            final int y1 = firstAnyOne(0, y, colAllZeros);
            final int y2 = firstAllZeros(y + 1, image[0].length, colAllZeros);
            return (x2 - x1) * (y2 - y1);
          }

          private char[][] image;

          private int firstAnyOne(int l, int r, Function<Integer, Boolean> allZeros) {
            while (l < r) {
              final int m = (l + r) / 2;
              if (allZeros.apply(m))
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
              else
                r = m;
            }
            return l;
          }

          private int firstAllZeros(int l, int r, Function<Integer, Boolean> allZeros) {
            while (l < r) {
              final int m = (l + r) / 2;
              if (allZeros.apply(m))
                r = m;
              else
                l = m + 1;
            }
            return l;
          }

          Function<Integer, Boolean> rowAllZeros = new Function<>() {
            public Boolean apply(Integer rowIndex) {
              return new String(image[rowIndex]).chars().allMatch(pixel -> pixel == '0');
            }
          };

          Function<Integer, Boolean> colAllZeros = new Function<>() {
            public Boolean apply(Integer colIndex) {
              for (int i = 0; i < image.length; ++i)
                if (image[i][colIndex] == '1')
                  return false;
              return true;
            }
          };
        }
    }

    /**
     * 解法 3 · 二分查找
     * 时间 O(mlog n + nlog m)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
     */
    public static class Method3 {
        public static class Solution {
          public int minArea(char[][] image, int x, int y) {
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = image.length;
            final int n = image[0].length;
            int[] topLeft = {x, y};
            int[] bottomRight = {x, y};
            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>(List.of(new Pair<>(x, y)));
            image[x][y] = '2'; // Mark as visited.

            while (!q.isEmpty()) {
              final int i = q.peek().getKey();
              final int j = q.poll().getValue();
              for (int[] dir : DIRS) {
                final int r = i + dir[0];
                final int c = j + dir[1];
                if (r < 0 || r == m || c < 0 || c == n)
                  continue;
                if (image[r][c] != '1')
                  continue;
                topLeft[0] = Math.min(topLeft[0], r);
                topLeft[1] = Math.min(topLeft[1], c);
                bottomRight[0] = Math.max(bottomRight[0], r);
                bottomRight[1] = Math.max(bottomRight[1], c);
                q.offer(new Pair<>(r, c));
                image[r][c] = '2';
              }
            }

            final int width = bottomRight[1] - topLeft[1] + 1;
            final int height = bottomRight[0] - topLeft[0] + 1;
            return width * height;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(302, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":302,\"name\":\"minArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"0\",\"0\",\"1\",\"0\"],[\"0\",\"1\",\"1\",\"0\"],[\"0\",\"1\",\"0\",\"0\"]],0,2],\"expected\":6},{\"inputs\":[[[\"1\"]],0,0],\"expected\":1}]}";
}
