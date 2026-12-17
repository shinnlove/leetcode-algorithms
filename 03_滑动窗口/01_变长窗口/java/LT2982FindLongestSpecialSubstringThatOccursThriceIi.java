package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2982 · 找出出现至少三次的最长特殊子字符串 II / Find Longest Special Substring That Occurs Thrice II · Medium
 * 配套笔记  ../LT_2982_滑动窗口_找出出现至少三次的最长特殊子字符串_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["aaaa"] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1744
 * https://leetcode.cn/problems/find-longest-special-substring-that-occurs-thrice-ii/
 * 二分查找 + 滑动窗口计数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2982.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2982.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II
 */
public class LT2982FindLongestSpecialSubstringThatOccursThriceIi {
    public int maximumLength(String s) {
        return new Method1.Solution().maximumLength(s);
    }

    public int maximumLengthV2(String s) {
        return new Method2.Solution().maximumLength(s);
    }

    /**
     * 解法 1 · 二分查找 + 滑动窗口计数
     * 题意与 I 相同，但 $n ≤ 5 × 10^5$，不能对每个长度暴力建表。可行性对长度仍单调，二分 $x$ 后对每段 run 用 $max(0, L-x+1)$ 计数，总检查 $O(n log n)$。 实现与 I 的方法一相同，仅数据范围要求必须采用对数轮而非把所有子串放入哈希表。
     * 时间复杂度 O((n + ／\Sigma／) log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 表示字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2982.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String s;
            private int n;

            public int maximumLength(String s) {
                this.s = s;
                n = s.length();
                int l = 0, r = n;
                // 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                while (l < r) {
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l == 0 ? -1 : l;
            }

            private boolean check(int x) {
                int[] cnt = new int[26];
                for (int i = 0; i < n;) {
                    int j = i + 1;
                    while (j < n && s.charAt(j) == s.charAt(i)) {
                        j++;
                    }
                    int k = s.charAt(i) - 'a';
                    cnt[k] += Math.max(0, j - i - x + 1);
                    if (cnt[k] >= 3) {
                        return true;
                    }
                    i = j;
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(26n) = O(n)，空间 O(26n) = O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2982.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II
     */
    public static class Method2 {
        public static class Solution {
          public int maximumLength(String s) {
            final int n = s.length();
            int ans = -1;
            int runningLen = 0;
            char prevLetter = '@';
            // counts[i][j] := the frequency of ('a' + i) repeating j times
            int[][] counts = new int[26][n + 1];

            for (final char c : s.toCharArray())
              if (c == prevLetter) {
                // 1. counts 以 c - 'a'][++runningLen 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++counts[c - 'a'][++runningLen];
              } else {
                runningLen = 1;
                // 2. counts 以 c - 'a'][runningLen 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++counts[c - 'a'][runningLen];
                prevLetter = c;
              }

            for (int[] count : counts) {
              // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, getMaxFreq(count, n));
            }

            return ans;
          }

          // Returns the maximum frequency that occurs more than three times.
          private int getMaxFreq(int[] count, int maxFreq) {
            int times = 0;
            for (int freq = maxFreq; freq >= 1; --freq) {
              // 4. 样例 1 中，观察本行执行后 times 的变化（节选）  1 → 2 → 3 → 0。
              times += count[freq];
              if (times >= 3)
                return freq;
            }
            return -1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2982, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2982,\"name\":\"maximumLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaaa\"],\"expected\":2},{\"inputs\":[\"abcdef\"],\"expected\":-1},{\"inputs\":[\"abcaba\"],\"expected\":1}]}";
}
