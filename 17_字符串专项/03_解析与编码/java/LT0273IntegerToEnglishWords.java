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
 * LeetCode 273 · 整数转换英文表示 / Integer to English Words · Hard
 * 配套笔记  ../LT_0273_字符串专项_整数转换英文表示.md
 * 按千为单位分组生成英文数字。
 * 手算样例 1（参数列表 → 参考结果）  [123] → "One Hundred Twenty Three"
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #420
 * https://leetcode.cn/problems/integer-to-english-words/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0273.Integer%20to%20English%20Words/README.md
 */
public class LT0273IntegerToEnglishWords {
    public String numberToWords(int num) {
        return new Method1.Solution().numberToWords(num);
    }

    /**
     * 解法 1 · 三位一组转英文
     * 英文读法按千分位分组：Billion、Million、Thousand。每组至多三位数，可用二十以内、整十与 Hundred 拼出。 $0$ 单独返回 Zero；从高到低取每组非零块，调用 $transfer$ 后再接单位。
     * 按三位一组递归展开，时间 O(d)，结果和递归占 O(d)，d 为十进制位数。题面 32 位时均有固定上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0273.Integer%20to%20English%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String[] lt20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight",
                "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
                "Seventeen", "Eighteen", "Nineteen"};
            private String[] tens
                = {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
            private String[] thousands = {"Billion", "Million", "Thousand", ""};

            public String numberToWords(int num) {
                if (num == 0) {
                    return "Zero";
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 1000000000, j = 0; i > 0; i /= 1000, ++j) {
                    if (num / i == 0) {
                        continue;
                    }
                    sb.append(transfer(num / i)).append(thousands[j]).append(' ');
                    num %= i;
                }
                return sb.toString().trim();
            }

            private String transfer(int num) {
                if (num == 0) {
                    return "";
                }
                // 边界自测  令 num 恰好等于 20，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (num < 20) {
                    return lt20[num] + " ";
                }
                if (num < 100) {
                    return tens[num / 10] + " " + transfer(num % 10);
                }
                return lt20[num / 100] + " Hundred " + transfer(num % 100);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(273, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":273,\"name\":\"numberToWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[123],\"expected\":\"One Hundred Twenty Three\"},{\"inputs\":[12345],\"expected\":\"Twelve Thousand Three Hundred Forty Five\"},{\"inputs\":[1234567],\"expected\":\"One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven\"}]}";
}
