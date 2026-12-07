package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 914 · 卡牌分组 / X of a Kind in a Deck of Cards · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1353
 * https://leetcode.cn/problems/x-of-a-kind-in-a-deck-of-cards/
 * 最大公约数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0914.X%20of%20a%20Kind%20in%20a%20Deck%20of%20Cards/README.md
 */
public class LT0914XOfAKindInADeckOfCards {
    public boolean hasGroupsSizeX(int[] deck) {
        return new Method1.Solution().hasGroupsSizeX(deck);
    }

    /**
     * 解法 1 · 最大公约数
     * 要把牌分成若干组，每组张数相同且组内牌面相同，组大小 $X≥ 2$。 $X$ 必须整除每一种牌的张数，故 $X$ 是所有频次的公约数。求这些频次的 $\gcd$，判断是否不小于 $2$。
     * 时间复杂度 O(n log M)，空间复杂度 O(n + log M)。其中 n 和 M 分别是数组 deck 的长度和数组 deck 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0914.X%20of%20a%20Kind%20in%20a%20Deck%20of%20Cards/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasGroupsSizeX(int[] deck) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : deck) {
                    cnt.merge(x, 1, Integer::sum);
                }
                int g = cnt.get(deck[0]);
                for (int x : cnt.values()) {
                    g = gcd(g, x);
                }
                return g >= 2;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(914, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":914,\"name\":\"hasGroupsSizeX\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,4,3,2,1]],\"expected\":true},{\"inputs\":[[1,1,1,2,2,2,3,3]],\"expected\":false}]}";
}
