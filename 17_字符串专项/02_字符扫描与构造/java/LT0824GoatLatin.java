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
 * LeetCode 824 · 山羊拉丁文 / Goat Latin · Easy
 * 配套笔记  ../LT_0824_字符串专项_山羊拉丁文.md
 * 手算样例 1（参数列表 → 参考结果）  ["I speak Goat Latin"] → "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1619
 * https://leetcode.cn/problems/goat-latin/
 * 逐项迭代、哈希集合
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/824.%20Goat%20Latin
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/goat-latin.cpp
 */
public class LT0824GoatLatin {
    public String toGoatLatin(String sentence) {
        return new Method1.Solution().toGoatLatin(sentence);
    }

    public String toGoatLatinV2(String sentence) {
        return new Method2.Solution().toGoatLatin(sentence);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/824.%20Goat%20Latin
     */
    public static class Method1 {
        public static class Solution {
          public String toGoatLatin(String sentence) {
            StringBuilder sb = new StringBuilder();

            int i = 1;
            for (final String word : sentence.split(" ")) {
              // 边界自测  令 i 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (i > 1)
                sb.append(" ");
              if (isVowel(word.charAt(0)))
                sb.append(word);
              else
                sb.append(word.substring(1) + word.charAt(0));
              sb.append("ma").append("a".repeat(i++));
            }

            return sb.toString();
          }

          private boolean isVowel(char c) {
            return "aeiouAEIOU".indexOf(c) != -1;
          }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n + w^2), n = w * l,，空间 O(l)
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0824.Goat%20Latin/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String toGoatLatin(String sentence) {
                List<String> ans = new ArrayList<>();
                Set<Character> vowels
                    = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
                int i = 1;
                for (String word : sentence.split(" ")) {
                    StringBuilder t = new StringBuilder();
                    if (!vowels.contains(word.charAt(0))) {
                        t.append(word.substring(1));
                        t.append(word.charAt(0));
                    } else {
                        t.append(word);
                    }
                    t.append("ma");
                    for (int j = 0; j < i; ++j) {
                        t.append("a");
                    }
                    ++i;
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["Imaa"] → ["Imaa","peaksmaaa"] → ["Imaa","peaksmaaa","oatGmaaaa"]。
                    ans.add(t.toString());
                }
                return String.join(" ", ans);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(824, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":824,\"name\":\"toGoatLatin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"I speak Goat Latin\"],\"expected\":\"Imaa peaksmaaa oatGmaaaa atinLmaaaaa\"},{\"inputs\":[\"The quick brown fox jumped over the lazy dog\"],\"expected\":\"heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa\"}]}";
}
