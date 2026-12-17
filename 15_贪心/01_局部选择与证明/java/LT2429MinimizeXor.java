package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2429 · 最小异或 / Minimize XOR · Medium
 * 配套笔记  ../LT_2429_贪心_最小异或.md
 * 手算样例 1（参数列表 → 参考结果）  [3,5] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1558
 * https://leetcode.cn/problems/minimize-xor/
 * 贪心 + 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2429.Minimize%20XOR/README.md
 */
public class LT2429MinimizeXor {
    public int minimizeXor(int num1, int num2) {
        return new Method1.Solution().minimizeXor(num1, num2);
    }

    /**
     * 解法 1 · 贪心 + 位运算
     * $x$ 的置位数必须等于 $num2$，并与 $num1$ 的异或尽量小，即尽量让 $x$ 在高位上对齐 $num1$ 的 $1$。置位数至多 $31$，可按位贪心。 先从高到低占用 $num1$ 已有的 $1$；若名额仍剩，再从低到高填 $num1$ 为 $0$ 的位，以免抬高异或结果。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为 num1 和 num2 的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2429.Minimize%20XOR/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimizeXor(int num1, int num2) {
                int cnt = Integer.bitCount(num2);
                int x = 0;
                for (int i = 30; i >= 0 && cnt > 0; --i) {
                    if ((num1 >> i & 1) == 1) {
                        x |= 1 << i;
                        --cnt;
                    }
                }
                for (int i = 0; cnt > 0; ++i) {
                    if ((num1 >> i & 1) == 0) {
                        x |= 1 << i;
                        --cnt;
                    }
                }
                return x;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2429, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2429,\"name\":\"minimizeXor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,5],\"expected\":3},{\"inputs\":[1,12],\"expected\":3}]}";
}
