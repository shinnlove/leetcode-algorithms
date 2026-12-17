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
 * LeetCode 38 · 外观数列 / Count and Say · Medium
 * 配套笔记  ../LT_0038_字符串专项_外观数列.md
 * 对上一项按连续段计数后编码。
 * 手算样例 1（参数列表 → 参考结果）  [4] → "1211"
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #324
 * https://leetcode.cn/problems/count-and-say/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0038.Count%20and%20Say/README.md
 */
public class LT0038CountAndSay {
    public String countAndSay(int n) {
        return new Method1.Solution().countAndSay(n);
    }

    /**
     * 解法 1 · 游程分组生成下一项
     * 第 $n$ 项由第 $n-1$ 项描述而来，没有更直接的通项公式。 $n ≤ 30$，从 `"1"` 出发迭代 $n-1$ 次即可。 每一项都是对上一项做行程长度编码：将连续相同字符写成「次数 + 字符」。我们可以用双指针扫描当前串 $s$，把每一段的长度与字符追加到新串。题目进阶要求使用迭代，可以避免递归带来的调用栈开销。
     * Lⱼ 为第 j 项长度。逐项编码时间 O(Σ Lⱼ)，保存上一项和当前项 O(max Lⱼ)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0038.Count%20and%20Say/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String countAndSay(int n) {
                String s = "1";
                while (--n > 0) {
                    StringBuilder t = new StringBuilder();
                    for (int i = 0; i < s.length();) {
                        int j = i;
                        while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                            ++j;
                        }
                        t.append((j - i) + "");
                        t.append(s.charAt(i));
                        i = j;
                    }
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "11" → "21" → "1211"。
                    s = t.toString();
                }
                return s;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * Lⱼ 为第 j 项长度。逐项编码时间 O(Σ Lⱼ)，保存上一项和当前项 O(max Lⱼ)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0038_count_and_say/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String countAndSay(int n) {
                if (n == 1) {
                    return "1";
                }
                StringBuilder res = new StringBuilder();
                // 样例 1 中，观察本行执行后 prev 的变化（节选）  "1" → "11" → "21"。
                String prev = countAndSay(n - 1);
                int count = 1;
                for (int i = 1; i < prev.length(); i++) {
                    if (prev.charAt(i) == prev.charAt(i - 1)) {
                        count++;
                    } else {
                        res.append(count).append(prev.charAt(i - 1));
                        count = 1;
                    }
                }
                res.append(count).append(prev.charAt(prev.length() - 1));
                return res.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(38, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":38,\"name\":\"countAndSay\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":\"1211\"},{\"inputs\":[1],\"expected\":\"1\"}]}";
}
