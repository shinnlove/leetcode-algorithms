package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 3474 · 字典序最小的生成字符串 / Lexicographically Smallest Generated String · Hard
 * 配套笔记  ../LT_3474_贪心_字典序最小的生成字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["TFTF","ab"] → "ababa"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1666
 * https://leetcode.cn/problems/lexicographically-smallest-generated-string/
 * 贪心、暴力修改
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3474.Lexicographically%20Smallest%20Generated%20String/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/439/d/README.md
 */
public class LT3474LexicographicallySmallestGeneratedString {
    public String generateString(String s, String t) {
        return new Method1.Solution().generateString(s, t);
    }

    public String generateStringV2(String S, String t) {
        return new Method2.Solution().generateString(S, t);
    }

    /**
     * 解法 1 · 贪心
     * $s[i]=T$ 强制 $ans[i..i+m)$ 等于 $t$； $F$ 则禁止相等。答案长 $n+m-1$，希望字典序最小，故先全部填 $a$。 T 约束可能互相冲突，必须先落盘并标记 $fixed$。F 约束若此时仍等于 $t$，只能改一个未固定位置。 从右往左把未固定格改成 $b$，尽量不动更靠左的 $a$。找不到可改位置则无解。
     * 时间复杂度 O(nm)，空间复杂度 O(n + m)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3474.Lexicographically%20Smallest%20Generated%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String generateString(String s, String t) {
                int n = s.length(), m = t.length();
                char[] ans = new char[n + m - 1];
                boolean[] fixed = new boolean[n + m - 1];

                Arrays.fill(ans, 'a');

                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) != 'T') {
                        continue;
                    }
                    for (int j = 0; j < m; j++) {
                        int k = i + j;
                        if (fixed[k] && ans[k] != t.charAt(j)) {
                            return "";
                        }
                        ans[k] = t.charAt(j);
                        fixed[k] = true;
                    }
                }

                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) != 'F') {
                        continue;
                    }

                    boolean same = true;
                    for (int j = 0; j < m; j++) {
                        if (ans[i + j] != t.charAt(j)) {
                            same = false;
                            break;
                        }
                    }
                    if (!same) {
                        continue;
                    }

                    boolean ok = false;
                    for (int j = i + m - 1; j >= i; j--) {
                        if (!fixed[j]) {
                            ans[j] = 'b';
                            ok = true;
                            break;
                        }
                    }
                    if (!ok) {
                        return "";
                    }
                }

                return new String(ans);
            }
        }
    }

    /**
     * 解法 2 · 暴力修改
     * 首先说做法。下文把 $str_1$ 简记为 $s$，把 $str_2$ 简记为 $t$。 先模拟：处理 $s$ 中的 $T$，把字符串 $t$ 填入答案的对应位置，如果发现矛盾，就返回空串。没填的位置（待定位置）初始化为 $a$。 再贪心：从左到右检查 $F$ 对应的答案子串，如果发现子串和 $t$ 相同，那么把子串的最后一个待定位置改成 $b$。 本题的贪心策略是简单的，难点在正确性上。 按照上述贪心策略，是否存在一种情况，当我们把待定位置改成 $b$ 后，前面的某个 $F$ 对应子串反而变成和 $t$ 相同了？ 如下图，这只会发生在 $t = A + a + B + b + C$ 的情况。下图的 $?$ 原来是 $a$，为了让从 $i$ 开始的子串不等于 $t$，我们把 $a$ 改成 $b$，但这可能会导致之前的某个子串变成 $t$。
     * 时间复杂度：O(nm)，其中 n 是 s 的长度，m 是 t 的长度。 空间复杂度：O(n+m)。如果不考虑切片和返回值的话是 O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/439/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String generateString(String S, String t) {
                char[] s = S.toCharArray();
                int n = s.length;
                int m = t.length();
                char[] ans = new char[n + m - 1];
                Arrays.fill(ans, '?'); // '?' 表示待定位置

                // 处理 T
                for (int i = 0; i < n; i++) {
                    if (s[i] != 'T') {
                        continue;
                    }
                    // 子串必须等于 t
                    for (int j = 0; j < m; j++) {
                        char v = ans[i + j];
                        if (v != '?' && v != t.charAt(j)) {
                            return "";
                        }
                        ans[i + j] = t.charAt(j);
                    }
                }

                char[] oldAns = ans.clone();
                for (int i = 0; i < ans.length; i++) {
                    if (ans[i] == '?') {
                        ans[i] = 'a'; // 待定位置的初始值为 'a'
                    }
                }

                // 处理 F
                next:
                for (int i = 0; i < n; i++) {
                    if (s[i] != 'F') {
                        continue;
                    }
                    // 子串必须不等于 t
                    if (!new String(ans, i, m).equals(t)) {
                        continue;
                    }
                    // 找最后一个待定位置
                    for (int j = i + m - 1; j >= i; j--) {
                        if (oldAns[j] == '?') { // 之前填 'a'，现在改成 'b'
                            ans[j] = 'b';
                            continue next;
                        }
                    }
                    return "";
                }

                return new String(ans);
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(nm)，空间 O(n + m)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3474.%20Lexicographically%20Smallest%20Generated%20String
     */
    public static class Method3 {
        public static class Solution {
          public String generateString(String str1, String str2) {
            final int n = str1.length();
            final int m = str2.length();
            final int sz = n + m - 1;
            char[] ans = new char[sz];
            boolean[] modifiable = new boolean[sz];
            Arrays.fill(modifiable, true);

            // 1. Handle all 'T' positions first.
            for (int i = 0; i < n; ++i)
              if (str1.charAt(i) == 'T')
                for (int j = 0; j < m; ++j) {
                  final int pos = i + j;
                  if (ans[pos] != 0 && ans[pos] != str2.charAt(j))
                    return "";
                  ans[pos] = str2.charAt(j);
                  modifiable[pos] = false;
                }

            // 2. Fill all remaining positions with 'a'.
            for (int i = 0; i < sz; ++i)
              if (ans[i] == 0)
                ans[i] = 'a';

            // 3. Handle all 'F' positions.
            for (int i = 0; i < n; ++i)
              if (str1.charAt(i) == 'F' && match(ans, i, str2)) {
                final int modifiablePos = lastModifiablePosition(i, m, modifiable);
                if (modifiablePos == -1)
                  return "";
                ans[modifiablePos] = 'b';
                modifiable[modifiablePos] = false;
              }

            return new String(ans);
          }

          // Returns true if the substring of ans starting at `i` matches `s`.
          private boolean match(char[] ans, int i, String s) {
            for (int j = 0; j < s.length(); ++j)
              if (ans[i + j] != s.charAt(j))
                return false;
            return true;
          }

          // Finds the last modifiable position in the substring ans starting at `i`.
          private int lastModifiablePosition(int i, int m, boolean[] modifiable) {
            int modifiablePos = -1;
            for (int j = 0; j < m; ++j) {
              final int pos = i + j;
              if (modifiable[pos])
                modifiablePos = pos;
            }
            return modifiablePos;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3474, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3474,\"name\":\"generateString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"TFTF\",\"ab\"],\"expected\":\"ababa\"},{\"inputs\":[\"TFTF\",\"abc\"],\"expected\":\"\"},{\"inputs\":[\"F\",\"d\"],\"expected\":\"a\"}]}";
}
