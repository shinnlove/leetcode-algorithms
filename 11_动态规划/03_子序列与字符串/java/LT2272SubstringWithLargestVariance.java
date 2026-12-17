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
 * LeetCode 2272 · 最大波动的子字符串 / Substring With Largest Variance · Hard
 * 配套笔记  ../LT_2272_动态规划_最大波动的子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["aababbb"] → 3
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1616
 * https://leetcode.cn/problems/substring-with-largest-variance/
 * 枚举 + 动态规划、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2272.Substring%20With%20Largest%20Variance/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2272.%20Substring%20With%20Largest%20Variance
 */
public class LT2272SubstringWithLargestVariance {
    public int largestVariance(String s) {
        return new Method1.Solution().largestVariance(s);
    }

    public int largestVarianceV2(String s) {
        return new Method2.Solution().largestVariance(s);
    }

    /**
     * 解法 1 · 枚举 + 动态规划
     * 子串的方差是出现最多与最少的字母次数之差。 $n ≤ 10^4$，枚举全部子串再统计是平方级偏紧。字母只有 $26$ 个，方差只由一对字母决定，可枚举 $(a,b)$ 后在串上做「 $a$ 为 $+1$、 $b$ 为 $-1$」的最大子段和，且子段必须同时含 $a$ 和 $b$。 $f[0]$ 是以当前为尾、只含 $a$ 的连续段长度； $f[1]$ 是已同时出现过 $a$、 $b$ 的最大差值。遇 $a$ 两者加一，遇 $b$ 则 $f[1]$ 取 $max(f[1],f[0])-1$ 并清空 $f[0]$。 $f[1]$ 初值为负无穷，保证尚未见到 $b$ 时不更新答案。
     * 时间复杂度 O(n／\Sigma／^2)，空间复杂度 O(1)。其中 n 是字符串长度，而 ／\Sigma／ 是字符集大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2272.Substring%20With%20Largest%20Variance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestVariance(String s) {
                int n = s.length();
                int ans = 0;
                for (char a = 'a'; a <= 'z'; ++a) {
                    for (char b = 'a'; b <= 'z'; ++b) {
                        if (a == b) {
                            continue;
                        }
                        int[] f = new int[] {0, -n};
                        for (int i = 0; i < n; ++i) {
                            if (s.charAt(i) == a) {
                                f[0]++;
                                f[1]++;
                            } else if (s.charAt(i) == b) {
                                // 1. 写入 f[1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                f[1] = Math.max(f[0] - 1, f[1] - 1);
                                f[0] = 0;
                            }
                            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, f[1]);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 时间 O(26^2n) = O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2272.%20Substring%20With%20Largest%20Variance
     */
    public static class Method2 {
        public static class Solution {
          public int largestVariance(String s) {
            int ans = 0;

            for (char a = 'a'; a <= 'z'; ++a)
              for (char b = 'a'; b <= 'z'; ++b)
                if (a != b)
                  // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                  ans = Math.max(ans, kadane(s, a, b));

            return ans;
          }

          // a := the letter with the higher frequency
          // b := the letter with the lower frequency
          private int kadane(final String s, char a, char b) {
            int ans = 0;
            int countA = 0;
            int countB = 0;
            boolean canExtendPrevB = false;

            for (final char c : s.toCharArray()) {
              if (c != a && c != b)
                continue;
              if (c == a)
                ++countA;
              else
                ++countB;
              if (countB > 0) {
                // An interval should contain at least one b.
                ans = Math.max(ans, countA - countB);
              } else if (countB == 0 && canExtendPrevB) {
                // edge case: consider the previous b
                ans = Math.max(ans, countA - 1);
              }
              // Reset if the number of b > the number of a.
              if (countB > countA) {
                countA = 0;
                countB = 0;
                canExtendPrevB = true;
              }
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 二维状态表、字符排序键、字符编码表实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/78/d/d.md
     */
    public static class Method3 {
        public static class Solution {
            public int largestVariance(String s) {
                int ans = 0;
                int[][] f0 = new int[26][26];
                int[][] f1 = new int[26][26];
                for (int[] row : f1) {
                    Arrays.fill(row, Integer.MIN_VALUE);
                }

                for (char ch : s.toCharArray()) {
                    ch -= 'a';
                    // 遍历到 ch 时，只需计算 a=ch 或者 b=ch 的状态，其他状态和 ch 无关，f 值不变
                    for (int i = 0; i < 26; i++) {
                        if (i == ch) {
                            continue;
                        }
                        // 假设出现次数最多的字母 a=ch，更新所有 b=i 的状态
                        f0[ch][i] = Math.max(f0[ch][i], 0) + 1;
                        f1[ch][i]++;
                        // 假设出现次数最少的字母 b=ch，更新所有 a=i 的状态
                        f1[i][ch] = f0[i][ch] = Math.max(f0[i][ch], 0) - 1;
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, Math.max(f1[ch][i], f1[i][ch]));
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2272, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2272,\"name\":\"largestVariance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aababbb\"],\"expected\":3},{\"inputs\":[\"abcde\"],\"expected\":0}]}";
}
