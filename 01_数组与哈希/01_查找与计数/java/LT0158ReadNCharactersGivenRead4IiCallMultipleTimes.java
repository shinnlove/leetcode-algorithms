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
 * LeetCode 158 · 用 Read4 读取 N 个字符 II - 多次调用 / Read N Characters Given read4 II - Call Multiple Times · Hard
 * 配套笔记  ../LT_0158_数组与哈希_用_Read4_读取_N_个字符_II_-_多次调用.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc",[1,2,1]] → [1,2,0]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1366
 * https://leetcode.cn/problems/read-n-characters-given-read4-ii-call-multiple-times/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0158.Read%20N%20Characters%20Given%20read4%20II%20-%20Call%20Multiple%20Times/README.md
 */
public class LT0158ReadNCharactersGivenRead4IiCallMultipleTimes {
    public int read(char[] buf, int n) {
        return new Method1.Solution().read(buf, n);
    }

    /**
     * 解法 1 · 模拟
     * 与上一题不同， $read$ 会被多次调用，上次 $read4$ 多读的字符不能丢。把 $4$ 格缓冲以及已用下标、实际长度做成实例状态：缓冲耗尽再调用 $read4$，否则先消费残留。多次调用之间文件指针只前进一次。
     * 读 n 个字符的调用耗时 O(n+1)，跨调用缓存最多 4 个字符，O(1) 辅助空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0158.Read%20N%20Characters%20Given%20read4%20II%20-%20Call%20Multiple%20Times/README.md
     */
    public static class Method1 {
        /**
         * The read4 API is defined in the parent class Reader4.
         *     int read4(char[] buf4);
         */

        public static class Solution extends Reader4 {
            private char[] buf4 = new char[4];
            private int i;
            private int size;

            /**
             * @param buf Destination buffer
             * @param n   Number of characters to read
             * @return    The number of actual characters read
             */
            public int read(char[] buf, int n) {
                int j = 0;
                // 1. 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (j < n) {
                    if (i == size) {
                        // 2. 样例 1 中，观察本行执行后 size 的变化（节选）  3 → 0。
                        size = read4(buf4);
                        i = 0;
                        if (size == 0) {
                            break;
                        }
                    }
                    while (j < n && i < size) {
                        buf[j++] = buf4[i++];
                    }
                }
                return j;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(158, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":158,\"name\":\"read\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",[1,2,1]],\"expected\":[1,2,0]},{\"inputs\":[\"abc\",[4,1]],\"expected\":[3,0]}]}";
}
