package com.shinnlove.springall.algorithm.leetcode.dp_11.digits;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 788 · 旋转数字 / Rotated Digits · Medium
 * 配套笔记  ../LT_0788_动态规划_旋转数字.md
 * 手算样例 1（参数列表 → 参考结果）  [10] → 4
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #724
 * https://leetcode.cn/problems/rotated-digits/
 * 直接枚举、数位 DP
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0788.Rotated%20Digits/README.md
 */
public class LT0788RotatedDigits {
    public int rotatedDigits(int n) {
        return new Method1.Solution().rotatedDigits(n);
    }

    public int rotatedDigitsV2(int n) {
        return new Method2.Solution().rotatedDigits(n);
    }

    /**
     * 解法 1 · 直接枚举
     * 好数旋转后仍合法且与原数不同。 $n≤ 10^4$，枚举每个数拆位即可。 非法数字直接否；合法数字按映射拼出旋转结果，与原数比较。 一种直观且有效的思路是，直接枚举 $[1,2,..n]$ 中的每个数，判断其是否为好数，若为好数，则答案加一。 那么题目的重点转化为如何判断一个数字 $x$ 是否为好数。判断的逻辑如下： 我们先用一个长度为 $10$ 的数组 $d$ 记录每个有效数字对应的旋转数字，在这道题中，有效数字有 $[0, 1, 8, 2, 5, 6, 9]$，分别对应旋转数字 $[0, 1, 8, 5, 2, 9, 6]$。如果不是有效数字，我们将对应的旋转数字设为 $-1$。 然后遍历数字 $x$ 的每一位数字 $v$，如果 $v$ 不是有效数字，说明 $x$ 不是好数，直接返回 $false$。否则，我们将数字 $v$ 对应的旋转数字 $d[v]$ 加入到 $y$ 中。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为题目给定的数字。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0788.Rotated%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] d = new int[] {0, 1, 5, -1, -1, 2, 9, -1, 8, 6};

            public int rotatedDigits(int n) {
                // 好数旋转后仍合法且与原数不同。 n\le 10^4，枚举每个数拆位即可。 非法数字直接否；合法数字按映射拼出旋转结果，与原数比较。
                int ans = 0;
                for (int i = 1; i <= n; ++i) {
                    if (check(i)) {
                        ++ans;
                    }
                }
                return ans;
            }

            private boolean check(int x) {
                int y = 0, t = x;
                int k = 1;
                // 边界自测  令 t 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (t > 0) {
                    int v = t % 10;
                    if (d[v] == -1) {
                        return false;
                    }
                    y = d[v] * k + y;
                    k *= 10;
                    t /= 10;
                }
                return x != y;
            }
        }
    }

    /**
     * 解法 2 · 数位 DP
     * 方法一对更大的 $n$ 会偏慢。合法性只取决于数位，可用数位 DP 统计 $[1,n]$。 $dfs(i,ok,limit)$： $ok$ 表示是否已出现 $2/5/6/9$， $limit$ 为上界约束。非法位不递推，末位返回 $ok$。 对于区间 $[l,..r]$ 问题，我们一般会将其转化为 $[1,..r]$ 然后再减去 $[1,..l - 1]$ 的问题，即： $$ ans = \sum_{i=1}^{r} ans_i - \sum_{i=1}^{l-1} ans_i $$ 不过对于本题而言，我们只需要求出区间 $[1,..r]$ 的值即可。 这里我们用记忆化搜索来实现数位 DP。从起点向下搜索，到最底层得到方案数，一层层向上返回答案并累加，最后从搜索起点得到最终的答案。 基本步骤如下： 我们将数字 $n$ 转为字符串 $s$。
     * 时间复杂度 O(D log n)，空间复杂度 O(log n)。其中 D = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0788.Rotated%20Digits/README.md
     */
    public static class Method2 {
        public static class Solution {
            private char[] s;
            private Integer[][] f;

            public int rotatedDigits(int n) {
                // 方法一对更大的 n 会偏慢。合法性只取决于数位，可用数位 DP 统计 [1,n]。 dfs(i,ok,limit)： ok 表示是否已出现 2/5/6/9， limit 为上界约束。非法位不递推，末位返回 ok。
                s = String.valueOf(n).toCharArray();
                f = new Integer[s.length][2];
                return dfs(0, 0, true);
            }

            private int dfs(int i, int ok, boolean limit) {
                if (i >= s.length) {
                    return ok;
                }
                if (!limit && f[i][ok] != null) {
                    // 1. 需要交出的状态是 f[i][ok]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][ok];
                }
                // 2. 样例 1 中，观察本行执行后 up 的变化（节选）  1 → 9 → 0。
                int up = limit ? s[i] - '0' : 9;
                int ans = 0;
                for (int j = 0; j <= up; ++j) {
                    if (j == 0 || j == 1 || j == 8) {
                        ans += dfs(i + 1, ok, limit && j == up);
                    } else if (j == 2 || j == 5 || j == 6 || j == 9) {
                        ans += dfs(i + 1, 1, limit && j == up);
                    }
                }
                if (!limit) {
                    f[i][ok] = ans;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 动态规划、哈希表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_788.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://leetcode.com/problems/rotated-digits/discuss/117975/Java-dp-solution-9ms
         * dp[i] = 0 means invalid;
         * dp[i] = 1 means valid but the same;
         * dp[i] = 2 means valid and different.
         */
        public int rotatedDigits(int n) {
            int[] dp = new int[n + 1];
            int count = 0;
            for (int num = 0; num <= n; num++) {
                // 1. 边界自测  令 num 恰好等于 10，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (num < 10) {
                    if (num == 0 || num == 1 || num == 8) {
                        dp[num] = 1;
                    } else if (num == 2 || num == 5 || num == 6 || num == 9) {
                        // 2. 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2 → 3 → 4。
                        count++;
                        dp[num] = 2;
                    }
                } else {
                    /*Here's the key/beauty of this DP solution:
                     * we could keep checking each number by reusing the previous number we worked on,
                     * basically, always break a bigger number into two parts: a number that's its right most digit and everything else, e.g.
                     * num = 12 -> 1 and 2, so we check dp[1] and dp[2] to know if 12 could be rotated to a valid number,
                     * num = 123 -> 12 and 3, so we check dp[12] and dp[3] to know if 123 could be rotated to a valid number.
                     * and so on.
                     * */
                    int a = dp[num / 10];
                    int b = dp[num % 10];
                    if (a == 1 && b == 1) {
                        // we first check if both are valid and the same, if that's the case, then
                        // we mark it as 1
                        dp[num] = 1;
                    } else if (a >= 1 && b >= 1) {
                        // then only in this case, either a or b is greater than 1, it's a valid and
                        // different number
                        dp[num] = 2;
                        count++;
                    }
                }
            }
            return count;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(788, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":788,\"name\":\"rotatedDigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10],\"expected\":4},{\"inputs\":[1],\"expected\":0},{\"inputs\":[2],\"expected\":1}]}";
}
