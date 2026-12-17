package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1087 · 花括号展开 / Brace Expansion · Medium
 * 配套笔记  ../LT_1087_回溯_花括号展开.md
 * 手算样例 1（参数列表 → 参考结果）  ["{a,b}c{d,e}f"] → ["acdf","acef","bcdf","bcef"]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1786
 * https://leetcode.cn/problems/brace-expansion/
 * 递归、Iteration、回溯
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
 */
public class LT1087BraceExpansion {
    public String[] expand(String s) {
        return new Method1.Solution().expand(s);
    }

    public String[] expandV3(String s) {
        return new Method3.Solution().expand(s);
    }

    /**
     * 解法 1 · 递归
     * The string consists of segments that are either single characters or groups of options inside braces. We process the string from left to right, extracting the options for each position. For the first position, we get all possible characters (sorted if from braces), then recursively generate all words from the remaining string. Each option at the current position is combined with each word from the recursive result.
     * 时间: O(N · 3^{N/7}) 空间: O(N · 3^{N/7})
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
     */
    public static class Method1 {
        public static class Solution {
            int storeFirstOptions(String s, int startPos, List<Character> firstOptions) {
                // If the first character is not '{', it means a single character
                if (s.charAt(startPos) != '{') {
                    firstOptions.add(s.charAt(startPos));
                } else {
                    // Store all the characters between '{' and '}'
                    while (s.charAt(startPos) != '}') {
                         if (s.charAt(startPos) >= 'a' && s.charAt(startPos) <= 'z') {
                             firstOptions.add(s.charAt(startPos));
                         }
                        // 样例 1 中，观察本行执行后 startPos 的变化（节选）  1 → 2 → 3 → 4。
                        startPos++;
                    }

                    // Sort the list
                    Collections.sort(firstOptions);
                }

                // Increment it to point to the next character to be considered
                return startPos + 1;
            }

            String[] findAllWords(String s, int startPos) {
                // Return empty string list if the string is empty
                if (startPos == s.length()) {
                    return new String[] {""};
                }

                List<Character> firstOptions = new ArrayList<>();

                // Store the characters for the first index as string in firstOptions
                int remStringStartPos = storeFirstOptions(s, startPos, firstOptions);
                String[] wordsWithRemString = findAllWords(s, remStringStartPos);

                List<String> expandedWords = new ArrayList<>();

                // Create new words by adding the character at the beginning
                for (Character c : firstOptions) {
                    for (String word : wordsWithRemString) {
                        expandedWords.add(c + word);
                    }
                }

                return expandedWords.toArray(new String[0]);
            }

            public String[] expand(String s) {
                return findAllWords(s, 0);
            }
        }
    }

    /**
     * 解法 2 · 排序
     * Instead of using recursion, we can build the words iteratively. Starting with an empty string, we process each segment of the input. For each segment, we take all current words and extend each one with every option from that segment. This is similar to a Cartesian product, building up the result position by position.
     * 时间: O(N · 3^{N/7}) 空间: O(N · 3^{N/7})
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
     */
    public static class Method2 {
        public static class Solution {
            int storeFirstOptions(String s, int startPos, List<String> firstOptions) {
                // If the first character is not '{', it means a single character
                if (s.charAt(startPos) != '{') {
                    firstOptions.add(String.valueOf(s.charAt(startPos)));
                } else {
                    // Store all the characters between '{' and '}'
                    while (s.charAt(startPos) != '}') {
                        if (s.charAt(startPos) >= 'a' && s.charAt(startPos) <= 'z') {
                            firstOptions.add(String.valueOf(s.charAt(startPos)));
                        }
                        // 1. 样例 1 中，观察本行执行后 startPos 的变化（节选）  1 → 2 → 3 → 4。
                        startPos++;
                    }

                    // Sort the list
                    Collections.sort(firstOptions);
                }

                // Increment it to point to the next character to be considered
                return startPos + 1;
            }

            String[] expand(String s) {
                List<String> expandedWords = Arrays.asList("");

                int startPos = 0;
                // 2. 边界自测  令 startPos 恰好等于 s.length()，不会进入循环体。若改变比较符号，最小反例是什么？
                while (startPos < s.length()) {
                    List<String> firstOptions = new ArrayList<>();
                    // Store the characters for the first index as string in firstOptions
                    int remStringStartPos = storeFirstOptions(s, startPos, firstOptions);

                    List<String> currWords = new ArrayList<>();
                    // Append the string in the list firstOptions to string in expandedWords
                    for (String word : expandedWords) {
                        for (String c : firstOptions) {
                            currWords.add(word + c);
                        }
                    }

                    // Update the list expandedWords to have all the words
                    expandedWords = currWords;
                    // Pointing to the next character to be considered
                    startPos = remStringStartPos;
                }

                return expandedWords.toArray(new String[0]);
            }
        }
    }

    /**
     * 解法 3 · 回溯
     * Backtracking is a natural fit for generating all combinations. First, we parse the input string to extract all options for each position. Then we build words character by character: at each position, we try each available option, add it to the current word, recurse to the next position, and then remove it (backtrack) to try the next option.
     * 时间: O(N · 3^{N/7}) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
     */
    public static class Method3 {
        public static class Solution {
            List<List<Character>> allOptions = new ArrayList<>();

            void storeAllOptions(String s) {
                for (int pos = 0; pos < s.length(); pos++) {
                    List<Character> currOptions = new ArrayList<>();

                    // If the first character is not '{', it means a single character
                     if (s.charAt(pos) != '{') {
                         currOptions.add(s.charAt(pos));
                     } else {
                         // Store all the characters between '{' and '}'
                         while (s.charAt(pos) != '}') {
                             if (s.charAt(pos) >= 'a' && s.charAt(pos) <= 'z') {
                                 currOptions.add(s.charAt(pos));
                             }
                             // 样例 1 中，观察本行执行后 pos 的变化（节选）  1 → 2 → 3 → 4。
                             pos++;
                         }
                         // Sort the list
                         Collections.sort(currOptions);
                     }

                    allOptions.add(currOptions);
                }
            }

            void generateWords(StringBuilder currString, List<String> expandedWords) {
                // If the currString is complete, we can store and return
                if (currString.length() == allOptions.size()) {
                    expandedWords.add(currString.toString());
                    return;
                }

                // Fetch the options for the current index
                List<Character> currOptions = allOptions.get(currString.length());

                // Add the character and go into recursion
                for (char c : currOptions) {
                    currString.append(c);
                    generateWords(currString, expandedWords);
                    // Backtrack to previous state
                    currString.deleteCharAt(currString.length() - 1);
                }
            }

            public String[] expand(String s) {
                // Store the character options for different indices
                storeAllOptions(s);

                List<String> expandedWords = new ArrayList<>();
                generateWords(new StringBuilder(), expandedWords);
                return expandedWords.toArray(new String[0]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1087, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1087,\"name\":\"expand\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"{a,b}c{d,e}f\"],\"expected\":[\"acdf\",\"acef\",\"bcdf\",\"bcef\"]},{\"inputs\":[\"abcd\"],\"expected\":[\"abcd\"]}]}";
}
