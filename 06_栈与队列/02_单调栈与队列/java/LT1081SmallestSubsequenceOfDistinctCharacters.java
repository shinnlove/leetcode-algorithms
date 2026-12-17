package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 1081 · 不同字符的最小子序列 / Smallest Subsequence of Distinct Characters · Medium
 * 配套笔记  ../LT_1081_栈与队列_不同字符的最小子序列.md
 * 与去重字母同一贪心栈模型。
 * 手算样例 1（参数列表 → 参考结果）  ["bcabc"] → "abc"
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #354
 * https://leetcode.cn/problems/smallest-subsequence-of-distinct-characters/
 * 栈、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1081.Smallest%20Subsequence%20of%20Distinct%20Characters/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1081.%20Smallest%20Subsequence%20of%20Distinct%20Characters
 */
public class LT1081SmallestSubsequenceOfDistinctCharacters {
    public String smallestSubsequence(String text) {
        return new Method1.Solution().smallestSubsequence(text);
    }

    public String smallestSubsequenceV2(String text) {
        return new Method2.Solution().smallestSubsequence(text);
    }

    /**
     * 解法 1 · 栈
     * 要在保持相对顺序的前提下让每种字符各出现一次且字典序最小。 $n≤ 1000$，可用单调栈：后面还会再出现的较大栈顶可以弹出。 记下每个字符最后出现下标。从左扫描，已在栈中则跳过；否则弹出栈顶中「比当前大且后面还有」的字符，再压入当前字符。 用集合记录栈内字符，避免重复入栈。栈中顺序即为答案。 我们用一个数组 $last$ 记录字符串 $s$ 每个字符最后一次出现的位置，用栈来保存结果字符串，用一个数组 $vis$ 或者一个整型变量 $mask$ 记录当前字符是否在栈中。 遍历字符串 $s$，对于每个字符 $c$，如果 $c$ 不在栈中，我们就需要判断栈顶元素是否大于 $c$，如果大于 $c$，且栈顶元素在后面还会出现，我们就将栈顶元素弹出，将 $c$ 压入栈中。 最后将栈中元素拼接成字符串作为结果返回。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1081.Smallest%20Subsequence%20of%20Distinct%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String smallestSubsequence(String text) {
                // 要在保持相对顺序的前提下让每种字符各出现一次且字典序最小。 n\le 1000，可用单调栈：后面还会再出现的较大栈顶可以弹出。 记下每个字符最后出现下标。从左扫描，已在栈中则跳过；否则弹出栈顶中「比当前大且后面还有」的字符，再压入当前字符。 用集合记录栈内字符，避免重复入栈。栈中顺序即为答案。
                int[] cnt = new int[26];
                for (char c : text.toCharArray()) {
                    ++cnt[c - 'a'];
                }
                boolean[] vis = new boolean[26];
                char[] cs = new char[text.length()];
                int top = -1;
                for (char c : text.toCharArray()) {
                    --cnt[c - 'a'];
                    if (!vis[c - 'a']) {
                        while (top >= 0 && c < cs[top] && cnt[cs[top] - 'a'] > 0) {
                            vis[cs[top--] - 'a'] = false;
                        }
                        cs[++top] = c;
                        vis[c - 'a'] = true;
                    }
                }
                return String.valueOf(cs, 0, top + 1);
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1081.%20Smallest%20Subsequence%20of%20Distinct%20Characters
     */
    public static class Method2 {
        public static class Solution {
          public String smallestSubsequence(String text) {
            StringBuilder sb = new StringBuilder();
            int[] count = new int[128];
            boolean[] used = new boolean[128];

            for (final char c : text.toCharArray())
              ++count[c];

            for (final char c : text.toCharArray()) {
              --count[c];
              if (used[c])
                continue;
              while (sb.length() > 0 && last(sb) > c && count[last(sb)] > 0) {
                used[last(sb)] = false;
                sb.setLength(sb.length() - 1);
              }
              used[c] = true;
              sb.append(c);
            }

            return sb.toString();
          }

          private char last(StringBuilder sb) {
            return sb.charAt(sb.length() - 1);
          }
        }
    }


    /**
     * 解法 3 · 栈与位运算
     * 方法一用哈希集合判断是否在栈中。字符只有 $26$ 个，一位掩码即可标记在栈与否，弹出时异或相应位。 其余逻辑——最后出现位置与单调栈——与方法一相同。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1081.Smallest%20Subsequence%20of%20Distinct%20Characters/README.md
     */
    public static class Method3 {
        public static class Solution {
            public String smallestSubsequence(String s) {
                int n = s.length();
                int[] last = new int[26];
                for (int i = 0; i < n; ++i) {
                    last[s.charAt(i) - 'a'] = i;
                }
                Deque<Character> stk = new ArrayDeque<>();
                int mask = 0;
                for (int i = 0; i < n; ++i) {
                    char c = s.charAt(i);
                    if (((mask >> (c - 'a')) & 1) == 1) {
                        continue;
                    }
                    while (!stk.isEmpty() && stk.peek() > c && last[stk.peek() - 'a'] > i) {
                        mask ^= 1 << (stk.pop() - 'a');
                    }
                    // 样例 1 中，观察本行执行后 stk 的变化（节选）  [b] → [c,b] → [a] → [b,a]。
                    stk.push(c);
                    mask |= 1 << (c - 'a');
                }
                StringBuilder ans = new StringBuilder();
                for (char c : stk) {
                    ans.append(c);
                }
                return ans.reverse().toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1081, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1081,\"name\":\"smallestSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"bcabc\"],\"expected\":\"abc\"},{\"inputs\":[\"cbacdcbc\"],\"expected\":\"acdb\"}]}";
}
