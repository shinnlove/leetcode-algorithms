package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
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
 * LeetCode 500 · 键盘行 / Keyboard Row · Easy
 * 配套笔记  ../LT_0500_字符串专项_键盘行.md
 * 手算样例 1（参数列表 → 参考结果）  [["Hello","Alaska","Dad","Peace"]] → ["Alaska","Dad"]
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1369
 * https://leetcode.cn/problems/keyboard-row/
 * 字符映射、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0500.Keyboard%20Row/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/500.%20Keyboard%20Row
 */
public class LT0500KeyboardRow {
    public String[] findWords(String[] words) {
        return new Method1.Solution().findWords(words);
    }

    public String[] findWordsV2(String[] words) {
        return new Method2.Solution().findWords(words);
    }

    /**
     * 解法 1 · 字符映射
     * 集合判断已经是线性扫描，但每个单词都要新建集合并做三次子集比较，常数偏大。 将二十六字母预先映射到行号后，只需核对单词内所有字母是否与首字母同行。映射表长度为字符集大小，判断仍是一遍扫描，实现更直接。
     * 时间复杂度 O(L)，空间复杂度 O(C)。其中 L 为所有字符串的长度之和；而 C 为字符集的大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0500.Keyboard%20Row/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] findWords(String[] words) {
                String s = "12210111011122000010020202";
                List<String> ans = new ArrayList<>();
                for (var w : words) {
                    String t = w.toLowerCase();
                    char x = s.charAt(t.charAt(0) - 'a');
                    boolean ok = true;
                    for (char c : t.toCharArray()) {
                        if (s.charAt(c - 'a') != x) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["Alaska"] → ["Alaska","Dad"]。
                        ans.add(w);
                    }
                }
                return ans.toArray(new String[0]);
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/500.%20Keyboard%20Row
     */
    public static class Method2 {
        public static class Solution {
          public String[] findWords(String[] words) {
            List<String> ans = new ArrayList<>();
            final int[] rows = {2, 3, 3, 2, 1, 2, 2, 2, 1, 2, 2, 2, 3,
                                3, 1, 1, 1, 1, 2, 1, 1, 3, 1, 3, 1, 3};

            for (final String word : words) {
              final String lowerWord = word.toLowerCase();
              final int row = rows[lowerWord.charAt(0) - 'a'];
              final boolean isValid = lowerWord.chars().allMatch(c -> rows[c - 'a'] == row);
              if (isValid)
                ans.add(word);
            }

            return ans.toArray(new String[0]);
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0500_keyboard_row/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private boolean check(String str, String word) {
                for (char ch : word.toCharArray()) {
                    if (str.indexOf(ch) < 0) {
                        return false;
                    }
                }
                return true;
            }

            public String[] findWords(String[] words) {
                List<String> arr = new ArrayList<>();
                for (String word : words) {
                    // 样例 1 中，观察本行执行后 w 的变化（节选）  "hello" → "alaska" → "dad" → "peace"。
                    String w = word.toLowerCase();
                    if (check("qwertyuiop", w) || check("asdfghjkl", w) || check("zxcvbnm", w)) {
                        arr.add(word);
                    }
                }
                String[] ans = new String[arr.size()];
                ans = arr.toArray(ans);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(500, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":500,\"name\":\"findWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"Hello\",\"Alaska\",\"Dad\",\"Peace\"]],\"expected\":[\"Alaska\",\"Dad\"]},{\"inputs\":[[\"omk\"]],\"expected\":[]},{\"inputs\":[[\"adsdf\",\"sfd\"]],\"expected\":[\"adsdf\",\"sfd\"]}]}";
}
