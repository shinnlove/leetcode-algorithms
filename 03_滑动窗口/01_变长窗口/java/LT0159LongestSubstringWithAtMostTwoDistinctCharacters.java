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
 * LeetCode 159 · 至多包含两个不同字符的最长子串 / Longest Substring with At Most Two Distinct Characters · Medium
 * 配套笔记  ../LT_0159_滑动窗口_至多包含两个不同字符的最长子串.md
 * 把水果改成字符，仍是至多两种。
 * 手算样例 1（参数列表 → 参考结果）  ["eceba"] → 3
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #450
 * https://leetcode.cn/problems/longest-substring-with-at-most-two-distinct-characters/
 * 哈希表 + 滑动窗口、枚举所有候选、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0159.Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-two-distinct-characters.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/159.%20Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters
 */
public class LT0159LongestSubstringWithAtMostTwoDistinctCharacters {
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        return new Method1.Solution().lengthOfLongestSubstringTwoDistinct(s);
    }

    public int lengthOfLongestSubstringTwoDistinctV2(String s) {
        return new Method2.Solution().lengthOfLongestSubstringTwoDistinct(s);
    }

    public int lengthOfLongestSubstringTwoDistinctV3(String s) {
        return new Method3.Solution().lengthOfLongestSubstringTwoDistinct(s);
    }

    /**
     * 解法 1 · 哈希表 + 滑动窗口
     * 求最多含两种字符的最长子串。 $n≤ 10^5$，枚举左右端点是 $O(n^2)$。种类数随右端点增加、随左端点减少，具有单调性。右指针纳入字符并计数，种类超过 $2$ 就移动左指针丢掉字符，窗口合法时更新最大长度。 我们维护一个哈希表 `cnt` 记录当前滑动窗口中各个字符出现的次数，如果哈希表中的键值对个数超过 $2$，则说明当前滑动窗口中包含了超过 $2$ 个不同的字符，此时需要移动左指针 `j`，直到哈希表中的键值对个数不超过 $2$ 为止，然后更新窗口的最大长度。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0159.Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lengthOfLongestSubstringTwoDistinct(String s) {
                // 求最多含两种字符的最长子串。 n\le 10^5，枚举左右端点是 O(n^2)。种类数随右端点增加、随左端点减少，具有单调性。右指针纳入字符并计数，种类超过 2 就移动左指针丢掉字符，窗口合法时更新最大长度。
                Map<Character, Integer> cnt = new HashMap<>();
                int n = s.length();
                int ans = 0;
                for (int i = 0, j = 0; i < n; ++i) {
                    char c = s.charAt(i);
                    // 1. 查 cnt 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    cnt.put(c, cnt.getOrDefault(c, 0) + 1);
                    while (cnt.size() > 2) {
                        char t = s.charAt(j++);
                        // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  {b:1,c:1,e:1} → {b:1,c:0,e:1} → {a:1,b:1,e:0}。
                        cnt.put(t, cnt.get(t) - 1);
                        if (cnt.get(t) == 0) {
                            cnt.remove(t);
                        }
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, i - j + 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The most direct approach is to examine every possible substring and check if it contains at most two distinct characters. For each starting position, we extend the substring character by character, tracking the distinct characters seen. Once we see a third distinct character, we stop and record the maximum valid length found.
     * 时间: O(n ^ 2) 空间: O(1) since we have at most 52 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-two-distinct-characters.md
     */
    public static class Method2 {
        public static class Solution {
            public int lengthOfLongestSubstringTwoDistinct(String s) {
                int res = 0, n = s.length();

                for (int i = 0; i < n; i++) {
                    Set<Character> seen = new HashSet<>();
                    int curLen = 0;
                    for (int j = i; j < n; j++) {
                        // 1. 样例 1 中，观察本行执行后 seen 的变化（节选）  [e] → [c,e] → [c,e] → [b,c,e]。
                        seen.add(s.charAt(j));
                        if (seen.size() > 2) {
                            break;
                        }
                        curLen++;
                    }
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, curLen);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(128) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/159.%20Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters
     */
    public static class Method3 {
        public static class Solution {
          public int lengthOfLongestSubstringTwoDistinct(String s) {
            int ans = 0;
            int distinct = 0;
            int[] count = new int[128];

            for (int l = 0, r = 0; r < s.length(); ++r) {
              if (++count[s.charAt(r)] == 1)
                ++distinct;
              while (distinct == 3)
                if (--count[s.charAt(l++)] == 0)
                  --distinct;
              // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
              ans = Math.max(ans, r - l + 1);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(159, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":159,\"name\":\"lengthOfLongestSubstringTwoDistinct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"eceba\"],\"expected\":3},{\"inputs\":[\"ccaabbb\"],\"expected\":5},{\"inputs\":[\"aab\"],\"expected\":3},{\"inputs\":[\"bba\"],\"expected\":3},{\"inputs\":[\"aaa\"],\"expected\":3},{\"inputs\":[\"baba\"],\"expected\":4},{\"inputs\":[\"bcbaa\"],\"expected\":3},{\"inputs\":[\"aaaaaa\"],\"expected\":6},{\"inputs\":[\"baaba\"],\"expected\":5},{\"inputs\":[\"a\"],\"expected\":1},{\"inputs\":[\"abbcba\"],\"expected\":4},{\"inputs\":[\"caabbacbc\"],\"expected\":5},{\"inputs\":[\"bbaaaacca\"],\"expected\":7},{\"inputs\":[\"aaaaaac\"],\"expected\":7},{\"inputs\":[\"aacacac\"],\"expected\":7},{\"inputs\":[\"ccababc\"],\"expected\":4},{\"inputs\":[\"ab\"],\"expected\":2},{\"inputs\":[\"aabcba\"],\"expected\":3},{\"inputs\":[\"bcabbcc\"],\"expected\":4},{\"inputs\":[\"baab\"],\"expected\":4},{\"inputs\":[\"cacaaacca\"],\"expected\":9},{\"inputs\":[\"baabaa\"],\"expected\":6},{\"inputs\":[\"abbc\"],\"expected\":3},{\"inputs\":[\"aaacbaaab\"],\"expected\":5},{\"inputs\":[\"bbbcaa\"],\"expected\":4},{\"inputs\":[\"ababcbc\"],\"expected\":4},{\"inputs\":[\"babba\"],\"expected\":5},{\"inputs\":[\"abcba\"],\"expected\":3},{\"inputs\":[\"caba\"],\"expected\":3},{\"inputs\":[\"ab\"],\"expected\":2},{\"inputs\":[\"acccaabac\"],\"expected\":6},{\"inputs\":[\"cccabb\"],\"expected\":4},{\"inputs\":[\"ccaac\"],\"expected\":5},{\"inputs\":[\"aabacba\"],\"expected\":4}]}";
}
