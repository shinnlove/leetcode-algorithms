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
 * LeetCode 3302 · 字典序最小的合法序列 / Find the Lexicographically Smallest Valid Sequence · Medium
 * 配套笔记  ../LT_3302_动态规划_字典序最小的合法序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["vbcca","abc"] → [0,1,2]
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #787
 * https://leetcode.cn/problems/find-the-lexicographically-smallest-valid-sequence/
 * 贪心 + 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3302.Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3302.%20Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence
 */
public class LT3302FindTheLexicographicallySmallestValidSequence {
    public int[] validSequence(String word1, String word2) {
        return new Method1.Solution().validSequence(word1, word2);
    }

    public int[] validSequenceV2(String word1, String word2) {
        return new Method2.Solution().validSequence(word1, word2);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * 需在 $word1$ 中选出下标序列匹配 $word2$，至多改一处，且字典序最小。 $|word1| ≤ 3 × 10^5$，枚举修改位置再做子序列匹配代价过高。 字典序最小意味着能匹配则应立刻取更靠左的下标。难点在于：当前失配时，是否应消耗唯一的修改机会。 为此先从右往左算出 $suf[i]$，表示从 $i$ 出发还能匹配 $word2$ 的起始位置。从左扫描时，相等则收下标；否则仅当尚未修改且 $suf[i+1] ≤ j+1$ 时才改这一位，保证后缀仍能补齐。 我们先用双指针从右到左预处理出一个后缀数组 $suf$，其中 $suf[i]$ 表示 $word2$ 的一个起始下标，使得 $word2[suf[i]:]$ 是 $word1[i:]$ 的子序列。具体地，我们用指针 $j$ 指向 $word2$ 中待匹配的最前一个字符，初始时 $j = n - 1$，并且 $suf[m] = n$。
     * 时间复杂度 O(m + n)，空间复杂度 O(m)。其中 m 和 n 分别是字符串 word1 和 word2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3302.Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] validSequence(String word1, String word2) {
                // 需在 word1 中选出下标序列匹配 word2，至多改一处，且字典序最小。 |word1| \le 3 \times 10^5，枚举修改位置再做子序列匹配代价过高。 字典序最小意味着能匹配则应立刻取更靠左的下标。难点在于：当前失配时，是否应消耗唯一的修改机会。 为此先从右往左算出 suf[i]，表示从 i 出发还能匹配 word2 的起始位置。从左扫描时，相等则收下标；否则仅当尚未修改且 suf[i+1] \le j+1 时才改这一位，保证后缀仍能补齐。
                int m = word1.length(), n = word2.length();

                int[] suf = new int[m + 1];
                suf[m] = n;

                int j = n - 1;
                for (int i = m - 1; i >= 0; i--) {
                    if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                        j--;
                    }
                    suf[i] = j + 1;
                }

                int[] ans = new int[n];
                int size = 0;
                boolean changed = false;
                j = 0;

                for (int i = 0; i < m; i++) {
                    char c = word1.charAt(i);
                    if (c == word2.charAt(j) || (!changed && suf[i + 1] <= j + 1)) {
                        if (c != word2.charAt(j)) {
                            changed = true;
                        }
                        ans[size++] = i;
                        j++;
                        if (j == n) {
                            return ans;
                        }
                    }
                }

                return new int[0];
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 时间 O(／word1／ + ／word2／)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3302.%20Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence
     */
    public static class Method2 {
        public static class Solution {
          public int[] validSequence(String word1, String word2) {
            int[] ans = new int[word2.length()];
            // last[j] := the index i of the last occurrence in word1, where
            // word1[i] == word2[j]
            int[] last = new int[word2.length()];
            Arrays.fill(last, -1);

            int i = word1.length() - 1;
            // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int j = word2.length() - 1;
            while (i >= 0 && j >= 0) {
              if (word1.charAt(i) == word2.charAt(j))
                last[j--] = i;
              --i;
            }

            boolean canSkip = true;
            j = 0;
            for (i = 0; i < word1.length(); ++i) {
              if (j == word2.length())
                break;
              if (word1.charAt(i) == word2.charAt(j)) {
                ans[j++] = i;
              } else if (canSkip && (j == word2.length() - 1 || i < last[j + 1])) {
                canSkip = false;
                ans[j++] = i;
              }
            }

            return j == word2.length() ? ans : new int[0];
          }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3302_find_the_lexicographically_smallest_valid_sequence/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] validSequence(String word1, String word2) {
                char[] c1 = word1.toCharArray();
                char[] c2 = word2.toCharArray();
                int[] dp = new int[c1.length + 1];
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int j = c2.length - 1;
                for (int i = c1.length - 1; i >= 0; i--) {
                    if (j >= 0 && c1[i] == c2[j]) {
                        dp[i] = dp[i + 1] + 1;
                        j--;
                    } else {
                        dp[i] = dp[i + 1];
                    }
                }
                int[] ans = new int[c2.length];
                int i = 0;
                j = 0;
                while (i < c1.length && j < c2.length) {
                    if (c1[i] == c2[j]) {
                        ans[j] = i;
                        j++;
                    } else {
                        if (dp[i + 1] >= c2.length - 1 - j) {
                            ans[j] = i;
                            j++;
                            i++;
                            break;
                        }
                    }
                    i++;
                }
                if (j < c2.length && i == c1.length) {
                    return new int[0];
                }
                while (j < c2.length && i < c1.length) {
                    if (c2[j] == c1[i]) {
                        ans[j] = i;
                        j++;
                    }
                    i++;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3302, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3302,\"name\":\"validSequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"vbcca\",\"abc\"],\"expected\":[0,1,2]},{\"inputs\":[\"bacdc\",\"abc\"],\"expected\":[1,2,4]},{\"inputs\":[\"aaaaaa\",\"aaabc\"],\"expected\":[]},{\"inputs\":[\"abc\",\"ab\"],\"expected\":[0,1]}]}";
}
