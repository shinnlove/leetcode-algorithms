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
 * LeetCode 2942 · 查找包含给定字符的单词 / Find Words Containing Character · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #888
 * https://leetcode.cn/problems/find-words-containing-character/
 * 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2942.Find%20Words%20Containing%20Character/README.md
 */
public class LT2942FindWordsContainingCharacter {
    public List<Integer> findWordsContaining(String[] words, char x) {
        return new Method1.Solution().findWordsContaining(words, x);
    }

    /**
     * 解法 1 · 遍历
     * 返回含字符 $x$ 的单词下标。 $words$ 长度与串长均 $≤ 50$，对每个单词做一次成员判断即可。 列表推导按枚举顺序收集下标，无需额外索引结构。
     * 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为字符串数组 words 中所有字符串的长度和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2942.Find%20Words%20Containing%20Character/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findWordsContaining(String[] words, char x) {
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < words.length; ++i) {
                    if (words[i].indexOf(x) != -1) {
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2942, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2942,\"name\":\"findWordsContaining\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"leet\",\"code\"],\"e\"],\"expected\":[0,1]},{\"inputs\":[[\"abc\",\"bcd\",\"aaaa\",\"cbc\"],\"a\"],\"expected\":[0,2]},{\"inputs\":[[\"abc\",\"bcd\",\"aaaa\",\"cbc\"],\"z\"],\"expected\":[]}]}";
}
