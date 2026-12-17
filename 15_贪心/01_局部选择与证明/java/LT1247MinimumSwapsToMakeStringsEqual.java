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
 * LeetCode 1247 · 交换字符使得字符串相同 / Minimum Swaps to Make Strings Equal · Medium
 * 配套笔记  ../LT_1247_贪心_交换字符使得字符串相同.md
 * 手算样例 1（参数列表 → 参考结果）  ["xx","yy"] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1758
 * https://leetcode.cn/problems/minimum-swaps-to-make-strings-equal/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1247.Minimum%20Swaps%20to%20Make%20Strings%20Equal/README.md
 */
public class LT1247MinimumSwapsToMakeStringsEqual {
    public int minimumSwap(String s1, String s2) {
        return new Method1.Solution().minimumSwap(s1, s2);
    }

    /**
     * 解法 1 · 贪心
     * 对应位置相同则无需交换。错位只有 $xy$ 与 $yx$ 两种。两次同类错位一次交换即可对调；一奇一偶的一对需要两次交换；总数为奇数则无解。 统计两类个数，奇偶性不合法返回 $-1$，否则答案为各自折半再加上至多一对跨类交换。贪心配对不依赖具体位置。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s_1 和 s_2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1247.Minimum%20Swaps%20to%20Make%20Strings%20Equal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumSwap(String s1, String s2) {
                int xy = 0, yx = 0;
                for (int i = 0; i < s1.length(); ++i) {
                    char a = s1.charAt(i), b = s2.charAt(i);
                    // 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a < b) {
                        ++xy;
                    }
                    if (a > b) {
                        ++yx;
                    }
                }
                if ((xy + yx) % 2 == 1) {
                    return -1;
                }
                return xy / 2 + yx / 2 + xy % 2 + yx % 2;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1247, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1247,\"name\":\"minimumSwap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"xx\",\"yy\"],\"expected\":1},{\"inputs\":[\"xy\",\"yx\"],\"expected\":2},{\"inputs\":[\"xx\",\"xy\"],\"expected\":-1}]}";
}
