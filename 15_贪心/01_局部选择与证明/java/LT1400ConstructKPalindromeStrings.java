package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 1400 · 构造 K 个回文字符串 / Construct K Palindrome Strings · Medium
 * 配套笔记  ../LT_1400_贪心_构造_K_个回文字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["annabelle",2] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1417
 * https://leetcode.cn/problems/construct-k-palindrome-strings/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1400.Construct%20K%20Palindrome%20Strings/README.md
 */
public class LT1400ConstructKPalindromeStrings {
    public boolean canConstruct(String s, int k) {
        return new Method1.Solution().canConstruct(s, k);
    }

    /**
     * 解法 1 · 计数
     * 若枚举将 $s$ 划分成 $k$ 段并逐段验证回文，划分方案数随 $n$ 指数增长。 $n,k≤ 10^5$，因此只能依据回文的计数性质直接判定可否构造。 每个回文串至多有一个出现奇数次的字符作为中心，其余字符必须成对出现。 $k$ 个回文串至多消耗 $k$ 个奇数字符；同时每个回文至少占用一个字符，故 $|s|<k$ 时必然不可行。 为此先比较长度与 $k$，再用哈希表统计各字符频次，判断奇数频次的个数是否不超过 $k$。偶对可任意拆分到各串中，不必真正构造。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是字符串 s 的长度；而 C 是字符集大小，这里 C=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1400.Construct%20K%20Palindrome%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canConstruct(String s, int k) {
                int n = s.length();
                if (n < k) {
                    return false;
                }
                int[] cnt = new int[26];
                for (int i = 0; i < n; ++i) {
                    // cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                }
                int x = 0;
                for (int v : cnt) {
                    x += v & 1;
                }
                return x <= k;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1400.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean canConstruct(String s, int k) {
            if (s.length() < k) {
                return false;
            }
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                // 查 map 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            int count = 0;
            for (char c : map.keySet()) {
                if (map.get(c) % 2 == 1) {
                    count++;
                }
            }
            return count <= k;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1400, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1400,\"name\":\"canConstruct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"annabelle\",2],\"expected\":true},{\"inputs\":[\"leetcode\",3],\"expected\":false},{\"inputs\":[\"true\",4],\"expected\":true}]}";
}
