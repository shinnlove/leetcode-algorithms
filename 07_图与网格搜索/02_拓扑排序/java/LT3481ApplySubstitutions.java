package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 3481 · 应用替换 / Apply Substitutions · Medium
 * 配套笔记  ../LT_3481_图与网格搜索_应用替换.md
 * 手算样例 1（参数列表 → 参考结果）  [[["A","abc"],["B","def"]],"%A%_%B%"] → "abc_def"
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1309
 * https://leetcode.cn/problems/apply-substitutions/
 * 哈希表 + 递归、逐项迭代、memoization
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3481.Apply%20Substitutions/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3481.%20Apply%20Substitutions
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/apply-substitutions.cpp
 */
public class LT3481ApplySubstitutions {
    public String applySubstitutions(List<List<String>> replacements, String text) {
        return new Method1.Solution().applySubstitutions(replacements, text);
    }

    public String applySubstitutionsV2(List<List<String>> replacements, String text) {
        return new Method2.Solution().applySubstitutions(replacements, text);
    }

    public String applySubstitutionsV3(List<List<String>> replacements, String text) {
        return new Method3.Solution().applySubstitutions(replacements, text);
    }

    /**
     * 解法 1 · 哈希表 + 递归
     * 以 dfs(text) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 占位符 $\%key\%$ 要换成映射值，而值里还可以再套占位符。替换键无环且至多 $10$ 个，递归展开即可。 若只做一层替换，嵌套占位符会留下百分号。先建哈希表，再对当前串找一对 $\%$。 $dfs$ 取出中间的键，先完全展开 $d[key]$，再拼回左右两侧并继续处理右段。题面保证每个占位符都有定义。
     * 时间复杂度 O(m + n × L)，空间复杂度 O(m + n × L)。其中 m 为替换映射的长度，而 n 和 L 分别为文本字符串的长度和占位符的平均长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3481.Apply%20Substitutions/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final Map<String, String> d = new HashMap<>();

            public String applySubstitutions(List<List<String>> replacements, String text) {
                for (List<String> e : replacements) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  {"A":"abc"} → {"A":"abc","B":"def"}。
                    d.put(e.get(0), e.get(1));
                }
                return dfs(text);
            }

            private String dfs(String s) {
                int i = s.indexOf("%");
                if (i == -1) {
                    return s;
                }
                int j = s.indexOf("%", i + 1);
                if (j == -1) {
                    return s;
                }
                String key = s.substring(i + 1, j);
                String replacement = dfs(d.getOrDefault(key, ""));
                return s.substring(0, i) + replacement + dfs(s.substring(j + 1));
            }
        }
    }

    /**
     * 解法 2 · 哈希计数与位运算
     * 时间 O(／text／^2)，空间 O(／replacements／ + ／text／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3481.%20Apply%20Substitutions
     */
    public static class Method2 {
        public static class Solution {
          public String applySubstitutions(List<List<String>> replacements, String text) {
            Map<String, String> replaceMap = new HashMap<>();

            for (List<String> replacement : replacements) {
              final String key = replacement.get(0);
              final String value = replacement.get(1);
              // 1. 样例 1 中，观察本行执行后 replaceMap 的变化（节选）  {"A":"abc"} → {"A":"abc","B":"def"}。
              replaceMap.put(key, value);
            }

            return evaluate(text, replaceMap);
          }

          // Evaluates the `text` and replaces the placeholders with the values
          // from the `replaceMap` recursively.
          private String evaluate(final String text, Map<String, String> replaceMap) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            // 2. 边界自测  令 i 恰好等于 text.length()，不会进入循环体。若改变比较符号，最小反例是什么？
            while (i < text.length())
              if (text.charAt(i) == '%') {
                final int j = i + 1 + text.substring(i + 1).indexOf('%');
                final String key = text.substring(i + 1, j);
                final String value = replaceMap.get(key);
                sb.append(evaluate(value, replaceMap));
                i = j + 1;
              } else {
                sb.append(text.charAt(i++));
              }
            return sb.toString();
          }
        }
    }

    /**
     * 解法 3 · memoization
     * 以 dfs(text, memo, rawMap) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 O(r * 2^r)，空间 O(r * 2^r)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3481.java
     */
    public static class Method3 {
        public static class Solution {
        public String applySubstitutions(List<List<String>> replacements, String text) {
            Map<String, String> rawMap = new HashMap<>();
            for (List<String> replacement : replacements) {
                // 样例 1 中，观察本行执行后 rawMap 的变化（节选）  {"A":"abc"} → {"A":"abc","B":"def"}。
                rawMap.put(replacement.get(0), replacement.get(1));
            }
            Map<String, String> memo = new HashMap<>();
            return dfs(text, memo, rawMap);
        }

        private String dfs(String text, Map<String, String> memo, Map<String, String> rawMap) {
            //base case: we found it already, directly return
            if (memo.containsKey(text)) {
                return memo.get(text);
            }
            int i = text.indexOf('%');
            if (i == -1) {
                return text; // no more placeholders
            }
            int j = text.indexOf('%', i + 1); // find the closing % sign
            String key = text.substring(i + 1, j); // extract the key sign between the two % signs
            String rawValue = rawMap.getOrDefault(key, "");
            String resolvedReplacement = dfs(rawValue, memo, rawMap); // we use DFS to recursively resolve it
            String replacement = text.substring(0, i) + //this is the 1st part of the string which is already fully resolved
                    resolvedReplacement + //this is the middle part of the string that we just resolved in this recursion
                    dfs(text.substring(j + 1), memo, rawMap); //we'll use this dfs method to continue to resolve the 3rd part/remaining part of this tring
            memo.put(text, replacement);
            return replacement;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3481, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3481,\"name\":\"applySubstitutions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"A\",\"abc\"],[\"B\",\"def\"]],\"%A%_%B%\"],\"expected\":\"abc_def\"},{\"inputs\":[[[\"A\",\"bce\"],[\"B\",\"ace\"],[\"C\",\"abc%B%\"]],\"%A%_%B%_%C%\"],\"expected\":\"bce_ace_abcace\"}]}";
}
