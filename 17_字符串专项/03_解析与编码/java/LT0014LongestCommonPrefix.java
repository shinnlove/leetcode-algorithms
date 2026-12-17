package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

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
 * LeetCode 14 · 最长公共前缀 / Longest Common Prefix · Easy
 * 配套笔记  ../LT_0014_字符串专项_最长公共前缀.md
 * 逐列比较多个字符串公共前缀。
 * 手算样例 1（参数列表 → 参考结果）  [["flower","flow","flight"]] → "fl"
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #67
 * https://leetcode.cn/problems/longest-common-prefix/
 * 字符比较、Horizontal Scanning、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0014.Longest%20Common%20Prefix/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-common-prefix.md
 */
public class LT0014LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        return new Method1.Solution().longestCommonPrefix(strs);
    }

    public String longestCommonPrefixV2(String[] strs) {
        return new Method2.Solution().longestCommonPrefix(strs);
    }

    public String longestCommonPrefixV3(String[] strs) {
        return new Method3.Solution().longestCommonPrefix(strs);
    }

    /**
     * 解法 1 · 字符比较
     * 拿第一个字符串作为候选前缀，再依次用其余字符串去截短它，时间复杂度为 $O(nm)$。 $n, m ≤ 200$，可以接受。字典树也能维护公共前缀，但对这道题而言结构过重。 公共前缀只会变短：某一列一旦对不上，更长的前缀不可能存在。把各串按列对齐，第 $i$ 列全部相同，才可能把前缀延长到位置 $i$。因此以 $strs[0]$ 为基准按列比较，遇到长度不够或字符不同就立即返回，不必先建树。 我们以第一个字符串 $strs[0]$ 为基准，依次比较后面的字符串的第 $i$ 个字符是否与 $strs[0]$ 的第 $i$ 个字符相同，如果相同则继续比较下一个字符，否则返回 $strs[0]$ 的前 $i$ 个字符。 遍历结束，说明所有字符串的前 $i$ 个字符都相同，返回 $strs[0]$ 即可。
     * 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别为字符串数组的长度以及字符串的最小长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0014.Longest%20Common%20Prefix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String longestCommonPrefix(String[] strs) {
                int n = strs.length;
                for (int i = 0; i < strs[0].length(); ++i) {
                    for (int j = 1; j < n; ++j) {
                        if (strs[j].length() <= i || strs[j].charAt(i) != strs[0].charAt(i)) {
                            return strs[0].substring(0, i);
                        }
                    }
                }
                return strs[0];
            }
        }
    }

    /**
     * 解法 2 · Horizontal Scanning
     * Start with the first string as the initial prefix candidate. Then compare it with each subsequent string, shrinking the prefix to match only the common portion. After processing all strings, what remains is the longest common prefix. The prefix can only shrink or stay the same as we go through more strings.
     * 时间: O(n * m) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-common-prefix.md
     */
    public static class Method2 {
        public static class Solution {
            public String longestCommonPrefix(String[] strs) {
                String prefix = strs[0];
                for (int i = 1; i < strs.length; i++) {
                    int j = 0;
                    while (j < Math.min(prefix.length(), strs[i].length())) {
                        if (prefix.charAt(j) != strs[i].charAt(j)) {
                            break;
                        }
                        j++;
                    }
                    // 样例 1 中，观察本行执行后 prefix 的变化（节选）  "flow" → "fl"。
                    prefix = prefix.substring(0, j);
                }
                return prefix;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * When strings are sorted lexicographically, the first and last strings in the sorted order are the most different from each other. If these two extremes share a common prefix, then all strings in between must also share that same prefix. So we only need to compare the first and last strings after sorting.
     * 时间: O(n * m log m) 空间: O(1) or O(m) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-common-prefix.md
     */
    public static class Method3 {
        public static class Solution {
            public String longestCommonPrefix(String[] strs) {
                if (strs.length == 1) {
                    return strs[0];
                }

                // 直接重排 strs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(strs);
                int N = Math.min(strs[0].length(), strs[strs.length - 1].length());
                for (int i = 0; i < N; i++) {
                    if (strs[0].charAt(i) != strs[strs.length - 1].charAt(i)) {
                        return strs[0].substring(0, i);
                    }
                }
                return strs[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(14, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":14,\"name\":\"longestCommonPrefix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"flower\",\"flow\",\"flight\"]],\"expected\":\"fl\"},{\"inputs\":[[\"dog\",\"racecar\",\"car\"]],\"expected\":\"\"}]}";
}
