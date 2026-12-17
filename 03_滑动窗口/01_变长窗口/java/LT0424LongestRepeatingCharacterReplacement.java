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
 * LeetCode 424 · 替换后的最长重复字符 / Longest Repeating Character Replacement · Medium
 * 配套笔记  ../LT_0424_滑动窗口_替换后的最长重复字符.md
 * 允许替换 K 个字符，使长度减最大频次不超过 K。
 * 手算样例 1（参数列表 → 参考结果）  ["ABAB",2] → 4
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #201
 * https://leetcode.cn/problems/longest-repeating-character-replacement/
 * 双指针、滑动窗口、滑动窗口 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0424.Longest%20Repeating%20Character%20Replacement/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-repeating-substring-with-replacement.md
 */
public class LT0424LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        return new Method1.Solution().characterReplacement(s, k);
    }

    public int characterReplacementV2(String s, int k) {
        return new Method2.Solution().characterReplacement(s, k);
    }

    public int characterReplacementV3(String s, int k) {
        return new Method3.Solution().characterReplacement(s, k);
    }

    /**
     * 解法 1 · 双指针
     * 窗口内最多修改 $k$ 个字符使之全相同，即「窗口长度减去众数次数 $≤ k$」。枚举左右端点是 $O(n^2)$， $n≤ 10^4$ 偏紧。 右指针扩张并维护窗口内最大频次 $mx$；当 $r-l+1-mx>k$ 时左端右移一格。只需最大合法窗口，答案为 $n-l$。 左移时不必减小 $mx$：窗口只关心最大长度，偏大的 $mx$ 只会使判定更严，不会漏掉更长的合法段。 我们使用一个哈希表 `cnt` 统计字符串中每个字符出现的次数，使用双指针 `l` 和 `r` 维护一个滑动窗口，使得窗口的大小减去出现次数最多的字符的次数，结果不超过 $k$。 我们遍历字符串，每次更新窗口的右边界 `r`，并更新窗口内的字符出现次数，同时更新出现过的字符的最大出现次数 `mx`。当窗口的大小减去 `mx` 大于 $k$ 时，我们需要缩小窗口的左边界 `l`，同时更新窗口内的字符出现次数，直到窗口的大小减去 `mx` 不大于 $k$。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串的长度，而 ／\Sigma／ 为字符集的大小，本题中字符集为大写英文字母，所以 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0424.Longest%20Repeating%20Character%20Replacement/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int characterReplacement(String s, int k) {
                // 窗口内最多修改 k 个字符使之全相同，即「窗口长度减去众数次数 \le k」。枚举左右端点是 O(n^2)， n\le 10^4 偏紧。 右指针扩张并维护窗口内最大频次 mx；当 r-l+1-mx>k 时左端右移一格。只需最大合法窗口，答案为 n-l。 左移时不必减小 mx：窗口只关心最大长度，偏大的 mx 只会使判定更严，不会漏掉更长的合法段。
                int[] cnt = new int[26];
                int l = 0, mx = 0;
                int n = s.length();
                for (int r = 0; r < n; ++r) {
                    // 1. mx 是滚动维护的历史最大值。新候选 ++cnt[s.charAt(r) - 'A'] 不能改进时保留原值。
                    mx = Math.max(mx, ++cnt[s.charAt(r) - 'A']);
                    if (r - l + 1 - mx > k) {
                        // 2. cnt 以 s.charAt(l++) - 'A' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        --cnt[s.charAt(l++) - 'A'];
                    }
                }
                return n - l;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * We try to make a valid window where all characters become the same, but instead of checking every substring, we fix a target character `c` and ask: "How long can the window be if we want the entire window to become `c` using at most `k` replacements?" We slide a window across the string and count how many characters inside it already match `c`. If the number of characters that don't match `c` is more than `k`, the window is…
     * 时间: O(m * n) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-repeating-substring-with-replacement.md
     */
    public static class Method2 {
        public static class Solution {
            public int characterReplacement(String s, int k) {
                int res = 0;
                HashSet<Character> charSet = new HashSet<>();
                for (char c : s.toCharArray()) {
                    // 1. 样例 1 中，观察本行执行后 charSet 的变化（节选）  [A] → [A,B] → [A,B] → [A,B]。
                    charSet.add(c);
                }

                for (char c : charSet) {
                    int count = 0, l = 0;
                    for (int r = 0; r < s.length(); r++) {
                        if (s.charAt(r) == c) {
                            count++;
                        }

                        // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                        while ((r - l + 1) - count > k) {
                            if (s.charAt(l) == c) {
                                count--;
                            }
                            l++;
                        }

                        res = Math.max(res, r - l + 1);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口 (优化)
     * We want the longest window where we can make all characters the same using at most `k` replacements. Using the true current maximum frequency, the window is valid as long as: window size – count of the most frequent character ≤ k Why? Because the characters that _aren't_ the most frequent are the ones we would need to replace. So while expanding the window, we track: - the frequency of each character, - the highest frequenc…
     * 时间: O(n) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-repeating-substring-with-replacement.md
     */
    public static class Method3 {
        public static class Solution {
            public int characterReplacement(String s, int k) {
                HashMap<Character, Integer> count = new HashMap<>();
                int res = 0;

                int l = 0, maxf = 0;
                for (int r = 0; r < s.length(); r++) {
                    // 1. 查 count 时，键 s.charAt(r) 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(s.charAt(r), count.getOrDefault(s.charAt(r), 0) + 1);
                    maxf = Math.max(maxf, count.get(s.charAt(r)));

                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    while ((r - l + 1) - maxf > k) {
                        count.put(s.charAt(l), count.get(s.charAt(l)) - 1);
                        l++;
                    }
                    // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3 → 4。
                    res = Math.max(res, r - l + 1);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(424, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":424,\"name\":\"characterReplacement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ABAB\",2],\"expected\":4},{\"inputs\":[\"AABABBA\",1],\"expected\":4}]}";
}
