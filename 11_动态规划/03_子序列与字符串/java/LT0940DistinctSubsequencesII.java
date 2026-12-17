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
 * LeetCode 940 · 不同的子序列 II / Distinct Subsequences II · Hard
 * 配套笔记  ../LT_0940_动态规划_不同的子序列_II.md
 * 动态规划：不同非空子序列的个数， n\le 2000，不能枚举子集。以末字符分类： f[c] 表示当前以 c 结尾的不同子序列数。
 * 手算样例 1（参数列表 → 参考结果）  ["abc"] → 7
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #550
 * https://leetcode.cn/problems/distinct-subsequences-ii/
 * 动态规划、动态规划优化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
 */
public class LT0940DistinctSubsequencesII {
    public int distinctSubseqII(String s) {
        return new Method1.Solution().distinctSubseqII(s);
    }

    public int distinctSubseqIIV2(String s) {
        return new Method2.Solution().distinctSubseqII(s);
    }

    /**
     * 解法 1 · 动态规划
     * 不同非空子序列的个数， $n≤ 2000$，不能枚举子集。以末字符分类： $f[c]$ 表示当前以 $c$ 结尾的不同子序列数。读入 $c$ 时，它可以接在此前任意子序列之后，也可以单独成串，故 $f[c]≤ftarrow \sum f+1$，重复字符会覆盖旧的以 $c$ 结尾的集合。 我们定义 $f[i]$ 表示以第 $i$ 个小写字母结尾的不同子序列的个数。初始时 $f$ 中所有元素均为 $0$。 遍历字符串 $s$，对于当前字符 $c$，我们将 $f[c]$ 更新为 $\sum_{i=0}^{25} f[i] + 1$。其中 $\sum_{i=0}^{25} f[i]$ 表示此前已经得到的所有不同子序列的个数，而 $+1$ 表示字符 $c$ 本身也可以作为一个子序列。 最后，答案为 $\sum_{i=0}^{25} f[i]$，对 $10^9 + 7$ 取余。
     * 时间复杂度 O(n × C)，空间复杂度 O(C)。其中 n 是字符串 s 的长度，而 C 是字符集的大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int distinctSubseqII(String s) {
                // 不同非空子序列的个数， n\le 2000，不能枚举子集。以末字符分类： f[c] 表示当前以 c 结尾的不同子序列数。读入 c 时，它可以接在此前任意子序列之后，也可以单独成串，故 f[c]\leftarrow \sum f+1，重复字符会覆盖旧的以 c 结尾的集合。
                final int mod = (int) 1e9 + 7;
                int[] f = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    int x = 1;
                    for (int v : f) {
                        x = (x + v) % mod;
                    }
                    f[s.charAt(i) - 'a'] = x;
                }
                int ans = 0;
                for (int v : f) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 3 → 7 → 7。
                    ans = (ans + v) % mod;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划优化
     * 推演 f[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一每次更新要扫 $26$ 个格子。维护总和 $ans$，新增量为 $ans-f[i]+1$，即可 $O(1)$ 更新 $f[i]$ 与 $ans$。 在方法一的基础上，我们可以维护一个变量 $ans$ 表示当前 $f$ 数组中所有元素的和。每次更新 $f[i]$ 时，新增的不同子序列个数为 $ans - f[i] + 1$，据此同时更新 $ans$ 与 $f[i]$ 即可。 相似题目： - 1987. 不同的好子序列数目
     * 时间复杂度 O(n)，空间复杂度 O(C)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int distinctSubseqII(String s) {
                // 方法一每次更新要扫 26 个格子。维护总和 ans，新增量为 ans-f[i]+1，即可 O(1) 更新 f[i] 与 ans。
                final int mod = (int) 1e9 + 7;
                int[] f = new int[26];
                int ans = 0;
                for (int i = 0; i < s.length(); ++i) {
                    int j = s.charAt(i) - 'a';
                    // 样例 1 中，观察本行执行后 add 的变化（节选）  1 → 2 → 4。
                    int add = (ans + 1 + mod - f[j]) % mod;
                    ans = (ans + add) % mod;
                    f[j] = (f[j] + add) % mod;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(940, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":940,\"name\":\"distinctSubseqII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\"],\"expected\":7},{\"inputs\":[\"aba\"],\"expected\":6},{\"inputs\":[\"aaa\"],\"expected\":3}]}";
}
