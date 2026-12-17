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
 * LeetCode 2062 · 统计字符串中的元音子字符串 / Count Vowel Substrings of a String · Easy
 * 配套笔记  ../LT_2062_数组与哈希_统计字符串中的元音子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["aeiouu"] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1432
 * https://leetcode.cn/problems/count-vowel-substrings-of-a-string/
 * 暴力枚举 + 哈希表、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2062.Count%20Vowel%20Substrings%20of%20a%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2062.%20Count%20Vowel%20Substrings%20of%20a%20String
 */
public class LT2062CountVowelSubstringsOfAString {
    public int countVowelSubstrings(String word) {
        return new Method1.Solution().countVowelSubstrings(word);
    }

    public int countVowelSubstringsV2(String word) {
        return new Method2.Solution().countVowelSubstrings(word);
    }

    /**
     * 解法 1 · 暴力枚举 + 哈希表
     * $n ≤ 100$，子串 $O(n^2)$ 可全部检查。元音子串须只含元音且五种都出现。固定左端向右扩，遇辅音则该左端结束；越界集合大小为 $5$ 时计一。 哈希集合维护当前窗口出现过的元音。
     * 时间复杂度 O(n^2)，空间复杂度 O(C)。其中 n 为字符串 word 的长度；而 C 为字符集大小，本题中 C=5。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2062.Count%20Vowel%20Substrings%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countVowelSubstrings(String word) {
                int n = word.length();
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    Set<Character> t = new HashSet<>();
                    for (int j = i; j < n; ++j) {
                        char c = word.charAt(j);
                        if (!isVowel(c)) {
                            break;
                        }
                        t.add(c);
                        if (t.size() == 5) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }

            private boolean isVowel(char c) {
                return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2062.%20Count%20Vowel%20Substrings%20of%20a%20String
     */
    public static class Method2 {
        public static class Solution {
          public int countVowelSubstrings(String word) {
            return countVowelSubstringsAtMost(word, 5) - countVowelSubstringsAtMost(word, 4);
          }

          private int countVowelSubstringsAtMost(final String s, int goal) {
            int ans = 0;
            int k = goal;
            int[] count = new int[26];

            for (int l = 0, r = 0; r < s.length(); ++r) {
              if (!isVowel(s.charAt(r))) { // Fresh start.
                l = r + 1;
                k = goal;
                count = new int[26];
                continue;
              }
              if (++count[s.charAt(r) - 'a'] == 1)
                --k;
              while (k == -1)
                if (--count[s.charAt(l++) - 'a'] == 0)
                  ++k;
              ans += r - l + 1; // s[l..r], s[l + 1..r], ..., s[r]
            }

            return ans;
          }

          private boolean isVowel(char c) {
            return "aeiou".indexOf(c) != -1;
          }
        }
    }


    /**
     * 解法 3 · 字符排序键、散列表实现
     * 先考虑一个简单的情况：$word$ 中的字母全是元音。 做法和 1358. 包含所有三种字符的子字符串数目 是一样的，请先完成这题。我的题解。 本题 $word$ 中有辅音，并且要求子串只包含元音。 我们可以在遍历 $word$ 的同时，维护子串的最小左端点 $start$（初始值为 $0$）。当遍历到辅音 $word[i]$ 时，更新 $start = i + 1$，表示后续子串的左端点不能小于 $i+1$，否则子串包含辅音 $word[i]$，不满足要求。于是，当子串右端点固定时，满足要求的子串左端点的范围是 $[start,left-1]$，这有 $left-start$ 个，加到答案中。
     * 时间复杂度：O(n) 或 O(n／\Sigma／)，其中 n 是 word 的长度，／\Sigma／=5 是元音种类数。 空间复杂度：O(／\Sigma／)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/266/a/2062.md
     */
    public static class Method3 {
        public static class Solution {
            public int countVowelSubstrings(String word) {
                char[] s = word.toCharArray();
                Map<Character, Integer> cnt = new HashMap<>();
                int ans = 0;
                int start = 0;
                int left = 0;

                for (int i = 0; i < s.length; i++) {
                    // 1. 样例 1 中，观察本行执行后 ch 的变化（节选）  a → e → i → o。
                    char ch = s[i];
                    if ("aeiou".indexOf(ch) < 0) {
                        cnt.clear(); // 重置
                        start = left = i + 1;
                        continue;
                    }

                    // 做法类似 1358. 包含所有三种字符的子字符串数目（哈希表写法）
                    cnt.merge(ch, 1, Integer::sum); // cnt[ch]++
                    while (cnt.size() == 5) { // 窗口包含所有元音
                        char out = s[left];
                        // 2. cnt 以 out 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        int c = cnt.merge(out, -1, Integer::sum); // c = --cnt[out]
                        if (c == 0) {
                            cnt.remove(out);
                        }
                        left++;
                    }
                    // 3. 本轮对 ans 的贡献是 left - start。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += left - start;
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2062, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2062,\"name\":\"countVowelSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aeiouu\"],\"expected\":2},{\"inputs\":[\"unicornarihan\"],\"expected\":0},{\"inputs\":[\"cuaieuouac\"],\"expected\":7},{\"inputs\":[\"bbaeixoubb\"],\"expected\":0}]}";
}
