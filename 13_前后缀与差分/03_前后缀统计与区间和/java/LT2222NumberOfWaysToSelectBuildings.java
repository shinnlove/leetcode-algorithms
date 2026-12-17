package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2222 · 选择建筑的方案数 / Number of Ways to Select Buildings · Medium
 * 配套笔记  ../LT_2222_前后缀与差分_选择建筑的方案数.md
 * 手算样例 1（参数列表 → 参考结果）  ["001101"] → 6
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1627
 * https://leetcode.cn/problems/number-of-ways-to-select-buildings/
 * 计数 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2222.Number%20of%20Ways%20to%20Select%20Buildings/README.md
 */
public class LT2222NumberOfWaysToSelectBuildings {
    public long numberOfWays(String s) {
        return new Method1.Solution().numberOfWays(s);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 要从 $01$ 串中选三个位置，相邻所选不能同色，即子序列只能是 $010$ 或 $101$。 $n ≤ 10^5$，枚举三元组不可行。固定中间那一座楼后，左右必须都是相反颜色，方案数等于左侧相反色个数乘右侧相反色个数。 先统计全串两种颜色的个数作为右侧计数 $r$，再从左扫描：经过 $x$ 前先从 $r$ 中去掉它，把 $l[x\oplus 1]× r[x\oplus 1]$ 加入答案，再把 $x$ 计入左侧。线性即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2222.Number%20of%20Ways%20to%20Select%20Buildings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long numberOfWays(String s) {
                int n = s.length();
                int[] l = new int[2];
                int[] r = new int[2];
                for (int i = 0; i < n; ++i) {
                    // 1. r 以 s.charAt(i) - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    r[s.charAt(i) - '0']++;
                }
                long ans = 0;
                for (int i = 0; i < n; ++i) {
                    int x = s.charAt(i) - '0';
                    // 2. r 以 x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    r[x]--;
                    ans += 1L * l[x ^ 1] * r[x ^ 1];
                    // 3. l 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    l[x]++;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2222.%20Number%20of%20Ways%20to%20Select%20Buildings
     */
    public static class Method2 {
        public static class Solution {
          public long numberOfWays(String s) {
            long ans = 0;
            // before[i] := the number of i before the current digit
            int[] before = new int[2];
            // after[i] := the number of i after the current digit
            int[] after = new int[2];
            after[0] = (int) s.chars().filter(c -> c == '0').count();
            after[1] = s.length() - after[0];

            for (final char c : s.toCharArray()) {
              final int num = c - '0';
              // 1. after 以 num 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
              --after[num];
              if (num == 0)
                ans += before[1] * after[1];
              else
                ans += before[0] * after[0];
              // 2. before 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++before[num];
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2222, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2222,\"name\":\"numberOfWays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"001101\"],\"expected\":6},{\"inputs\":[\"11100\"],\"expected\":0}]}";
}
