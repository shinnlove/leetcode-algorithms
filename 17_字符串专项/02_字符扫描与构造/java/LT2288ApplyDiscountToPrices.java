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
 * LeetCode 2288 · 价格减免 / Apply Discount to Prices · Medium
 * 配套笔记  ../LT_2288_字符串专项_价格减免.md
 * 手算样例 2（参数列表 → 参考结果）  ["1 2 $3 4 $5 $6 7 8$ $9 $10$",100] → "1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1707
 * https://leetcode.cn/problems/apply-discount-to-prices/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2288.Apply%20Discount%20to%20Prices/README.md
 */
public class LT2288ApplyDiscountToPrices {
    public String discountPrices(String sentence, int discount) {
        return new Method1.Solution().discountPrices(sentence, discount);
    }

    /**
     * 解法 1 · 模拟
     * 句子中形如 $\$$ 加正整数的单词视为价格，打完折后保留两位小数。长度 $10^5$，按空格拆词后逐个判断即可。 首字符为 $\$$ 且其余全是数字则改写为折扣后的金额，再拼回句子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 sentence 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2288.Apply%20Discount%20to%20Prices/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String discountPrices(String sentence, int discount) {
                String[] words = sentence.split(" ");
                for (int i = 0; i < words.length; ++i) {
                    if (check(words[i])) {
                        double t = Long.parseLong(words[i].substring(1)) * (1 - discount / 100.0);
                        words[i] = String.format("$%.2f", t);
                    }
                }
                return String.join(" ", words);
            }

            private boolean check(String s) {
                if (s.charAt(0) != '$' || s.length() == 1) {
                    return false;
                }
                for (int i = 1; i < s.length(); ++i) {
                    if (!Character.isDigit(s.charAt(i))) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2288, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2288,\"name\":\"discountPrices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"there are $1 $2 and 5$ candies in the shop\",50],\"expected\":\"there are $0.50 $1.00 and 5$ candies in the shop\"},{\"inputs\":[\"1 2 $3 4 $5 $6 7 8$ $9 $10$\",100],\"expected\":\"1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$\"}]}";
}
