package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1592 · 重新排列单词间的空格 / Rearrange Spaces Between Words · Easy
 * 配套笔记  ../LT_1592_字符串专项_重新排列单词间的空格.md
 * 手算样例 1（参数列表 → 参考结果）  ["  this   is  a sentence "] → "this   is   a   sentence"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1985
 * https://leetcode.cn/problems/rearrange-spaces-between-words/
 * 字符串模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1592.Rearrange%20Spaces%20Between%20Words/README.md
 */
public class LT1592RearrangeSpacesBetweenWords {
    public String reorderSpaces(String text) {
        return new Method1.Solution().reorderSpaces(text);
    }

    /**
     * 解法 1 · 字符串模拟
     * 把原串里的空格尽量均分到单词之间，多出的空格放在末尾。单词数与空格数都可由一次扫描得到，无需复杂结构。 统计空格并用 $split$ 取出单词。仅一个单词时全部空格跟在后面；否则 $divmod$ 得到间隔空格与余数，用间隔拼接单词后再追加余数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示字符串 text 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1592.Rearrange%20Spaces%20Between%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reorderSpaces(String text) {
                int spaces = 0;
                for (char c : text.toCharArray()) {
                    if (c == ' ') {
                        ++spaces;
                    }
                }
                String[] words = text.trim().split("\\s+");
                if (words.length == 1) {
                    return words[0] + " ".repeat(spaces);
                }
                int cnt = spaces / (words.length - 1);
                int mod = spaces % (words.length - 1);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < words.length; ++i) {
                    sb.append(words[i]);
                    if (i < words.length - 1) {
                        sb.append(" ".repeat(cnt));
                    }
                }
                sb.append(" ".repeat(mod));
                return sb.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1592, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1592,\"name\":\"reorderSpaces\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"  this   is  a sentence \"],\"expected\":\"this   is   a   sentence\"},{\"inputs\":[\" practice   makes   perfect\"],\"expected\":\"practice   makes   perfect \"},{\"inputs\":[\"hello   world\"],\"expected\":\"hello   world\"},{\"inputs\":[\"  walks  udp package   into  bar a\"],\"expected\":\"walks  udp  package  into  bar  a \"},{\"inputs\":[\"a\"],\"expected\":\"a\"}]}";
}
