package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;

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
 * LeetCode 131 · 分割回文串 / Palindrome Partitioning · Medium
 * 配套笔记  ../LT_0131_回溯_分割回文串.md
 * 先判定回文，再枚举切分位置。
 * 手算样例 1（参数列表 → 参考结果）  ["aab"] → [["a","a","b"],["aa","b"]]
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #148
 * https://leetcode.cn/problems/palindrome-partitioning/
 * 预处理 + DFS(回溯)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0131.Palindrome%20Partitioning/README.md
 */
public class LT0131PalindromePartitioning {
    public List<List<String>> partition(String s) {
        return new Method1.Solution().partition(s);
    }

    /**
     * 解法 1 · 预处理 + DFS(回溯)
     * 要列出把 $s$ 切成回文子串的全部方案。 $n≤ 16$，分割方案至多 $2^{n-1}$ 种，回溯可以接受。每次切一刀再判断回文会重复扫描同一区间。 先用 DP 预处理 $f[i][j]$ 表示 $s[i..j]$ 是否回文，再从左到右枚举下一个切点：只有 $f[i][j]$ 为真才进入下一层。 我们可以使用动态规划，预处理出字符串中的任意子串是否为回文串，即 $f[i][j]$ 表示子串 $s[i..j]$ 是否为回文串。 接下来，我们设计一个函数 $dfs(i)$，表示从字符串的第 $i$ 个字符开始，分割成若干回文串，当前分割方案为 $t$。 如果 $i=|s|$，说明已经分割完成，我们将 $t$ 放入答案数组中，然后返回。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n^2)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0131.Palindrome%20Partitioning/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private String s;
            private boolean[][] f;
            private List<String> t = new ArrayList<>();
            private List<List<String>> ans = new ArrayList<>();

            public List<List<String>> partition(String s) {
                // 要列出把 s 切成回文子串的全部方案。 n\le 16，分割方案至多 2^{n-1} 种，回溯可以接受。每次切一刀再判断回文会重复扫描同一区间。 先用 DP 预处理 f[i][j] 表示 s[i..j] 是否回文，再从左到右枚举下一个切点：只有 f[i][j] 为真才进入下一层。
                n = s.length();
                f = new boolean[n][n];
                for (int i = 0; i < n; ++i) {
                    Arrays.fill(f[i], true);
                }
                for (int i = n - 1; i >= 0; --i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        f[i][j] = s.charAt(i) == s.charAt(j) && f[i + 1][j - 1];
                    }
                }
                this.s = s;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i == s.length()) {
                    // 2. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                for (int j = i; j < n; ++j) {
                    if (f[i][j]) {
                        t.add(s.substring(i, j + 1));
                        dfs(j + 1);
                        t.remove(t.size() - 1);
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 回溯 (动态规划)
     * 以 dfs(0, s, part, res) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * In plain backtracking, we repeatedly check whether substrings are palindromes, which costs extra time. To optimize this, we precompute all palindrome substrings once using Dynamic Programming (DP). Idea: - First, build a DP table `dp[i][j]` that tells whether `s[i..j]` is a palindrome. - Then use backtracking just like before, but instead of checking palindromes on the fly, we directly look up `dp[i][j]`. This makes backtra…
     * 时间: O(n * 2 ^ n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning.md
     */
    public static class Method2 {
        public static class Solution {
            boolean[][] dp;
            public List<List<String>> partition(String s) {
                int n = s.length();
                dp = new boolean[n][n];
                for (int l = 1; l <= n; l++) {
                    for (int i = 0; i <= n - l; i++) {
                        dp[i][i + l - 1] = (s.charAt(i) == s.charAt(i + l - 1) &&
                                            (i + 1 > (i + l - 2) ||
                                            dp[i + 1][i + l - 2]));
                    }
                }

                List<List<String>> res = new ArrayList<>();
                List<String> part = new ArrayList<>();
                dfs(0, s, part, res);
                return res;
            }

            private void dfs(int i, String s, List<String> part, List<List<String>> res) {
                if (i >= s.length()) {
                    res.add(new ArrayList<>(part));
                    return;
                }
                for (int j = i; j < s.length(); j++) {
                    if (dp[i][j]) {
                        // 样例 1 中，观察本行执行后 part 的变化（节选）  ["a"] → ["a","a"] → ["a","a","b"] → ["aa"]。
                        part.add(s.substring(i, j + 1));
                        dfs(j + 1, s, part, res);
                        part.remove(part.size() - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(s, dp, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This approach combines Dynamic Programming and pure recursion (return-based). - We first precompute all palindromic substrings using DP. - Then we use recursion where each recursive call: - returns all valid palindrome partitions starting from a given index. - Instead of maintaining a global result or path, each recursive call builds and returns its own list of partitions, which makes the logic clean and declarative. Think …
     * 时间: O(n * 2 ^ n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning.md
     */
    public static class Method3 {
        public static class Solution {

            public List<List<String>> partition(String s) {
                int n = s.length();
                boolean[][] dp = new boolean[n][n];
                for (int l = 1; l <= n; l++) {
                    for (int i = 0; i <= n - l; i++) {
                        dp[i][i + l - 1] = (s.charAt(i) == s.charAt(i + l - 1) &&
                                            (i + 1 > (i + l - 2) ||
                                            dp[i + 1][i + l - 2]));
                    }
                }

                return dfs(s, dp, 0);
            }

            private List<List<String>> dfs(String s, boolean[][] dp, int i) {
                if (i >= s.length()) {
                    return new ArrayList<List<String>>() {{ add(new ArrayList<>()); }};
                }

                List<List<String>> ret = new ArrayList<>();
                for (int j = i; j < s.length(); j++) {
                    if (dp[i][j]) {
                        List<List<String>> nxt = dfs(s, dp, j + 1);
                        for (List<String> part : nxt) {
                            List<String> cur = new ArrayList<>();
                            // 样例 1 中，观察本行执行后 cur 的变化（节选）  ["b"] → ["a"] → ["a"] → ["b"]。
                            cur.add(s.substring(i, j + 1));
                            cur.addAll(part);
                            ret.add(cur);
                        }
                    }
                }
                return ret;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(131, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":131,\"name\":\"partition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aab\"],\"expected\":[[\"a\",\"a\",\"b\"],[\"aa\",\"b\"]]},{\"inputs\":[\"a\"],\"expected\":[[\"a\"]]}]}";
}
