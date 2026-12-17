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
 * LeetCode 1119 · 删去字符串中的元音 / Remove Vowels from a String · Easy
 * 配套笔记  ../LT_1119_字符串专项_删去字符串中的元音.md
 * 手算样例 1（参数列表 → 参考结果）  ["leetcodeisacommunityforcoders"] → "ltcdscmmntyfrcdrs"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1952
 * https://leetcode.cn/problems/remove-vowels-from-a-string/
 * 模拟、哈希集合、双指针 (In-Place)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1119.Remove%20Vowels%20from%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
 */
public class LT1119RemoveVowelsFromAString {
    public String removeVowels(String s) {
        return new Method1.Solution().removeVowels(s);
    }

    public String removeVowelsV2(String s) {
        return new Method2.Solution().removeVowels(s);
    }

    public String removeVowelsV3(String s) {
        return new Method3.Solution().removeVowels(s);
    }

    /**
     * 解法 1 · 模拟
     * 过滤元音是逐字符判定，一次扫描并跳过 `aeiou` 即可拼出结果。多次调用替换函数会重复遍历，没有必要。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1119.Remove%20Vowels%20from%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeVowels(String s) {
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')) {
                        ans.append(c);
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间: O(n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeVowels(String s) {
                Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
                StringBuilder res = new StringBuilder();
                for (char c : s.toCharArray()) {
                    if (!vowels.contains(c)) {
                        res.append(c);
                    }
                }
                return res.toString();
            }
        }
    }

    /**
     * 解法 3 · 双指针 (In-Place)
     * 时间: O(n) 空间: O(n) for the character array.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String removeVowels(String s) {
                char[] chars = s.toCharArray();
                int j = 0;
                for (int i = 0; i < chars.length; i++) {
                    if ("aeiou".indexOf(chars[i]) == -1) {
                        chars[j++] = chars[i];
                    }
                }
                return new String(chars, 0, j);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1119, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1119,\"name\":\"removeVowels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leetcodeisacommunityforcoders\"],\"expected\":\"ltcdscmmntyfrcdrs\"},{\"inputs\":[\"aeiou\"],\"expected\":\"\"}]}";
}
