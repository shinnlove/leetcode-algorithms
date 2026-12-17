package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 395 · 至少有 K 个重复字符的最长子串 / Longest Substring with At Least K Repeating Characters · Medium
 * 配套笔记  ../LT_0395_滑动窗口_至少有_K_个重复字符的最长子串.md
 * 限制每种字符至少出现 K 次，可枚举种类数或分治。
 * 手算样例 1（参数列表 → 参考结果）  ["aaabb",3] → 3
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #317
 * https://leetcode.cn/problems/longest-substring-with-at-least-k-repeating-characters/
 * 分治、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0395.Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/395.%20Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters
 */
public class LT0395LongestSubstringWithAtLeastKRepeatingCharacters {
    public int longestSubstring(String s, int k) {
        return new Method1.Solution().longestSubstring(s, k);
    }

    public int longestSubstringV2(String s, int k) {
        return new Method2.Solution().longestSubstring(s, k);
    }

    /**
     * 解法 1 · 分治
     * 最长子串使得其中每个出现过的字符次数都 $≥ k$。滑动窗口的种类约束不直接对应「每个都够 $k$ 次」。若某字符全局不足 $k$，则含它的串一律非法，可作分割点。 统计区间内频次，找出一个不足 $k$ 的字符，按它切开递归；若没有这样的字符则整段合法。最深 $26$ 层。 对于字符串 $s$，如果存在某个字符 $c$，其出现次数小于 $k$，则任何包含 $c$ 的子串都不可能满足题目要求。因此我们可以将 $s$ 按照每个不满足条件的字符 $c$ 进行分割，分割得到的每个子串都是原字符串的一个「子问题」，我们可以递归地求解每个子问题，最终的答案即为所有子问题的最大值。
     * 时间复杂度 O(n × C)，空间复杂度 O(C^2)。其中 n 为字符串 s 的长度，而 C 为字符集的大小。本题中 C ≤ 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0395.Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String s;
            private int k;

            public int longestSubstring(String s, int k) {
                // 最长子串使得其中每个出现过的字符次数都 \ge k。滑动窗口的种类约束不直接对应「每个都够 k 次」。若某字符全局不足 k，则含它的串一律非法，可作分割点。 统计区间内频次，找出一个不足 k 的字符，按它切开递归；若没有这样的字符则整段合法。最深 26 层。
                this.s = s;
                this.k = k;
                return dfs(0, s.length() - 1);
            }

            private int dfs(int l, int r) {
                int[] cnt = new int[26];
                for (int i = l; i <= r; ++i) {
                    // 1. cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                }
                char split = 0;
                for (int i = 0; i < 26; ++i) {
                    if (cnt[i] > 0 && cnt[i] < k) {
                        split = (char) (i + 'a');
                        break;
                    }
                }
                if (split == 0) {
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    return r - l + 1;
                }
                int i = l;
                int ans = 0;
                while (i <= r) {
                    while (i <= r && s.charAt(i) == split) {
                        ++i;
                    }
                    if (i > r) {
                        break;
                    }
                    int j = i;
                    while (j <= r && s.charAt(j) != split) {
                        ++j;
                    }
                    int t = dfs(i, j - 1);
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, t);
                    i = j;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(26n) = O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/395.%20Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters
     */
    public static class Method2 {
        public static class Solution {
          public int longestSubstring(String s, int k) {
            int ans = 0;
            for (int n = 1; n <= 26; ++n)
              // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, longestSubstringWithNUniqueLetters(s, k, n));
            return ans;
          }

          private int longestSubstringWithNUniqueLetters(final String s, int k, int n) {
            int res = 0;
            int uniqueLetters = 0;      // the number of unique letters
            int lettersHavingKFreq = 0; // the number of letters having frequency >= k
            int[] count = new int[26];

            for (int l = 0, r = 0; r < s.length(); ++r) {
              if (++count[s.charAt(r) - 'a'] == 1)
                ++uniqueLetters;
              if (count[s.charAt(r) - 'a'] == k)
                ++lettersHavingKFreq;
              while (uniqueLetters > n) {
                if (count[s.charAt(l) - 'a'] == k)
                  --lettersHavingKFreq;
                if (--count[s.charAt(l) - 'a'] == 0)
                  --uniqueLetters;
                ++l;
              }
              // Since both the number of unique letters and the number of letters
              // having frequency >= k are equal to n, this is a valid window.
              if (lettersHavingKFreq == n) // Implicit: uniqueLetters == n
                // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                res = Math.max(res, r - l + 1);
            }

            return res;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(395, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":395,\"name\":\"longestSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaabb\",3],\"expected\":3},{\"inputs\":[\"ababbc\",2],\"expected\":5}]}";
}
