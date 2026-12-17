package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;
import java.util.ArrayDeque;
import java.util.Deque;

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
 * LeetCode 316 · 去除重复字母 / Remove Duplicate Letters · Medium
 * 配套笔记  ../LT_0316_栈与队列_去除重复字母.md
 * 每个字符一次，只有后面还会出现时才能弹出。
 * 手算样例 1（参数列表 → 参考结果）  ["bcabc"] → "abc"
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #246
 * https://leetcode.cn/problems/remove-duplicate-letters/
 * 栈、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0316.Remove%20Duplicate%20Letters/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/316.%20Remove%20Duplicate%20Letters
 */
public class LT0316RemoveDuplicateLetters {
    public String removeDuplicateLetters(String s) {
        return new Method1.Solution().removeDuplicateLetters(s);
    }

    public String removeDuplicateLettersV2(String s) {
        return new Method2.Solution().removeDuplicateLetters(s);
    }

    /**
     * 解法 1 · 栈
     * 求最小字典序的去重子序列，且须用尽每种出现过的字符各一次。若在全部子序列中选最小者，状态过多。 记录每字符最后出现位置。从左扫描，已在栈中则跳过；否则在栈顶更大且后面还会出现时弹出，再压入当前字符。单调栈保证局部最小，最后出现位置保证弹出仍可补回。 我们用一个数组 `last` 记录每个字符最后一次出现的位置，用栈来保存结果字符串，用一个数组 `vis` 或者一个整型变量 `mask` 记录当前字符是否在栈中。 遍历字符串 $s$，对于每个字符 $c$，如果 $c$ 不在栈中，我们就需要判断栈顶元素是否大于 $c$，如果大于 $c$，且栈顶元素在后面还会出现，我们就将栈顶元素弹出，将 $c$ 压入栈中。 最后将栈中元素拼接成字符串作为结果返回。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0316.Remove%20Duplicate%20Letters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeDuplicateLetters(String s) {
                // 求最小字典序的去重子序列，且须用尽每种出现过的字符各一次。若在全部子序列中选最小者，状态过多。 记录每字符最后出现位置。从左扫描，已在栈中则跳过；否则在栈顶更大且后面还会出现时弹出，再压入当前字符。单调栈保证局部最小，最后出现位置保证弹出仍可补回。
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

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/316.%20Remove%20Duplicate%20Letters
     */
    public static class Method2 {
        public static class Solution {
          public String removeDuplicateLetters(String s) {
            StringBuilder sb = new StringBuilder();
            int[] count = new int[128];
            boolean[] used = new boolean[128];

            for (final char c : s.toCharArray())
              ++count[c];

            for (final char c : s.toCharArray()) {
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
     * 解法 3 · 单调栈
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/08-1-Stack/3-Monotonic-Stack/0316-remove-duplicate-letters/src/Solution2.java
     */
    public static class Method3 {
        public static class Solution {

            // 哨兵

            public String removeDuplicateLetters(String s) {
                int len = s.length();
                // 1. 边界自测  令 len 恰好等于 2，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (len < 2) {
                    return s;
                }

                char[] charArray = s.toCharArray();
                // 记录每个字符出现的最后一个位置
                int[] lastIndex = new int[26];
                for (int i = 0; i < len; i++) {
                    lastIndex[charArray[i] - 'a'] = i;
                }

                Deque<Character> stack = new ArrayDeque<>(len);
                stack.addLast('a');
                // 栈中有的字符记录在这里
                boolean[] visited = new boolean[26];
                for (int i = 0; i < len; i++) {
                    // 2. 样例 1 中，观察本行执行后 currentChar 的变化（节选）  b → c → a → b。
                    char currentChar = charArray[i];
                    // 如果栈中已经存在，就跳过
                    if (visited[currentChar - 'a']) {
                        continue;
                    }

                    // 在 ① 栈非空，② 当前元素字典序 < 栈顶元素，并且 ③ 栈顶元素在以后还会出现，弹出栈元素
                    while (currentChar < stack.peekLast() && lastIndex[stack.peekLast() - 'a'] > i) {
                        char top = stack.removeLast();
                        visited[top - 'a'] = false;
                    }

                    stack.addLast(currentChar);
                    visited[currentChar - 'a'] = true;
                }

                StringBuilder stringBuilder = new StringBuilder();
                int size = stack.size();
                for (int i = 0; i < size -1 ; i++) {
                    stringBuilder.insert(0, stack.removeLast());
                }
                return stringBuilder.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(316, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":316,\"name\":\"removeDuplicateLetters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"bcabc\"],\"expected\":\"abc\"},{\"inputs\":[\"cbacdcbc\"],\"expected\":\"acdb\"}]}";
}
