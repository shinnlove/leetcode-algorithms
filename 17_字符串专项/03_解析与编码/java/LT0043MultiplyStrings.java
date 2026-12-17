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
 * LeetCode 43 · 字符串相乘 / Multiply Strings · Medium
 * 配套笔记  ../LT_0043_字符串专项_字符串相乘.md
 * 逐位乘法把乘积累积到对应结果位。
 * 手算样例 1（参数列表 → 参考结果）  ["2","3"] → "6"
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #242
 * https://leetcode.cn/problems/multiply-strings/
 * 数学乘法模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0043.Multiply%20Strings/README.md
 */
public class LT0043MultiplyStrings {
    public String multiply(String num1, String num2) {
        return new Method1.Solution().multiply(num1, num2);
    }

    /**
     * 解法 1 · 数学乘法模拟
     * 题目不允许将输入直接转为整数，也不允许使用内置大整数库。两串长度可达 $200$，普通整型无法容纳乘积。 竖式乘法给出位置关系： $num1$ 的第 $i$ 位与 $num2$ 的第 $j$ 位之积只贡献到固定的数位，各位的进位可以在全部累加之后再统一处理。 乘积长度至多为 $m+n$。我们可以申请长度为 $m+n$ 的数组作为草稿纸，按位累加后再从低位向高位进位，最后去掉可能的前导零。 假设 $num1$ 和 $num2$ 的长度分别为 $m$ 和 $n$，则它们的乘积的长度最多为 $m + n$。 证明如下： - 如果 $num1$ 和 $num2$ 都取最小值，那么它们的乘积为 ${10}^{m - 1} × {10}^{n - 1} = {10}^{m + n - 2}$，长度为 $m + n - 1$。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为 num1 和 num2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0043.Multiply%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String multiply(String num1, String num2) {
                // 题目不允许将输入直接转为整数，也不允许使用内置大整数库。两串长度可达 200，普通整型无法容纳乘积。 竖式乘法给出位置关系： num1 的第 i 位与 num2 的第 j 位之积只贡献到固定的数位，各位的进位可以在全部累加之后再统一处理。 乘积长度至多为 m+n。我们可以申请长度为 m+n 的数组作为草稿纸，按位累加后再从低位向高位进位，最后去掉可能的前导零。
                if ("0".equals(num1) || "0".equals(num2)) {
                    return "0";
                }
                int m = num1.length(), n = num2.length();
                int[] arr = new int[m + n];
                for (int i = m - 1; i >= 0; --i) {
                    int a = num1.charAt(i) - '0';
                    for (int j = n - 1; j >= 0; --j) {
                        int b = num2.charAt(j) - '0';
                        arr[i + j + 1] += a * b;
                    }
                }
                for (int i = arr.length - 1; i > 0; --i) {
                    arr[i - 1] += arr[i] / 10;
                    arr[i] %= 10;
                }
                int i = arr[0] == 0 ? 1 : 0;
                StringBuilder ans = new StringBuilder();
                for (; i < arr.length; ++i) {
                    ans.append(arr[i]);
                }
                return ans.toString();
            }
        }
    }


    /**
     * 解法 2 · Multiplication & Addition
     * This approach mimics how we multiply numbers by hand. We multiply the larger number by each digit of the smaller number (starting from the rightmost digit), shifting the result appropriately by appending zeros. Then we add all these partial products together. This simulates the grade-school multiplication algorithm but operates entirely on strings to handle arbitrarily large numbers.
     * 时间: O(min(m, n) * (m + n)) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/multiply-strings.md
     */
    public static class Method2 {
        public static class Solution {
            public String multiply(String num1, String num2) {
                if (num1.equals("0") || num2.equals("0")) return "0";

                if (num1.length() < num2.length()) {
                    return multiply(num2, num1);
                }

                String res = "";
                int zero = 0;
                for (int i = num2.length() - 1; i >= 0; i--) {
                    String cur = mul(num1, num2.charAt(i), zero);
                    res = add(res, cur);
                    zero++;
                }

                return res;
            }

            private String mul(String s, char d, int zero) {
                int i = s.length() - 1, carry = 0;
                int digit = d - '0';
                StringBuilder cur = new StringBuilder();

                while (i >= 0 || carry > 0) {
                    int n = (i >= 0) ? s.charAt(i) - '0' : 0;
                    int prod = n * digit + carry;
                    cur.append(prod % 10);
                    carry = prod / 10;
                    i--;
                }

                return cur.reverse().toString() + "0".repeat(zero);
            }

            private String add(String num1, String num2) {
                int i = num1.length() - 1, j = num2.length() - 1, carry = 0;
                StringBuilder res = new StringBuilder();

                while (i >= 0 || j >= 0 || carry > 0) {
                    int n1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
                    int n2 = (j >= 0) ? num2.charAt(j) - '0' : 0;
                    int total = n1 + n2 + carry;
                    res.append(total % 10);
                    carry = total / 10;
                    i--;
                    j--;
                }

                return res.reverse().toString();
            }
        }
    }


    /**
     * 解法 3 · 字符排序键、递归调用实现
     * m、n 位逐位相乘最多 mn 次乘加，时间 O(mn)，结果与进位数组 O(m+n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0043_multiply_strings/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int[] getIntArray(String s) {
                char[] chars = s.toCharArray();
                int[] arr = new int[chars.length];
                for (int i = 0; i < chars.length; i++) {
                    arr[i] = chars[i] - '0';
                }
                return arr;
            }

            private String convertToStr(int[] res, int i) {
                char[] chars = new char[res.length - i];
                int k = 0;
                for (; i < res.length; i++) {
                    chars[k] = (char) (res[i] + '0');
                    k++;
                }
                return new String(chars);
            }

            public String multiply(String num1, String num2) {
                int[] arr1 = getIntArray(num1);
                int[] arr2 = getIntArray(num2);
                int[] res = new int[arr1.length + arr2.length];
                int index = arr1.length + arr2.length - 1;
                for (int i = arr2.length - 1; i >= 0; i--) {
                    int k = index--;
                    for (int j = arr1.length - 1; j >= 0; j--) {
                        res[k] += arr2[i] * arr1[j];
                        k--;
                    }
                }
                index = arr1.length + arr2.length - 1;
                int carry = 0;
                for (int i = index; i >= 0; i--) {
                    int temp = res[i] + carry;
                    res[i] = temp % 10;
                    carry = temp / 10;
                }
                int i = 0;
                while (i < res.length && res[i] == 0) {
                    i++;
                }

                // 边界自测  令 i 恰好等于 index，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (i > index) {
                    return "0";
                } else {
                    return convertToStr(res, i);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(43, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":43,\"name\":\"multiply\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2\",\"3\"],\"expected\":\"6\"},{\"inputs\":[\"123\",\"456\"],\"expected\":\"56088\"}]}";
}
