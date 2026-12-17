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
 * LeetCode 657 · 机器人能否返回原点 / Robot Return to Origin · Easy
 * 配套笔记  ../LT_0657_字符串专项_机器人能否返回原点.md
 * 维护坐标：判断移动序列是否回到原点，只需净位移为零。   维护坐标 (x,y)，按 `UDLR` 加减，最后看是否都为 0。
 * 手算样例 1（参数列表 → 参考结果）  ["UD"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1004
 * https://leetcode.cn/problems/robot-return-to-origin/
 * 维护坐标
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0657.Robot%20Return%20to%20Origin/README.md
 */
public class LT0657RobotReturnToOrigin {
    public boolean judgeCircle(String moves) {
        return new Method1.Solution().judgeCircle(moves);
    }

    /**
     * 解法 1 · 维护坐标
     * 判断移动序列是否回到原点，只需净位移为零。 维护坐标 $(x,y)$，按 `UDLR` 加减，最后看是否都为 $0$。 我们可以维护一个坐标 $(x, y)$，分别表示机器人在水平方向和竖直方向上的移动。 遍历字符串 $moves$，根据当前字符的不同，更新坐标 $(x, y)$： - 如果当前字符是 `'U'`，则 $y$ 加 $1$； - 如果当前字符是 `'D'`，则 $y$ 减 $1$； - 如果当前字符是 `'L'`，则 $x$ 减 $1$； - 如果当前字符是 `'R'`，则 $x$ 加 $1$。 最后，判断 $x$ 和 $y$ 是否都为 $0$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 moves 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0657.Robot%20Return%20to%20Origin/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean judgeCircle(String moves) {
                int x = 0, y = 0;
                for (char c : moves.toCharArray()) {
                    switch (c) {
                        case 'U': y++; break;
                        case 'D': y--; break;
                        case 'L': x--; break;
                        case 'R': x++; break;
                    }
                }
                return x == 0 && y == 0;
            }
        }
    }


    /**
     * 解法 2 · 字符编码表实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0657_robot_return_to_origin/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean judgeCircle(String moves) {
                int[] map = new int[26];
                for (char c : moves.toCharArray()) {
                    // map 以 c - 'A' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    map[c - 'A']++;
                }
                return map['U' - 'A'] == map['D' - 'A'] && map['L' - 'A'] == map['R' - 'A'];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(657, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":657,\"name\":\"judgeCircle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"UD\"],\"expected\":true},{\"inputs\":[\"LL\"],\"expected\":false}]}";
}
