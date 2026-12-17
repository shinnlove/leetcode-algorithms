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
 * LeetCode 557 · 反转字符串中的单词 III / Reverse Words in a String III · Easy
 * 配套笔记  ../LT_0557_字符串专项_反转字符串中的单词_III.md
 * 保持单词顺序，只反转单词内部。
 * 手算样例 1（参数列表 → 参考结果）  ["Let's take LeetCode contest"] → "s'teL ekat edoCteeL tsetnoc"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #503
 * https://leetcode.cn/problems/reverse-words-in-a-string-iii/
 * 模拟、双指针 - I、双指针 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0557.Reverse%20Words%20in%20a%20String%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md
 */
public class LT0557ReverseWordsInAStringIII {
    public String reverseWords(String s) {
        return new Method1.Solution().reverseWords(s);
    }

    public String reverseWordsV2(String s) {
        return new Method2.Solution().reverseWords(s);
    }

    public String reverseWordsV3(String s) {
        return new Method3.Solution().reverseWords(s);
    }

    /**
     * 解法 1 · 模拟
     * 要反转每个单词，单词之间的空格保留。按空格切开、逐词反转再拼回即可。 `split` 得到单词数组，每个单词 `[::-1]` 后用空格连接。不必自己维护双指针，除非题目禁止库函数。 我们可以将字符串 $s$ 按照空格分割成单词数组 $words$，然后将每个单词反转后再拼接成字符串。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0557.Reverse%20Words%20in%20a%20String%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reverseWords(String s) {
                String[] words = s.split(" ");
                for (int i = 0; i < words.length; ++i) {
                    words[i] = new StringBuilder(words[i]).reverse().toString();
                }
                return String.join(" ", words);
            }
        }
    }

    /**
     * 解法 2 · 双指针 - I
     * We can reverse each word in place by identifying word boundaries and using two pointers to swap characters within each word. As we scan through the string, we track where each word starts. When we encounter a space or reach the end, we know the word boundaries and can reverse that segment. This approach modifies a character array copy of the string directly.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md
     */
    public static class Method2 {
        public static class Solution {
            public String reverseWords(String s) {
                char[] chars = s.toCharArray();
                int l = 0;
                for (int r = 0; r < chars.length; r++) {
                    if (chars[r] == ' ' || r == chars.length - 1) {
                        int tempL = l, tempR = (chars[r] == ' ') ? r - 1 : r;
                        // 1. 边界自测  令 tempL 恰好等于 tempR，不会进入循环体。若改变比较符号，最小反例是什么？
                        while (tempL < tempR) {
                            char temp = chars[tempL];
                            chars[tempL] = chars[tempR];
                            chars[tempR] = temp;
                            // 2. 样例 1 中，观察本行执行后 tempL 的变化（节选）  1 → 2 → 7 → 8。
                            tempL++;
                            tempR--;
                        }
                        l = r + 1;
                    }
                }
                return new String(chars);
            }
        }
    }

    /**
     * 解法 3 · 双指针 - II
     * This is a cleaner variation of the two-pointer approach. Instead of checking for word boundaries at every position, we explicitly find each word by scanning for non-space characters. Once we locate a word's start, we scan to find its end, reverse the word in place, then jump to the next word. This makes the logic more explicit and easier to follow.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md
     */
    public static class Method3 {
        public static class Solution {
            public String reverseWords(String s) {
                char[] arr = s.toCharArray();
                int n = arr.length;

                for (int i = 0; i < n; i++) {
                    if (arr[i] != ' ') {
                        int j = i;
                        while (j < n && arr[j] != ' ') {
                            j++;
                        }
                        reverse(arr, i, j - 1);
                        i = j;
                    }
                }
                return new String(arr);
            }

            private void reverse(char[] arr, int i, int j) {
                // 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (i < j) {
                    char temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    i++;
                    j--;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(557, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":557,\"name\":\"reverseWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"Let's take LeetCode contest\"],\"expected\":\"s'teL ekat edoCteeL tsetnoc\"},{\"inputs\":[\"Mr Ding\"],\"expected\":\"rM gniD\"}]}";
}
