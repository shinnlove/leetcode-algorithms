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
 * LeetCode 2739 · 总行驶距离 / Total Distance Traveled · Easy
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1601
 * https://leetcode.cn/problems/total-distance-traveled/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2739.Total%20Distance%20Traveled/README.md
 */
public class LT2739TotalDistanceTraveled {
    public int distanceTraveled(int mainTank, int additionalTank) {
        return new Method1.Solution().distanceTraveled(mainTank, additionalTank);
    }

    /**
     * 解法 1 · 模拟
     * 主油箱每消耗 $5$ 升且副油箱非空时补 $1$ 升，每升行驶 $10$ 公里。油量上限有限，模拟每次消耗一升即可，不必推导闭式。 循环消耗主油箱：里程加 $10$，每第五次且副箱仍有油时把一升移入主箱，直到主箱为空。
     * 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别是主油箱和副油箱中的燃料数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2739.Total%20Distance%20Traveled/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int distanceTraveled(int mainTank, int additionalTank) {
                int ans = 0, cur = 0;
                while (mainTank > 0) {
                    cur++;
                    ans += 10;
                    mainTank--;
                    if (cur % 5 == 0 && additionalTank > 0) {
                        additionalTank--;
                        mainTank++;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2739, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2739,\"name\":\"distanceTraveled\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,10],\"expected\":60},{\"inputs\":[1,2],\"expected\":10}]}";
}
