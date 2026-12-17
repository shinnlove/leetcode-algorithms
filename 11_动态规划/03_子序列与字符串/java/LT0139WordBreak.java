package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 139 · 单词拆分 / Word Break · Medium
 * 配套笔记  ../LT_0139_动态规划_单词拆分.md
 * 只判断前缀能否拆为词典单词。
 * 手算样例 1（参数列表 → 参考结果）  ["leetcode",["leet","code"]] → true
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #53
 * https://leetcode.cn/problems/word-break/
 * 哈希表 + 动态规划、前缀树 + 动态规划、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0139.Word%20Break/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break.md
 */
public class LT0139WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        return new Method1.Solution().wordBreak(s, wordDict);
    }

    public boolean wordBreakV2(String s, List<String> wordDict) {
        return new Method2.Solution().wordBreak(s, wordDict);
    }

    public boolean wordBreakV3(String s, List<String> wordDict) {
        return new Method3.Solution().wordBreak(s, wordDict);
    }

    /**
     * 解法 1 · 哈希表 + 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 判断 $s$ 能否拆成词典中的词。 $|s|≤ 300$，回溯所有切分会重复计算同一后缀。 $f[i]$ 表示前缀 $s[0..i)$ 能否拆分：枚举切点 $j$，若 $f[j]$ 为真且 $s[j..i)$ 在词典中则成功。词典放进哈希集合，判断子串是否成词为期望 $O(1)$。 我们定义 $f[i]$ 表示字符串 $s$ 的前 $i$ 个字符能否拆分成 $wordDict$ 中的单词，初始时 $f[0]=true$，其余为 $false$。答案为 $f[n]$。 考虑 $f[i]$，如果存在 $j \in [0, i)$ 使得 $f[j] \land s[j:i] \in wordDict$，则 $f[i]=true$。为了优化效率，我们可以使用哈希表存储 $wordDict$ 中的单词，这样可以快速判断 $s[j:i]$ 是否在 $wordDict$ 中。
     * 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0139.Word%20Break/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean wordBreak(String s, List<String> wordDict) {
                // 判断 s 能否拆成词典中的词。 |s|\le 300，回溯所有切分会重复计算同一后缀。 f[i] 表示前缀 s[0..i) 能否拆分：枚举切点 j，若 f[j] 为真且 s[j..i) 在词典中则成功。词典放进哈希集合，判断子串是否成词为期望 O(1)。
                Set<String> words = new HashSet<>(wordDict);
                int n = s.length();
                boolean[] f = new boolean[n + 1];
                f[0] = true;
                for (int i = 1; i <= n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (f[j] && words.contains(s.substring(j, i))) {
                            f[i] = true;
                            break;
                        }
                    }
                }
                // 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 2 · 前缀树 + 动态规划
     * 推演 f[n] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一每次切分都要切片并查表，子串哈希是 $O(n)$。词放进前缀树后，从位置 $i$ 沿树往前走，只有树上的边才继续，避免无用切片，时间降为 $O(n^2)$。 我们先将 $wordDict$ 中的单词存入前缀树中，然后使用动态规划求解。 我们定义 $f[i]$ 表示从字符串 $s$ 的第 $i$ 个字符开始往后拆分，能否拆分成 $wordDict$ 中的单词，初始时 $f[n]=true$，其余为 $false$。答案为 $f[0]$。 接下来，我们从大到小枚举 $i$，对于每个 $i$，我们从 $i$ 开始往后拆分，如果 $s[i:j]$ 在前缀树中，且 $f[j+1]=true$，则 $f[i]=true$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0139.Word%20Break/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean wordBreak(String s, List<String> wordDict) {
                // 方法一每次切分都要切片并查表，子串哈希是 O(n)。词放进前缀树后，从位置 i 沿树往前走，只有树上的边才继续，避免无用切片，时间降为 O(n^2)。
                Trie trie = new Trie();
                for (String w : wordDict) {
                    trie.insert(w);
                }
                int n = s.length();
                boolean[] f = new boolean[n + 1];
                f[n] = true;
                for (int i = n - 1; i >= 0; --i) {
                    Trie node = trie;
                    for (int j = i; j < n; ++j) {
                        int k = s.charAt(j) - 'a';
                        if (node.children[k] == null) {
                            break;
                        }
                        node = node.children[k];
                        if (node.isEnd && f[j + 1]) {
                            f[i] = true;
                            break;
                        }
                    }
                }
                // 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0];
            }
        }

        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isEnd = false;

            public void insert(String w) {
                Trie node = this;
                for (int i = 0; i < w.length(); ++i) {
                    int j = w.charAt(i) - 'a';
                    if (node.children[j] == null) {
                        node.children[j] = new Trie();
                    }
                    node = node.children[j];
                }
                node.isEnd = true;
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(s, wordDict, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * At every index `i` in the string, we want to decide: > Can the suffix starting at index `i` be segmented into valid dictionary words? The recursive idea is: - Try every word in `wordDict` - If a word matches the string starting at position `i` - Recursively check whether the remaining substring (starting at `i + len(word)`) can also be broken successfully If any path reaches the end of the string, the answer is `true`. This…
     * 时间: O(t * m ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean wordBreak(String s, List<String> wordDict) {
                return dfs(s, wordDict, 0);
            }

            private boolean dfs(String s, List<String> wordDict, int i) {
                if (i == s.length()) {
                    return true;
                }

                for (String w : wordDict) {
                    if (i + w.length() <= s.length() &&
                        s.substring(i, i + w.length()).equals(w)) {
                        if (dfs(s, wordDict, i + w.length())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(139, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":139,\"name\":\"wordBreak\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leetcode\",[\"leet\",\"code\"]],\"expected\":true},{\"inputs\":[\"applepenapple\",[\"apple\",\"pen\"]],\"expected\":true},{\"inputs\":[\"catsandog\",[\"cats\",\"dog\",\"sand\",\"and\",\"cat\"]],\"expected\":false},{\"inputs\":[\"aaaaaaa\",[\"aaaa\",\"aaa\"]],\"expected\":true}]}";
}
