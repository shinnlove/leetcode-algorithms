package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 1930 · 长度为 3 的不同回文子序列 / Unique Length-3 Palindromic Subsequences · Medium
 * 配套笔记  ../LT_1930_前后缀与差分_长度为_3_的不同回文子序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["aabca"] → 3
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #608
 * https://leetcode.cn/problems/unique-length-3-palindromic-subsequences/
 * 枚举两端字符 + 哈希表、Sequential Matching for Each Palindrome、Iterate On Middle Characters
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1930.Unique%20Length-3%20Palindromic%20Subsequences/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-length-3-palindromic-subsequences.md
 */
public class LT1930UniqueLength3PalindromicSubsequences {
    public int countPalindromicSubsequence(String s) {
        return new Method1.Solution().countPalindromicSubsequence(s);
    }

    public int countPalindromicSubsequenceV2(String s) {
        return new Method2.Solution().countPalindromicSubsequence(s);
    }

    public int countPalindromicSubsequenceV3(String s) {
        return new Method3.Solution().countPalindromicSubsequence(s);
    }

    /**
     * 解法 1 · 枚举两端字符 + 哈希表
     * 长度为 $3$ 的回文子序列形如 $c\_c$，中间字符任意。 $n≤ 10^5$，枚举全部三元组不可行。 字母仅 $26$ 种，两端字符可枚举。对固定 $c$，取其首次与末次出现之间的不同字符个数，即为以 $c$ 为两端的不同回文个数。 $find/rfind$ 定位两端，中间用集合去重，总时间 $O(n|\Sigma|)$。 由于字符串中只包含小写字母，因此我们可以直接枚举所有的两端字符。对于每一对两端字符 $c$，我们找出它们在字符串中第一次和最后一次出现的位置 $l$ 和 $r$，如果 $r - l > 1$，说明找到了满足条件的回文序列，我们将 $[l+1,..r-1]$ 之间的字符去重后统计个数，即为以 $c$ 为两端字符的回文序列个数，加入答案中。 枚举结束后，即可得到答案。
     * 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／) 或 O(1)。其中 n 为字符串长度，而 \Sigma 为字符集大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1930.Unique%20Length-3%20Palindromic%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPalindromicSubsequence(String s) {
                // 长度为 3 的回文子序列形如 c\_c，中间字符任意。 n\le 10^5，枚举全部三元组不可行。 字母仅 26 种，两端字符可枚举。对固定 c，取其首次与末次出现之间的不同字符个数，即为以 c 为两端的不同回文个数。 \texttt{find}/\texttt{rfind} 定位两端，中间用集合去重，总时间 O(n|\Sigma|)。
                int ans = 0;
                for (char c = 'a'; c <= 'z'; ++c) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 2 → 3 → -1。
                    int l = s.indexOf(c), r = s.lastIndexOf(c);
                    int mask = 0;
                    for (int i = l + 1; i < r; ++i) {
                        int j = s.charAt(i) - 'a';
                        if ((mask >> j & 1) == 0) {
                            mask |= 1 << j;
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Sequential Matching for Each Palindrome
     * Since we only have 26 lowercase letters, there are at most 26 \* 26 = 676 possible palindromes of length 3 (26 choices for the end characters, 26 for the middle). We can check each potential palindrome by scanning the string once to see if it exists as a subsequence.
     * 时间: O(n * m) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-length-3-palindromic-subsequences.md
     */
    public static class Method2 {
        public static class Solution {
            public int countPalindromicSubsequence(String s) {
                int res = 0;
                for (char ends = 'a'; ends <= 'z'; ends++) {
                    for (char mid = 'a'; mid <= 'z'; mid++) {
                        // 1. 样例 1 中，观察本行执行后 seq 的变化（节选）  "aaa" → "aba" → "aca" → "ada"。
                        String seq = "" + ends + mid + ends;
                        int idx = 0, found = 0;
                        for (char c : s.toCharArray()) {
                            if (seq.charAt(idx) == c) {
                                idx++;
                                if (idx == 3) {
                                    found = 1;
                                    break;
                                }
                            }
                        }
                        // 2. 本轮对 res 的贡献是 found。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += found;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · Iterate On Middle Characters
     * Instead of checking all possible palindromes, we can iterate through the string and treat each position as a potential middle character. For each middle position, we need to know which characters appear both before and after it. A palindrome exists if the same character appears on both sides.
     * 时间: O(26 * n) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-length-3-palindromic-subsequences.md
     */
    public static class Method3 {
        public static class Solution {
            public int countPalindromicSubsequence(String s) {
                Set<String> res = new HashSet<>();
                Set<Character> left = new HashSet<>();
                int[] right = new int[26];

                for (char c : s.toCharArray()) {
                    // 1. right 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    right[c - 'a']++;
                }

                for (int i = 0; i < s.length(); i++) {
                    // 2. right 以 s.charAt(i) - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    right[s.charAt(i) - 'a']--;
                    if (right[s.charAt(i) - 'a'] == 0) {
                        right[s.charAt(i) - 'a'] = -1;
                    }

                    for (int j = 0; j < 26; j++) {
                        char c = (char) (j + 'a');
                        if (left.contains(c) && right[j] > 0) {
                            res.add("" + s.charAt(i) + c);
                        }
                    }
                    // 3. 样例 1 中，观察本行执行后 left 的变化（节选）  [a] → [a] → [a,b] → [a,b,c]。
                    left.add(s.charAt(i));
                }

                return res.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1930, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1930,\"name\":\"countPalindromicSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aabca\"],\"expected\":3},{\"inputs\":[\"adc\"],\"expected\":0},{\"inputs\":[\"bbcbaba\"],\"expected\":4}]}";
}
