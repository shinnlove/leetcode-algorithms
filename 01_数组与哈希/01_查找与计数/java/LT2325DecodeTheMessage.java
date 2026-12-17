package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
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
 * LeetCode 2325 · 解密消息 / Decode the Message · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1212
 * https://leetcode.cn/problems/decode-the-message/
 * 数组或哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2325.Decode%20the%20Message/README.md
 */
public class LT2325DecodeTheMessage {
    public String decodeMessage(String key, String message) {
        return new Method1.Solution().decodeMessage(key, message);
    }

    /**
     * 解法 1 · 数组或哈希表
     * 密钥按首次出现的字母依次对应 $a,b,c,\ldots$。 $key$ 与 $message$ 均不超过 $2000$，建表后替换即可。 用哈希表记下每个字母第一次出现时分到的明文，空格保持空格。遍历 $message$ 按表写出译文，避免对每个字符重新扫描密钥。
     * 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别为 key 和 message 的长度；而 C 为字符集大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2325.Decode%20the%20Message/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String decodeMessage(String key, String message) {
                char[] d = new char[128];
                d[' '] = ' ';
                for (int i = 0, j = 0; i < key.length(); ++i) {
                    char c = key.charAt(i);
                    if (d[c] == 0) {
                        d[c] = (char) ('a' + j++);
                    }
                }
                char[] ans = message.toCharArray();
                for (int i = 0; i < ans.length; ++i) {
                    ans[i] = d[ans[i]];
                }
                return String.valueOf(ans);
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 代码使用散列表。与首解相比，省去字符排序键。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2301_2400/s2325_decode_the_message/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String decodeMessage(String key, String message) {
                StringBuilder sb = new StringBuilder();
                Map<Character, Character> temp = new HashMap<>();
                char[] alphabet = new char[26];
                int itr = 0;
                for (char c = 'a'; c <= 'z'; ++c) {
                    alphabet[c - 'a'] = c;
                }
                for (int i = 0; i < key.length(); i++) {
                    if (!temp.containsKey(key.charAt(i)) && key.charAt(i) != ' ') {
                        temp.put(key.charAt(i), alphabet[itr++]);
                    }
                }
                for (int j = 0; j < message.length(); j++) {
                    if (message.charAt(j) == ' ') {
                        sb.append(' ');
                    } else {
                        char result = temp.get(message.charAt(j));
                        sb.append(result);
                    }
                }
                return sb.toString();
            }
        }
    }


    /**
     * 解法 3 · 散列表实现
     * 代码使用散列表。与首解相比，省去字符编码表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2325.java
     */
    public static class Method3 {
        public static class Solution {
        public String decodeMessage(String key, String message) {
            Map<Character, Character> map = new HashMap<>();
            char realChar = 'a';
            for (char c : key.toCharArray()) {
                if (c == ' ') {
                    continue;
                }
                if (!map.containsKey(c)) {
                    map.put(c, realChar);
                    realChar++;
                }
                if (map.size() >= 26) {
                    break;
                }
            }
            StringBuilder sb = new StringBuilder();
            for (char c : message.toCharArray()) {
                if (c == ' ') {
                    sb.append(' ');
                } else {
                    sb.append(map.get(c));
                }
            }
            return sb.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2325, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2325,\"name\":\"decodeMessage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"the quick brown fox jumps over the lazy dog\",\"vkbs bs t suepuv\"],\"expected\":\"this is a secret\"},{\"inputs\":[\"eljuxhpwnyrdgtqkviszcfmabo\",\"zwx hnfx lqantp mnoeius ycgk vcnjrdb\"],\"expected\":\"the five boxing wizards jump quickly\"}]}";
}
