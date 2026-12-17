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
 * LeetCode 843 · 猜猜这个单词 / Guess the Word · Hard
 * 配套笔记  ../LT_0843_字符串专项_猜猜这个单词.md
 * 启发式极小化极大：候选集合按一次猜测反馈的匹配字符数分组，选择最大分组最小的猜词，尽量减少最坏情况下的剩余候选。
 * 手算样例 2（参数列表 → 参考结果）  ["hamada",["hamada","khaled"],10] → {"unparsed":"You guessed the secret word correctly."}
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #695
 * https://leetcode.cn/problems/guess-the-word/
 * 逐项迭代
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/843.%20Guess%20the%20Word
 */
public class LT0843GuessTheWord {
    /**
     * 解法 1 · 逐项维护状态
     * 先向 Master 猜一个候选词。若反馈为 k，则保留与猜测在相同位置恰好匹配 k 个字符的词；反馈为单词长度即可结束。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/843.%20Guess%20the%20Word
     */
    public static class Method1 {
        /**
         * // This is the Master's API interface.
         * // You should not implement it, or speculate about its implementation
         * interface Master {
         *   public int guess(String word) {}
         * }
         */
        public static class Solution {
          public void findSecretWord(String[] words, Master master) {
            Random rand = new Random();

            for (int i = 0; i < 10; ++i) {
              final String guessedWord = words[rand.nextInt(words.length)];
              final int matches = master.guess(guessedWord);
              if (matches == 6)
                break;
              List<String> updated = new ArrayList<>();
              for (final String word : words)
                if (getMatches(guessedWord, word) == matches)
                  updated.add(word);
              words = updated.toArray(new String[0]);
            }
          }

          private int getMatches(final String s1, final String s2) {
            int matches = 0;
            for (int i = 0; i < s1.length(); ++i)
              if (s1.charAt(i) == s2.charAt(i))
                ++matches;
            return matches;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(843, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":843,\"name\":\"findSecretWord\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"acckzz\",[\"acckzz\",\"ccbazz\",\"eiowzz\",\"abcczz\"],10],\"expected\":{\"unparsed\":\"You guessed the secret word correctly.\"}},{\"inputs\":[\"hamada\",[\"hamada\",\"khaled\"],10],\"expected\":{\"unparsed\":\"You guessed the secret word correctly.\"}}]}";
}
