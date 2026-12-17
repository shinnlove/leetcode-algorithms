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
 * LeetCode 3516 · 找到最近的人 / Find Closest Person · Easy
 * 配套笔记  ../LT_3516_数学与数论_找到最近的人.md
 * 手算样例 1（参数列表 → 参考结果）  [2,7,4] → 1
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1175
 * https://leetcode.cn/problems/find-closest-person/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3516.Find%20Closest%20Person/README.md
 */
public class LT3516FindClosestPerson {
    public int findClosest(int x, int y, int z) {
        return new Method1.Solution().findClosest(x, y, z);
    }

    /**
     * 解法 1 · 数学
     * 三人在数轴上以相同速度移动，先到达 $z$ 的人由距离决定。比较 $|x-z|$ 与 $|y-z|$ 即可区分先到、同时或第二人先到。 无需模拟时间轴，常数时间给出 $0$、 $1$ 或 $2$。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3516.Find%20Closest%20Person/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findClosest(int x, int y, int z) {
                int a = Math.abs(x - z);
                int b = Math.abs(y - z);
                return a == b ? 0 : (a < b ? 1 : 2);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3516, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3516,\"name\":\"findClosest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,7,4],\"expected\":1},{\"inputs\":[2,5,6],\"expected\":2},{\"inputs\":[1,5,3],\"expected\":0}]}";
}
