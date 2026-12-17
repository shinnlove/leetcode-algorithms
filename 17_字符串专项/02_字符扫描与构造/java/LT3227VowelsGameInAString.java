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
 * LeetCode 3227 · 字符串元音游戏 / Vowels Game in a String · Medium
 * 配套笔记  ../LT_3227_字符串专项_字符串元音游戏.md
 * 手算样例 1（参数列表 → 参考结果）  ["leetcoder"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1336
 * https://leetcode.cn/problems/vowels-game-in-a-string/
 * 脑筋急转弯、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3227.Vowels%20Game%20in%20a%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3227.%20Vowels%20Game%20in%20a%20String
 */
public class LT3227VowelsGameInAString {
    public boolean doesAliceWin(String s) {
        return new Method1.Solution().doesAliceWin(s);
    }

    public boolean doesAliceWinV2(String s) {
        return new Method2.Solution().doesAliceWin(s);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 双方轮流删除元音个数为奇的子串，不能行动者负。 $n≤ 10^5$，按博弈树搜索不可行，但元音总数 $k$ 已决定胜负。 $k=0$ 时先手无法行动； $k$ 为奇数时可删整串； $k$ 为偶数时可删掉 $k-1$ 个元音，留下一个使后手无法行动。因此只要存在一个元音，先手必胜，扫一遍即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3227.Vowels%20Game%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean doesAliceWin(String s) {
                for (int i = 0; i < s.length(); ++i) {
                    if ("aeiou".indexOf(s.charAt(i)) != -1) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3227.%20Vowels%20Game%20in%20a%20String
     */
    public static class Method2 {
        public static class Solution {
          public boolean doesAliceWin(String s) {
            // Let k be the number of vowels in s.
            // 1. If k == 0, Bob wins since Alice has no vowels to pick.
            // 2. If k % 2 == 1, Alice wins since Alice can pick the entire string.
            // 3. If k % 2 == 0, Alice wins since Alice can pick (k - 1) vowels,
            // then Bob will either pick a substring containing 0 vowels, resulting in
            // Alice picking the remaining entire string, or Bob couldn't pick at all
            // (the last vowel).
            return s.chars().anyMatch(c -> isVowel((char) c));
          }

          private boolean isVowel(char c) {
            return "aeiou".indexOf(Character.toLowerCase(c)) != -1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3227, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3227,\"name\":\"doesAliceWin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leetcoder\"],\"expected\":true},{\"inputs\":[\"bbcd\"],\"expected\":false}]}";
}
