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
 * LeetCode 1147 · 段式回文 / Longest Chunked Palindrome Decomposition · Hard
 * 配套笔记  ../LT_1147_双指针_段式回文.md
 * 手算样例 1（参数列表 → 参考结果）  ["ghiabcdefhelloadamhelloabcdefghi"] → 7
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1980
 * https://leetcode.cn/problems/longest-chunked-palindrome-decomposition/
 * 贪心 + 双指针、字符串哈希
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1147.Longest%20Chunked%20Palindrome%20Decomposition/README.md
 */
public class LT1147LongestChunkedPalindromeDecomposition {
    public int longestDecomposition(String text) {
        return new Method1.Solution().longestDecomposition(text);
    }

    public int longestDecompositionV2(String text) {
        return new Method2.Solution().longestDecomposition(text);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * 段式回文要求左右段文字相等。为使段数最多，应尽量切出最短的一对相等前后缀：更长的一对总可以再拆。双指针从两端增长长度 $k$，一旦 `text[i:i+k]` 与右端对应串相等就切下并各进 $2$，中间剩一段则再加 $1$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n) 或 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1147.Longest%20Chunked%20Palindrome%20Decomposition/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestDecomposition(String text) {
                int ans = 0;
                for (int i = 0, j = text.length() - 1; i <= j;) {
                    boolean ok = false;
                    for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                        if (check(text, i, j - k + 1, k)) {
                            // 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += 2;
                            i += k;
                            j -= k;
                            ok = true;
                            break;
                        }
                    }
                    if (!ok) {
                        ++ans;
                        break;
                    }
                }
                return ans;
            }

            private boolean check(String s, int i, int j, int k) {
                while (k-- > 0) {
                    if (s.charAt(i++) != s.charAt(j++)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 字符串哈希
     * 方法一每次用切片比较，最坏 $O(n^2)$。预计算前缀哈希后，等长子串的相等性可 $O(1)$ 判定，贪心切分策略不变，比较不再扫字符。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1147.Longest%20Chunked%20Palindrome%20Decomposition/README.md
     */
    public static class Method2 {
        public static class Solution {
            private long[] h;
            private long[] p;

            public int longestDecomposition(String text) {
                int n = text.length();
                int base = 131;
                h = new long[n + 10];
                p = new long[n + 10];
                p[0] = 1;
                for (int i = 0; i < n; ++i) {
                    int t = text.charAt(i) - 'a' + 1;
                    h[i + 1] = h[i] * base + t;
                    p[i + 1] = p[i] * base;
                }
                int ans = 0;
                for (int i = 0, j = n - 1; i <= j;) {
                    boolean ok = false;
                    for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                        if (get(i + 1, i + k) == get(j - k + 2, j + 1)) {
                            // 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += 2;
                            i += k;
                            j -= k;
                            ok = true;
                            break;
                        }
                    }
                    if (!ok) {
                        ++ans;
                        break;
                    }
                }
                return ans;
            }

            private long get(int i, int j) {
                return h[j] - h[i - 1] * p[j - i + 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1147, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1147,\"name\":\"longestDecomposition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ghiabcdefhelloadamhelloabcdefghi\"],\"expected\":7},{\"inputs\":[\"merchant\"],\"expected\":1},{\"inputs\":[\"antaprezatepzapreanta\"],\"expected\":11}]}";
}
