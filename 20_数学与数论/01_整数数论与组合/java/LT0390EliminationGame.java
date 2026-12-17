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
 * LeetCode 390 · 消除游戏 / Elimination Game · Medium
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1590
 * https://leetcode.cn/problems/elimination-game/
 * 题解实现、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0390.Elimination%20Game/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/390.%20Elimination%20Game
 */
public class LT0390EliminationGame {
    public int lastRemaining(int n) {
        return new Method1.Solution().lastRemaining(n);
    }

    public int lastRemainingV2(int n) {
        return new Method2.Solution().lastRemaining(n);
    }

    /**
     * 解法 1 · 按消去方向更新首项与步长
     * 从 $1\ldots n$ 交替从左、从右每隔一个删除，求最后剩下的数。模拟链表为 $O(n)$，而 $n$ 达 $10^9$。每轮长度减半，首尾与步长有闭式。 维护当前区间首 $a1$、尾 $an$、步长与剩余个数。从左删则首一定右移；从右删且长度为奇时首也右移。尾对称更新。剩一个时返回 $a1$。
     * n 每轮减半，O(log(n+1)) 时间；迭代版辅助 O(1)，递归版 O(log(n+1))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0390.Elimination%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lastRemaining(int n) {
                int a1 = 1, an = n, step = 1;
                for (int i = 0, cnt = n; cnt > 1; cnt >>= 1, step <<= 1, ++i) {
                    if (i % 2 == 1) {
                        an -= step;
                        if (cnt % 2 == 1) {
                            a1 += step;
                        }
                    } else {
                        a1 += step;
                        if (cnt % 2 == 1) {
                            an -= step;
                        }
                    }
                }
                return a1;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return n == 1 ? 1 : 2 * (1 + n / 2 - lastRemaining(n / 2))` 给出了这一版最终取值的位置。
     * 时间 O(log n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/390.%20Elimination%20Game
     */
    public static class Method2 {
        public static class Solution {
          public int lastRemaining(int n) {
            return n == 1 ? 1 : 2 * (1 + n / 2 - lastRemaining(n / 2));
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(390, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":390,\"name\":\"lastRemaining\",\"systemdesign\":false,\"examples\":[{\"inputs\":[9],\"expected\":6},{\"inputs\":[1],\"expected\":1}]}";
}
