package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 804 · 唯一摩尔斯密码词 / Unique Morse Code Words · Easy
 * 配套笔记  ../LT_0804_数组与哈希_唯一摩尔斯密码词.md
 * 手算样例 1（参数列表 → 参考结果）  [["gin","zen","gig","msg"]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1647
 * https://leetcode.cn/problems/unique-morse-code-words/
 * 哈希表、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0804.Unique%20Morse%20Code%20Words/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/804.%20Unique%20Morse%20Code%20Words
 */
public class LT0804UniqueMorseCodeWords {
    public int uniqueMorseRepresentations(String[] words) {
        return new Method1.Solution().uniqueMorseRepresentations(words);
    }

    public int uniqueMorseRepresentationsV2(String[] words) {
        return new Method2.Solution().uniqueMorseRepresentations(words);
    }

    /**
     * 解法 1 · 哈希表
     * 每个单词按字母表映射成摩尔斯串后，需要统计有多少种不同编码。 $words$ 至多 $100$ 个、长度不超过 $12$，直接变换即可。 用集合存放变换结果，最后取集合大小。无需比较原词，编码相同即视为同一种变换。
     * 时间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0804.Unique%20Morse%20Code%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int uniqueMorseRepresentations(String[] words) {
                String[] codes = new String[] {".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....",
                    "..", ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-",
                    "..-", "...-", ".--", "-..-", "-.--", "--.."};
                Set<String> s = new HashSet<>();
                for (String word : words) {
                    StringBuilder t = new StringBuilder();
                    for (char c : word.toCharArray()) {
                        t.append(codes[c - 'a']);
                    }
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  ["--...-."] → ["--...-."] → ["--...--.","--...-."] → ["--...--.","--...-."]。
                    s.add(t.toString());
                }
                return s.size();
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(\Sigma ／words[i]／)，空间 O(／words／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/804.%20Unique%20Morse%20Code%20Words
     */
    public static class Method2 {
        public static class Solution {
          public int uniqueMorseRepresentations(String[] words) {
            final String[] morse = {".-",   "-...", "-.-.", "-..",  ".",   "..-.", "--.",  "....", "..",
                                    ".---", "-.-",  ".-..", "--",   "-.",  "---",  ".--.", "--.-", ".-.",
                                    "...",  "-",    "..-",  "...-", ".--", "-..-", "-.--", "--.."};
            Set<String> transformations = new HashSet<>();

            for (final String word : words) {
              StringBuilder transformation = new StringBuilder();
              for (final char c : word.toCharArray())
                transformation.append(morse[c - 'a']);
              // 样例 1 中，观察本行执行后 transformations 的变化（节选）  ["--...-."] → ["--...-."] → ["--...--.","--...-."] → ["--...--.","--...-."]。
              transformations.add(transformation.toString());
            }

            return transformations.size();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(804, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":804,\"name\":\"uniqueMorseRepresentations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"gin\",\"zen\",\"gig\",\"msg\"]],\"expected\":2},{\"inputs\":[[\"a\"]],\"expected\":1}]}";
}
