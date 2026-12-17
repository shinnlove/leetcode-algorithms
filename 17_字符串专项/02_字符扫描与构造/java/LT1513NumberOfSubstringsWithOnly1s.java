package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1513 · 仅含 1 的子串数 / Number of Substrings With Only 1s · Medium
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1592
 * https://leetcode.cn/problems/number-of-substrings-with-only-1s/
 * 遍历计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1513.Number%20of%20Substrings%20With%20Only%201s/README.md
 */
public class LT1513NumberOfSubstringsWithOnly1s {
    public int numSub(String s) {
        return new Method1.Solution().numSub(s);
    }

    /**
     * 解法 1 · 遍历计数
     * 统计全为 $1$ 的子串个数， $n≤ 10^5$，不能枚举全部 $O(n^2)$ 个子串。被 $0$ 隔开的连续 $1$ 段彼此独立，只需对每段计数。 长度为 $k$ 的全 $1$ 段贡献 $k(k+1)/2$ 个子串，也等价于扫描时维护当前连续 $1$ 长度 $cur$：每多一个 $1$， $cur$ 加一并把 $cur$ 累入答案；遇到 $0$ 则清零。这样不必预先切段。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1513.Number%20of%20Substrings%20With%20Only%201s/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSub(String s) {
                final int mod = 1_000_000_007;
                int ans = 0, cur = 0;
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) == '0') {
                        cur = 0;
                    } else {
                        cur++;
                        ans = (ans + cur) % mod;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1513, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1513,\"name\":\"numSub\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"0110111\"],\"expected\":9},{\"inputs\":[\"101\"],\"expected\":2},{\"inputs\":[\"111111\"],\"expected\":21},{\"inputs\":[\"000\"],\"expected\":0}]}";
}
