package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 2287 · 重排字符形成目标字符串 / Rearrange Characters to Make Target String · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1963
 * https://leetcode.cn/problems/rearrange-characters-to-make-target-string/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2287.Rearrange%20Characters%20to%20Make%20Target%20String/README.md
 */
public class LT2287RearrangeCharactersToMakeTargetString {
    public int rearrangeCharacters(String s, String target) {
        return new Method1.Solution().rearrangeCharacters(s, target);
    }

    /**
     * 解法 1 · 计数
     * 用 $s$ 中的字母复制 $target$ 尽量多次，字母不能重复使用。 $|s|≤ 100$，瓶颈是 $target$ 中需求最多、相对供给最少的那个字母。 分别计数后，对 $target$ 的每种字母取 $⌊ cnt_1[c]/cnt_2[c] ⌋$ 的最小值。
     * 时间复杂度 O(n + m)，空间复杂度 O(／\Sigma／)。其中 n 和 m 分别是字符串 s 和 target 的长度。而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2287.Rearrange%20Characters%20to%20Make%20Target%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int rearrangeCharacters(String s, String target) {
                int[] cnt1 = new int[26];
                int[] cnt2 = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    ++cnt1[s.charAt(i) - 'a'];
                }
                for (int i = 0; i < target.length(); ++i) {
                    ++cnt2[target.charAt(i) - 'a'];
                }
                int ans = 100;
                for (int i = 0; i < 26; ++i) {
                    if (cnt2[i] > 0) {
                        ans = Math.min(ans, cnt1[i] / cnt2[i]);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 代码使用字符排序键、散列表。与首解相比，省去字符编码表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2287.java
     */
    public static class Method2 {
        public static class Solution {
        public int rearrangeCharacters(String s, String target) {
            Map<Character, Integer> targetMap = new HashMap<>();
            for (char c : target.toCharArray()) {
                targetMap.put(c, targetMap.getOrDefault(c, 0) + 1);
            }
            Map<Character, Integer> sMap = new HashMap<>();
            for (char c : s.toCharArray()) {
                sMap.put(c, sMap.getOrDefault(c, 0) + 1);
            }
            int result = Integer.MAX_VALUE;
            for (char c : targetMap.keySet()) {
                int targetCount = targetMap.get(c);
                result = Math.min(result, sMap.getOrDefault(c, 0) / targetCount);
            }
            return result;
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return copies` 给出了这一版最终取值的位置。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2287_rearrange_characters_to_make_target_string/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int rearrangeCharacters(String s, String target) {
                return getMaxCopies(target, getCharCount(s), getCharCount(target));
            }

            private int[] getCharCount(String str) {
                int[] charToCount = new int[26];
                for (int i = 0; i < str.length(); i++) {
                    charToCount[str.charAt(i) - 'a']++;
                }
                return charToCount;
            }

            private int getMaxCopies(String target, int[] sCount, int[] tCount) {
                int copies = Integer.MAX_VALUE;
                for (int i = 0; i < target.length(); i++) {
                    int ch = target.charAt(i) - 'a';
                    copies = Math.min(copies, sCount[ch] / tCount[ch]);
                }
                return copies;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2287, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2287,\"name\":\"rearrangeCharacters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ilovecodingonleetcode\",\"code\"],\"expected\":2},{\"inputs\":[\"abcba\",\"abc\"],\"expected\":1},{\"inputs\":[\"abbaccaddaeea\",\"aaaaa\"],\"expected\":1}]}";
}
