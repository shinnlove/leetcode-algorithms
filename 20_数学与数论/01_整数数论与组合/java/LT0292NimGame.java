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
 * LeetCode 292 · Nim 游戏 / Nim Game · Easy
 * 配套笔记  ../LT_0292_数学与数论_Nim_游戏.md
 * 每轮一至三枚，四的倍数是必败态。
 * 手算样例 1（参数列表 → 参考结果）  [4] → false
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #487
 * https://leetcode.cn/problems/nim-game/
 * 找规律
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0292.Nim%20Game/README.md
 */
public class LT0292NimGame {
    public boolean canWinNim(int n) {
        return new Method1.Solution().canWinNim(n);
    }

    /**
     * 解法 1 · 找规律
     * 每次可取 $1$ 到 $3$ 块，谁面对 $4$ 的倍数都无法一次取完，对手总能补到 $4$。因此先手获胜当且仅当 $n$ 不能被 $4$ 整除。 第一个得到 $4$ 的倍数（即 $n$ 能被 $4$ 整除）的将会输掉比赛。 证明： 1. 当 $n \lt 4$ 时，第一个玩家可以直接拿走所有的石头，所以第一个玩家将会赢得比赛。 1. 当 $n = 4$，无论第一个玩家选择 $1, 2, 3$ 哪个数字，第二个玩家总能选择剩下的数字，所以第一个玩家将会输掉比赛。 1. 当 $4 \lt n \lt 8$ 时，即 $n = 5, 6, 7$，第一个玩家可以相应地将数字减少为 $4$，那么 $4$ 这个死亡数字给到了第二个玩家，第二个玩家将会输掉比赛。 1. 当 $n = 8$，无论第一个玩家选择 $1, 2, 3$ 哪个数字，都会把 $4 \lt n \lt 8$ 的数字留给第二个，所以第一个玩家将会输掉比赛。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0292.Nim%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canWinNim(int n) {
                return n % 4 != 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(292, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":292,\"name\":\"canWinNim\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":false},{\"inputs\":[1],\"expected\":true},{\"inputs\":[2],\"expected\":true}]}";
}
