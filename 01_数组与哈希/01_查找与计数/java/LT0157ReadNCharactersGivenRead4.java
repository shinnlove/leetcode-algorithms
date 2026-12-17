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
 * LeetCode 157 · 用 Read4 读取 N 个字符 / Read N Characters Given Read4 · Easy
 * 配套笔记  ../LT_0157_数组与哈希_用_Read4_读取_N_个字符.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc",4] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1394
 * https://leetcode.cn/problems/read-n-characters-given-read4/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0157.Read%20N%20Characters%20Given%20Read4/README.md
 */
public class LT0157ReadNCharactersGivenRead4 {
    public int read(char[] buf, int n) {
        return new Method1.Solution().read(buf, n);
    }

    /**
     * 解法 1 · 模拟
     * 只能通过 $read4$ 读文件，且本题 $read$ 只调用一次。需要的字符数可能不是 $4$ 的倍数，最后一次还可能不足 $4$ 个。循环调用 $read4$ 写入临时缓冲，再拷到目标，凑满 $n$ 或读到文件末尾即停。
     * 时间复杂度 O(n)。其中 n 为要读取的字符数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0157.Read%20N%20Characters%20Given%20Read4/README.md
     */
    public static class Method1 {
        /**
         * The read4 API is defined in the parent class Reader4.
         *     int read4(char[] buf4);
         */

        public static class Solution extends Reader4 {
            /**
             * @param buf Destination buffer
             * @param n   Number of characters to read
             * @return    The number of actual characters read
             */
            public int read(char[] buf, int n) {
                char[] buf4 = new char[4];
                int i = 0, v = 5;
                // 边界自测  令 v 恰好等于 4，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (v >= 4) {
                    v = read4(buf4);
                    for (int j = 0; j < v; ++j) {
                        buf[i++] = buf4[j];
                        if (i >= n) {
                            return n;
                        }
                    }
                }
                return i;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(157, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":157,\"name\":\"read\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",4],\"expected\":3},{\"inputs\":[\"abcde\",5],\"expected\":5},{\"inputs\":[\"abcdABCD1234\",12],\"expected\":12},{\"inputs\":[\"leetcode\",5],\"expected\":5}]}";
}
