package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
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
 * LeetCode 345 · 反转字符串中的元音字母 / Reverse Vowels of a String · Easy
 * 配套笔记  ../LT_0345_双指针_反转字符串中的元音字母.md
 * 仅交换两端元音。
 * 手算样例 1（参数列表 → 参考结果）  ["IceCreAm"] → "AceCreIm"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #155
 * https://leetcode.cn/problems/reverse-vowels-of-a-string/
 * 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0345.Reverse%20Vowels%20of%20a%20String/README.md
 */
public class LT0345ReverseVowelsOfAString {
    public String reverseVowels(String s) {
        return new Method1.Solution().reverseVowels(s);
    }

    /**
     * 解法 1 · 双指针
     * 只反转元音，辅音位置不动。抽出元音再写回需额外数组。与反转整串相同，但只在元音上交换。 两端指针跳过非元音，相遇前交换，再继续收缩。元音集合用字符串（或集合）判定大小写。 我们可以用两个指针 $i$ 和 $j$，初始时分别指向字符串的首尾。 每次循环判断 $i$ 指向的字符是否是元音字母，如果不是则向后移动 $i$；同理，判断 $j$ 指向的字符是否是元音字母，如果不是则向前移动 $j$。如果此时 $i \lt j$，那么 $i$ 和 $j$ 指向的字符都是元音字母，交换这两个字符。然后向后移动 $i$，向前移动 $j$。继续上述操作，直到 $i ≥ j$。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0345.Reverse%20Vowels%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reverseVowels(String s) {
                boolean[] vowels = new boolean[128];
                for (char c : "aeiouAEIOU".toCharArray()) {
                    vowels[c] = true;
                }
                char[] cs = s.toCharArray();
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = cs.length - 1;
                while (i < j) {
                    while (i < j && !vowels[cs[i]]) {
                        ++i;
                    }
                    while (i < j && !vowels[cs[j]]) {
                        --j;
                    }
                    if (i < j) {
                        char t = cs[i];
                        cs[i] = cs[j];
                        cs[j] = t;
                        ++i;
                        --j;
                    }
                }
                return String.valueOf(cs);
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 每次在线性容器中查找可能遍历 n 项；若外层逐项扫描，保守时间 O(n²)，辅助 O(n)。使用散列索引时查询可降为期望常数。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_345.java
     */
    public static class Method2 {
        public static class Solution {
        public String reverseVowels(String s) {
            StringBuilder sb = new StringBuilder(s);
            Set<Character> vowels =
                    new HashSet(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
            // use two pointers approach would be the fastest
            int i = 0;
            // 1. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int j = s.length() - 1;
            while (i < j) {
                // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  I → c → C。
                char left = s.charAt(i);
                char right = s.charAt(j);
                while (i < j && !vowels.contains(left)) {
                    i++;
                    left = s.charAt(i);
                }
                while (i < j && !vowels.contains(right)) {
                    j--;
                    right = s.charAt(j);
                }
                char temp = left;
                sb.setCharAt(i, right);
                sb.setCharAt(j, temp);
                i++;
                j--;
            }
            return sb.toString();
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/345.%20Reverse%20Vowels%20of%20a%20String
     */
    public static class Method3 {
        public static class Solution {
          public String reverseVowels(String s) {
            StringBuilder sb = new StringBuilder(s);
            int l = 0;
            // r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int r = s.length() - 1;

            while (l < r) {
              while (l < r && !isVowel(sb.charAt(l)))
                ++l;
              while (l < r && !isVowel(sb.charAt(r)))
                --r;
              sb.setCharAt(l, s.charAt(r));
              sb.setCharAt(r, s.charAt(l));
              ++l;
              --r;
            }

            return sb.toString();
          }

          private boolean isVowel(char c) {
            return "aeiouAEIOU".indexOf(c) != -1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(345, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":345,\"name\":\"reverseVowels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"IceCreAm\"],\"expected\":\"AceCreIm\"},{\"inputs\":[\"leetcode\"],\"expected\":\"leotcede\"}]}";
}
