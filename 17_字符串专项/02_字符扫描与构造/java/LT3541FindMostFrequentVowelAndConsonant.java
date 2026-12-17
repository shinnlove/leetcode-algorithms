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
 * LeetCode 3541 · 找到频率最高的元音和辅音 / Find Most Frequent Vowel and Consonant · Easy
 * 配套笔记  ../LT_3541_字符串专项_找到频率最高的元音和辅音.md
 * 手算样例 1（参数列表 → 参考结果）  ["successes"] → 6
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1062
 * https://leetcode.cn/problems/find-most-frequent-vowel-and-consonant/
 * 计数、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3541.Find%20Most%20Frequent%20Vowel%20and%20Consonant/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/156/a/README.md
 */
public class LT3541FindMostFrequentVowelAndConsonant {
    public int maxFreqSum(String s) {
        return new Method1.Solution().maxFreqSum(s);
    }

    public int maxFreqSumV2(String s) {
        return new Method2.Solution().maxFreqSum(s);
    }

    /**
     * 解法 1 · 计数
     * 所求为出现次数最多的元音频次与最多的辅音频次之和，与具体字母无关。一次计数后分组取最大即可。 空类的最大频次视为 $0$，相加即答案。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字母表的大小，这里是 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3541.Find%20Most%20Frequent%20Vowel%20and%20Consonant/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFreqSum(String s) {
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[c - 'a'];
                }
                int a = 0, b = 0;
                for (int i = 0; i < cnt.length; ++i) {
                    char c = (char) (i + 'a');
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                        // 2. a 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                        a = Math.max(a, cnt[i]);
                    } else {
                        // 3. b 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                        b = Math.max(b, cnt[i]);
                    }
                }
                return a + b;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * - 时间复杂度：$O(n)$ 或 $O(n + |\Sigma|)$，其中 $n$ 是 $s$ 的长度，$|\Sigma|=26$ 是字符集合的大小。 - 空间复杂度：$O(|\Sigma|)$。 根据 从集合论到位运算，我们可以把元音集合 $$ \{a,e,i,o,u\} $$ 视作数字 $$ 2^0 + 2^4 + 2^8 + 2^{14} + 2^{20} = 1065233 $$ 即十六进制的 $0x104111$。 可以用位运算快速判断字母是否在元音集合中。
     * 时间 O(n+A)，频数数组或哈希计数 O(A)，A 为字符集大小。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/156/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxFreqSum(String s) {
                final int VOWEL_MASK = 0x104111;
                int[] cnt = new int[26];
                int[] maxCnt = new int[2];
                for (char ch : s.toCharArray()) {
                    ch -= 'a';
                    int bit = VOWEL_MASK >> ch & 1;
                    // cnt 以 ch 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[ch]++;
                    maxCnt[bit] = Math.max(maxCnt[bit], cnt[ch]);
                }
                return maxCnt[0] + maxCnt[1];
            }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3541.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxFreqSum(String s) {
            Set<Character> set = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
            Map<Character, Integer> vowelMap = new HashMap<>();
            Map<Character, Integer> consonantMap = new HashMap<>();
            for (char c : s.toCharArray()) {
                if (set.contains(c)) {
                    // 1. 查 vowelMap 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    vowelMap.put(c, vowelMap.getOrDefault(c, 0) + 1);
                } else {
                    // 2. 查 consonantMap 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    consonantMap.put(c, consonantMap.getOrDefault(c, 0) + 1);
                }
            }
            int maxV = 0;
            for (Map.Entry<Character, Integer> entry : vowelMap.entrySet()) {
                // 3. maxV 是滚动维护的历史最大值。新候选 entry.getValue() 不能改进时保留原值。
                maxV = Math.max(maxV, entry.getValue());
            }
            int maxCon = 0;
            for (Map.Entry<Character, Integer> entry : consonantMap.entrySet()) {
                maxCon = Math.max(maxCon, entry.getValue());
            }
            return maxV + maxCon;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3541, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3541,\"name\":\"maxFreqSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"successes\"],\"expected\":6},{\"inputs\":[\"aeiaeia\"],\"expected\":3}]}";
}
