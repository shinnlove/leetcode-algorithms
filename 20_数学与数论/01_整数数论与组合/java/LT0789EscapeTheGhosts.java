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
 * LeetCode 789 · 逃脱阻碍者 / Escape The Ghosts · Medium
 * 配套笔记  ../LT_0789_数学与数论_逃脱阻碍者.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,3]],[0,1]] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #2000
 * https://leetcode.cn/problems/escape-the-ghosts/
 * 曼哈顿距离
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0789.Escape%20The%20Ghosts/README.md
 */
public class LT0789EscapeTheGhosts {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        return new Method1.Solution().escapeGhosts(ghosts, target);
    }

    /**
     * 解法 1 · 曼哈顿距离
     * 你与鬼魂同时移动，问能否先到终点且不被抓。若某鬼到终点的曼哈顿距离不大于你的，它可以在终点或途中拦截。 因此只需你到终点的距离严格小于每一个鬼到终点的距离。你从原点出发。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为阻碍者的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0789.Escape%20The%20Ghosts/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean escapeGhosts(int[][] ghosts, int[] target) {
                int tx = target[0], ty = target[1];
                for (var g : ghosts) {
                    int x = g[0], y = g[1];
                    if (Math.abs(tx - x) + Math.abs(ty - y) <= Math.abs(tx) + Math.abs(ty)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0789_escape_the_ghosts/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean escapeGhosts(int[][] ghosts, int[] target) {
                int[] currPos = {0, 0};
                int selfDist = getDist(currPos, target);
                for (int[] ghost : ghosts) {
                    int ghostDist = getDist(ghost, target);
                    // 边界自测  令 ghostDist 恰好等于 selfDist，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (ghostDist <= selfDist) {
                        return false;
                    }
                }
                return true;
            }

            private int getDist(int[] p1, int[] p2) {
                return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(789, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":789,\"name\":\"escapeGhosts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0],[0,3]],[0,1]],\"expected\":true},{\"inputs\":[[[1,0]],[2,0]],\"expected\":false},{\"inputs\":[[[2,0]],[1,0]],\"expected\":false}]}";
}
