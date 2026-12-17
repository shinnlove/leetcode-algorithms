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
 * LeetCode 2938 · 区分黑球与白球 / Separate Black and White Balls · Medium
 * 配套笔记  ../LT_2938_双指针_区分黑球与白球.md
 * 手算样例 1（参数列表 → 参考结果）  ["101"] → 1
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1371
 * https://leetcode.cn/problems/separate-black-and-white-balls/
 * 计数模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2938.Separate%20Black%20and%20White%20Balls/README.md
 */
public class LT2938SeparateBlackAndWhiteBalls {
    public long minimumSteps(String s) {
        return new Method1.Solution().minimumSteps(s);
    }

    /**
     * 解法 1 · 计数模拟
     * 相邻交换把所有 $1$ 换到右侧（或等价地把 $0$ 换到左侧），次数即每个 $1$ 右边的 $0$ 的个数之和。 $n ≤ 10^5$，从右往左扫：遇到 $1$ 时，它还要穿过尚未计入的右侧空位 $n-i-cnt$。 $cnt$ 记录已经看到的 $1$，累加这些跨度即得最少交换。无需真正模拟移动。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2938.Separate%20Black%20and%20White%20Balls/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minimumSteps(String s) {
                long ans = 0;
                int cnt = 0;
                int n = s.length();
                for (int i = n - 1; i >= 0; --i) {
                    if (s.charAt(i) == '1') {
                        ++cnt;
                        // 本轮对 ans 的贡献是 n - i - cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += n - i - cnt;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2938, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2938,\"name\":\"minimumSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"101\"],\"expected\":1},{\"inputs\":[\"100\"],\"expected\":2},{\"inputs\":[\"0111\"],\"expected\":0}]}";
}
