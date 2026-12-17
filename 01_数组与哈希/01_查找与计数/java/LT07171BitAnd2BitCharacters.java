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
 * LeetCode 717 · 1 比特与 2 比特字符 / 1-bit and 2-bit Characters · Easy
 * 配套笔记  ../LT_0717_数组与哈希_1_比特与_2_比特字符.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,0]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1584
 * https://leetcode.cn/problems/1-bit-and-2-bit-characters/
 * 直接遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0717.1-bit%20and%202-bit%20Characters/README.md
 */
public class LT07171BitAnd2BitCharacters {
    public boolean isOneBitCharacter(int[] bits) {
        return new Method1.Solution().isOneBitCharacter(bits);
    }

    /**
     * 解法 1 · 直接遍历
     * 编码只含 $0$ 与 $10$、 $11$，问最后一位是否单独构成一个一比特字符。数组长度有限，从左到右按规则解码即可，无需回溯。 解码无歧义：遇到 $0$ 必是一比特，遇到 $1$ 必吞下后一位。因此只需模拟到倒数第二位之前，看停下来的位置是否恰好是最后一位。 下标 $i$ 每次增加 $bits[i]+1$，循环条件为 $i<n-1$。结束后 $i=n-1$ 当且仅当最后一位是单独的 $0$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 bits 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0717.1-bit%20and%202-bit%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isOneBitCharacter(int[] bits) {
                int i = 0, n = bits.length;
                while (i < n - 1) {
                    i += bits[i] + 1;
                }
                return i == n - 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(717, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":717,\"name\":\"isOneBitCharacter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,0]],\"expected\":true},{\"inputs\":[[1,1,1,0]],\"expected\":false}]}";
}
