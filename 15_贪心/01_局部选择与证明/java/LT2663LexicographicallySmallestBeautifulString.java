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
 * LeetCode 2663 · 字典序最小的美丽字符串 / Lexicographically Smallest Beautiful String · Hard
 * 配套笔记  ../LT_2663_贪心_字典序最小的美丽字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcz",26] → "abda"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1427
 * https://leetcode.cn/problems/lexicographically-smallest-beautiful-string/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2663.Lexicographically%20Smallest%20Beautiful%20String/README.md
 */
public class LT2663LexicographicallySmallestBeautifulString {
    public String smallestBeautifulString(String s, int k) {
        return new Method1.Solution().smallestBeautifulString(s, k);
    }

    /**
     * 解法 1 · 贪心
     * 美丽串不含长 $≥ 2$ 的回文，即每位与前两位都不同。要找比 $s$ 大的最小美丽串。从左修改会牵动后缀，字典序最小应尽量改最右侧。 自右向左找第一位还能升格到某个合法更大字母；其后各位放尽可能小的合法字母。若无人可升格则无解。字母表大小 $k ≤ 26$， $n ≤ 10^5$ 下每位尝试常数次。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2663.Lexicographically%20Smallest%20Beautiful%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String smallestBeautifulString(String s, int k) {
                int n = s.length();
                char[] cs = s.toCharArray();
                for (int i = n - 1; i >= 0; --i) {
                    // 样例 1 中，观察本行执行后 p 的变化（节选）  26 → 3。
                    int p = cs[i] - 'a' + 1;
                    for (int j = p; j < k; ++j) {
                        char c = (char) ('a' + j);
                        if ((i > 0 && cs[i - 1] == c) || (i > 1 && cs[i - 2] == c)) {
                            continue;
                        }
                        cs[i] = c;
                        for (int l = i + 1; l < n; ++l) {
                            for (int m = 0; m < k; ++m) {
                                c = (char) ('a' + m);
                                if ((l > 0 && cs[l - 1] == c) || (l > 1 && cs[l - 2] == c)) {
                                    continue;
                                }
                                cs[l] = c;
                                break;
                            }
                        }
                        return String.valueOf(cs);
                    }
                }
                return "";
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2663.%20Lexicographically%20Smallest%20Beautiful%20String
     */
    public static class Method2 {
        public static class Solution {
          public String smallestBeautifulString(String s, int k) {
            StringBuilder sb = new StringBuilder(s);

            for (int i = s.length() - 1; i >= 0; --i) {
              do {
                sb.setCharAt(i, (char) (sb.charAt(i) + 1));
              } while (containsPalindrome(sb, i));
              if (sb.charAt(i) < 'a' + k)
                // If sb[i] is among the first k letters, then change the letters after
                // sb[i] to the smallest ones that don't form any palindrome substring.
                return changeSuffix(sb, i + 1);
            }

            return "";
          }

          // Returns true if sb[0..i] contains any palindrome.
          private boolean containsPalindrome(StringBuilder sb, int i) {
            return (i > 0 && sb.charAt(i) == sb.charAt(i - 1)) ||
                (i > 1 && sb.charAt(i) == sb.charAt(i - 2));
          }

          // Returns a string, where replacing sb[i..n) with the smallest possible
          // letters don't form any palindrome substring.
          private String changeSuffix(StringBuilder sb, int i) {
            for (int j = i; j < sb.length(); ++j)
              for (sb.setCharAt(j, 'a'); containsPalindrome(sb, j);
                   sb.setCharAt(j, (char) (sb.charAt(j) + 1)))
                ;
            return sb.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2663, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2663,\"name\":\"smallestBeautifulString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcz\",26],\"expected\":\"abda\"},{\"inputs\":[\"dc\",4],\"expected\":\"\"}]}";
}
