package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.LinkedList;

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
 * LeetCode 3335 · 字符串转换后的长度 I / Total Characters in String After Transformations I · Medium
 * 配套笔记  ../LT_3335_动态规划_字符串转换后的长度_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcyy",2] → 7
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1064
 * https://leetcode.cn/problems/total-characters-in-string-after-transformations-i/
 * 递推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3335.Total%20Characters%20in%20String%20After%20Transformations%20I/README.md
 */
public class LT3335TotalCharactersInStringAfterTransformationsI {
    public int lengthAfterTransformations(String s, int t) {
        return new Method1.Solution().lengthAfterTransformations(s, t);
    }

    /**
     * 解法 1 · 递推
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 每次把字母后移一位， $z$ 变成 $ab$。 $t ≤ 10^5$，不能对字符串本身模拟。 长度只依赖 $26$ 个字母的计数。令 $f[i][j]$ 为 $i$ 次变换后字母 $j$ 的个数： $z$ 贡献给 $a$ 与 $b$，其余由前一字母移来。 答案为 $f[t]$ 各维之和，并对 $10^9+7$ 取模。 我们定义 $f[i][j]$ 表示经过 $i$ 次转换后，字母表中第 $j$ 个字母的个数。初始时 $f[0][j]$ 为字符串 $s$ 中字母表中第 $j$ 个字母的个数。
     * 时间复杂度 O(t／\Sigma／)，空间复杂度 O(t／\Sigma／)。其中 ／\Sigma／ 为字母表的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3335.Total%20Characters%20in%20String%20After%20Transformations%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lengthAfterTransformations(String s, int t) {
                // 每次把字母后移一位， \texttt{z} 变成 \texttt{ab}。 t \le 10^5，不能对字符串本身模拟。 长度只依赖 26 个字母的计数。令 f[i][j] 为 i 次变换后字母 j 的个数： \texttt{z} 贡献给 \texttt{a} 与 \texttt{b}，其余由前一字母移来。 答案为 f[t] 各维之和，并对 10^9+7 取模。
                final int mod = (int) 1e9 + 7;
                int[][] f = new int[t + 1][26];
                for (char c : s.toCharArray()) {
                    f[0][c - 'a']++;
                }
                for (int i = 1; i <= t; ++i) {
                    f[i][0] = f[i - 1][25] % mod;
                    f[i][1] = (f[i - 1][0] + f[i - 1][25]) % mod;
                    for (int j = 2; j < 26; j++) {
                        f[i][j] = f[i - 1][j - 1] % mod;
                    }
                }

                int ans = 0;
                for (int j = 0; j < 26; ++j) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 4 → 5 → 6。
                    ans = (ans + f[t][j]) % mod;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3335_total_characters_in_string_after_transformations_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int lengthAfterTransformations(String s, int t) {
                int[] count = new int[26];
                for (char c : s.toCharArray()) {
                    count[c - 'a']++;
                }
                LinkedList<Integer> list = new LinkedList<>();
                for (int c : count) {
                    // 样例 1 中，观察本行执行后 list 的变化（节选）  [1] → [1,1] → [1,1,1] → [1,1,1,0]。
                    list.add(c);
                }
                int delta = s.length() % 1000000007;
                for (int i = 0; i < t; i++) {
                    int zCount = list.removeLast() % 1000000007;
                    int aCount = list.pollFirst() % 1000000007;
                    list.offerFirst((aCount + zCount) % 1000000007);
                    list.offerFirst(zCount);
                    delta = delta % 1000000007;
                    delta = (delta + zCount) % 1000000007;
                }
                return delta;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3335, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3335,\"name\":\"lengthAfterTransformations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcyy\",2],\"expected\":7},{\"inputs\":[\"azbk\",1],\"expected\":5}]}";
}
