package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;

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
 * LeetCode 1100 · 长度为 K 的无重复字符子串 / Find K-Length Substrings With No Repeated Characters · Medium
 * 配套笔记  ../LT_1100_滑动窗口_长度为_K_的无重复字符子串.md
 * 手算样例 1（参数列表 → 参考结果）  ["havefunonleetcode",5] → 6
 * 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
 * 03_滑动窗口 / 02_定长窗口 · 全局 #1710
 * https://leetcode.cn/problems/find-k-length-substrings-with-no-repeated-characters/
 * 滑动窗口 + 哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1100.Find%20K-Length%20Substrings%20With%20No%20Repeated%20Characters/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-k-length-substrings-with-no-repeated-characters.md
 */
public class LT1100FindKLengthSubstringsWithNoRepeatedCharacters {
    public int numKLenSubstrNoRepeats(String s, int k) {
        return new Method1.Solution().numKLenSubstrNoRepeats(s, k);
    }

    public int numKLenSubstrNoRepeatsV2(String s, int k) {
        return new Method2.Solution().numKLenSubstrNoRepeats(s, k);
    }

    /**
     * 解法 1 · 滑动窗口 + 哈希表
     * 若枚举每个长度为 $k$ 的子串再扫描一遍判断字符是否互异，时间约为 $O(nk)$。在 $n,k≤ 10^4$ 时尚可接受，但相邻子串仅相差一头一尾两个字符，重复扫描没有必要。 为此维护长度为 $k$ 的窗口，并用哈希表记录窗内各字符频次：右端字符入窗、左端字符出窗，频次降为零则删键。表中键的个数恰为 $k$，当且仅当窗口内每个字符出现一次，据此累加答案。
     * 时间复杂度 O(n)，空间复杂度 O(min(k, ／\Sigma／))。其中 n 为字符串 s 的长度；而 \Sigma 为字符集，本题中字符集为小写英文字母，所以 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1100.Find%20K-Length%20Substrings%20With%20No%20Repeated%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numKLenSubstrNoRepeats(String s, int k) {
                int n = s.length();
                if (n < k) {
                    return 0;
                }
                Map<Character, Integer> cnt = new HashMap<>(k);
                for (int i = 0; i < k; ++i) {
                    // 1. cnt 用 s.charAt(i) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(s.charAt(i), 1, Integer::sum);
                }
                int ans = cnt.size() == k ? 1 : 0;
                for (int i = k; i < n; ++i) {
                    cnt.merge(s.charAt(i), 1, Integer::sum);
                    if (cnt.merge(s.charAt(i - k), -1, Integer::sum) == 0) {
                        cnt.remove(s.charAt(i - k));
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 4 → 4。
                    ans += cnt.size() == k ? 1 : 0;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The most direct approach is to examine every substring of length `k` and check if it contains all unique characters. For each starting position, we scan `k` characters and track their frequencies. If any character appears more than once, we stop early and move to the next substring.
     * 时间: O(n · min(m, k)) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-k-length-substrings-with-no-repeated-characters.md
     */
    public static class Method2 {
        public static class Solution {
            public int numKLenSubstrNoRepeats(String s, int k) {
                if (k > 26) return 0;
                int n = s.length();
                int answer = 0;

                for (int i = 0; i <= n - k; i++) {
                    // Initializing an empty frequency array
                    int freq[] = new int[26];
                    boolean isUnique = true;

                    for (int j = i; j < i + k; j++) {
                        // 样例 1 中，观察本行执行后 ch 的变化（节选）  h → a → v → e。
                        char ch = s.charAt(j);

                        // Incrementing the frequency of current character
                        freq[ch - 'a']++;

                        // If a repeated character is found, we stop the loop
                        if (freq[ch - 'a'] > 1) {
                            isUnique = false;
                            break;
                        }
                    }

                    // If the substring does not have any repeated characters,
                    // we increment the answer
                    if (isUnique) {
                        answer++;
                    }
                }

                return answer;
            }
        }
    }


    /**
     * 解法 3 · 滑动窗口
     * Instead of recomputing character frequencies for each substring from scratch, we can maintain a sliding window. As we move the window, we add the new character on the right and remove the character that falls off on the left. When a duplicate is detected, we shrink the window from the left until all characters are unique again.
     * 时间: O(n) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-k-length-substrings-with-no-repeated-characters.md
     */
    public static class Method3 {
        public static class Solution {
            public int numKLenSubstrNoRepeats(String s, int k) {
                // We can reuse the condition from the first approach
                // as for k > 26, there can be no substrings with only unique characters
                if (k > 26) return 0;

                int answer = 0;
                int n = s.length();

                // Initializing the left and right pointers
                int left = 0, right = 0;
                // Initializing an empty frequency array
                int freq[] = new int[26];

                // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                while (right < n) {
                    // Add the current character in the frequency array
                    freq[s.charAt(right) - 'a']++;

                    // If the current character appears more than once in the frequency array
                    // keep contracting the window and removing characters from the
                    // frequency array till the frequency of the current character becomes 1.
                    while (freq[s.charAt(right) - 'a'] > 1) {
                        // 2. freq 以 s.charAt(left) - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        freq[s.charAt(left) - 'a']--;
                        left++;
                    }

                    // Check if the length of the current unique substring is equal to k
                    if (right - left + 1 == k) {
                        // 3. 样例 1 中，观察本行执行后 answer 的变化（节选）  1 → 2 → 3 → 4。
                        answer++;

                        // Contract the window and remove the leftmost character from the
                        // frequency array
                        freq[s.charAt(left) - 'a']--;
                        left++;
                    }

                    // Expand the window
                    right++;
                }

                return answer;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1100, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1100,\"name\":\"numKLenSubstrNoRepeats\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"havefunonleetcode\",5],\"expected\":6},{\"inputs\":[\"home\",5],\"expected\":0}]}";
}
