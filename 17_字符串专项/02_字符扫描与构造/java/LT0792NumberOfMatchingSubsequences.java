package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 792 · 匹配子序列的单词数 / Number of Matching Subsequences · Medium
 * 配套笔记  ../LT_0792_字符串专项_匹配子序列的单词数.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcde",["a","bb","acd","ace"]] → 3
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #542
 * https://leetcode.cn/problems/number-of-matching-subsequences/
 * 分桶、分桶（下标指针）、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
 */
public class LT0792NumberOfMatchingSubsequences {
    public int numMatchingSubseq(String s, String[] words) {
        return new Method1.Solution().numMatchingSubseq(s, words);
    }

    public int numMatchingSubseqV2(String s, String[] words) {
        return new Method2.Solution().numMatchingSubseq(s, words);
    }

    public int numMatchingSubseqV3(String s, String[] words) {
        return new Method3.Solution().numMatchingSubseq(s, words);
    }

    /**
     * 解法 1 · 分桶
     * $s$ 长 $5× 10^4$，对每个词在 $s$ 上双指针可能反复扫 $s$。把词按「下一个待匹配字母」分到 $26$ 个桶，扫 $s$ 时只推进当前字母的桶。 词匹配完则计数，否则把剩余后缀丢进新首字母的桶。每个词的每个字符只处理一次。 题目中字符串 $s$ 的数据规模最高达到 $5 × 10^4$，如果暴力枚举 $words$ 中的每个字符串 $w$，判断其是否为 $s$ 的子序列，很有可能会超时。 我们不妨将 $words$ 中的所有单词根据首字母来分桶，即：把所有单词按照首字母分到 $26$ 个桶中，每个桶中存储的是所有以该字母开头的所有单词。 比如对于 `words = ["a", "bb", "acd", "ace"]`，我们得到以下的分桶结果：
     * 时间复杂度 O(n + Σ_{i=0}^{m-1} ／w_i／)，空间复杂度 O(m)。其中 n 和 m 分别为 s 和 words 的长度，而 ／w_i／ 为 words[i] 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numMatchingSubseq(String s, String[] words) {
                // s 长 5\times 10^4，对每个词在 s 上双指针可能反复扫 s。把词按「下一个待匹配字母」分到 26 个桶，扫 s 时只推进当前字母的桶。 词匹配完则计数，否则把剩余后缀丢进新首字母的桶。每个词的每个字符只处理一次。
                Deque<String>[] d = new Deque[26];
                Arrays.setAll(d, k -> new ArrayDeque<>());
                for (String w : words) {
                    d[w.charAt(0) - 'a'].add(w);
                }
                int ans = 0;
                for (char c : s.toCharArray()) {
                    Deque<String> q = d[c - 'a'];
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        String t = q.pollFirst();
                        if (t.length() == 1) {
                            ++ans;
                        } else {
                            d[t.charAt(1) - 'a'].offer(t.substring(1));
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 分桶（下标指针）
     * 方法一切片后缀会产生新串。改为存 $(\text{词下标},\text{已匹配长度})$，语义相同、少分配。 按当前待匹配字符把单词下标放进队列，扫 $s$ 时推进指针。
     * 时间复杂度 O(log n Σ_{i=0}^{m-1} ∣w_i∣)，空间复杂度 O(m)。其中 n 和 m 分别为 s 和 words 的长度，而 ∣w_i∣ 为 words[i] 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numMatchingSubseq(String s, String[] words) {
                // 方法一切片后缀会产生新串。改为存 (词下标,已匹配长度)，语义相同、少分配。
                Deque<int[]>[] d = new Deque[26];
                Arrays.setAll(d, k -> new ArrayDeque<>());
                for (int i = 0; i < words.length; ++i) {
                    d[words[i].charAt(0) - 'a'].offer(new int[] {i, 0});
                }
                int ans = 0;
                for (char c : s.toCharArray()) {
                    Deque<int[]> q = d[c - 'a'];
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int t = q.size(); t > 0; --t) {
                        int[] p = q.pollFirst();
                        int i = p[0], j = p[1] + 1;
                        if (j == words[i].length()) {
                            ++ans;
                        } else {
                            d[words[i].charAt(j) - 'a'].offer(new int[] {i, j});
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 二分查找
     * 分桶要同时挂起所有词。也可预处理 $s$ 中每个字母的下标列表，对每个词在列表上二分找下一个更大下标。 单次判断 $O(|w| log n)$，实现更简单，不必维护队列。 先用数组或哈希表 $d$ 存放字符串 $s$ 每个字符的下标，即 $d[c]$ 为 $s$ 中所有字符 $c$ 的下标组成的数组。 然后我们遍历 $words$ 中的每个单词 $w$，通过二分查找判断 $w$ 是否为 $s$ 的子序列，是则答案加 $1$。判断逻辑如下： 1. 定义指针 $i$ 表示当前指向字符串 $s$ 的第 $i$ 个字符，初始化为 $-1$。 1. 遍历字符串 $w$ 中的每个字符 $c$，在 $d[c]$ 中二分查找第一个大于 $i$ 的位置 $j$，如果不存在，则说明 $w$ 不是 $s$ 的子序列，直接跳出循环；否则，将 $i$ 更新为 $d[c][j]$，继续遍历下一个字符。
     * 时间复杂度 O(log n Σ_{i=0}^{m-1} ／w_i／)，空间复杂度 O(m)。其中 n 和 m 分别为 s 和 words 的长度，而 ／w_i／ 为 words[i] 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Integer>[] d = new List[26];

            public int numMatchingSubseq(String s, String[] words) {
                // 分桶要同时挂起所有词。也可预处理 s 中每个字母的下标列表，对每个词在列表上二分找下一个更大下标。 单次判断 O(|w| \log n)，实现更简单，不必维护队列。
                Arrays.setAll(d, k -> new ArrayList<>());
                for (int i = 0; i < s.length(); ++i) {
                    d[s.charAt(i) - 'a'].add(i);
                }
                int ans = 0;
                for (String w : words) {
                    if (check(w)) {
                        ++ans;
                    }
                }
                return ans;
            }

            private boolean check(String w) {
                int i = -1;
                for (int k = 0; k < w.length(); ++k) {
                    int c = w.charAt(k) - 'a';
                    int j = search(d[c], i);
                    if (j == d[c].size()) {
                        return false;
                    }
                    i = d[c].get(j);
                }
                return true;
            }

            private int search(List<Integer> t, int x) {
                int left = 0, right = t.size();
                // 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (t.get(mid) > x) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(792, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":792,\"name\":\"numMatchingSubseq\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcde\",[\"a\",\"bb\",\"acd\",\"ace\"]],\"expected\":3},{\"inputs\":[\"dsahjpjauf\",[\"ahjpjau\",\"ja\",\"ahbwzgqnuk\",\"tnmlanowax\"]],\"expected\":2}]}";
}
