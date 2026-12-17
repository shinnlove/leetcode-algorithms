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
 * LeetCode 2283 · 判断一个数的数字计数是否等于数位的值 / Check if Number Has Equal Digit Count and Digit Value · Easy
 * 配套笔记  ../LT_2283_字符串专项_判断一个数的数字计数是否等于数位的值.md
 * 手算样例 1（参数列表 → 参考结果）  ["1210"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1919
 * https://leetcode.cn/problems/check-if-number-has-equal-digit-count-and-digit-value/
 * 计数 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2283.Check%20if%20Number%20Has%20Equal%20Digit%20Count%20and%20Digit%20Value/README.md
 */
public class LT2283CheckIfNumberHasEqualDigitCountAndDigitValue {
    public boolean digitCount(String num) {
        return new Method1.Solution().digitCount(num);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 要求 $num[i]$ 等于数字 $i$ 在串中的出现次数。长度至多 $10$，先计数再按下标核对即可。 $Counter$ 统计各位，再检查 $cnt[i]$ 是否等于 $num[i]$。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 num 的长度，而 ／\Sigma／ 是数字的取值范围，即 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2283.Check%20if%20Number%20Has%20Equal%20Digit%20Count%20and%20Digit%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean digitCount(String num) {
                int[] cnt = new int[10];
                int n = num.length();
                for (int i = 0; i < n; ++i) {
                    // cnt 以 num.charAt(i) - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[num.charAt(i) - '0'];
                }
                for (int i = 0; i < n; ++i) {
                    if (num.charAt(i) - '0' != cnt[i]) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2283.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean digitCount(String num) {
            Map<Integer, Integer> map = new HashMap<>();
            for (char c : num.toCharArray()) {
                int n = Character.getNumericValue(c);
                // 1. 查 map 时，键 n 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(n, map.getOrDefault(n, 0) + 1);
            }
            for (int i = 0; i < num.length(); i++) {
                int n = Character.getNumericValue(num.charAt(i));
                // 2. 查 map 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                int times = map.getOrDefault(i, 0);
                if (n != times) {
                    return false;
                }
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2283, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2283,\"name\":\"digitCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1210\"],\"expected\":true},{\"inputs\":[\"030\"],\"expected\":false}]}";
}
