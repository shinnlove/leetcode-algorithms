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
 * LeetCode 438 · 找到字符串中所有字母异位词 / Find All Anagrams in a String · Medium
 * 配套笔记  ../LT_0438_滑动窗口_找到字符串中所有字母异位词.md
 * 固定长度比较字符需求。
 * 手算样例 1（参数列表 → 参考结果）  ["cbaebabacd","abc"] → [0,6]
 * 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
 * 03_滑动窗口 / 02_定长窗口 · 全局 #112
 * https://leetcode.cn/problems/find-all-anagrams-in-a-string/
 * 滑动窗口、双指针（滑动窗口优化）、Prefix Count + 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0438.Find%20All%20Anagrams%20in%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-anagrams-in-a-string.md
 */
public class LT0438FindAllAnagramsInAString {
    public List<Integer> findAnagrams(String s, String p) {
        return new Method1.Solution().findAnagrams(s, p);
    }

    public List<Integer> findAnagramsV2(String s, String p) {
        return new Method2.Solution().findAnagrams(s, p);
    }

    public List<Integer> findAnagramsV3(String s, String p) {
        return new Method3.Solution().findAnagrams(s, p);
    }

    /**
     * 解法 1 · 滑动窗口
     * 异位词是字母计数相同的等长子串。枚举每个起点再排序比较过慢。 固定长度 $n=|p|$ 的窗口，维护窗口计数与 $p$ 的计数，相等则记录左端。先放入前 $n-1$ 个字符，右端每进一步比较并弹出左端。 窗口长度始终为 $n$，只需比较两个长度为 $26$ 的计数。 我们不妨设字符串 $s$ 的长度为 $m$，字符串 $p$ 的长度为 $n$。 如果 $m \lt n$，那么 $s$ 中不可能存在任何一个子串同 $p$ 为异位词，返回空列表即可。 当 $m ≥ n$ 时，我们可以使用一个固定长度为 $n$ 的滑动窗口来维护 $s$ 的子串。为了判断子串是否为 $p$ 的异位词，我们可以用一个固定长度为 $26$ 的数组 $cnt1$ 记录 $p$ 中每个字母的出现次数，再用另一个数组 $cnt2$ 记录当前滑动窗口中每个字母的出现次数，如果这两个数组相同，那么当前滑动窗口的子串就是 $p$ 的异位词，我们记录下起始位置。
     * 时间复杂度 O(m × C)，空间复杂度 O(C)。其中 m 是字符串 s 的长度；而 C 是字符集大小，在本题中字符集为所有小写字母，所以 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0438.Find%20All%20Anagrams%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findAnagrams(String s, String p) {
                // 异位词是字母计数相同的等长子串。枚举每个起点再排序比较过慢。 固定长度 n=|p| 的窗口，维护窗口计数与 p 的计数，相等则记录左端。先放入前 n-1 个字符，右端每进一步比较并弹出左端。 窗口长度始终为 n，只需比较两个长度为 26 的计数。
                int m = s.length(), n = p.length();
                List<Integer> ans = new ArrayList<>();
                if (m < n) {
                    return ans;
                }
                int[] cnt1 = new int[26];
                for (int i = 0; i < n; ++i) {
                    // 1. cnt1 以 p.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt1[p.charAt(i) - 'a'];
                }
                int[] cnt2 = new int[26];
                for (int i = 0; i < n - 1; ++i) {
                    // 2. cnt2 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt2[s.charAt(i) - 'a'];
                }
                for (int i = n - 1; i < m; ++i) {
                    ++cnt2[s.charAt(i) - 'a'];
                    if (Arrays.equals(cnt1, cnt2)) {
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [0] → [0,6]。
                        ans.add(i - n + 1);
                    }
                    --cnt2[s.charAt(i - n + 1) - 'a'];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针（滑动窗口优化）
     * 方法一每次比较整个计数数组。改为右端加入后，若某字母超出 $p$ 的配额则左端收缩，窗口内每字母都不超额。此时长度恰为 $n$ 即异位词。 比较从 $O(|\Sigma|)$ 变成检查长度，滑动过程仍是线性。 我们可以对方法一进行优化，与方法一类似，我们用一个固定长度为 $26$ 的数组 $cnt1$ 记录 $p$ 中每个字母的出现次数，用另一个数组 $cnt2$ 记录当前滑动窗口中每个字母的出现次数，用指针 $i$ 和 $j$ 分别指向滑动窗口的左右边界。每一次移动指针 $j$，将 $cnt2[s[j]]$ 的值加 $1$，如果当前 $cnt2[s[j]]$ 的值大于 $cnt1[s[j]]$，则将指针 $i$ 不断右移，直到 $cnt2[s[j]]$ 的值不大于 $cnt1[s[j]]$。此时，如果滑动窗口的长度等于 $p$ 的长度，我们就找到了一个异位词，将起始位置加入答案。
     * 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别是字符串 s 和 p 的长度；而 C 是字符集大小，在本题中字符集为所有小写字母，所以 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0438.Find%20All%20Anagrams%20in%20a%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> findAnagrams(String s, String p) {
                // 方法一每次比较整个计数数组。改为右端加入后，若某字母超出 p 的配额则左端收缩，窗口内每字母都不超额。此时长度恰为 n 即异位词。 比较从 O(|\Sigma|) 变成检查长度，滑动过程仍是线性。
                int m = s.length(), n = p.length();
                List<Integer> ans = new ArrayList<>();
                if (m < n) {
                    return ans;
                }
                int[] cnt1 = new int[26];
                for (int i = 0; i < n; ++i) {
                    // 1. cnt1 以 p.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt1[p.charAt(i) - 'a'];
                }
                int[] cnt2 = new int[26];
                for (int i = 0, j = 0; i < m; ++i) {
                    int k = s.charAt(i) - 'a';
                    // 2. cnt2 以 k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt2[k];
                    while (cnt2[k] > cnt1[k]) {
                        // 3. cnt2 以 s.charAt(j++) - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        --cnt2[s.charAt(j++) - 'a'];
                    }
                    if (i - j + 1 == n) {
                        // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  [0] → [0,6]。
                        ans.add(j);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Prefix Count + 滑动窗口
     * Instead of sorting substrings repeatedly, we can precompute character frequencies using prefix sums. For each position in `s`, we maintain a cumulative count of each character seen so far. To get the character frequencies for any window, we subtract the prefix count at the start from the prefix count at the end. If the window's character counts match `p`'s counts, we found an anagram.
     * 时间: O(n + m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-anagrams-in-a-string.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> findAnagrams(String s, String p) {
                int n = s.length(), m = p.length();
                if (m > n) return new ArrayList<>();

                int[] pCount = new int[26];
                for (char c : p.toCharArray()) {
                    // 1. pCount 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    pCount[c - 'a']++;
                }

                int[][] prefix = new int[n + 1][26];
                for (int i = 1; i <= n; i++) {
                    System.arraycopy(prefix[i - 1], 0, prefix[i], 0, 26);
                    // 2. prefix 以 i][s.charAt(i - 1) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    prefix[i][s.charAt(i - 1) - 'a']++;
                }

                List<Integer> res = new ArrayList<>();
                int i = 0, j = m - 1;
                // 3. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                while (j < n) {
                    boolean isValid = true;
                    for (int c = 0; c < 26; c++) {
                        if (prefix[j + 1][c] - prefix[i][c] != pCount[c]) {
                            isValid = false;
                            break;
                        }
                    }
                    if (isValid) res.add(i);
                    i++;
                    j++;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(438, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":438,\"name\":\"findAnagrams\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"cbaebabacd\",\"abc\"],\"expected\":[0,6]},{\"inputs\":[\"abab\",\"ab\"],\"expected\":[0,1,2]}]}";
}
