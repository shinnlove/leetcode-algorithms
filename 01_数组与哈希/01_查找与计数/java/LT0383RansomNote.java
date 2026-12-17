package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 383 · 赎金信 / Ransom Note · Easy
 * 配套笔记  ../LT_0383_数组与哈希_赎金信.md
 * 目标计数不能超过来源计数。
 * 手算样例 1（参数列表 → 参考结果）  ["a","b"] → false
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #153
 * https://leetcode.cn/problems/ransom-note/
 * 哈希表或数组、Count Frequency (优化)、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0383.Ransom%20Note/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ransom-note.md
 */
public class LT0383RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        return new Method1.Solution().canConstruct(ransomNote, magazine);
    }

    public boolean canConstructV2(String ransomNote, String magazine) {
        return new Method2.Solution().canConstruct(ransomNote, magazine);
    }

    public boolean canConstructV3(String ransomNote, String magazine) {
        return new Method3.Solution().canConstruct(ransomNote, magazine);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 判断 `ransomNote` 的字母是否都能从 `magazine` 中取出。多重集合包含关系。 统计杂志字母频次，再扫勒索信逐个减一；任一字母减成负数则不够。字母表大小为 $26$。 我们可以用一个哈希表或长度为 $26$ 的数组 $cnt$ 记录字符串 `magazine` 中所有字符出现的次数。然后遍历字符串 `ransomNote`，对于其中的每个字符 $c$，我们将其从 $cnt$ 的次数减 $1$，如果减 $1$ 之后的次数小于 $0$，说明 $c$ 在 `magazine` 中出现的次数不够，因此无法构成 `ransomNote`，返回 $false$ 即可。 否则，遍历结束后，说明 `ransomNote` 中的每个字符都可以在 `magazine` 中找到对应的字符，因此返回 $true$。
     * 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别为字符串 ransomNote 和 magazine 的长度；而 C 为字符集的大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0383.Ransom%20Note/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canConstruct(String ransomNote, String magazine) {
                int[] cnt = new int[26];
                for (int i = 0; i < magazine.length(); ++i) {
                    // cnt 以 magazine.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[magazine.charAt(i) - 'a'];
                }
                for (int i = 0; i < ransomNote.length(); ++i) {
                    if (--cnt[ransomNote.charAt(i) - 'a'] < 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · Count Frequency (优化)
     * We can optimize further by using a single count array. First, we count all characters in the magazine. Then, as we iterate through the ransom note, we decrement the count for each character. If any count goes negative, the magazine does not have enough of that character.
     * 时间: O(m + n) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ransom-note.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canConstruct(String ransomNote, String magazine) {
                int[] count = new int[26];
                for (char c : magazine.toCharArray()) {
                    // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[c - 'a']++;
                }
                for (char c : ransomNote.toCharArray()) {
                    if (--count[c - 'a'] < 0) return false;
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * For each character in the ransom note, we search for a matching character in the magazine. When found, we remove that character from the magazine so it cannot be reused. If any character cannot be found, we know the ransom note cannot be constructed.
     * 时间: O(m * n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ransom-note.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canConstruct(String ransomNote, String magazine) {
                List<Character> mag = new ArrayList<>();
                for (char c : magazine.toCharArray()) {
                    mag.add(c);
                }

                for (char c : ransomNote.toCharArray()) {
                    if (!mag.contains(c)) return false;
                    mag.remove((Character) c);
                }

                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(383, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":383,\"name\":\"canConstruct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"a\",\"b\"],\"expected\":false},{\"inputs\":[\"aa\",\"ab\"],\"expected\":false},{\"inputs\":[\"aa\",\"aab\"],\"expected\":true}]}";
}
