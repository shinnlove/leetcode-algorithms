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
 * LeetCode 858 · 镜面反射 / Mirror Reflection · Medium
 * 配套笔记  ../LT_0858_数学与数论_镜面反射.md
 * 手算样例 1（参数列表 → 参考结果）  [2,1] → 2
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1772
 * https://leetcode.cn/problems/mirror-reflection/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0858.Mirror%20Reflection/README.md
 */
public class LT0858MirrorReflection {
    public int mirrorReflection(int p, int q) {
        return new Method1.Solution().mirrorReflection(p, q);
    }

    /**
     * 解法 1 · 数学
     * 光线在正方形房间内反射，可展成网格上的直线，首次碰到的受体对应「横向奇数/偶数个房间、纵向奇数/偶数个房间」。 约去 $p,q$ 的最大公因数后看二者奇偶：同奇则受体 $1$，横奇纵偶为 $0$，横偶纵奇为 $2$。
     * 时间复杂度 O(log p)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0858.Mirror%20Reflection/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int mirrorReflection(int p, int q) {
                int g = gcd(p, q);
                p = (p / g) % 2;
                q = (q / g) % 2;
                if (p == 1 && q == 1) {
                    return 1;
                }
                return p == 1 ? 0 : 2;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(858, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":858,\"name\":\"mirrorReflection\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,1],\"expected\":2}]}";
}
