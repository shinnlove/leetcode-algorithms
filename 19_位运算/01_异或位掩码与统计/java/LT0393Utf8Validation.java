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
 * LeetCode 393 · UTF-8 编码验证 / UTF-8 Validation · Medium
 * 配套笔记  ../LT_0393_位运算_UTF-8_编码验证.md
 * 手算样例 1（参数列表 → 参考结果）  [[197,130,1]] → true
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1278
 * https://leetcode.cn/problems/utf-8-validation/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0393.UTF-8%20Validation/README.md
 */
public class LT0393Utf8Validation {
    public boolean validUtf8(int[] data) {
        return new Method1.Solution().validUtf8(data);
    }

    /**
     * 解法 1 · 一次遍历
     * 校验整数数组是否为合法 UTF-8 字节流。需按首字节的前缀确定后续 $10$ 开头的个数。一次扫描即可。 $cnt$ 为仍待匹配的续字节。续字节须 `10xxxxxx`；否则按前缀判 $1$– $4$ 字节首部并设置 $cnt$。结束时 $cnt$ 须为 $0$，中途不符则失败。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 data 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0393.UTF-8%20Validation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean validUtf8(int[] data) {
                int cnt = 0;
                for (int v : data) {
                    // 边界自测  令 cnt 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (cnt > 0) {
                        if (v >> 6 != 0b10) {
                            return false;
                        }
                        --cnt;
                    } else if (v >> 7 == 0) {
                        cnt = 0;
                    } else if (v >> 5 == 0b110) {
                        cnt = 1;
                    } else if (v >> 4 == 0b1110) {
                        cnt = 2;
                    } else if (v >> 3 == 0b11110) {
                        cnt = 3;
                    } else {
                        return false;
                    }
                }
                return cnt == 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(393, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":393,\"name\":\"validUtf8\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[197,130,1]],\"expected\":true},{\"inputs\":[[235,140,4]],\"expected\":false}]}";
}
