package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;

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
 * LeetCode 3136 · 有效单词 / Valid Word · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1063
 * https://leetcode.cn/problems/valid-word/
 * 模拟、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3136.Valid%20Word/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3136.%20Valid%20Word
 */
public class LT3136ValidWord {
    public boolean isValid(String word) {
        return new Method1.Solution().isValid(word);
    }

    public boolean isValidV2(String word) {
        return new Method2.Solution().isValid(word);
    }

    /**
     * 解法 1 · 模拟
     * 合法单词需长度至少 $3$、仅含字母数字，且同时出现元音与辅音。条件彼此独立，一次扫描即可判定。 无需自动机或多次遍历。非字母数字立即失败；字母再按元音集合分类。 先判长度，再维护 $has\_vowel$ 与 $has\_consonant$，结束时二者均为真则合法。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3136.Valid%20Word/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isValid(String word) {
                if (word.length() < 3) {
                    return false;
                }
                boolean hasVowel = false, hasConsonant = false;
                boolean[] vs = new boolean[26];
                for (char c : "aeiou".toCharArray()) {
                    vs[c - 'a'] = true;
                }
                for (char c : word.toCharArray()) {
                    if (Character.isAlphabetic(c)) {
                        if (vs[Character.toLowerCase(c) - 'a']) {
                            hasVowel = true;
                        } else {
                            hasConsonant = true;
                        }
                    } else if (!Character.isDigit(c)) {
                        return false;
                    }
                }
                return hasVowel && hasConsonant;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return Character.isLetter(c) && !isVowel(c)` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3136.%20Valid%20Word
     */
    public static class Method2 {
        public static class Solution {
          public boolean isValid(String word) {
            return word.length() >= 3 && word.chars().allMatch(Character::isLetterOrDigit) &&
                word.chars().anyMatch(c -> isVowel((char) c)) &&
                word.chars().anyMatch(c -> isConsonant((char) c));
          }

          private boolean isVowel(char c) {
            return "aeiouAEIOU".indexOf(c) != -1;
          }

          private boolean isConsonant(char c) {
            return Character.isLetter(c) && !isVowel(c);
          }
        }
    }


    /**
     * 解法 3 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3136.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean isValid(String word) {
            if (word.length() < 3) {
                return false;
            }
            Set<Character> vowels =
                    new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
            boolean containsVowel = false;
            boolean containsConsonant = false;
            for (char c : word.toCharArray()) {
                if (vowels.contains(c)) {
                    containsVowel = true;
                } else if (Character.isAlphabetic(c)) {
                    containsConsonant = true;
                } else if (!Character.isDigit(c)) {
                    return false;
                }
            }
            return containsVowel && containsConsonant;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3136, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3136,\"name\":\"isValid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"234Adas\"],\"expected\":true},{\"inputs\":[\"b3\"],\"expected\":false},{\"inputs\":[\"a3$e\"],\"expected\":false}]}";
}
