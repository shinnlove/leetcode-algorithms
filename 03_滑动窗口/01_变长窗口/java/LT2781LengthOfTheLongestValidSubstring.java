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
 * LeetCode 2781 · 最长合法子字符串的长度 / Length of the Longest Valid Substring · Hard
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1085
 * https://leetcode.cn/problems/length-of-the-longest-valid-substring/
 * 哈希表 + 双指针、哈希集合、字典树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2781.Length%20of%20the%20Longest%20Valid%20Substring/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
 */
public class LT2781LengthOfTheLongestValidSubstring {
    public int longestValidSubstring(String word, List<String> forbidden) {
        return new Method1.Solution().longestValidSubstring(word, forbidden);
    }

    public int longestValidSubstringV2(String word, List<String> forbidden) {
        return new Method2.Solution().longestValidSubstring(word, forbidden);
    }

    public int longestValidSubstringV3(String word, List<String> forbidden) {
        return new Method3.Solution().longestValidSubstring(word, forbidden);
    }

    /**
     * 解法 1 · 哈希表 + 双指针
     * 合法子串不含 $forbidden$ 中的任一串为子串，求最长长度。禁用串长度不超过 $10$，但 $word$ 长达 $10^5$，枚举全部子串不可行。 右端点 $j$ 向右时，只需检查以 $j$ 结尾、长度不超过 $10$ 且仍落在当前左端右侧的后缀是否落在禁用集合中；一旦命中就把左端收到禁串之后。窗口长度的最大值即为答案。
     * 时间复杂度 O(n max(／forbidden[i]／^2) + m)，空间复杂度 O(m)。其中 n 和 m 分别表示字符串 word 和 forbidden 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2781.Length%20of%20the%20Longest%20Valid%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestValidSubstring(String word, List<String> forbidden) {
                var s = new HashSet<>(forbidden);
                int ans = 0, n = word.length();
                for (int i = 0, j = 0; j < n; ++j) {
                    for (int k = j; k > Math.max(j - 10, i - 1); --k) {
                        if (s.contains(word.substring(k, j + 1))) {
                            i = k + 1;
                            break;
                        }
                    }
                    ans = Math.max(ans, j - i + 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。
     * 时间 O(100n) = O(n)，空间 O(／forbidden)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
     */
    public static class Method2 {
        public static class TrieNode {
          public TrieNode[] children = new TrieNode[26];
          public boolean isWord = false;
        }

        public static class Trie {
          public void insert(final String word) {
            TrieNode node = root;
            for (final char c : word.toCharArray()) {
              final int i = c - 'a';
              if (node.children[i] == null)
                node.children[i] = new TrieNode();
              node = node.children[i];
            }
            node.isWord = true;
          }

          public boolean search(final String word, int l, int r) {
            TrieNode node = root;
            for (int j = l; j <= r; ++j) {
              final int i = word.charAt(j) - 'a';
              if (node.children[i] == null)
                return false;
              node = node.children[i];
            }
            return node.isWord;
          }

          private TrieNode root = new TrieNode();
        }

        public static class Solution {
          public int longestValidSubstring(String word, List<String> forbidden) {
            int ans = 0;
            Trie trie = new Trie();

            for (final String s : forbidden)
              trie.insert(s);

            // r is the rightmost index to make word[l..r] a valid substring.
            int r = word.length() - 1;
            for (int l = word.length() - 1; l >= 0; --l) {
              for (int end = l; end < Math.min(l + 10, r + 1); ++end)
                if (trie.search(word, l, end)) {
                  r = end - 1;
                  break;
                }
              ans = Math.max(ans, r - l + 1);
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 字典树
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(10n) = O(n)，空间 O(／forbidden)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
     */
    public static class Method3 {
        public static class Solution {
          public int longestValidSubstring(String word, List<String> forbidden) {
            int ans = 0;
            Set<String> forbiddenSet = new HashSet<>(forbidden);

            // r is the rightmost index to make word[l..r] a valid substring.
            int r = word.length() - 1;
            for (int l = word.length() - 1; l >= 0; --l) {
              for (int end = l; end < Math.min(l + 10, r + 1); ++end)
                if (forbiddenSet.contains(word.substring(l, end + 1))) {
                  r = end - 1;
                  break;
                }
              ans = Math.max(ans, r - l + 1);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2781, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2781,\"name\":\"longestValidSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"cbaaaabc\",[\"aaa\",\"cb\"]],\"expected\":4},{\"inputs\":[\"leetcode\",[\"de\",\"le\",\"e\"]],\"expected\":4}]}";
}
