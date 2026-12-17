package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 492 · 构造矩形 / Construct the Rectangle · Easy
 * 配套笔记  ../LT_0492_数学与数论_构造矩形.md
 * 手算样例 1（参数列表 → 参考结果）  [4] → [2,2]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1520
 * https://leetcode.cn/problems/construct-the-rectangle/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0492.Construct%20the%20Rectangle/README.md
 */
public class LT0492ConstructTheRectangle {
    public int[] constructRectangle(int area) {
        return new Method1.Solution().constructRectangle(area);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 面积固定，要求 $L≥ W$ 且 $L-W$ 最小，即尽量接近正方形。从 $1$ 扫到 $area$ 找因子偏慢。 从 $W=⌊\sqrt{area}⌋$ 向下找能整除的 $W$，则 $L=area/W$ 自动不小于 $W$，差值最小。 从平方根向下保证第一组因子就是最接近的一对。
     * 从整数平方根向下找因数，最坏 O(√n)，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0492.Construct%20the%20Rectangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] constructRectangle(int area) {
                int w = (int) Math.sqrt(area);
                while (area % w != 0) {
                    --w;
                }
                return new int[] {area / w, w};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(492, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":492,\"name\":\"constructRectangle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":[2,2]},{\"inputs\":[37],\"expected\":[37,1]},{\"inputs\":[122122],\"expected\":[427,286]}]}";
}
