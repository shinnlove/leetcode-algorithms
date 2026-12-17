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
 * LeetCode 1456 · 定长子串中元音的最大数目 / Maximum Number of Vowels in a Substring of Given Length · Medium
 * 配套笔记  ../LT_1456_滑动窗口_定长子串中元音的最大数目.md
 * 固定窗口统计元音。
 * 手算样例 1（参数列表 → 参考结果）  ["abciiidef",3] → 3
 * 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
 * 03_滑动窗口 / 02_定长窗口 · 全局 #213
 * https://leetcode.cn/problems/maximum-number-of-vowels-in-a-substring-of-given-length/
 * 滑动窗口、Prefix Count、滑动窗口 (Bit Mask)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1456.Maximum%20Number%20of%20Vowels%20in%20a%20Substring%20of%20Given%20Length/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-vowels-in-a-substring-of-given-length.md
 */
public class LT1456MaximumNumberOfVowelsInASubstringOfGivenLength {
    public int maxVowels(String s, int k) {
        return new Method1.Solution().maxVowels(s, k);
    }

    public int maxVowelsV2(String s, int k) {
        return new Method2.Solution().maxVowels(s, k);
    }

    public int maxVowelsV3(String s, int k) {
        return new Method3.Solution().maxVowels(s, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 定长 $k$ 的子串中元音最多。 $n≤ 10^5$，不能对每个起点重数。先统计前 $k$ 个，再滑窗加减进出字符是否为元音。 我们首先统计前 $k$ 个字符中元音字母的个数，记为 $cnt$，初始化答案 $ans$ 为 $cnt$。 然后我们从 $k$ 开始遍历字符串，每次遍历时，我们将当前字符加入窗口，如果当前字符是元音字母，则 $cnt$ 加一；将窗口第一个字符移出窗口，如果移除的字符是元音字母，则 $cnt$ 减一。然后，我们更新答案 $ans = max(ans, cnt)$。 遍历结束后，返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1456.Maximum%20Number%20of%20Vowels%20in%20a%20Substring%20of%20Given%20Length/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxVowels(String s, int k) {
                // 定长 k 的子串中元音最多。 n\le 10^5，不能对每个起点重数。先统计前 k 个，再滑窗加减进出字符是否为元音。
                int cnt = 0;
                for (int i = 0; i < k; ++i) {
                    if (isVowel(s.charAt(i))) {
                        ++cnt;
                    }
                }
                int ans = cnt;
                for (int i = k; i < s.length(); ++i) {
                    if (isVowel(s.charAt(i))) {
                        ++cnt;
                    }
                    if (isVowel(s.charAt(i - k))) {
                        --cnt;
                    }
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, cnt);
                }
                return ans;
            }

            private boolean isVowel(char c) {
                return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
            }
        }
    }

    /**
     * 解法 2 · Prefix Count
     * We can precompute a prefix sum array where `prefix[i]` stores the number of vowels in `s[0..i-1]`. Then, the vowel count in any window `s[i-k..i-1]` is simply `prefix[i] - prefix[i-k]`. This allows us to answer each window query in O(1) time after O(n) preprocessing.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-vowels-in-a-substring-of-given-length.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxVowels(String s, int k) {
                Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
                int[] prefix = new int[s.length() + 1];

                for (int i = 0; i < s.length(); i++) {
                    prefix[i + 1] = prefix[i] + (vowels.contains(s.charAt(i)) ? 1 : 0);
                }

                int res = 0;
                for (int i = k; i <= s.length(); i++) {
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, prefix[i] - prefix[i - k]);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口 (Bit Mask)
     * Checking if a character is a vowel using a set or string comparison can be optimized using a bitmask. We assign each letter a bit position (a=0, b=1, ..., z=25). The vowels form a constant bitmask. Checking if a character is a vowel becomes a single bitwise operation. This is a micro-optimization but can improve cache performance and avoid hash lookups.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-vowels-in-a-substring-of-given-length.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxVowels(String s, int k) {
                int mask = (1 << ('a' - 'a')) | (1 << ('e' - 'a')) |
                           (1 << ('i' - 'a')) | (1 << ('o' - 'a')) |
                           (1 << ('u' - 'a'));

                int l = 0, cnt = 0, res = 0;
                for (int r = 0; r < s.length(); r++) {
                    cnt += (mask >> (s.charAt(r) - 'a')) & 1;
                    // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    if (r - l + 1 > k) {
                        cnt -= (mask >> (s.charAt(l) - 'a')) & 1;
                        // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 4。
                        l++;
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, cnt);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1456, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1456,\"name\":\"maxVowels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abciiidef\",3],\"expected\":3},{\"inputs\":[\"aeiou\",2],\"expected\":2},{\"inputs\":[\"leetcode\",3],\"expected\":2}]}";
}
