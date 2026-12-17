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
 * LeetCode 415 · 字符串相加 / Add Strings · Easy
 * 配套笔记  ../LT_0415_字符串专项_字符串相加.md
 * 十进制字符串相加，避免转成大整数。
 * 手算样例 1（参数列表 → 参考结果）  ["11","123"] → "134"
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #217
 * https://leetcode.cn/problems/add-strings/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0415.Add%20Strings/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/415.%20Add%20Strings
 */
public class LT0415AddStrings {
    public String addStrings(String num1, String num2) {
        return new Method1.Solution().addStrings(num1, num2);
    }

    public String addStringsV2(String num1, String num2) {
        return new Method2.Solution().addStrings(num1, num2);
    }

    /**
     * 解法 1 · 双指针
     * 大整数以字符串给出，不能先转成整型。加法从低位开始，与竖式相同。 双指针从尾部取数字，连同进位求和，个位写入缓冲区、十位作为新进位。某一串耗尽则当 $0$，直到两串与进位都结束，最后反转。 从低位处理才能正确传播进位；结果先逆序收集，避免反复在头部插入。 我们用两个指针 $i$ 和 $j$ 分别指向两个字符串的末尾，从末尾开始逐位相加。每次取出对应位的数字 $a$ 和 $b$，计算它们的和 $a + b + c$，其中 $c$ 表示上一次相加的进位，最后将 $a + b + c$ 的个位数添加到追加到答案字符串的末尾，然后将 $a + b + c$ 的十位数作为进位 $c$ 的值，循环此过程直至两个字符串的指针都已经指向了字符串的开头并且进位 $c$ 的值为 $0$。 最后将答案字符串反转并返回即可。 以下代码还实现了字符串相减，参考 `subStrings(num1, num2)` 函数。
     * 时间复杂度 O(max(m, n))，空间复杂度 O(1)。其中 m 和 n 分别是两个字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0415.Add%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String addStrings(String num1, String num2) {
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = num1.length() - 1, j = num2.length() - 1;
                StringBuilder ans = new StringBuilder();
                for (int c = 0; i >= 0 || j >= 0 || c > 0; --i, --j) {
                    int a = i < 0 ? 0 : num1.charAt(i) - '0';
                    int b = j < 0 ? 0 : num2.charAt(j) - '0';
                    c += a + b;
                    ans.append(c % 10);
                    c /= 10;
                }
                return ans.reverse().toString();
            }

            public String subStrings(String num1, String num2) {
                int m = num1.length(), n = num2.length();
                boolean neg = m < n || (m == n && num1.compareTo(num2) < 0);
                if (neg) {
                    String t = num1;
                    num1 = num2;
                    num2 = t;
                }
                int i = num1.length() - 1, j = num2.length() - 1;
                StringBuilder ans = new StringBuilder();
                for (int c = 0; i >= 0; --i, --j) {
                    c = (num1.charAt(i) - '0') - c - (j < 0 ? 0 : num2.charAt(j) - '0');
                    ans.append((c + 10) % 10);
                    c = c < 0 ? 1 : 0;
                }
                while (ans.length() > 1 && ans.charAt(ans.length() - 1) == '0') {
                    ans.deleteCharAt(ans.length() - 1);
                }
                if (neg) {
                    ans.append('-');
                }
                return ans.reverse().toString();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/415.%20Add%20Strings
     */
    public static class Method2 {
        public static class Solution {
          public String addStrings(String num1, String num2) {
            StringBuilder sb = new StringBuilder();
            int carry = 0;
            int i = num1.length() - 1;
            // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int j = num2.length() - 1;

            while (i >= 0 || j >= 0 || carry > 0) {
              if (i >= 0)
                carry += num1.charAt(i--) - '0';
              if (j >= 0)
                carry += num2.charAt(j--) - '0';
              sb.append(carry % 10);
              carry /= 10;
            }

            return sb.reverse().toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(415, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":415,\"name\":\"addStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"11\",\"123\"],\"expected\":\"134\"},{\"inputs\":[\"456\",\"77\"],\"expected\":\"533\"},{\"inputs\":[\"0\",\"0\"],\"expected\":\"0\"}]}";
}
