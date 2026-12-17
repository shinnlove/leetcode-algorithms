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
 * LeetCode 468 · 验证IP地址 / Validate IP Address · Medium
 * 17_字符串专项 / 03_解析与编码 · 全局 #680
 * https://leetcode.cn/problems/validate-ip-address/
 * 模拟、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0468.Validate%20IP%20Address/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/468.%20Validate%20IP%20Address
 */
public class LT0468ValidateIPAddress {
    public String validIPAddress(String queryIP) {
        return new Method1.Solution().validIPAddress(queryIP);
    }

    public String validIPAddressV2(String queryIP) {
        return new Method2.Solution().validIPAddress(queryIP);
    }

    /**
     * 解法 1 · 模拟
     * 要区分 IPv4、IPv6 与非法。正则可以写，但前导零、空段、字符集等边界更容易在拆分后逐段检查。 按 `.` 分成 $4$ 段判 IPv4：禁止前导零，必须是 $0$– $255$ 的数字。按 `:` 分成 $8$ 段判 IPv6：长度 $1$– $4$ 且均为十六进制。都不满足则 $Neither$。 先 IPv4 再 IPv6，两种格式的分隔符不同，不会同时成立。空段会在长度或 $isdigit$ 检查中失败。 我们可以定义两个函数 `isIPv4` 和 `isIPv6` 来判断一个字符串是否是有效的 IPv4 地址和 IPv6 地址。 函数 `isIPv4` 的实现如下： 1. 我们首先判断字符串 `s` 是否以 `.` 结尾，如果是的话，说明 `s` 不是一个有效的 IPv4 地址，直接返回 `false`。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 queryIP 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0468.Validate%20IP%20Address/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String validIPAddress(String queryIP) {
                // 要区分 IPv4、IPv6 与非法。正则可以写，但前导零、空段、字符集等边界更容易在拆分后逐段检查。 按 . 分成 4 段判 IPv4：禁止前导零，必须是 0– 255 的数字。按 : 分成 8 段判 IPv6：长度 1– 4 且均为十六进制。都不满足则 \texttt{Neither}。 先 IPv4 再 IPv6，两种格式的分隔符不同，不会同时成立。空段会在长度或 \texttt{isdigit} 检查中失败。
                if (isIPv4(queryIP)) {
                    return "IPv4";
                }
                if (isIPv6(queryIP)) {
                    return "IPv6";
                }
                return "Neither";
            }

            private boolean isIPv4(String s) {
                if (s.endsWith(".")) {
                    return false;
                }
                String[] ss = s.split("\\.");
                if (ss.length != 4) {
                    return false;
                }
                for (String t : ss) {
                    if (t.length() == 0 || t.length() > 1 && t.charAt(0) == '0') {
                        return false;
                    }
                    int x = convert(t);
                    if (x < 0 || x > 255) {
                        return false;
                    }
                }
                return true;
            }

            private boolean isIPv6(String s) {
                if (s.endsWith(":")) {
                    return false;
                }
                String[] ss = s.split(":");
                if (ss.length != 8) {
                    return false;
                }
                for (String t : ss) {
                    if (t.length() < 1 || t.length() > 4) {
                        return false;
                    }
                    for (char c : t.toCharArray()) {
                        if (!Character.isDigit(c)
                            && !"0123456789abcdefABCDEF".contains(String.valueOf(c))) {
                            return false;
                        }
                    }
                }
                return true;
            }

            private int convert(String s) {
                int x = 0;
                for (char c : s.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return -1;
                    }
                    x = x * 10 + (c - '0');
                    if (x > 255) {
                        return x;
                    }
                }
                return x;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 完整实现位于本题的 Java 文件。返回处 `return true` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/468.%20Validate%20IP%20Address
     */
    public static class Method2 {
        public static class Solution {
          public String validIPAddress(String queryIP) {
            if (queryIP.chars().filter(c -> c == '.').count() == 3) {
              for (final String digit : queryIP.split("\\.", -1))
                if (!isIPv4(digit))
                  return "Neither";
              return "IPv4";
            }

            if (queryIP.chars().filter(c -> c == ':').count() == 7) {
              for (final String digit : queryIP.split("\\:", -1))
                if (!isIPv6(digit))
                  return "Neither";
              return "IPv6";
            }

            return "Neither";
          }

          private static final String validIPv6Chars = "0123456789abcdefABCDEF";

          private boolean isIPv4(final String digit) {
            if (digit.isEmpty() || digit.length() > 3)
              return false;
            if (digit.length() > 1 && digit.charAt(0) == '0')
              return false;

            for (final char c : digit.toCharArray())
              if (c < '0' || c > '9')
                return false;

            final int num = Integer.parseInt(digit);
            return 0 <= num && num <= 255;
          }

          private boolean isIPv6(final String digit) {
            if (digit.isEmpty() || digit.length() > 4)
              return false;

            for (final char c : digit.toCharArray())
              if (!validIPv6Chars.contains("" + c))
                return false;

            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(468, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":468,\"name\":\"validIPAddress\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"172.16.254.1\"],\"expected\":\"IPv4\"},{\"inputs\":[\"2001:0db8:85a3:0:0:8A2E:0370:7334\"],\"expected\":\"IPv6\"},{\"inputs\":[\"256.256.256.256\"],\"expected\":\"Neither\"}]}";
}
