package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 844 · 比较含退格的字符串 / Backspace String Compare · Easy
 * 配套笔记  ../LT_0844_栈与队列_比较含退格的字符串.md
 * 可分别构造结果，也可逆向跳过待删字符。
 * 手算样例 1（参数列表 → 参考结果）  ["ab#c","ad#c"] → true
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #453
 * https://leetcode.cn/problems/backspace-string-compare/
 * 双指针、栈、Reverse iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0844.Backspace%20String%20Compare/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/backspace-string-compare.md
 */
public class LT0844BackspaceStringCompare {
    public boolean backspaceCompare(String s, String t) {
        return new Method1.Solution().backspaceCompare(s, t);
    }

    public boolean backspaceCompareV2(String s, String t) {
        return new Method2.Solution().backspaceCompare(s, t);
    }

    public boolean backspaceCompareV3(String s, String t) {
        return new Method3.Solution().backspaceCompare(s, t);
    }

    /**
     * 解法 1 · 双指针
     * 退格后两串是否相等。若先构造退格后的新串，额外线性空间即可；题目更希望在原串上比较。 从右向左扫，用计数器消化 `#` 及其左侧应删字符，再比较当前有效字符。一侧先结束而另一侧仍有字符则不等。 我们用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 和 $t$ 的末尾。 每次向前移动一个字符，如果当前字符是退格符，则跳过当前字符，同时退格符的数量加一，如果当前字符不是退格符，则判断退格符的数量，如果退格符的数量大于 $0$，则跳过当前字符，同时退格符的数量减一，如果退格符的数量等于 $0$，那么该字符需要进行比较。 我们每次找到两个字符串中需要比较的字符，然后进行比较，如果两个字符不相等，则返回 $false$，如果遍历完两个字符串，都没有发现不相等的字符，则返回 $true$。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 s 和 t 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0844.Backspace%20String%20Compare/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean backspaceCompare(String s, String t) {
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = s.length() - 1, j = t.length() - 1;
                int skip1 = 0, skip2 = 0;
                for (; i >= 0 || j >= 0; --i, --j) {
                    while (i >= 0) {
                        if (s.charAt(i) == '#') {
                            ++skip1;
                            --i;
                        } else if (skip1 > 0) {
                            --skip1;
                            --i;
                        } else {
                            break;
                        }
                    }
                    while (j >= 0) {
                        if (t.charAt(j) == '#') {
                            ++skip2;
                            --j;
                        } else if (skip2 > 0) {
                            --skip2;
                            --j;
                        } else {
                            break;
                        }
                    }
                    if (i >= 0 && j >= 0) {
                        if (s.charAt(i) != t.charAt(j)) {
                            return false;
                        }
                    } else if (i >= 0 || j >= 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * The backspace character `#` removes the previous character, which is exactly what a stack does well. We can simulate typing each string by pushing regular characters onto a stack and popping when we see a `#`. After processing both strings this way, we just compare the resulting stacks.
     * 时间: O(n + m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/backspace-string-compare.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean backspaceCompare(String s, String t) {
                return convert(s).equals(convert(t));
            }

            private List<Character> convert(String s) {
                List<Character> res = new ArrayList<>();
                for (char c : s.toCharArray()) {
                    if (c == '#') {
                        if (!res.isEmpty()) {
                            res.remove(res.size() - 1);
                        }
                    } else {
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  [a] → [a,b] → [a,c] → [a]。
                        res.add(c);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · Reverse iteration
     * Instead of building the result from the beginning, we can iterate from the end. When we encounter a `#`, we know we need to skip the next valid character. By counting backspaces as we go backward, we can skip the right number of characters before adding one to our result. This still uses extra space for storing the result, but gives us a different perspective on the problem.
     * 时间: O(n + m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/backspace-string-compare.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean backspaceCompare(String s, String t) {
                return convert(s).equals(convert(t));
            }

            private List<Character> convert(String s) {
                List<Character> res = new ArrayList<>();
                int backspace = 0;
                for (int i = s.length() - 1; i >= 0; i--) {
                    if (s.charAt(i) == '#') {
                        backspace++;
                    } else if (backspace > 0) {
                        backspace--;
                    } else {
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  [c] → [c,a] → [c] → [c,a]。
                        res.add(s.charAt(i));
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(844, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":844,\"name\":\"backspaceCompare\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ab#c\",\"ad#c\"],\"expected\":true},{\"inputs\":[\"ab##\",\"c#d#\"],\"expected\":true},{\"inputs\":[\"a#c\",\"b\"],\"expected\":false}]}";
}
