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
 * LeetCode 2840 · 判断通过操作能否让字符串相等 II / Check if Strings Can be Made Equal With Operations II · Medium
 * 配套笔记  ../LT_2840_字符串专项_判断通过操作能否让字符串相等_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcdba","cabdab"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1864
 * https://leetcode.cn/problems/check-if-strings-can-be-made-equal-with-operations-ii/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2840.Check%20if%20Strings%20Can%20be%20Made%20Equal%20With%20Operations%20II/README.md
 */
public class LT2840CheckIfStringsCanBeMadeEqualWithOperationsIi {
    public boolean checkStrings(String s1, String s2) {
        return new Method1.Solution().checkStrings(s1, s2);
    }

    /**
     * 解法 1 · 计数
     * 操作仍只能交换同奇偶下标，与上一题相同，只是长度更大。偶数位与奇数位各自可任意重排，两组计数相等即可。
     * 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2840.Check%20if%20Strings%20Can%20be%20Made%20Equal%20With%20Operations%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkStrings(String s1, String s2) {
                int[][] cnt = new int[2][26];
                for (int i = 0; i < s1.length(); ++i) {
                    ++cnt[i & 1][s1.charAt(i) - 'a'];
                    --cnt[i & 1][s2.charAt(i) - 'a'];
                }
                for (int i = 0; i < 26; ++i) {
                    if (cnt[0][i] != 0 || cnt[1][i] != 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2801_2900/s2840_check_if_strings_can_be_made_equal_with_operations_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean checkStrings(String s1, String s2) {
                return check(0, s1, s2) && check(1, s1, s2);
            }

            boolean check(int start, String s1, String s2) {
                int step = 2;
                int[] buf = new int[26];
                for (int i = start; i < s1.length(); i += step) {
                    // buf 以 s1.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    buf[s1.charAt(i) - 'a']++;
                    buf[s2.charAt(i) - 'a']--;
                }
                for (int j : buf) {
                    if (j != 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2840, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2840,\"name\":\"checkStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcdba\",\"cabdab\"],\"expected\":true},{\"inputs\":[\"abe\",\"bea\"],\"expected\":false}]}";
}
