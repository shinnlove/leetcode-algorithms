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
 * LeetCode 340 · 至多包含 K 个不同字符的最长子串 / Longest Substring with At Most K Distinct Characters · Medium
 * 配套笔记  ../LT_0340_滑动窗口_至多包含_K_个不同字符的最长子串.md
 * 把种类上限推广到 K。
 * 手算样例 1（参数列表 → 参考结果）  ["eceba",2] → 3
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #471
 * https://leetcode.cn/problems/longest-substring-with-at-most-k-distinct-characters/
 * 滑动窗口 + 哈希表、二分查找 + Fixed Size 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0340.Longest%20Substring%20with%20At%20Most%20K%20Distinct%20Characters/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-k-distinct-characters.md
 */
public class LT0340LongestSubstringWithAtMostKDistinctCharacters {
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        return new Method1.Solution().lengthOfLongestSubstringKDistinct(s, k);
    }

    public int lengthOfLongestSubstringKDistinctV2(String s, int k) {
        return new Method2.Solution().lengthOfLongestSubstringKDistinct(s, k);
    }

    /**
     * 解法 1 · 滑动窗口 + 哈希表
     * 枚举每个起点并向右扩展统计不同字符的个数需要 $O(n^2)$ 时间，在 $n ≤ 5 × 10^4$ 下会超时。由于区间扩展时不同字符数单调不减，可以用哈希表 $cnt$ 维护滑动窗口内的字符计数，用 $l$ 记录窗口左边界。 题目只求最长合法子串的长度，窗口长度只需单调不减：右端纳入字符后，若不同字符数超过 $k$，本次窗口长度无法增长，只需将左边界 $l$ 右移一位以保持原长度，而不必循环收缩至合法状态。遍历结束后，窗口长度 $n - l$ 即为答案。 我们可以使用滑动窗口的思想，用一个哈希表 $cnt$ 记录窗口中每个字符的出现次数，用 $l$ 记录窗口的左边界。 遍历字符串 $s$，每次将右边界的字符加入哈希表 $cnt$，如果哈希表中不同字符的个数超过了 $k$，则将左边界的字符从哈希表中移除，并将左边界 $l$ 右移一位。 注意，在上述过程中，我们不需要循环将窗口的左边界 $l$ 右移，而是直接将其右移一位。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0340.Longest%20Substring%20with%20At%20Most%20K%20Distinct%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lengthOfLongestSubstringKDistinct(String s, int k) {
                // 枚举每个起点并向右扩展统计不同字符的个数需要 O(n^2) 时间，在 n \le 5 \times 10^4 下会超时。由于区间扩展时不同字符数单调不减，可以用哈希表 cnt 维护滑动窗口内的字符计数，用 l 记录窗口左边界。 题目只求最长合法子串的长度，窗口长度只需单调不减：右端纳入字符后，若不同字符数超过 k，本次窗口长度无法增长，只需将左边界 l 右移一位以保持原长度，而不必循环收缩至合法状态。遍历结束后，窗口长度 n - l 即为答案。
                Map<Character, Integer> cnt = new HashMap<>();
                int l = 0;
                char[] cs = s.toCharArray();
                for (char c : cs) {
                    // cnt 用 c 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(c, 1, Integer::sum);
                    if (cnt.size() > k) {
                        if (cnt.merge(cs[l], -1, Integer::sum) == 0) {
                            cnt.remove(cs[l]);
                        }
                        ++l;
                    }
                }
                return cs.length - l;
            }
        }
    }

    /**
     * 解法 2 · 二分查找 + Fixed Size 滑动窗口
     * The answer has a monotonic property: if we can find a valid substring of length `L`, then there must also exist valid substrings of all lengths less than `L`. This makes binary search applicable. We binary search on the answer length and for each candidate length, use a fixed-size sliding window to check if any window of that size has at most `k` distinct characters.
     * 时间: O(n · log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-k-distinct-characters.md
     */
    public static class Method2 {
        public static class Solution {
            public int lengthOfLongestSubstringKDistinct(String s, int k) {
                int n = s.length();
                if (k >= n) {
                    return n;
                }

                int left = k, right = n;
                // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                while (left < right) {
                    int mid = (left + right + 1) / 2;

                    if (isValid(s, mid, k)) {
                        left = mid;
                    } else {
                        right = mid - 1;
                    }
                }

                return left;
            }

            private boolean isValid(String s, int size, int k) {
                int n = s.length();
                Map<Character, Integer> counter = new HashMap<>();

                for (int i = 0; i < size; i++) {
                    char c = s.charAt(i);
                    // 2. 查 counter 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    counter.put(c, counter.getOrDefault(c, 0) + 1);
                }

                if (counter.size() <= k) {
                    return true;
                }

                for (int i = size; i < n; i++) {
                    char c1 = s.charAt(i);
                    // 3. 查 counter 时，键 c1 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    counter.put(c1, counter.getOrDefault(c1, 0) + 1);
                    char c2 = s.charAt(i - size);
                    counter.put(c2, counter.getOrDefault(c2, 0) - 1);
                    if (counter.get(c2) == 0) {
                        counter.remove(c2);
                    }
                    if (counter.size() <= k) {
                        return true;
                    }
                }

                return false;
            }
        }
    }


    /**
     * 解法 3 · 滑动窗口
     * 时间 O(n)，空间 O(128) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/340.%20Longest%20Substring%20with%20At%20Most%20K%20Distinct%20Characters
     */
    public static class Method3 {
        public static class Solution {
          public int lengthOfLongestSubstringKDistinct(String s, int k) {
            int ans = 0;
            int distinct = 0;
            int[] count = new int[128];

            for (int l = 0, r = 0; r < s.length(); ++r) {
              if (++count[s.charAt(r)] == 1)
                ++distinct;
              // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
              while (distinct == k + 1)
                if (--count[s.charAt(l++)] == 0)
                  --distinct;
              // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
              ans = Math.max(ans, r - l + 1);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(340, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":340,\"name\":\"lengthOfLongestSubstringKDistinct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"eceba\",2],\"expected\":3},{\"inputs\":[\"aa\",1],\"expected\":2},{\"inputs\":[\"aab\",1],\"expected\":2},{\"inputs\":[\"bba\",3],\"expected\":3},{\"inputs\":[\"aaa\",2],\"expected\":3},{\"inputs\":[\"baba\",1],\"expected\":1},{\"inputs\":[\"bcbaa\",2],\"expected\":3},{\"inputs\":[\"aaaaaa\",1],\"expected\":6},{\"inputs\":[\"baaba\",3],\"expected\":5},{\"inputs\":[\"a\",1],\"expected\":1},{\"inputs\":[\"abbcba\",1],\"expected\":2},{\"inputs\":[\"caabbacbc\",7],\"expected\":9},{\"inputs\":[\"bbaaaacca\",3],\"expected\":9},{\"inputs\":[\"aaaaaac\",3],\"expected\":7},{\"inputs\":[\"aacacac\",6],\"expected\":7},{\"inputs\":[\"ccababc\",6],\"expected\":7},{\"inputs\":[\"ab\",2],\"expected\":2},{\"inputs\":[\"aabcba\",2],\"expected\":3},{\"inputs\":[\"bcabbcc\",6],\"expected\":7},{\"inputs\":[\"baab\",3],\"expected\":4},{\"inputs\":[\"cacaaacca\",2],\"expected\":9},{\"inputs\":[\"baabaa\",5],\"expected\":6},{\"inputs\":[\"abbc\",1],\"expected\":2},{\"inputs\":[\"aaacbaaab\",8],\"expected\":9},{\"inputs\":[\"bbbcaa\",5],\"expected\":6},{\"inputs\":[\"ababcbc\",1],\"expected\":1},{\"inputs\":[\"babba\",4],\"expected\":5},{\"inputs\":[\"abcba\",5],\"expected\":5},{\"inputs\":[\"caba\",3],\"expected\":4},{\"inputs\":[\"ab\",1],\"expected\":1},{\"inputs\":[\"acccaabac\",8],\"expected\":9},{\"inputs\":[\"cccabb\",3],\"expected\":6},{\"inputs\":[\"ccaac\",1],\"expected\":2},{\"inputs\":[\"aabacba\",6],\"expected\":7}]}";
}
