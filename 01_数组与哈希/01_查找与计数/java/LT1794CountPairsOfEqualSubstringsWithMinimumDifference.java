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
 * LeetCode 1794 · 统计距离最小的子串对个数 / Count Pairs of Equal Substrings With Minimum Difference · Medium
 * 配套笔记  ../LT_1794_数组与哈希_统计距离最小的子串对个数.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd","bccda"] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1800
 * https://leetcode.cn/problems/count-pairs-of-equal-substrings-with-minimum-difference/
 * 贪心 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1794.Count%20Pairs%20of%20Equal%20Substrings%20With%20Minimum%20Difference/README.md
 */
public class LT1794CountPairsOfEqualSubstringsWithMinimumDifference {
    public int countQuadruples(String firstString, String secondString) {
        return new Method1.Solution().countQuadruples(firstString, secondString);
    }

    /**
     * 解法 1 · 贪心 + 哈希表
     * 四元组要求两段子串相等且 $j-a$ 最小。子串相等可收缩到单字符：取 $firstString$ 尽量靠左的字符与 $secondString$ 尽量靠右的相同字符。 哈希表记下 $secondString$ 每个字符最后出现的位置。扫 $firstString$ 的每个 $i$，用 $i-last[c]$ 更新全局最小差及其出现次数。
     * 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别是 firstString 和 secondString 的长度，而 C 是字符集的大小。本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1794.Count%20Pairs%20of%20Equal%20Substrings%20With%20Minimum%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countQuadruples(String firstString, String secondString) {
                int[] last = new int[26];
                for (int i = 0; i < secondString.length(); ++i) {
                    last[secondString.charAt(i) - 'a'] = i + 1;
                }
                int ans = 0, mi = 1 << 30;
                for (int i = 0; i < firstString.length(); ++i) {
                    int j = last[firstString.charAt(i) - 'a'];
                    // 边界自测  令 j 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (j > 0) {
                        int t = i - j;
                        if (mi > t) {
                            mi = t;
                            ans = 1;
                        } else if (mi == t) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O((／classes／ + ／extraStudents／) log ／classes／)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1794.%20Count%20Pairs%20of%20Equal%20Substrings%20With%20Minimum%20Difference
     */
    public static class Method2 {
        public static class Solution {
          public int countQuadruples(String s1, String s2) {
            // To minimize j - a, the length of the substring should be 1. This is
            // because for substrings with a size greater than 1, a will decrease,
            // causing j - a to become larger.
            int ans = 0;
            int diff = Integer.MAX_VALUE; // diff := j - a
            int[] firstJ = new int[26];
            int[] lastA = new int[26];
            Arrays.fill(firstJ, -1);
            Arrays.fill(lastA, -1);

            for (int j = s1.length() - 1; j >= 0; --j)
              firstJ[s1.charAt(j) - 'a'] = j;

            for (int a = 0; a < s2.length(); ++a)
              lastA[s2.charAt(a) - 'a'] = a;

            for (int i = 0; i < 26; ++i) {
              if (firstJ[i] == -1 || lastA[i] == -1)
                continue;
              if (firstJ[i] - lastA[i] < diff) {
                diff = firstJ[i] - lastA[i];
                ans = 0;
              }
              if (firstJ[i] - lastA[i] == diff)
                ++ans;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1794, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1794,\"name\":\"countQuadruples\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",\"bccda\"],\"expected\":1},{\"inputs\":[\"ab\",\"cd\"],\"expected\":0}]}";
}
