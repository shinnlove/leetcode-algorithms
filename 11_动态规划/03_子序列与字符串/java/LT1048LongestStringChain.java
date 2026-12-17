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
 * LeetCode 1048 · 最长字符串链 / Longest String Chain · Medium
 * 配套笔记  ../LT_1048_动态规划_最长字符串链.md
 * 手算样例 1（参数列表 → 参考结果）  [["a","b","ba","bca","bda","bdca"]] → 4
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #568
 * https://leetcode.cn/problems/longest-string-chain/
 * 动态规划、动态规划 + 哈希表、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1048.Longest%20String%20Chain/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-string-chain.md
 */
public class LT1048LongestStringChain {
    public int longestStrChain(String[] words) {
        return new Method1.Solution().longestStrChain(words);
    }

    public int longestStrChainV2(String[] words) {
        return new Method2.Solution().longestStrChain(words);
    }

    public int longestStrChainV3(String[] words) {
        return new Method3.Solution().longestStrChain(words);
    }

    /**
     * 解法 1 · 动态规划
     * 词链要求每次只多一个字符， $n≤ 1000$、串长 $≤ 16$，可按长度排序后做序列 DP。以 $i$ 结尾的最长链，来自某个长度恰少 $1$ 且为前身的 $j$。 双指针判断 $a$ 能否通过插入一个字符得到 $b$。对每个 $i$ 枚举更短的 $j$，满足前身则用 $f[j]+1$ 更新 $f[i]$。 答案为 $f$ 的最大值。 我们先将 $words$ 按照字符串长度从小到大排序。定义 $f[i]$ 表示以 $words[i]$ 结尾的最长词链长度，初始时 $f[i] = 1$。 对于每个 $i$，我们枚举 $j \in [0, i)$。如果 $words[j]$ 是 $words[i]$ 的前身，则更新 $f[i] = max(f[i], f[j] + 1)$。判断前身时，两个字符串的长度需相差 $1$，且较短串可由较长串删除恰好一个字符得到。 答案为 $max(f)$。
     * 时间复杂度 O(n^2L)，空间复杂度 O(n)。其中 n 是数组长度，而 L 是字符串的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1048.Longest%20String%20Chain/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestStrChain(String[] words) {
                // 词链要求每次只多一个字符， n\le 1000、串长 \le 16，可按长度排序后做序列 DP。以 i 结尾的最长链，来自某个长度恰少 1 且为前身的 j。 双指针判断 a 能否通过插入一个字符得到 b。对每个 i 枚举更短的 j，满足前身则用 f[j]+1 更新 f[i]。 答案为 f 的最大值。
                Arrays.sort(words, (a, b) -> a.length() - b.length());
                int n = words.length;
                int[] f = new int[n];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    f[i] = 1;
                    for (int j = 0; j < i; ++j) {
                        if (check(words[j], words[i])) {
                            // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.max(f[i], f[j] + 1);
                        }
                    }
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f[i]);
                }
                return ans;
            }

            private boolean check(String a, String b) {
                if (a.length() + 1 != b.length()) {
                    return false;
                }
                int i = 0;
                for (int j = 0; j < b.length(); ++j) {
                    if (i < a.length() && a.charAt(i) == b.charAt(j)) {
                        ++i;
                    }
                }
                return i == a.length();
            }
        }
    }

    /**
     * 解法 2 · 动态规划 + 哈希表
     * 方法一对每个 $i$ 扫描全部更短单词，即使长度差不是 $1$。前身由删去 $w$ 的一个字符唯一确定，至多 $L$ 个候选，可用哈希表按单词取值。 仍按长度排序，对当前 $w$ 枚举删除一位得到的 $p$，用 $f[p]+1$ 更新 $f[w]$。时间降为 $O(n × L^2)$。 我们同样先将 $words$ 按长度排序。用哈希表 $f$ 记录每个单词对应的最长词链长度。 对于当前单词 $w$，枚举删除其中一个字符得到的前身 $p$。若 $p$ 已在哈希表中，则可以用 $f[p] + 1$ 更新 $f[w]$。 答案为所有 $f[w]$ 的最大值。
     * 时间复杂度 O(n × L^2)，空间复杂度 O(n × L)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1048.Longest%20String%20Chain/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestStrChain(String[] words) {
                // 方法一对每个 i 扫描全部更短单词，即使长度差不是 1。前身由删去 w 的一个字符唯一确定，至多 L 个候选，可用哈希表按单词取值。 仍按长度排序，对当前 w 枚举删除一位得到的 p，用 f[p]+1 更新 f[w]。时间降为 O(n \times L^2)。
                Arrays.sort(words, (a, b) -> a.length() - b.length());
                Map<String, Integer> f = new HashMap<>();
                int ans = 0;
                for (String w : words) {
                    int x = 1;
                    for (int i = 0; i < w.length(); ++i) {
                        String pred = w.substring(0, i) + w.substring(i + 1);
                        // 1. 查 f 时，键 pred 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        x = Math.max(x, f.getOrDefault(pred, 0) + 1);
                    }
                    f.put(w, x);
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, x);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * A word chain is built by repeatedly adding one character to form the next word. If we think backwards, each word can potentially extend to multiple shorter words by removing one character at a time. We can model this as a graph where each word points to its predecessors (words formed by deleting one character). For each word, we try removing each character one at a time and check if that predecessor exists in our word list.…
     * 时间: O(n * m ^ 2) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-string-chain.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestStrChain(String[] words) {
                Arrays.sort(words, (a, b) -> Integer.compare(b.length(), a.length()));
                Map<String, Integer> wordIndex = new HashMap<>();
                for (int i = 0; i < words.length; i++) {
                    wordIndex.put(words[i], i);
                }

                int[] dp = new int[words.length];
                Arrays.fill(dp, -1);

                int maxChain = 1;
                for (int i = 0; i < words.length; i++) {
                    // 1. maxChain 是滚动维护的历史最大值。新候选 dfs(i, words, wordIndex, dp) 不能改进时保留原值。
                    maxChain = Math.max(maxChain, dfs(i, words, wordIndex, dp));
                }
                return maxChain;
            }

            private int dfs(int i, String[] words, Map<String, Integer> wordIndex, int[] dp) {
                if (dp[i] != -1) {
                    // 2. 需要交出的状态是 dp[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i];
                }

                int res = 1;
                // 3. 样例 1 中，观察本行执行后 w 的变化（节选）  "bdca" → "bca" → "ba" → "a"。
                String w = words[i];
                for (int j = 0; j < w.length(); j++) {
                    String pred = w.substring(0, j) + w.substring(j + 1);
                    if (wordIndex.containsKey(pred)) {
                        // 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, 1 + dfs(wordIndex.get(pred), words, wordIndex, dp));
                    }
                }
                dp[i] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1048, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1048,\"name\":\"longestStrChain\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"a\",\"b\",\"ba\",\"bca\",\"bda\",\"bdca\"]],\"expected\":4},{\"inputs\":[[\"xbc\",\"pcxbcf\",\"xb\",\"cxbc\",\"pcxbc\"]],\"expected\":5},{\"inputs\":[[\"abcd\",\"dbqca\"]],\"expected\":1}]}";
}
