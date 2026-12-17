package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 821 · 字符的最短距离 / Shortest Distance to a Character · Easy
 * 配套笔记  ../LT_0821_双指针_字符的最短距离.md
 * 手算样例 1（参数列表 → 参考结果）  ["loveleetcode","e"] → [3,2,1,0,1,0,0,1,2,2,1,0]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1338
 * https://leetcode.cn/problems/shortest-distance-to-a-character/
 * 两次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0821.Shortest%20Distance%20to%20a%20Character/README.md
 */
public class LT0821ShortestDistanceToACharacter {
    public int[] shortestToChar(String s, char c) {
        return new Method1.Solution().shortestToChar(s, c);
    }

    /**
     * 解法 1 · 两次遍历
     * 对每个位置求到最近字符 $c$ 的距离。若对每个下标向两侧扫描， $n≤ 10^4$ 时平方级偏慢。注意到最近的 $c$ 只可能来自左侧或右侧。 从左向右记录最近的 $c$ 下标，再从右向左扫一遍取更近者。两遍线性扫描即可填满答案数组。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0821.Shortest%20Distance%20to%20a%20Character/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] shortestToChar(String s, char c) {
                int n = s.length();
                int[] ans = new int[n];
                final int inf = 1 << 30;
                Arrays.fill(ans, inf);
                for (int i = 0, pre = -inf; i < n; ++i) {
                    if (s.charAt(i) == c) {
                        // 样例 1 中，观察本行执行后 pre 的变化（节选）  3 → 5 → 6 → 11。
                        pre = i;
                    }
                    ans[i] = Math.min(ans[i], i - pre);
                }
                for (int i = n - 1, suf = inf; i >= 0; --i) {
                    if (s.charAt(i) == c) {
                        suf = i;
                    }
                    ans[i] = Math.min(ans[i], suf - i);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/821.%20Shortest%20Distance%20to%20a%20Character
     */
    public static class Method2 {
        public static class Solution {
          public int[] shortestToChar(String s, char c) {
            final int n = s.length();
            int[] ans = new int[n];
            int prev = -n;

            for (int i = 0; i < n; ++i) {
              if (s.charAt(i) == c)
                prev = i;
              ans[i] = i - prev;
            }

            for (int i = prev - 1; i >= 0; --i) {
              if (s.charAt(i) == c)
                prev = i;
              ans[i] = Math.min(ans[i], prev - i);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(821, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":821,\"name\":\"shortestToChar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"loveleetcode\",\"e\"],\"expected\":[3,2,1,0,1,0,0,1,2,2,1,0]},{\"inputs\":[\"aaab\",\"b\"],\"expected\":[3,2,1,0]}]}";
}
