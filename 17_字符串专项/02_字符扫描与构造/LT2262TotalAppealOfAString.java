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
 * LeetCode 2262 · 字符串的总引力 / Total Appeal of A String · Hard
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1324
 * https://leetcode.cn/problems/total-appeal-of-a-string/
 * 枚举、组合计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2262.Total%20Appeal%20of%20A%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2262.%20Total%20Appeal%20of%20A%20String
 */
public class LT2262TotalAppealOfAString {
    public long appealSum(String s) {
        return new Method1.Solution().appealSum(s);
    }

    public long appealSumV2(String s) {
        return new Method2.Solution().appealSum(s);
    }

    /**
     * 解法 1 · 枚举
     * 子串的引力是其中不同字符的个数，要求和。 $n ≤ 10^5$，枚举全部子串是平方级。考虑以 $s[i]$ 结尾的子串：新字符 $c$ 会让「上次 $c$ 出现之后」的那些子串各多一个不同字符。 记下每个字母上次出现位置 $pos[c]$（初始 $-1$）。走到 $i$ 时，增量 $t \mathrel{+}= i-pos[c]$，再把 $t$ 累入答案。 $t$ 始终等于以当前位置结尾的全部子串引力之和。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度；而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2262.Total%20Appeal%20of%20A%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long appealSum(String s) {
                long ans = 0;
                long t = 0;
                int[] pos = new int[26];
                Arrays.fill(pos, -1);
                for (int i = 0; i < s.length(); ++i) {
                    int c = s.charAt(i) - 'a';
                    t += i - pos[c];
                    ans += t;
                    pos[c] = i;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 组合计数
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2262.%20Total%20Appeal%20of%20A%20String
     */
    public static class Method2 {
        public static class Solution {
          public long appealSum(String s) {
            long ans = 0;
            // the total appeal of all substrings ending in the index so far
            int dp = 0;
            int[] lastSeen = new int[26];
            Arrays.fill(lastSeen, -1);

            for (int i = 0; i < s.length(); ++i) {
              //   the total appeal of all substrings ending in s[i]
              // = the total appeal of all substrings ending in s[i - 1]
              // + the number of substrings ending in s[i] that contain only this s[i]
              final int c = s.charAt(i) - 'a';
              dp += i - lastSeen[c];
              ans += dp;
              lastSeen[c] = i;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2262, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2262,\"name\":\"appealSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abbca\"],\"expected\":28},{\"inputs\":[\"code\"],\"expected\":20}]}";
}
