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
 * LeetCode 791 · 自定义字符串排序 / Custom Sort String · Medium
 * 配套笔记  ../LT_0791_数组与哈希_自定义字符串排序.md
 * 手算样例 1（参数列表 → 参考结果）  ["cba","abcd"] → "cbad"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #593
 * https://leetcode.cn/problems/custom-sort-string/
 * 自定义排序、字符计数、Frequency Count
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0791.Custom%20Sort%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/custom-sort-string.md
 */
public class LT0791CustomSortString {
    public String customSortString(String order, String s) {
        return new Method1.Solution().customSortString(order, s);
    }

    public String customSortStringV2(String order, String s) {
        return new Method2.Solution().customSortString(order, s);
    }

    public String customSortStringV3(String order, String s) {
        return new Method3.Solution().customSortString(order, s);
    }

    /**
     * 解法 1 · 自定义排序
     * $s$ 要按 $order$ 中的相对顺序重排，未出现的字符顺序任意。直接按 $order$ 下标当键排序即可。 不在 $order$ 中的键取 $0$，会聚在前面，仍满足「相对顺序」的要求。 一种比较直接的思路是，用哈希表或数组 $d$ 记录字符串 $order$ 中每个字符的位置，然后对字符串 $s$ 中每个字符按照其在 $d$ 中的位置进行排序。如果某个字符不在 $d$ 中，我们可以将其位置置为 $0$。
     * 时间复杂度 O(m + n log n)，空间复杂度 O(m)。其中 m 和 n 分别是字符串 order 和 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0791.Custom%20Sort%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String customSortString(String order, String s) {
                // s 要按 order 中的相对顺序重排，未出现的字符顺序任意。直接按 order 下标当键排序即可。 不在 order 中的键取 0，会聚在前面，仍满足「相对顺序」的要求。
                int[] d = new int[26];
                for (int i = 0; i < order.length(); ++i) {
                    d[order.charAt(i) - 'a'] = i;
                }
                List<Character> cs = new ArrayList<>();
                for (int i = 0; i < s.length(); ++i) {
                    // 样例 1 中，观察本行执行后 cs 的变化（节选）  [a] → [a,b] → [a,b,c] → [a,b,c,d]。
                    cs.add(s.charAt(i));
                }
                cs.sort((a, b) -> d[a - 'a'] - d[b - 'a']);
                return cs.stream().map(String::valueOf).collect(Collectors.joining());
            }
        }
    }

    /**
     * 解法 2 · 字符计数
     * 排序多了 $nlog n$。先计数，再按 $order$ 依次输出对应个数，剩余字符任意追加，线性即可。 我们还可以先统计 $s$ 中每个字符的出现次数，存储在 $cnt$ 数组中。 然后把字符串 $s$ 在 $order$ 中出现的字符按照 $order$ 中的顺序排序，添加到结果字符串中。最后把剩余的字符直接追加到结果字符串中。
     * 时间复杂度 O(m+n)，空间复杂度 O(m)。其中 m 和 n 分别是字符串 order 和 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0791.Custom%20Sort%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String customSortString(String order, String s) {
                // 排序多了 n\log n。先计数，再按 order 依次输出对应个数，剩余字符任意追加，线性即可。
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    // cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < order.length(); ++i) {
                    char c = order.charAt(i);
                    while (cnt[c - 'a']-- > 0) {
                        ans.append(c);
                    }
                }
                for (int i = 0; i < 26; ++i) {
                    while (cnt[i]-- > 0) {
                        ans.append((char) ('a' + i));
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 3 · Frequency Count
     * Instead of sorting, we can build the result string directly by counting character frequencies. Since we know the desired order of characters, we first iterate through `order` and append each character as many times as it appears in `s`. Then we handle any remaining characters not in `order` by iterating through the alphabet. This avoids the `O(n log n)` sorting overhead.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/custom-sort-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String customSortString(String order, String s) {
                int[] count = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[c - 'a']++;
                }

                StringBuilder res = new StringBuilder();
                for (char c : order.toCharArray()) {
                    // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  2 → 1 → 0。
                    int idx = c - 'a';
                    while (count[idx] > 0) {
                        res.append(c);
                        // 3. count 以 idx 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        count[idx]--;
                    }
                }

                for (int idx = 0; idx < 26; idx++) {
                    char c = (char) ('a' + idx);
                    while (count[idx] > 0) {
                        res.append(c);
                        count[idx]--;
                    }
                }

                return res.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(791, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":791,\"name\":\"customSortString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"cba\",\"abcd\"],\"expected\":\"cbad\"},{\"inputs\":[\"bcafg\",\"abcd\"],\"expected\":\"bcad\"}]}";
}
