package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.Arrays;
import java.util.Comparator;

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
 * LeetCode 522 · 最长特殊序列 II / Longest Uncommon Subsequence II · Medium
 * 02_双指针 / 01_相向与同向指针 · 全局 #1683
 * https://leetcode.cn/problems/longest-uncommon-subsequence-ii/
 * 判断子序列、排序、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0522.Longest%20Uncommon%20Subsequence%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/522.%20Longest%20Uncommon%20Subsequence%20II
 */
public class LT0522LongestUncommonSubsequenceIi {
    public int findLUSlength(String[] strs) {
        return new Method1.Solution().findLUSlength(strs);
    }

    public int findLUSlengthV2(String[] strs) {
        return new Method2.Solution().findLUSlength(strs);
    }

    /**
     * 解法 1 · 判断子序列
     * 多串情形下，较长串仍可能是另一串的子序列，不能再只比长度。 $n ≤ 50$ 且串长短，枚举每个串判断它是否为其余串的子序列是可行的。 双指针检查 $s$ 是否为 $t$ 的子序列。若某个 $s$ 不是任何其他串的子序列，它就是独有的，用其长度更新答案。全部都是别人的子序列则返回 $-1$。
     * 时间复杂度 O(n^2m)，空间复杂度 O(1)。其中 n 是字符串列表的长度，而 m 是字符串的平均长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0522.Longest%20Uncommon%20Subsequence%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLUSlength(String[] strs) {
                int ans = -1;
                int n = strs.length;
                for (int i = 0, j; i < n; ++i) {
                    int x = strs[i].length();
                    for (j = 0; j < n; ++j) {
                        if (i != j && check(strs[i], strs[j])) {
                            x = -1;
                            break;
                        }
                    }
                    ans = Math.max(ans, x);
                }
                return ans;
            }

            private boolean check(String s, String t) {
                int m = s.length(), n = t.length();
                int i = 0;
                for (int j = 0; i < m && j < n; ++j) {
                    if (s.charAt(i) == t.charAt(j)) {
                        ++i;
                    }
                }
                return i == m;
            }
        }
    }

    /**
     * 解法 2 · 排序、哈希集合
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n^2\ell), 其中 n = ／strs／ and \ell = max(／strs[i]／)，空间 O(\Sigma ／strs[i]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/522.%20Longest%20Uncommon%20Subsequence%20II
     */
    public static class Method2 {
        public static class Solution {
          public int findLUSlength(String[] strs) {
            Set<String> seen = new HashSet<>();
            Set<String> duplicates = new HashSet<>();

            for (final String str : strs)
              if (seen.contains(str))
                duplicates.add(str);
              else
                seen.add(str);

            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(strs, (a, b) -> b.length() - a.length());

            for (int i = 0; i < strs.length; ++i) {
              if (duplicates.contains(strs[i]))
                continue;
              boolean isASubsequence = false;
              for (int j = 0; j < i; ++j)
                isASubsequence |= isSubsequence(strs[i], strs[j]);
              if (!isASubsequence)
                return strs[i].length();
            }

            return -1;
          }

          // Returns true if a is a subsequence of b.
          private boolean isSubsequence(final String a, final String b) {
            int i = 0;
            for (final char c : b.toCharArray())
              if (i < a.length() && c == a.charAt(i))
                ++i;
            return i == a.length();
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_522.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Idea: if there's such a LUS there in the list, it must be one of the strings in the given list,
         * so we'll just go through the list and check if one string is NOT subsequence of any others, if so, return it, otherwise, return -1
         */
        public int findLUSlength(String[] strs) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(
                    strs,
                    new Comparator<String>() {
                        @Override
                        public int compare(String o1, String o2) {
                            return o2.length() - o1.length();
                        }
                    });

            for (int i = 0; i < strs.length; i++) {
                boolean found = true;
                for (int j = 0; j < strs.length; j++) {
                    if (i == j) {
                        continue;
                    } else if (isSubsequence(strs[i], strs[j])) {
                        found = false;
                        break;
                    }
                }
                if (found) {
                    return strs[i].length();
                }
            }
            return -1;
        }

        private boolean isSubsequence(String a, String b) {
            int i = 0;
            for (int j = 0; i < a.length() && j < b.length(); j++) {
                if (a.charAt(i) == b.charAt(j)) {
                    i++;
                }
            }
            return i == a.length();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(522, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":522,\"name\":\"findLUSlength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"aba\",\"cdc\",\"eae\"]],\"expected\":3},{\"inputs\":[[\"aaa\",\"aaa\",\"aa\"]],\"expected\":-1}]}";
}
