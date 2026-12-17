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
 * LeetCode 67 · 二进制求和 / Add Binary · Medium
 * 配套笔记  ../LT_0067_字符串专项_二进制求和.md
 * 二进制逐位加法，进位按二分解。
 * 手算样例 1（参数列表 → 参考结果）  ["11","1"] → "100"
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #138
 * https://leetcode.cn/problems/add-binary/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0067.Add%20Binary/README.md
 */
public class LT0067AddBinary {
    public String addBinary(String a, String b) {
        return new Method1.Solution().addBinary(a, b);
    }

    /**
     * 解法 1 · 模拟
     * 二进制串长度可达 $10^4$，不能转换成普通整数再相加。 两串长度可能不同，最高位仍可能再产生进位，这与十进制竖式相同。为此从低位对齐向高位累加，用 $carry$ 记录进位；两个指针自末尾同步前移，缺位视为 $0$，循环条件同时包含 $carry$，使最后多出的进位也会写入答案。 我们用一个变量 $carry$ 记录当前的进位，用两个指针 $i$ 和 $j$ 分别指向 $a$ 和 $b$ 的末尾，从末尾到开头逐位相加即可。
     * 时间复杂度 O(max(m, n))，空间复杂度 O(max(m, n))。其中 m 和 n 分别为字符串 a 和 b 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0067.Add%20Binary/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String addBinary(String a, String b) {
                StringBuilder sb = new StringBuilder();
                // 1. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = a.length() - 1, j = b.length() - 1;
                for (int carry = 0; i >= 0 || j >= 0 || carry > 0; --i, --j) {
                    // 2. 样例 1 中，观察本行执行后 carry 的变化（节选）  2 → 2 → 1。
                    carry += (i >= 0 ? a.charAt(i) - '0' : 0) + (j >= 0 ? b.charAt(j) - '0' : 0);
                    sb.append(carry % 2);
                    carry /= 2;
                }
                return sb.reverse().toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(67, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":67,\"name\":\"addBinary\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"11\",\"1\"],\"expected\":\"100\"},{\"inputs\":[\"1010\",\"1011\"],\"expected\":\"10101\"}]}";
}
