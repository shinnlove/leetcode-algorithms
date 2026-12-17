package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1016 · 子串能表示从 1 到 N 数字的二进制串 / Binary String With Substrings Representing 1 To N · Medium
 * 配套笔记  ../LT_1016_滑动窗口_子串能表示从_1_到_N_数字的二进制串.md
 * 手算样例 1（参数列表 → 参考结果）  ["0110",3] → true
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1685
 * https://leetcode.cn/problems/binary-string-with-substrings-representing-1-to-n/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1016.Binary%20String%20With%20Substrings%20Representing%201%20To%20N/README.md
 */
public class LT1016BinaryStringWithSubstringsRepresenting1ToN {
    public boolean queryString(String s, int n) {
        return new Method1.Solution().queryString(s, n);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * $n$ 可达 $10^9$，逐个检查 $[1,n]$ 的二进制是否为 $s$ 的子串不可行。 $s$ 长度至多 $1000$，它能提供的互异子串远少于 $10^9$，故 $n>1000$ 时可直接判否。 若整数 $x$ 的二进制出现在 $s$ 中，则 $⌊ x/2⌋$ 相当于去掉最低位，也一定作为子串出现。因此只需验证较大的一半，即 $[⌊ n/2⌋+1,n]$。 在 $n≤ 1000$ 的前提下对这些值调用子串查找即可。
     * 时间复杂度 O(m^2 log m)，空间复杂度 O(log n)。其中 m 是字符串 s 的长度，而 n 为题目给定的正整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1016.Binary%20String%20With%20Substrings%20Representing%201%20To%20N/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean queryString(String s, int n) {
                // 边界自测  令 n 恰好等于 1000，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n > 1000) {
                    return false;
                }
                for (int i = n; i > n / 2; i--) {
                    if (!s.contains(Integer.toBinaryString(i))) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1016, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1016,\"name\":\"queryString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"0110\",3],\"expected\":true},{\"inputs\":[\"0110\",4],\"expected\":false}]}";
}
