package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1002 · 查找共用字符 / Find Common Characters · Easy
 * 配套笔记  ../LT_1002_数组与哈希_查找共用字符.md
 * 手算样例 1（参数列表 → 参考结果）  [["bella","label","roller"]] → ["e","l","l"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #606
 * https://leetcode.cn/problems/find-common-characters/
 * 计数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1002.Find%20Common%20Characters/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1002.%20Find%20Common%20Characters
 */
public class LT1002FindCommonCharacters {
    public List<String> commonChars(String[] words) {
        return new Method1.Solution().commonChars(words);
    }

    public List<String> commonCharsV2(String[] words) {
        return new Method2.Solution().commonChars(words);
    }

    /**
     * 解法 1 · 计数
     * 对每个字符扫描全部单词可以统计公共出现次数， $n$ 与串长均不超过 $100$，时间足够。重复扫描同一字符集会做许多无用比较。 一个字符能进入答案的次数，等于它在所有单词中出现次数的最小值，即各单词字母多重集合的交。 为此先统计第一个单词的频次，再与其余单词逐个取 $min$，最后按频次展开即可，字符集大小为 $26$，额外空间为常数。 我们用一个长度为 $26$ 的数组 $cnt$ 记录每个字符在所有字符串中出现的最小次数，最后遍历 $cnt$ 数组，将出现次数大于 $0$ 的字符加入答案即可。
     * 时间复杂度 O(n Σ w_i)，空间复杂度 O(／\Sigma／)。其中 n 为字符串数组 words 的长度，而 w_i 为字符串数组 words 中第 i 个字符串的长度，另外 ／\Sigma／ 为字符集的大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1002.Find%20Common%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> commonChars(String[] words) {
                int[] cnt = new int[26];
                Arrays.fill(cnt, 20000);
                for (String w : words) {
                    int[] t = new int[26];
                    for (int i = 0; i < w.length(); ++i) {
                        // t 以 w.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++t[w.charAt(i) - 'a'];
                    }
                    for (int i = 0; i < 26; ++i) {
                        cnt[i] = Math.min(cnt[i], t[i]);
                    }
                }
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < 26; ++i) {
                    ans.addAll(Collections.nCopies(cnt[i], String.valueOf((char) ('a' + i))));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(\Sigma ／words[i]／)，空间 O(max(／words[i]／))
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1002.%20Find%20Common%20Characters
     */
    public static class Method2 {
        public static class Solution {
          public List<String> commonChars(String[] words) {
            List<String> ans = new ArrayList<>();
            int[] commonCount = new int[26];
            Arrays.fill(commonCount, Integer.MAX_VALUE);

            for (final String word : words) {
              int[] count = new int[26];
              for (final char c : word.toCharArray())
                // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[c - 'a'];
              for (int i = 0; i < 26; ++i)
                commonCount[i] = Math.min(commonCount[i], count[i]);
            }

            for (char c = 'a'; c <= 'z'; ++c)
              for (int i = 0; i < commonCount[c - 'a']; ++i)
                ans.add(String.valueOf(c));

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1002_find_common_characters/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S112")
        public static class Solution {
            public List<String> commonChars(String[] words) {
                if (words == null) {
                    throw new RuntimeException("words null");
                }
                if (words.length == 0) {
                    return new ArrayList<>();
                }
                String tmp = words[0];
                for (int i = 1; i < words.length; i++) {
                    tmp = getCommon(tmp, words[i]);
                }
                List<String> result = new ArrayList<>();
                for (int i = 0; i < tmp.length(); i++) {
                    // 1. 样例 1 中，观察本行执行后 result 的变化（节选）  ["e"] → ["e","l"] → ["e","l","l"]。
                    result.add(String.valueOf(tmp.charAt(i)));
                }
                return result;
            }

            private String getCommon(String s1, String s2) {
                if (s1.isEmpty() || s2.isEmpty()) {
                    return "";
                }
                int[] c1c = countChars(s1);
                int[] c2c = countChars(s2);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < c1c.length; i++) {
                    int m = Math.min(c1c[i], c2c[i]);
                    while (m > 0) {
                        sb.append((char) ('a' + i));
                        m--;
                    }
                }
                return sb.toString();
            }

            private int[] countChars(String str) {
                int[] result = new int[26];
                for (int i = 0; i < str.length(); i++) {
                    // 2. result 以 str.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    result[str.charAt(i) - 'a']++;
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1002, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1002,\"name\":\"commonChars\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"bella\",\"label\",\"roller\"]],\"expected\":[\"e\",\"l\",\"l\"]},{\"inputs\":[[\"cool\",\"lock\",\"cook\"]],\"expected\":[\"c\",\"o\"]}]}";
}
