package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 2381 · 字母移位 II / Shifting Letters II · Medium
 * 配套笔记  ../LT_2381_前后缀与差分_字母移位_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc",[[0,1,0],[1,2,1],[0,2,1]]] → "ace"
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #654
 * https://leetcode.cn/problems/shifting-letters-ii/
 * 差分数组、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2381.Shifting%20Letters%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shifting-letters-ii.md
 */
public class LT2381ShiftingLettersII {
    public String shiftingLetters(String s, int[][] shifts) {
        return new Method1.Solution().shiftingLetters(s, shifts);
    }

    public String shiftingLettersV2(String s, int[][] shifts) {
        return new Method2.Solution().shiftingLetters(s, shifts);
    }

    /**
     * 解法 1 · 差分数组
     * 多次对区间做加减一的循环移位。 $n$ 与操作数达 $5 × 10^4$，不能每次真的改一段。 差分数组在 $l$ 加方向、 $r+1$ 减方向，前缀和得到每位净移位，再对 $26$ 取模写回字母。 用差分数组 $d$ 记录区间的变化，然后对 $d$ 求前缀和，得到每个下标 $i$ 的变化量 $d[i]$。 然后将原字符串中每个字符加上对应的 $d[i]$，最终得到一个新的字符串。
     * 时间复杂度 O(n+m)。其中 n 是原字符串 s 的长度，而 m 是移位操作 shifts 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2381.Shifting%20Letters%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String shiftingLetters(String s, int[][] shifts) {
                // 多次对区间做加减一的循环移位。 n 与操作数达 5 \times 10^4，不能每次真的改一段。 差分数组在 l 加方向、 r+1 减方向，前缀和得到每位净移位，再对 26 取模写回字母。
                int n = s.length();
                int[] d = new int[n + 1];
                for (int[] e : shifts) {
                    if (e[2] == 0) {
                        // e 以 2 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        e[2]--;
                    }
                    d[e[0]] += e[2];
                    d[e[1] + 1] -= e[2];
                }
                for (int i = 1; i <= n; ++i) {
                    d[i] += d[i - 1];
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < n; ++i) {
                    int j = (s.charAt(i) - 'a' + d[i] % 26 + 26) % 26;
                    ans.append((char) ('a' + j));
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The straightforward approach is to apply each shift operation directly. For each shift, we iterate through the specified range and increment or decrement each character. Since characters wrap around the alphabet, we use modulo 26 arithmetic. This approach is simple but slow because we might repeatedly process the same characters across multiple overlapping shifts.
     * 时间: O(n * m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shifting-letters-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public String shiftingLetters(String s, int[][] shifts) {
                char[] arr = s.toCharArray();
                int[] letters = new int[arr.length];

                for (int i = 0; i < arr.length; i++) {
                    letters[i] = arr[i] - 'a';
                }

                for (int[] shift : shifts) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → 0。
                    int l = shift[0], r = shift[1], d = shift[2];
                    for (int i = l; i <= r; i++) {
                        letters[i] = (letters[i] + (d == 1 ? 1 : -1) + 26) % 26;
                    }
                }

                for (int i = 0; i < arr.length; i++) {
                    arr[i] = (char) (letters[i] + 'a');
                }

                return new String(arr);
            }
        }
    }


    /**
     * 解法 3 · 扫描线 Algorithm
     * Instead of applying each shift individually, we can use a difference array technique. The idea is to mark where shifts begin and end, then compute the cumulative effect as we scan through the string. For a shift affecting range `[l, r]`, we add the shift value at index `l` and subtract it at index `r + 1`. When we compute the running sum (prefix sum) of this difference array, each position automatically accumulates the tota…
     * 时间: O(n + m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shifting-letters-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public String shiftingLetters(String s, int[][] shifts) {
                int n = s.length();
                int[] prefix_diff = new int[n + 1];

                for (int[] shift : shifts) {
                    // 样例 1 中，观察本行执行后 left 的变化（节选）  0 → 1 → 0。
                    int left = shift[0], right = shift[1], d = shift[2];
                    int val = d == 1 ? 1 : -1;
                    prefix_diff[left] += val;
                    prefix_diff[right + 1] -= val;
                }

                int[] res = new int[n];
                for (int i = 0; i < n; i++) {
                    res[i] = s.charAt(i) - 'a';
                }

                int diff = 0;
                for (int i = 0; i < n; i++) {
                    diff += prefix_diff[i];
                    res[i] = (res[i] + diff % 26 + 26) % 26;
                }

                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    sb.append((char) ('a' + res[i]));
                }

                return sb.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2381, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2381,\"name\":\"shiftingLetters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",[[0,1,0],[1,2,1],[0,2,1]]],\"expected\":\"ace\"},{\"inputs\":[\"dztz\",[[0,0,0],[1,1,1]]],\"expected\":\"catz\"}]}";
}
