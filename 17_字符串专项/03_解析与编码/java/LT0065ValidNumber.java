package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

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
 * LeetCode 65 · 有效数字 / Valid Number · Hard
 * 配套笔记  ../LT_0065_字符串专项_有效数字.md
 * 是否合法与转成数值不同，要识别符号小数点指数位置。
 * 手算样例 1（参数列表 → 参考结果）  ["0"] → true
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #473
 * https://leetcode.cn/problems/valid-number/
 * 分情况讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0065.Valid%20Number/README.md
 */
public class LT0065ValidNumber {
    public boolean isNumber(String s) {
        return new Method1.Solution().isNumber(s);
    }

    /**
     * 解法 1 · 分情况讨论
     * 有效数字由可选符号、整数或小数，以及可选指数组成，形态较多。字符串长度 $n ≤ 20$，用正则或语言自带的解析函数即可判定，但题目要求自行实现。 规则彼此约束：小数点不能出现在指数部分，`e` 或 `E` 前后均须有数字，指数仍可带符号，单独的 `.` 或 `+` 均不合法。因此从左至右扫描一遍即可：先处理开头的符号，再用 $dot$ 与 $e$ 分别限制小数点与指数至多出现一次，遇非法字符或位置立即返回。额外空间为常数。 首先，我们判断字符串是否以正负号开头，如果是，将指针 $i$ 向后移动一位。如果此时指针 $i$ 已经到达字符串末尾，说明字符串只有一个正负号，返回 `false`。 如果当前指针 $i$ 指向的字符是小数点，并且小数点后面没有数字，或者小数点后是一个 `e` 或 `E`，返回 `false`。 接着，我们用两个变量 $dot$ 和 $e$ 分别记录小数点和 `e` 或 `E` 的个数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0065.Valid%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isNumber(String s) {
                // 有效数字由可选符号、整数或小数，以及可选指数组成，形态较多。字符串长度 n \le 20，用正则或语言自带的解析函数即可判定，但题目要求自行实现。 规则彼此约束：小数点不能出现在指数部分，e 或 E 前后均须有数字，指数仍可带符号，单独的 . 或 + 均不合法。因此从左至右扫描一遍即可：先处理开头的符号，再用 dot 与 e 分别限制小数点与指数至多出现一次，遇非法字符或位置立即返回。额外空间为常数。
                int n = s.length();
                int i = 0;
                if (s.charAt(i) == '+' || s.charAt(i) == '-') {
                    ++i;
                }
                if (i == n) {
                    return false;
                }
                if (s.charAt(i) == '.'
                    && (i + 1 == n || s.charAt(i + 1) == 'e' || s.charAt(i + 1) == 'E')) {
                    return false;
                }
                int dot = 0, e = 0;
                for (int j = i; j < n; ++j) {
                    if (s.charAt(j) == '.') {
                        if (e > 0 || dot > 0) {
                            return false;
                        }
                        ++dot;
                    } else if (s.charAt(j) == 'e' || s.charAt(j) == 'E') {
                        if (e > 0 || j == i || j == n - 1) {
                            return false;
                        }
                        ++e;
                        if (s.charAt(j + 1) == '+' || s.charAt(j + 1) == '-') {
                            if (++j == n - 1) {
                                return false;
                            }
                        }
                    } else if (s.charAt(j) < '0' || s.charAt(j) > '9') {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(65, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":65,\"name\":\"isNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"0\"],\"expected\":true},{\"inputs\":[\"e\"],\"expected\":false},{\"inputs\":[\".\"],\"expected\":false}]}";
}
