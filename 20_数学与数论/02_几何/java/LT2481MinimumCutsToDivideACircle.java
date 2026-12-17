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
 * LeetCode 2481 · 分割圆的最少切割次数 / Minimum Cuts to Divide a Circle · Easy
 * 配套笔记  ../LT_2481_数学与数论_分割圆的最少切割次数.md
 * 手算样例 1（参数列表 → 参考结果）  [4] → 2
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1501
 * https://leetcode.cn/problems/minimum-cuts-to-divide-a-circle/
 * 分类讨论、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2481.Minimum%20Cuts%20to%20Divide%20a%20Circle/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2481.%20Minimum%20Cuts%20to%20Divide%20a%20Circle
 */
public class LT2481MinimumCutsToDivideACircle {
    public int numberOfCuts(int n) {
        return new Method1.Solution().numberOfCuts(n);
    }

    public int numberOfCutsV2(int n) {
        return new Method2.Solution().numberOfCuts(n);
    }

    /**
     * 解法 1 · 分类讨论
     * 一刀是一条过圆心的直径方向。一块扇形不需要切割； $n$ 为奇数时没有两条半径共线，需要 $n$ 刀； $n$ 为偶数时可两两共线，只需 $n/2$ 刀。按奇偶分类即可。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2481.Minimum%20Cuts%20to%20Divide%20a%20Circle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfCuts(int n) {
                return n > 1 && n % 2 == 1 ? n : n >> 1;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2481.%20Minimum%20Cuts%20to%20Divide%20a%20Circle
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfCuts(int n) {
            if (n == 1)
              return 0;
            return n % 2 == 0 ? n / 2 : n;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2481, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2481,\"name\":\"numberOfCuts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":2},{\"inputs\":[3],\"expected\":3}]}";
}
