package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 709 · 转换成小写字母 / To Lower Case · Easy
 * 配套笔记  ../LT_0709_字符串专项_转换成小写字母.md
 * 手算样例 1（参数列表 → 参考结果）  ["Hello"] → "hello"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1232
 * https://leetcode.cn/problems/to-lower-case/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0709.To%20Lower%20Case/README.md
 */
public class LT0709ToLowerCase {
    public String toLowerCase(String s) {
        return new Method1.Solution().toLowerCase(s);
    }

    /**
     * 解法 1 · 模拟
     * 将字符串中的大写字母改为小写，长度不超过 $100$。直接调用库函数即可，也可以按 ASCII 自行转换。 大写与对应小写恰好相差 $32$，在二进制上等价于把第 $5$ 位置 $1$。对大写字母做按位或 $32$ 便得到小写，其余字符保持不变。 遍历每个字符，若为大写则 $ord(c)\,|\,32$，再拼回字符串。时间 $O(n)$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0709.To%20Lower%20Case/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String toLowerCase(String s) {
                char[] cs = s.toCharArray();
                for (int i = 0; i < cs.length; ++i) {
                    if (cs[i] >= 'A' && cs[i] <= 'Z') {
                        cs[i] |= 32;
                    }
                }
                return String.valueOf(cs);
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_709.java
     */
    public static class Method2 {
        public static class Solution {
        public String toLowerCase(String s) {
            Map<Character, Character> map = new HashMap<>();
            String upper = new String("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
            String lower = new String("abcdefghijklmnopqrstuvwxyz");
            for (int i = 0; i < upper.length(); i++) {
                // 样例 1 中，观察本行执行后 map 的变化（节选）  {A:a} → {A:a,B:b} → {A:a,B:b,C:c} → {A:a,B:b,C:c,D:d}。
                map.put(upper.charAt(i), lower.charAt(i));
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                if (map.containsKey(s.charAt(i))) {
                    sb.append(map.get(s.charAt(i)));
                } else {
                    sb.append(s.charAt(i));
                }
            }
            return sb.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(709, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":709,\"name\":\"toLowerCase\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"Hello\"],\"expected\":\"hello\"},{\"inputs\":[\"here\"],\"expected\":\"here\"},{\"inputs\":[\"LOVELY\"],\"expected\":\"lovely\"}]}";
}
