package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2223 · 构造字符串的总得分和 / Sum of Scores of Built Strings · Hard
 * 配套笔记  ../LT_2223_二分查找_构造字符串的总得分和.md
 * 手算样例 1（参数列表 → 参考结果）  ["babab"] → 9
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1819
 * https://leetcode.cn/problems/sum-of-scores-of-built-strings/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2223.Sum%20of%20Scores%20of%20Built%20Strings/README.md
 */
public class LT2223SumOfScoresOfBuiltStrings {
    public long sumScores(String s) {
        return new Method1.Solution().sumScores(s);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 每个前缀添加过程得到的 $s_i$ 其实是 $s$ 的长度为 $i$ 的后缀，其得分是该后缀与 $s$ 本身的最长公共前缀。对每个后缀暴力比较是 $O(n^2)$， $n ≤ 10^5$ 不可接受。 这些 LCP 正是 Z 函数： $z[i]$ 表示 $s[i:]$ 与 $s$ 的最长公共前缀，再补上 $z[0]=n$。线性求出 Z 数组后求和即可。若用字符串哈希，也可对每个起点二分 LCP，时间 $O(n log n)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2223.Sum%20of%20Scores%20of%20Built%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long sumScores(String s) {
                int n = s.length();
                int[] z = new int[n];
                for (int i = 1, l = 0, r = 0; i < n; ++i) {
                    if (i <= r) {
                        z[i] = Math.min(r - i + 1, z[i - l]);
                    }
                    while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                        ++z[i];
                    }
                    if (i + z[i] - 1 > r) {
                        l = i;
                        r = i + z[i] - 1;
                    }
                }
                long ans = n;
                for (int x : z) {
                    // 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += x;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2223, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2223,\"name\":\"sumScores\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"babab\"],\"expected\":9},{\"inputs\":[\"azbazbzaz\"],\"expected\":14}]}";
}
