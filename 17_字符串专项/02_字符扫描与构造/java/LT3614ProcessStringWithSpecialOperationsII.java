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
 * LeetCode 3614 · 用特殊操作处理字符串 II / Process String with Special Operations II · Hard
 * 配套笔记  ../LT_3614_字符串专项_用特殊操作处理字符串_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["a#b%*",1] → "a"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1036
 * https://leetcode.cn/problems/process-string-with-special-operations-ii/
 * 倒推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3614.Process%20String%20with%20Special%20Operations%20II/README.md
 */
public class LT3614ProcessStringWithSpecialOperationsII {
    public char processStr(String s, long k) {
        return new Method1.Solution().processStr(s, k);
    }

    /**
     * 解法 1 · 倒推
     * 与上一题不同，这里只需结果串的第 $k$ 个字符，而 `#` 会使长度倍增，物化整串不可行。 先正演一遍只维护长度 $m$：字母加一，`*` 减一（下界 $0$），`#` 左移一位。若 $k≥ m$ 则越界，返回 `'.'`。 再倒序把 $k$ 映射回源字符。遇到 `#` 时长度减半，若 $k$ 落在后半段则减掉前半长度；`%` 将 $k$ 对称到 $m-1-k$；字母使长度减一，当 $k$ 恰好等于新的 $m$ 时即找到该字符。 我们首先计算出处理过的结果字符串 $result$ 的长度 $m$，如果 $k ≥ m$，说明 $k$ 超出了结果字符串的下标，返回 '.'。 否则，我们倒序遍历字符串 $s$，分情况讨论： 1. 如果 $s[i]$ 是 '\*'，我们将 $m$ 增加 $1$。 1. 如果 $s[i]$ 是 '#'，我们将 $m$ 除以 $2$，此时如果 $k ≥ m$，我们应该将 $k$ 减去 $m$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3614.Process%20String%20with%20Special%20Operations%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char processStr(String s, long k) {
                // 与上一题不同，这里只需结果串的第 k 个字符，而 # 会使长度倍增，物化整串不可行。 先正演一遍只维护长度 m：字母加一，* 减一（下界 0），# 左移一位。若 k\ge m 则越界，返回 '.'。 再倒序把 k 映射回源字符。遇到 # 时长度减半，若 k 落在后半段则减掉前半长度；% 将 k 对称到 m-1-k；字母使长度减一，当 k 恰好等于新的 m 时即找到该字符。
                long m = 0;
                for (int i = 0; i < s.length(); i++) {
                    char c = s.charAt(i);
                    if (c == '*') {
                        m = Math.max(0, m - 1);
                    } else if (c == '#') {
                        m <<= 1;
                    } else if (c != '%') {
                        m += 1;
                    }
                }
                // 边界自测  令 k 恰好等于 m，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (k >= m) {
                    return '.';
                }
                for (int i = s.length() - 1;; i--) {
                    char c = s.charAt(i);
                    if (c == '*') {
                        m += 1;
                    } else if (c == '#') {
                        m /= 2;
                        if (k >= m) {
                            k -= m;
                        }
                    } else if (c == '%') {
                        k = m - 1 - k;
                    } else {
                        m -= 1;
                        if (k == m) {
                            return c;
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3614, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3614,\"name\":\"processStr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"a#b%*\",1],\"expected\":\"a\"},{\"inputs\":[\"cd%#*#\",3],\"expected\":\"d\"},{\"inputs\":[\"z*#\",0],\"expected\":\".\"}]}";
}
