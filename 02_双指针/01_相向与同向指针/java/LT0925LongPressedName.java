package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 925 · 长按键入 / Long Pressed Name · Easy
 * 配套笔记  ../LT_0925_双指针_长按键入.md
 * 手算样例 1（参数列表 → 参考结果）  ["alex","aaleex"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #986
 * https://leetcode.cn/problems/long-pressed-name/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0925.Long%20Pressed%20Name/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/925.%20Long%20Pressed%20Name
 */
public class LT0925LongPressedName {
    public boolean isLongPressedName(String name, String typed) {
        return new Method1.Solution().isLongPressedName(name, typed);
    }

    public boolean isLongPressedNameV2(String name, String typed) {
        return new Method2.Solution().isLongPressedName(name, typed);
    }

    /**
     * 解法 1 · 双指针
     * 判断 $typed$ 是否由 $name$ 经长按得到，即每一段连续相同字符只能变长、不能变短或换字母。长度至多 $1000$，按段比较即可。 双指针同时扫两串：当前字符必须相同，再各自数完这一段；若 $name$ 该段更长则失败。两串都恰好走完才合法。 我们利用两个指针 $i$ 和 $j$ 分别指向字符串 $typed$ 和 $name$ 的第一个字符，然后开始遍历，如果 $typed[j] \neq name[i]$，说明两个字符串不匹配，直接返回 $False$。否则，我们找到连续相同的字符的下一个位置，分别记为 $x$ 和 $y$，如果 $x - i > y - j$，说明 $typed$ 中的字符个数小于 $name$ 中的字符个数，直接返回 $False$。否则，我们将 $i$ 和 $j$ 更新为 $x$ 和 $y$，继续遍历，直到 $i$ 和 $j$ 分别遍历完 $name$ 和 $typed$，返回 $True$。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 name 和 typed 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0925.Long%20Pressed%20Name/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isLongPressedName(String name, String typed) {
                int m = name.length(), n = typed.length();
                int i = 0, j = 0;
                while (i < m && j < n) {
                    if (name.charAt(i) != typed.charAt(j)) {
                        return false;
                    }
                    int x = i + 1;
                    while (x < m && name.charAt(x) == name.charAt(i)) {
                        ++x;
                    }
                    int y = j + 1;
                    while (y < n && typed.charAt(y) == typed.charAt(j)) {
                        ++y;
                    }
                    if (x - i > y - j) {
                        return false;
                    }
                    i = x;
                    j = y;
                }
                return i == m && j == n;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/925.%20Long%20Pressed%20Name
     */
    public static class Method2 {
        public static class Solution {
          public boolean isLongPressedName(String name, String typed) {
            int i = 0;

            for (int j = 0; j < typed.length(); ++j)
              if (i < name.length() && name.charAt(i) == typed.charAt(j))
                ++i;
              else if (j == 0 || typed.charAt(j) != typed.charAt(j - 1))
                return false;

            return i == name.length();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(925, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":925,\"name\":\"isLongPressedName\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"alex\",\"aaleex\"],\"expected\":true},{\"inputs\":[\"saeed\",\"ssaaedd\"],\"expected\":false}]}";
}
