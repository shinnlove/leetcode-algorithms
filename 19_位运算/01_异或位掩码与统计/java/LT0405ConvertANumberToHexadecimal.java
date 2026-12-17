package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 405 · 数字转换为十六进制数 / Convert a Number to Hexadecimal · Easy
 * 配套笔记  ../LT_0405_位运算_数字转换为十六进制数.md
 * 手算样例 1（参数列表 → 参考结果）  [26] → "1a"
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #993
 * https://leetcode.cn/problems/convert-a-number-to-hexadecimal/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0405.Convert%20a%20Number%20to%20Hexadecimal/README.md
 */
public class LT0405ConvertANumberToHexadecimal {
    public String toHex(int num) {
        return new Method1.Solution().toHex(num);
    }

    /**
     * 解法 1 · 依次提取十六进制数位
     * 补码 $32$ 位整数转十六进制，负数亦按位解释。逐位模拟十进制转码需要处理符号，不如直接按 $4$ 位一组取出。 从高到低共 $8$ 组，每组与 `0xF` 得到 $0$– $15$，再映射到字符表。跳过尚未写出的前导零； $0$ 单独返回。 从高位开始扫描，才能在不反转缓冲区的前提下丢掉前导零。
     * b 位机器整数每次取 4 位，时间 O(b)，输出 O(b)，除结果外辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0405.Convert%20a%20Number%20to%20Hexadecimal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String toHex(int num) {
                if (num == 0) {
                    return "0";
                }
                StringBuilder sb = new StringBuilder();
                while (num != 0) {
                    int x = num & 15;
                    // 边界自测  令 x 恰好等于 10，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x < 10) {
                        sb.append(x);
                    } else {
                        sb.append((char) (x - 10 + 'a'));
                    }
                    num >>>= 4;
                }
                return sb.reverse().toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(405, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":405,\"name\":\"toHex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[26],\"expected\":\"1a\"},{\"inputs\":[-1],\"expected\":\"ffffffff\"}]}";
}
