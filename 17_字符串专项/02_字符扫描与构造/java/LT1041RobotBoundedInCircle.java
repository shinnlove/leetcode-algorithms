package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1041 · 困于环中的机器人 / Robot Bounded In Circle · Medium
 * 配套笔记  ../LT_1041_字符串专项_困于环中的机器人.md
 * 手算样例 1（参数列表 → 参考结果）  ["GGLLGG"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1252
 * https://leetcode.cn/problems/robot-bounded-in-circle/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1041.Robot%20Bounded%20In%20Circle/README.md
 */
public class LT1041RobotBoundedInCircle {
    public boolean isRobotBounded(String instructions) {
        return new Method1.Solution().isRobotBounded(instructions);
    }

    /**
     * 解法 1 · 模拟
     * 指令可无限重复，不能真的走无限步。一轮之后机器人的位移与朝向完全决定以后是否循环：若已回到原点，或朝向不再向北，则反复执行会在平面上转圈。 用 $k\in[0,3]$ 表示北南西东，数组 $dist$ 记录四个方向走了多少步。左加一、右加三，前进累加当前方向。 一轮结束时南北相等且东西相等，或 $k\neq 0$，即判定为有界。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为指令字符串 instructions 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1041.Robot%20Bounded%20In%20Circle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isRobotBounded(String instructions) {
                int k = 0;
                int[] dist = new int[4];
                for (int i = 0; i < instructions.length(); ++i) {
                    char c = instructions.charAt(i);
                    if (c == 'L') {
                        k = (k + 1) % 4;
                    } else if (c == 'R') {
                        k = (k + 3) % 4;
                    } else {
                        // dist 以 k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++dist[k];
                    }
                }
                return (dist[0] == dist[2] && dist[1] == dist[3]) || (k != 0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1041, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1041,\"name\":\"isRobotBounded\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"GGLLGG\"],\"expected\":true},{\"inputs\":[\"GG\"],\"expected\":false},{\"inputs\":[\"GL\"],\"expected\":true}]}";
}
