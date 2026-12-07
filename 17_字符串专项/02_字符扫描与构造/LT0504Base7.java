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
 * LeetCode 504 · 七进制数 / Base 7 · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1000
 * https://leetcode.cn/problems/base-7/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0504.Base%207/README.md
 */
public class LT0504Base7 {
    public String convertToBase7(int num) {
        return new Method1.Solution().convertToBase7(num);
    }

    /**
     * 解法 1 · 模拟
     * 七进制转换就是反复除 $7$ 取余。负数可先转绝对值再补符号； $0$ 单独返回。余数序列是低位在前，拼接前需要反转。 除法次数与位数成正比，位数为 $O(log |num|)$，远小于任何更重的字符串模拟。 我们不妨假设 $num$ 大于等于 $0$，那么，如果 $num$ 等于 $0$，只需要返回 $0$ 即可。否则，我们将 $num$ 模 $7$ 的结果保存起来，最后逆序拼接成字符串即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是 num 的绝对值大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0504.Base%207/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String convertToBase7(int num) {
                if (num == 0) {
                    return "0";
                }
                if (num < 0) {
                    return "-" + convertToBase7(-num);
                }
                StringBuilder sb = new StringBuilder();
                while (num != 0) {
                    sb.append(num % 7);
                    num /= 7;
                }
                return sb.reverse().toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(504, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":504,\"name\":\"convertToBase7\",\"systemdesign\":false,\"examples\":[{\"inputs\":[100],\"expected\":\"202\"},{\"inputs\":[-7],\"expected\":\"-10\"}]}";
}
