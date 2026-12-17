package com.shinnlove.springall.algorithm.leetcode.dp_11.digits;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 3032 · 统计各位数字都不同的数字个数 II / Count Numbers With Unique Digits II · Easy
 * 配套笔记  ../LT_3032_动态规划_统计各位数字都不同的数字个数_II.md
 * 手算样例 1（参数列表 → 参考结果）  [1,20] → 19
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #1596
 * https://leetcode.cn/problems/count-numbers-with-unique-digits-ii/
 * 状态压缩 + 数位 DP、枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
 */
public class LT3032CountNumbersWithUniqueDigitsIi {
    public int numberCount(int a, int b) {
        return new Method1.Solution().numberCount(a, b);
    }

    public int numberCountV2(int a, int b) {
        return new Method2.Solution().numberCount(a, b);
    }

    /**
     * 解法 1 · 状态压缩 + 数位 DP
     * 统计 $[a,b]$ 中各位互不相同的整数。区间可写成 $f(b)-f(a-1)$。按位枚举会遇到前导零与重复数字。 用二进制掩码记录已用数字，并带上是否贴上界，即可按数位 DP 计数。 $b ≤ 1000$，状态很少。 记忆化 $dfs(pos, mask, limit)$，前导零不占用掩码，空掩码表示尚未形成数字。
     * 时间复杂度 O(10m 2^{10})，空间复杂度 O(m 2^{10})。其中 m 为 b 的位数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String num;
            private Integer[][] f;

            public int numberCount(int a, int b) {
                num = String.valueOf(a - 1);
                f = new Integer[num.length()][1 << 10];
                int x = dfs(0, 0, true);
                num = String.valueOf(b);
                f = new Integer[num.length()][1 << 10];
                int y = dfs(0, 0, true);
                return y - x;
            }

            private int dfs(int pos, int mask, boolean limit) {
                if (pos >= num.length()) {
                    return mask > 0 ? 1 : 0;
                }
                if (!limit && f[pos][mask] != null) {
                    // 1. 需要交出的状态是 f[pos][mask]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[pos][mask];
                }
                // 2. 样例 1 中，观察本行执行后 up 的变化（节选）  0 → 2 → 9 → 9。
                int up = limit ? num.charAt(pos) - '0' : 9;
                int ans = 0;
                for (int i = 0; i <= up; ++i) {
                    if ((mask >> i & 1) == 1) {
                        continue;
                    }
                    // 3. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    int nxt = mask == 0 && i == 0 ? 0 : mask | 1 << i;
                    ans += dfs(pos + 1, nxt, limit && i == up);
                }
                if (!limit) {
                    f[pos][mask] = ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举
     * $a,b ≤ 1000$，数位 DP 的状态开销并无必要。 直接枚举区间内每个整数，用集合判断各位是否互异即可，实现更短。
     * 时间复杂度 O((b - a + 1) log b)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numberCount(int a, int b) {
                int res = 0;
                for (int i = a; i <= b; ++i) {
                    if (isValid(i)) {
                        ++res;
                    }
                }
                return res;
            }
            private boolean isValid(int n) {
                boolean[] present = new boolean[10];
                Arrays.fill(present, false);
                // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    int dig = n % 10;
                    if (present[dig]) {
                        return false;
                    }
                    present[dig] = true;
                    n /= 10;
                }
                return true;
            }
        }
    }


    /**
     * 解法 3 · 哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3032.java
     */
    public static class Method3 {
        public static class Solution {
        public int numberCount(int a, int b) {
            int ans = 0;
            for (int num = a; num <= b; num++) {
                if (isUniqeDigits(num)) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3 → 4。
                    ans++;
                }
            }
            return ans;
        }

        private boolean isUniqeDigits(int num) {
            Set<Integer> seen = new HashSet<>();
            while (num != 0) {
                if (!seen.add(num % 10)) {
                    return false;
                }
                num /= 10;
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3032, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3032,\"name\":\"numberCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,20],\"expected\":19},{\"inputs\":[9,19],\"expected\":10},{\"inputs\":[80,120],\"expected\":27}]}";
}
