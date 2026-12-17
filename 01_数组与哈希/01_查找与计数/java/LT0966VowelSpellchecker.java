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
 * LeetCode 966 · 元音拼写检查器 / Vowel Spellchecker · Medium
 * 配套笔记  ../LT_0966_数组与哈希_元音拼写检查器.md
 * 手算样例 2（参数列表 → 参考结果）  [["yellow"],["YellOw"]] → ["yellow"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #924
 * https://leetcode.cn/problems/vowel-spellchecker/
 * 哈希表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0966.Vowel%20Spellchecker/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/966.%20Vowel%20Spellchecker
 */
public class LT0966VowelSpellchecker {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        return new Method1.Solution().spellchecker(wordlist, queries);
    }

    public String[] spellcheckerV2(String[] wordlist, String[] queries) {
        return new Method2.Solution().spellchecker(wordlist, queries);
    }

    /**
     * 解法 1 · 哈希表
     * 先从 ans[i] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 查询按“完全匹配、忽略大小写、元音视为相同”三级规则映射到词表，同级取词表中最先出现者。预处理三张表：原词集合、小写首次出现、元音替换为 `*` 后的首次出现。查询依次查三张表。 我们遍历 $wordlist$，将单词按照大小写不敏感、元音不敏感的规则分别存入哈希表 $low$ 和 $pat$ 中，其中 $low$ 的键为单词的小写形式， $pat$ 的键为将单词的元音字母替换为 `*` 后的字符串，值为单词本身。用哈希表 $s$ 存储 $wordlist$ 中的单词。 遍历 $queries$，对于每个单词 $q$，如果 $q$ 在 $s$ 中，说明 $q$ 在 $wordlist$ 中，直接将 $q$ 加入答案数组 $ans$ 中。 否则，如果 $q$ 的小写形式在 $low$ 中，说明 $q$ 在 $wordlist$ 中，且大小写不敏感，将 $low[q.lower()]$ 加入答案数组 $ans$ 中。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别为 wordlist 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0966.Vowel%20Spellchecker/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] spellchecker(String[] wordlist, String[] queries) {
                // 查询按“完全匹配、忽略大小写、元音视为相同”三级规则映射到词表，同级取词表中最先出现者。预处理三张表：原词集合、小写首次出现、元音替换为 * 后的首次出现。查询依次查三张表。
                Set<String> s = new HashSet<>();
                Map<String, String> low = new HashMap<>();
                Map<String, String> pat = new HashMap<>();
                for (String w : wordlist) {
                    s.add(w);
                    String t = w.toLowerCase();
                    low.putIfAbsent(t, w);
                    pat.putIfAbsent(f(t), w);
                }
                int m = queries.length;
                String[] ans = new String[m];
                for (int i = 0; i < m; ++i) {
                    // 样例 1 中，观察本行执行后 q 的变化（节选）  "kite" → "Kite" → "KiTe" → "Hare"。
                    String q = queries[i];
                    if (s.contains(q)) {
                        ans[i] = q;
                        continue;
                    }
                    q = q.toLowerCase();
                    if (low.containsKey(q)) {
                        ans[i] = low.get(q);
                        continue;
                    }
                    q = f(q);
                    if (pat.containsKey(q)) {
                        ans[i] = pat.get(q);
                        continue;
                    }
                    ans[i] = "";
                }
                return ans;
            }

            private String f(String w) {
                char[] cs = w.toCharArray();
                for (int i = 0; i < cs.length; ++i) {
                    char c = cs[i];
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                        cs[i] = '*';
                    }
                }
                return String.valueOf(cs);
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 预处理精确、小写、元音折叠三种键。令 L 为全部输入单词与查询字符数，哈希版期望 O(L) 时间，字典占词表字符总长的线性空间。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/966.%20Vowel%20Spellchecker
     */
    public static class Method2 {
        public static class Solution {
          public String[] spellchecker(String[] wordlist, String[] queries) {
            List<String> ans = new ArrayList<>();
            Map<String, String> dict = new HashMap<>();

            for (final String word : wordlist) {
              dict.putIfAbsent(word, word);
              dict.putIfAbsent(lowerKey(word), word);
              dict.putIfAbsent(vowelKey(word), word);
            }

            for (final String query : queries)
              if (dict.containsKey(query))
                ans.add(dict.get(query));
              else if (dict.containsKey(lowerKey(query)))
                ans.add(dict.get(lowerKey(query)));
              else if (dict.containsKey(vowelKey(query)))
                ans.add(dict.get(vowelKey(query)));
              else
                ans.add("");

            return ans.toArray(new String[0]);
          }

          private String lowerKey(final String word) {
            return "$" + word.toLowerCase();
          }

          private String vowelKey(final String word) {
            StringBuilder sb = new StringBuilder();
            for (final char c : word.toCharArray())
              sb.append(isVowel(c) ? '*' : Character.toLowerCase(c));
            return sb.toString();
          }

          private boolean isVowel(char c) {
            return "aeiouAEIOU".indexOf(c) != -1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(966, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":966,\"name\":\"spellchecker\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"KiTe\",\"kite\",\"hare\",\"Hare\"],[\"kite\",\"Kite\",\"KiTe\",\"Hare\",\"HARE\",\"Hear\",\"hear\",\"keti\",\"keet\",\"keto\"]],\"expected\":[\"kite\",\"KiTe\",\"KiTe\",\"Hare\",\"hare\",\"\",\"\",\"KiTe\",\"\",\"KiTe\"]},{\"inputs\":[[\"yellow\"],[\"YellOw\"]],\"expected\":[\"yellow\"]}]}";
}
