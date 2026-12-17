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
 * LeetCode 1876 · 长度为三且各字符不同的子字符串 / Substrings of Size Three with Distinct Characters · Easy
 * 配套笔记  ../LT_1876_滑动窗口_长度为三且各字符不同的子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["xyzzaz"] → 1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #964
 * https://leetcode.cn/problems/substrings-of-size-three-with-distinct-characters/
 * 滑动窗口、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1876.Substrings%20of%20Size%20Three%20with%20Distinct%20Characters/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1876.%20Substrings%20of%20Size%20Three%20with%20Distinct%20Characters
 */
public class LT1876SubstringsOfSizeThreeWithDistinctCharacters {
    public int countGoodSubstrings(String s) {
        return new Method1.Solution().countGoodSubstrings(s);
    }

    public int countGoodSubstringsV2(String s) {
        return new Method2.Solution().countGoodSubstrings(s);
    }

    /**
     * 解法 1 · 滑动窗口
     * 统计长为 $3$ 且字符互不相同的子串。窗口很短，枚举每个起点检查三位即可；写成可扩展的滑动窗口则能推广到任意 $k$。 维护无重复字符的窗口： $mask$ 标记窗口内字母，右端遇重复则收缩左端。窗口长度至少为 $3$ 时，以右端结尾的长为 $3$ 的子串一定互异，计入答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1876.Substrings%20of%20Size%20Three%20with%20Distinct%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countGoodSubstrings(String s) {
                int ans = 0;
                int n = s.length();
                for (int l = 0, r = 0, mask = 0; r < n; ++r) {
                    int x = s.charAt(r) - 'a';
                    // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                    while ((mask >> x & 1) == 1) {
                        int y = s.charAt(l++) - 'a';
                        // 2. 样例 1 中，观察本行执行后 mask 的变化（节选）  50331648 → 33554432 → 0 → 1。
                        mask ^= 1 << y;
                    }
                    mask |= 1 << x;
                    // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans += r - l + 1 >= 3 ? 1 : 0;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 固定长度窗口或固定模数，遍历 O(n)，额外状态数固定，辅助 O(1)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1876.%20Substrings%20of%20Size%20Three%20with%20Distinct%20Characters
     */
    public static class Method2 {
        public static class Solution {
          public int countGoodSubstrings(String s) {
            int ans = 0;

            for (int i = 0; i < s.length() - 2; ++i) {
              final char a = s.charAt(i);
              final char b = s.charAt(i + 1);
              final char c = s.charAt(i + 2);
              if (a == b || a == c || b == c)
                continue;
              ++ans;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1876, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1876,\"name\":\"countGoodSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"xyzzaz\"],\"expected\":1},{\"inputs\":[\"aababcabc\"],\"expected\":4}]}";
}
