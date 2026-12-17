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
 * LeetCode 1165 · 单行键盘 / Single-Row Keyboard · Easy
 * 配套笔记  ../LT_1165_数组与哈希_单行键盘.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcdefghijklmnopqrstuvwxyz","cba"] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1915
 * https://leetcode.cn/problems/single-row-keyboard/
 * 哈希表或数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1165.Single-Row%20Keyboard/README.md
 */
public class LT1165SingleRowKeyboard {
    public int calculateTime(String keyboard, String word) {
        return new Method1.Solution().calculateTime(keyboard, word);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 每次移动代价是键盘上两字符下标之差的绝对值。先把键盘字符映射到位置，再从下标 $0$ 起依次累加 $|pos[c]-i|$ 并更新手指位置。不必每次在键盘串里线性查找。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 word 的长度；而 C 为字符集大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1165.Single-Row%20Keyboard/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int calculateTime(String keyboard, String word) {
                int[] pos = new int[26];
                for (int i = 0; i < 26; ++i) {
                    pos[keyboard.charAt(i) - 'a'] = i;
                }
                int ans = 0, i = 0;
                for (int k = 0; k < word.length(); ++k) {
                    int j = pos[word.charAt(k) - 'a'];
                    // 本轮对 ans 的贡献是 Math.abs(i - j)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += Math.abs(i - j);
                    i = j;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1165.java
     */
    public static class Method2 {
        public static class Solution {
        public int calculateTime(String keyboard, String word) {
            int time = 0;
            int fromIndex = 0;
            for (char c : word.toCharArray()) {
                // 样例 1 中，观察本行执行后 fingerMoves 的变化（节选）  2 → 1 → 1。
                int fingerMoves = Math.abs(fromIndex - keyboard.indexOf(c));
                fromIndex = keyboard.indexOf(c);
                time += fingerMoves;
            }
            return time;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1165, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1165,\"name\":\"calculateTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcdefghijklmnopqrstuvwxyz\",\"cba\"],\"expected\":4},{\"inputs\":[\"pqrstuvwxyzabcdefghijklmno\",\"leetcode\"],\"expected\":73}]}";
}
