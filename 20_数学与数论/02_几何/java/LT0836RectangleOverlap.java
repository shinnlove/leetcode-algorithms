package com.shinnlove.springall.algorithm.leetcode.math_20.geometry;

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
 * LeetCode 836 · 矩形重叠 / Rectangle Overlap · Easy
 * 配套笔记  ../LT_0836_数学与数论_矩形重叠.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,0,2,2],[1,1,3,3]] → true
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #523
 * https://leetcode.cn/problems/rectangle-overlap/
 * 判断不重叠的情况
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0836.Rectangle%20Overlap/README.md
 */
public class LT0836RectangleOverlap {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        return new Method1.Solution().isRectangleOverlap(rec1, rec2);
    }

    /**
     * 解法 1 · 判断不重叠的情况
     * 判断两个轴对齐矩形是否有正面积相交。直接描述相交区域的边界较繁，补集更干净：上下错开或左右错开则不相交。 四个不等式任一成立即分离，对其取反便得到重叠判定。题目保证矩形面积非零，无需处理退化边。 我们记矩形 $rec1$ 的坐标点为 $(x_1, y_1, x_2, y_2)$，矩形 $rec2$ 的坐标点为 $(x_3, y_3, x_4, y_4)$。 那么当满足以下任一条件时，矩形 $rec1$ 和 $rec2$ 不重叠： - 满足 $y_3 ≥ y_2$，即 $rec2$ 在 $rec1$ 的上方； - 满足 $y_4 ≤ y_1$，即 $rec2$ 在 $rec1$ 的下方； - 满足 $x_3 ≥ x_2$，即 $rec2$ 在 $rec1$ 的右方； - 满足 $x_4 ≤ x_1$，即 $rec2$ 在 $rec1$ 的左方。 当以上条件都不满足时，矩形 $rec1$ 和 $rec2$ 重叠。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0836.Rectangle%20Overlap/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
                int x1 = rec1[0], y1 = rec1[1], x2 = rec1[2], y2 = rec1[3];
                int x3 = rec2[0], y3 = rec2[1], x4 = rec2[2], y4 = rec2[3];
                return !(y3 >= y2 || y4 <= y1 || x3 >= x2 || x4 <= x1);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 两个矩形的交集也是矩形。矩形面积等于长乘宽，如果交集矩形面积为正，意味着交集矩形的长大于 $0$，宽也大于 $0$。 交集矩形的长只与横坐标有关。只看横坐标，问题变成一个一维问题： - 把两个矩形压扁成线段（闭区间），判断两个闭区间 $[\ell_1,r_1]$ 和 $[\ell_2,r_2]$ 是否严格相交（交集长度大于 $0$）。 交集左端点为 $max(\ell_1,\ell_2)$，右端点为 $min(r_1,r_2)$。 如果满足 $$ max(\ell_1,\ell_2) < min(r_1,r_2) $$ 那么两个闭区间严格相交。 纵坐标同理。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/85/a/836.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
                return isIntervalOverlap(rec1[0], rec1[2], rec2[0], rec2[2]) &&
                       isIntervalOverlap(rec1[1], rec1[3], rec2[1], rec2[3]);
            }

            // 判断闭区间 [l1, r1] 和 [l2, r2] 是否严格相交
            private boolean isIntervalOverlap(int l1, int r1, int l2, int r2) {
                // 两个闭区间的交集的左端点为 max(l1, l2)，右端点为 min(r1, r2)
                return Math.max(l1, l2) < Math.min(r1, r2);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(836, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":836,\"name\":\"isRectangleOverlap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,0,2,2],[1,1,3,3]],\"expected\":true},{\"inputs\":[[0,0,1,1],[1,0,2,1]],\"expected\":false},{\"inputs\":[[0,0,1,1],[2,2,3,3]],\"expected\":false}]}";
}
