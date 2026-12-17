package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 696 · 计数二进制子串 / Count Binary Substrings · Easy
 * 配套笔记  ../LT_0696_双指针_计数二进制子串.md
 * 相邻 0/1 段贡献为两段长度较小值。
 * 手算样例 1（参数列表 → 参考结果）  ["00110011"] → 6
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #436
 * https://leetcode.cn/problems/count-binary-substrings/
 * 遍历计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0696.Count%20Binary%20Substrings/README.md
 */
public class LT0696CountBinarySubstrings {
    public int countBinarySubstrings(String s) {
        return new Method1.Solution().countBinarySubstrings(s);
    }

    /**
     * 解法 1 · 遍历计数
     * 统计由连续相同 $0$ 与连续相同 $1$ 组成、且两段长度相等的子串。枚举所有子串是平方级。 按连续段切分，相邻两段能贡献 $min(pre,cur)$ 个合法子串。扫完所有段即可。 我们可以遍历字符串 $s$，用一个变量 $pre$ 记录上一个连续字符的数量，另一个变量 $cur$ 记录当前连续字符的数量。那么以当前字符结尾的满足条件的子串数量为 $min(pre, cur)$。我们将 $min(pre, cur)$ 累加到答案中，并将 $cur$ 的值赋给 $pre$，继续遍历字符串 $s$ 直到结束。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0696.Count%20Binary%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countBinarySubstrings(String s) {
                int n = s.length();
                int ans = 0;
                int i = 0;
                int pre = 0;
                // 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    int j = i + 1;
                    while (j < n && s.charAt(j) == s.charAt(i)) {
                        j++;
                    }
                    int cur = j - i;
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 4 → 6。
                    ans += Math.min(pre, cur);
                    pre = cur;
                    i = j;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(696, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":696,\"name\":\"countBinarySubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"00110011\"],\"expected\":6},{\"inputs\":[\"10101\"],\"expected\":4},{\"inputs\":[\"001\"],\"expected\":1},{\"inputs\":[\"110\"],\"expected\":1},{\"inputs\":[\"000\"],\"expected\":0},{\"inputs\":[\"1010\"],\"expected\":3},{\"inputs\":[\"11100\"],\"expected\":2},{\"inputs\":[\"000000\"],\"expected\":0},{\"inputs\":[\"10010\"],\"expected\":3},{\"inputs\":[\"0\"],\"expected\":0},{\"inputs\":[\"011110\"],\"expected\":2},{\"inputs\":[\"100110111\"],\"expected\":5},{\"inputs\":[\"110000110\"],\"expected\":5},{\"inputs\":[\"0000001\"],\"expected\":1},{\"inputs\":[\"0010101\"],\"expected\":5},{\"inputs\":[\"1101011\"],\"expected\":4},{\"inputs\":[\"01\"],\"expected\":1},{\"inputs\":[\"001110\"],\"expected\":3},{\"inputs\":[\"1101111\"],\"expected\":2},{\"inputs\":[\"1001\"],\"expected\":2},{\"inputs\":[\"101000110\"],\"expected\":6},{\"inputs\":[\"100100\"],\"expected\":3},{\"inputs\":[\"0111\"],\"expected\":1},{\"inputs\":[\"000110001\"],\"expected\":5},{\"inputs\":[\"111100\"],\"expected\":2},{\"inputs\":[\"0101111\"],\"expected\":3},{\"inputs\":[\"10110\"],\"expected\":3},{\"inputs\":[\"01110\"],\"expected\":2},{\"inputs\":[\"1010\"],\"expected\":3},{\"inputs\":[\"01\"],\"expected\":1},{\"inputs\":[\"011100101\"],\"expected\":6},{\"inputs\":[\"111011\"],\"expected\":2},{\"inputs\":[\"11001\"],\"expected\":3},{\"inputs\":[\"0010110\"],\"expected\":4}]}";
}
