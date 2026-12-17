package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1415 · 长度为 n 的开心字符串中字典序第 k 小的字符串 / The k-th Lexicographical String of All Happy Strings of Length n · Medium
 * 配套笔记  ../LT_1415_回溯_长度为_n_的开心字符串中字典序第_k_小的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [1,3] → "c"
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #731
 * https://leetcode.cn/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/
 * DFS、数学、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1415.The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1415.%20The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n
 */
public class LT1415TheKThLexicographicalStringOfAllHappyStringsOfLengthN {
    public String getHappyString(int n, int k) {
        return new Method1.Solution().getHappyString(n, k);
    }

    public String getHappyStringV2(int n, int k) {
        return new Method2.Solution().getHappyString(n, k);
    }

    public String getHappyStringV3(int n, int k) {
        return new Method3.Solution().getHappyString(n, k);
    }

    /**
     * 解法 1 · DFS
     * $n≤ 10$，每位至多 $2$ 种合法后继（首位 $3$ 种），开心串总数不超过 $3· 2^{9}=1536$，按字典序 DFS 生成后取第 $k$ 个即可。 当前串长为 $n$ 时收入答案；已凑满 $k$ 个则剪枝。相邻字符必须不同，字符集仅为 $a,b,c$。 我们用一个字符串 $s$ 来记录当前的字符串，初始时为空字符串。然后，我们设计一个函数 $dfs$，用来生成所有长度为 $n$ 的开心字符串。 函数 $dfs$ 的具体实现如下： 1. 如果当前字符串的长度等于 $n$，则将当前字符串加入答案数组 $ans$ 中，然后返回； 2. 如果答案数组的长度大于等于 $k$，则直接返回； 3. 否则，我们遍历字符集 $\{a, b, c\}$，对于每个字符 $c$，如果当前字符串为空，或者当前字符串的最后一个字符不等于 $c$，则将字符 $c$ 加入当前字符串，然后递归调用 $dfs$，递归结束后，将当前字符串的最后一个字符删除。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1415.The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<String> ans = new ArrayList<>();
            private StringBuilder s = new StringBuilder();
            private int n, k;

            public String getHappyString(int n, int k) {
                // n\le 10，每位至多 2 种合法后继（首位 3 种），开心串总数不超过 3\cdot 2^{9}=1536，按字典序 DFS 生成后取第 k 个即可。 当前串长为 n 时收入答案；已凑满 k 个则剪枝。相邻字符必须不同，字符集仅为 a,b,c。
                this.n = n;
                this.k = k;
                dfs();
                return ans.size() < k ? "" : ans.get(k - 1);
            }

            private void dfs() {
                if (s.length() == n) {
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["a"] → ["a","b"] → ["a","b","c"]。
                    ans.add(s.toString());
                    return;
                }
                // 2. 边界自测  令 ans.size() 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (ans.size() >= k) {
                    return;
                }
                for (char c : "abc".toCharArray()) {
                    if (s.isEmpty() || s.charAt(s.length() - 1) != c) {
                        s.append(c);
                        dfs();
                        s.deleteCharAt(s.length() - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 方法一生成了至多全部开心串。固定前缀后，剩余 $n-i-1$ 位各有 $2$ 种选择，分支大小为 $2^{n-i-1}$，可直接按 $k$ 跳过整段，不必枚举。 先判断 $k$ 是否超过总数 $3· 2^{n-1}$。随后从左到右枚举与上一位不同的字母，用剩余计数决定写入还是把 $k$ 减去该分支。 我们可以直接计算出第 $k$ 个开心字符串是什么，而不需要生成所有的开心字符串。 从长度为 $n$ 的开心字符串的第一个字符串开始，我们可以计算出每个字符的位置应该是什么。 对于长度为 $n$ 的开心字符串，第一个字符有 $3$ 种选择，第二个字符有 $2$ 种选择（不能和第一个字符相同），第三个字符也有 $2$ 种选择（不能和第二个字符相同），以此类推，直到第 $n$ 个字符也有 $2$ 种选择（不能和第 $n-1$ 个字符相同）。因此，长度为 $n$ 的开心字符串的总数为 $3 × 2^{n-1}$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1415.The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String getHappyString(int n, int k) {
                // 方法一生成了至多全部开心串。固定前缀后，剩余 n-i-1 位各有 2 种选择，分支大小为 2^{n-i-1}，可直接按 k 跳过整段，不必枚举。 先判断 k 是否超过总数 3\cdot 2^{n-1}。随后从左到右枚举与上一位不同的字母，用剩余计数决定写入还是把 k 减去该分支。
                if (k > 3 * (1 << (n - 1))) {
                    return "";
                }
                String cs = "abc";
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    int remain = 1 << (n - i - 1);
                    for (char c : cs.toCharArray()) {
                        if (ans.length() > 0 && ans.charAt(ans.length() - 1) == c) {
                            continue;
                        }
                        // 边界自测  令 k 恰好等于 remain，仍会进入这一分支。若改变比较符号，最小反例是什么？
                        if (k <= remain) {
                            ans.append(c);
                            break;
                        }
                        k -= remain;
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 3 · BFS
     * 时间 O(3^n)，空间 O(3^n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1415.%20The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n
     */
    public static class Method3 {
        public static class Solution {
          public String getHappyString(int n, int k) {
            Map<Character, String> nextLetters = Map.of('a', "bc", 'b', "ac", 'c', "ab");
            Queue<String> q = new ArrayDeque<>(List.of("a", "b", "c"));

            while (q.peek().length() != n) {
              final String u = q.poll();
              for (final char nextLetter : nextLetters.get(u.charAt(u.length() - 1)).toCharArray())
                q.offer(u + nextLetter);
            }

            // 边界自测  令 q.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (q.size() < k)
              return "";

            for (int i = 0; i < k - 1; ++i)
              q.poll();
            return q.poll();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1415, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1415,\"name\":\"getHappyString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,3],\"expected\":\"c\"},{\"inputs\":[1,4],\"expected\":\"\"},{\"inputs\":[3,9],\"expected\":\"cab\"}]}";
}
