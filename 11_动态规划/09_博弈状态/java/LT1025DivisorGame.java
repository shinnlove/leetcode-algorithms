package com.shinnlove.springall.algorithm.leetcode.dp_11.game;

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
 * LeetCode 1025 · 除数博弈 / Divisor Game · Easy
 * 配套笔记  ../LT_1025_动态规划_除数博弈.md
 * 手算样例 1（参数列表 → 参考结果）  [2] → true
 * 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
 * 11_动态规划 / 09_博弈状态 · 全局 #599
 * https://leetcode.cn/problems/divisor-game/
 * 数学归纳法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1025.Divisor%20Game/README.md
 */
public class LT1025DivisorGame {
    public boolean divisorGame(int n) {
        return new Method1.Solution().divisorGame(n);
    }

    /**
     * 解法 1 · 数学归纳法
     * $n≤ 1000$，可用 DP 记录每个剩余值的胜负：存在一种 $x$ 使对手面对必败态则先手胜。观察小值可知奇数先手败、偶数先手胜，随后可用归纳确认。 奇数的真因数仍为奇数，减去后留给对手偶数；偶数总能减 $1$ 留给对手奇数。因此胜负完全由 $n$ 的奇偶决定。 返回 $n$ 为偶数即可，不必再做递推。 - 当 $n=1$，先手败 - 当 $n=2$，先手拿 $1$，剩下 $1$，后手败，先手胜 - 当 $n=3$，先手拿 $1$，剩下 $2$，后手胜，先手败 - 当 $n=4$，先手拿 $1$，剩下 $3$，后手败，先手胜 - ... 猜想，当 $n$ 为奇数时，先手败；当 $n$ 为偶数时，先手胜。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1025.Divisor%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean divisorGame(int n) {
                return n % 2 == 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1025, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1025,\"name\":\"divisorGame\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":true},{\"inputs\":[3],\"expected\":false}]}";
}
