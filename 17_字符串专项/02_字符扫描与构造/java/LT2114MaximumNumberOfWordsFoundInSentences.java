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
 * LeetCode 2114 · 句子中的最多单词数 / Maximum Number of Words Found in Sentences · Easy
 * 配套笔记  ../LT_2114_字符串专项_句子中的最多单词数.md
 * 手算样例 1（参数列表 → 参考结果）  [["alice and bob love leetcode","i think so too","this is great thanks very much"]] → 6
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1026
 * https://leetcode.cn/problems/maximum-number-of-words-found-in-sentences/
 * 空格计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2114.Maximum%20Number%20of%20Words%20Found%20in%20Sentences/README.md
 */
public class LT2114MaximumNumberOfWordsFoundInSentences {
    public int mostWordsFound(String[] sentences) {
        return new Method1.Solution().mostWordsFound(sentences);
    }

    /**
     * 解法 1 · 空格计数
     * 一句中的单词由空格分隔，单词数等于空格数加一。句子总长有限，逐句统计空格即可。 无需分词成列表，对每个句子调用计数后取最大值。 答案为 $1+max_s s.count(\text{' '})$。 我们遍历数组 `sentences`，对于每个句子，我们计算其中的空格数，那么单词数就是空格数加 $1$。最后返回最大的单词数即可。
     * 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 是数组 sentences 中所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2114.Maximum%20Number%20of%20Words%20Found%20in%20Sentences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int mostWordsFound(String[] sentences) {
                int ans = 0;
                for (String s : sentences) {
                    int cnt = 1;
                    for (int i = 0; i < s.length(); ++i) {
                        if (s.charAt(i) == ' ') {
                            ++cnt;
                        }
                    }
                    // ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                    ans = Math.max(ans, cnt);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2114_maximum_number_of_words_found_in_sentences/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int mostWordsFound(String[] sentences) {
                int max = 0;
                for (String sentence : sentences) {
                    // 1. max 是滚动维护的历史最大值。新候选 countWords(sentence) 不能改进时保留原值。
                    max = Math.max(max, countWords(sentence));
                }
                return max;
            }

            private int countWords(String s) {
                int start = 0;
                int wc = 0;
                while (start < s.length()) {
                    // 2. 样例 1 中，观察本行执行后 end 的变化（节选）  0 → 6 → 10 → 14。
                    int end = start;
                    while (end < s.length() && Character.isLetter(s.charAt(end))) {
                        end++;
                    }
                    wc++;
                    start = ++end;
                }
                return wc;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2114, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2114,\"name\":\"mostWordsFound\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"alice and bob love leetcode\",\"i think so too\",\"this is great thanks very much\"]],\"expected\":6},{\"inputs\":[[\"please wait\",\"continue to fight\",\"continue to win\"]],\"expected\":3}]}";
}
