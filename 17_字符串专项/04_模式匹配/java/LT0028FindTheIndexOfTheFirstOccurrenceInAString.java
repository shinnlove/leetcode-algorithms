package com.shinnlove.springall.algorithm.leetcode.string_17.matching;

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
 * LeetCode 28 · 找出字符串中第一个匹配项的下标 / Find the Index of the First Occurrence in a String · Easy
 * 配套笔记  ../LT_0028_字符串专项_找出字符串中第一个匹配项的下标.md
 * 找一个模式串首次出现，理解 KMP 失败回退。
 * 手算样例 1（参数列表 → 参考结果）  ["sadbutsad","sad"] → 0
 * 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
 * 17_字符串专项 / 04_模式匹配 · 全局 #127
 * https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/
 * 遍历、Rabin-Karp 字符串匹配算法、KMP 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0028.Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String/README.md
 */
public class LT0028FindTheIndexOfTheFirstOccurrenceInAString {
    public int strStr(String haystack, String needle) {
        return new Method1.Solution().strStr(haystack, needle);
    }

    public int strStrV2(String haystack, String needle) {
        return new Method2.Solution().strStr(haystack, needle);
    }

    public int strStrV3(String haystack, String needle) {
        return new Method3.Solution().strStr(haystack, needle);
    }

    /**
     * 解法 1 · 遍历
     * 若以 $haystack$ 的每个位置 $i$ 为起点，检查长度为 $m$ 的子串是否等于 $needle$，时间复杂度为 $O((n-m)m)$。在 $n,m ≤ 10^4$ 的数据范围下可以接受。 我们只关心第一次出现的下标，因此一旦某起点匹配成功即可返回；失配则换下一个 $i$，不必收集全部出现位置。窗口之间不复用比较结果，直接比对即可，额外空间 $O(1)$。 以字符串 $haystack$ 的每一个字符为起点与字符串 $needle$ 进行比较，若发现能够匹配的索引，直接返回即可。
     * 假设字符串 haystack 长度为 n，字符串 needle 长度为 m，则时间复杂度为 O((n-m)m)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0028.Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int strStr(String haystack, String needle) {
                int n = haystack.length(), m = needle.length();
                for (int i = 0; i + m <= n; ++i) {
                    if (haystack.substring(i, i + m).equals(needle)) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · Rabin-Karp 字符串匹配算法
     * 方法一最坏每个起点都要比满 $m$ 个字符，接近 $O(nm)$。我们希望窗口滑动时复用上一次的比较信息。 固定长度的子串可以用滚动哈希：右端纳入一个字符、左端移出一个字符，哈希值即可 $O(1)$ 更新。当窗口哈希等于 $needle$ 的哈希时再核对原串，以避免冲突造成误报。 因此只需扫描一遍 $haystack$，期望时间 $O(n+m)$。
     * Rabin-Karp 算法本质上是利用滑动窗口配合哈希函数对固定长度的字符串哈希之后进行比较，可以将比较两个字符串是否相同的时间复杂度降为 O(1)。 假设字符串 haystack 长度为 n，字符串 needle 长度为 m，则时间复杂度为 O(n+m)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0028.Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int strStr(String haystack, String needle) {
                int n = haystack.length(), m = needle.length();
                final int mod = (1 << 31) - 1;
                long target = 0, sha = 0, multi = 1;
                for (int i = 0; i < m; ++i) {
                    // 样例 1 中，观察本行执行后 target 的变化（节选）  115 → 29537 → 7561572。
                    target = (target * 256 + needle.charAt(i)) % mod;
                }
                for (int i = 1; i < m; ++i) {
                    multi = multi * 256 % mod;
                }
                int left = 0;
                for (int right = 0; right < n; ++right) {
                    sha = (sha * 256 + haystack.charAt(right)) % mod;
                    if (right - left + 1 < m) {
                        continue;
                    }
                    if (sha == target && haystack.substring(left, right + 1).equals(needle)) {
                        return left;
                    }
                    sha = (sha - haystack.charAt(left) * multi % mod + mod) % mod;
                    ++left;
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · KMP 算法
     * 方法二把窗口比较降到期望 $O(1)$，但仍依赖取模哈希，冲突时还要核对原串。我们希望最坏情况也是线性，且不引入哈希。 失配后不必把 $haystack$ 的指针退回起点。 $needle$ 的前缀函数给出“当前已匹配前缀的最长真后缀”，从而知道下一次该从模式串的哪一位继续。 先对 $needle$ 求 $next$，再单次扫描 $haystack$，失配只沿 $next$ 回退。时间 $O(n+m)$，额外空间 $O(m)$。 先对模式串 $needle$ 求前缀函数 $next$，其中 $next[i]$ 表示 $needle[0..i]$ 的最长真前后缀长度。随后在 $haystack$ 上扫描：字符相等则匹配长度加一，失配则令匹配长度跳到 $next[j-1]$。当匹配长度达到 $m$ 时，返回起始下标 $i-m+1$。
     * 时间复杂度 O(n+m)，空间复杂度 O(m)。其中 n 和 m 分别为 haystack 与 needle 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0028.Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int strStr(String haystack, String needle) {
                int n = haystack.length(), m = needle.length();
                int[] nxt = new int[m];
                for (int i = 1, j = 0; i < m; ++i) {
                    while (j > 0 && needle.charAt(i) != needle.charAt(j)) {
                        j = nxt[j - 1];
                    }
                    if (needle.charAt(i) == needle.charAt(j)) {
                        ++j;
                    }
                    nxt[i] = j;
                }
                for (int i = 0, j = 0; i < n; ++i) {
                    while (j > 0 && haystack.charAt(i) != needle.charAt(j)) {
                        j = nxt[j - 1];
                    }
                    if (haystack.charAt(i) == needle.charAt(j)) {
                        ++j;
                    }
                    if (j == m) {
                        return i - m + 1;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(28, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":28,\"name\":\"strStr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"sadbutsad\",\"sad\"],\"expected\":0},{\"inputs\":[\"leetcode\",\"leeto\"],\"expected\":-1}]}";
}
