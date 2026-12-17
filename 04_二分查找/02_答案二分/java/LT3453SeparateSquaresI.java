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
 * LeetCode 3453 · 分割正方形 I / Separate Squares I · Medium
 * 04_二分查找 / 02_答案二分 · 全局 #617
 * https://leetcode.cn/problems/separate-squares-i/
 * 二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3453.Separate%20Squares%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3453.%20Separate%20Squares%20I
 */
public class LT3453SeparateSquaresI {
    public double separateSquares(int[][] squares) {
        return new Method1.Solution().separateSquares(squares);
    }

    public double separateSquaresV2(int[][] squares) {
        return new Method2.Solution().separateSquares(squares);
    }

    /**
     * 解法 1 · 二分查找
     * 要用水平线把正方形总面积二等分。面积随切割线高度单调增加，总面积 $≤ 10^{12}$，坐标很大，离散枚举高度不可行。 实数域上的单调性适合二分。判定函数计算直线 $y=y_1$ 以下被切到的面积是否已达一半。 对每个正方形，若底边低于 $y_1$，贡献边长乘以切入深度（不超过边长）。二分至误差 $10^{-5}$，返回右端。 根据题意，我们需要找到一个水平线，使得该线以上正方形的总面积等于该线以下正方形的总面积。由于随着 $y$ 坐标的增加，线以下的面积会增加，线以上的面积会减少，因此我们可以使用二分查找来找到这个水平线的 $y$ 坐标。 我们定义二分查找的左边界 $l = 0$，右边界 $r = max(y_i + l_i)$，即所有正方形的最高点。然后我们计算中间点 $mid = (l + r) / 2$，并计算该水平线以下的面积。如果该面积大于等于总面积的一半，则说明我们需要向下移动右边界 $r$，否则向上移动左边界 $l$。
     * 时间复杂度 O(n log(M × U))，空间复杂度 O(1)。其中 n 是正方形的数量，而 M = 10^5, U = max(y_i + l_i)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3453.Separate%20Squares%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] squares;
            private double s;

            private boolean check(double y1) {
                double t = 0.0;
                for (int[] a : squares) {
                    int y = a[1];
                    int l = a[2];
                    if (y < y1) {
                        t += (double) l * Math.min(y1 - y, l);
                    }
                }
                return t >= s / 2.0;
            }

            public double separateSquares(int[][] squares) {
                // 要用水平线把正方形总面积二等分。面积随切割线高度单调增加，总面积 \le 10^{12}，坐标很大，离散枚举高度不可行。 实数域上的单调性适合二分。判定函数计算直线 y=y_1 以下被切到的面积是否已达一半。 对每个正方形，若底边低于 y_1，贡献边长乘以切入深度（不超过边长）。二分至误差 10^{-5}，返回右端。
                this.squares = squares;
                s = 0.0;
                double l = 0.0;
                double r = 0.0;
                for (int[] a : squares) {
                    s += (double) a[2] * a[2];
                    r = Math.max(r, a[1] + a[2]);
                }

                double eps = 1e-5;
                while (r - l > eps) {
                    double mid = (l + r) / 2.0;
                    if (check(mid)) {
                        r = mid;
                    } else {
                        l = mid;
                    }
                }
                return r;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3453.%20Separate%20Squares%20I
     */
    public static class Method2 {
        public static class Solution {
          public double separateSquares(int[][] squares) {
            final double halfArea =
                Arrays.stream(squares).mapToDouble(square -> Math.pow(square[2], 2)).sum() / 2;
            List<int[]> events = new ArrayList<>();

            for (int[] square : squares) {
              final int y = square[1];
              final int l = square[2];
              events.add(new int[] {y, 1, l});     // start of square
              events.add(new int[] {y + l, 0, l}); // end of square
            }

            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            events.sort(Comparator.comparingInt(event -> event[0]));

            double area = 0;
            int width = 0;
            int prevY = 0;

            for (int[] event : events) {
              final int y = event[0];
              final int l = event[2];
              final double areaGain = width * (long) (y - prevY);
              if (area + areaGain >= halfArea)
                return prevY + (halfArea - area) / width;
              area += areaGain;
              width += (event[1] == 1) ? l : -l;
              prevY = y;
            }

            throw new IllegalArgumentException();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3453, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3453,\"name\":\"separateSquares\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,1],[2,2,1]]],\"expected\":1.0},{\"inputs\":[[[0,0,2],[1,1,1]]],\"expected\":1.16667}]}";
}
