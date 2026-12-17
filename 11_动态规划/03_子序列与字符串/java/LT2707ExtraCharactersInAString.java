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
 * LeetCode 2707 · 字符串中的额外字符 / Extra Characters in a String · Medium
 * 配套笔记  ../LT_2707_动态规划_字符串中的额外字符.md
 * 手算样例 1（参数列表 → 参考结果）  ["leetscode",["leet","code","leetcode"]] → 1
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1413
 * https://leetcode.cn/problems/extra-characters-in-a-string/
 * 哈希表 + 动态规划、字典树 + 动态规划、递归 (May Exceed Time Limit)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2707.Extra%20Characters%20in%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/extra-characters-in-a-string.md
 */
public class LT2707ExtraCharactersInAString {
    public int minExtraChar(String s, String[] dictionary) {
        return new Method1.Solution().minExtraChar(s, dictionary);
    }

    public int minExtraCharV2(String s, String[] dictionary) {
        return new Method2.Solution().minExtraChar(s, dictionary);
    }

    public int minExtraCharV3(String s, String[] dictionary) {
        return new Method3.Solution().minExtraChar(s, dictionary);
    }

    /**
     * 解法 1 · 哈希表 + 动态规划
     * 划分 $s$ 使被字典覆盖的段尽可能多，剩下的字符尽量少。枚举所有划分在 $n≤ 50$ 下虽不至于过大，但重复前缀会被反复计算。 前 $i$ 个字符的最少额外数只依赖更短前缀：要么把 $s[i-1]$ 当作额外字符，要么存在 $j$ 使 $s[j..i)$ 落在字典中并接到 $f[j]$。哈希集合给出 $O(1)$ 的单词判定，按 $i$ 递增递推即可。
     * 时间复杂度 O(n^3 + L)，空间复杂度 O(n + L)。其中 n 是字符串 s 的长度，而 L 是字典中所有单词的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2707.Extra%20Characters%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minExtraChar(String s, String[] dictionary) {
                Set<String> ss = new HashSet<>();
                for (String w : dictionary) {
                    // 1. 样例 1 中，观察本行执行后 ss 的变化（节选）  ["leet"] → ["code","leet"] → ["code","leet","leetcode"]。
                    ss.add(w);
                }
                int n = s.length();
                int[] f = new int[n + 1];
                f[0] = 0;
                for (int i = 1; i <= n; ++i) {
                    f[i] = f[i - 1] + 1;
                    for (int j = 0; j < i; ++j) {
                        if (ss.contains(s.substring(j, i))) {
                            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.min(f[i], f[j]);
                        }
                    }
                }
                // 3. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 2 · 字典树 + 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一对每个 $i$ 枚举全部 $j$ 并切片查表，字符串构造把时间推到立方。将单词逆序插入字典树后，可从 $i-1$ 向左沿树走，一旦失配即停止，去掉切片并把判定摊到边上。
     * 时间复杂度 O(n^2 + L)，空间复杂度 O(n + L／\Sigma／)。其中 n 是字符串 s 的长度，而 L 是字典中所有单词的长度之和，另外 ／\Sigma／ 是字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2707.Extra%20Characters%20in%20a%20String/README.md
     */
    public static class Method2 {
        public static class Node {
            Node[] children = new Node[26];
            boolean isEnd;
        }

        public static class Solution {
            public int minExtraChar(String s, String[] dictionary) {
                Node root = new Node();
                for (String w : dictionary) {
                    Node node = root;
                    for (int k = w.length() - 1; k >= 0; --k) {
                        int i = w.charAt(k) - 'a';
                        if (node.children[i] == null) {
                            node.children[i] = new Node();
                        }
                        node = node.children[i];
                    }
                    node.isEnd = true;
                }
                int n = s.length();
                int[] f = new int[n + 1];
                for (int i = 1; i <= n; ++i) {
                    f[i] = f[i - 1] + 1;
                    Node node = root;
                    for (int j = i - 1; j >= 0; --j) {
                        node = node.children[s.charAt(j) - 'a'];
                        if (node == null) {
                            break;
                        }
                        if (node.isEnd && f[j] < f[i]) {
                            f[i] = f[j];
                        }
                    }
                }
                // 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 3 · 递归 (May Exceed Time Limit)
     * At each position in the string, we have two choices: either skip the current character (counting it as extra), or try to match a dictionary word starting at this position. If a word matches, we can jump past it without counting those characters as extra. This recursive approach explores all possibilities. For each index, we take the minimum of skipping one character versus matching any dictionary word that starts at that in…
     * 时间: O(n * 2 ^ n + m * k) 空间: O(n + m * k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/extra-characters-in-a-string.md
     */
    public static class Method3 {
        public static class Solution {
            public int minExtraChar(String s, String[] dictionary) {
                Set<String> words = new HashSet<>();
                for (String word : dictionary) {
                    // 1. 样例 1 中，观察本行执行后 words 的变化（节选）  ["leet"] → ["code","leet"] → ["code","leet","leetcode"]。
                    words.add(word);
                }
                return dfs(0, s, words);
            }

            private int dfs(int i, String s, Set<String> words) {
                if (i == s.length()) {
                    return 0;
                }

                int res = 1 + dfs(i + 1, s, words);
                for (int j = i; j < s.length(); j++) {
                    if (words.contains(s.substring(i, j + 1))) {
                        // 2. res 是滚动维护的历史最小值。新候选 dfs(j + 1, s, words) 不能改进时保留原值。
                        res = Math.min(res, dfs(j + 1, s, words));
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2707, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2707,\"name\":\"minExtraChar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leetscode\",[\"leet\",\"code\",\"leetcode\"]],\"expected\":1},{\"inputs\":[\"sayhelloworld\",[\"hello\",\"world\"]],\"expected\":3}]}";
}
