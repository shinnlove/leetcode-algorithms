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
 * LeetCode 2011 · 执行操作后的变量值 / Final Value of Variable After Performing Operations · Easy
 * 配套笔记  ../LT_2011_字符串专项_执行操作后的变量值.md
 * 手算样例 1（参数列表 → 参考结果）  [["--X","X++","X++"]] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1123
 * https://leetcode.cn/problems/final-value-of-variable-after-performing-operations/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2011.Final%20Value%20of%20Variable%20After%20Performing%20Operations/README.md
 */
public class LT2011FinalValueOfVariableAfterPerformingOperations {
    public int finalValueAfterOperations(String[] operations) {
        return new Method1.Solution().finalValueAfterOperations(operations);
    }

    /**
     * 解法 1 · 计数
     * 操作仅四种，且 $n ≤ 100$，顺序模拟即可。`++X` 与 `X++` 都使变量加一，`--X` 与 `X--` 都减一，真正起作用的是中间那个字符。 因此对每个串看 $s[1]$ 是否为 `'+'`，将 $+1$ 或 $-1$ 求和。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 operations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2011.Final%20Value%20of%20Variable%20After%20Performing%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int finalValueAfterOperations(String[] operations) {
                int ans = 0;
                for (var s : operations) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  -1 → 0 → 1。
                    ans += (s.charAt(1) == '+' ? 1 : -1);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2011, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2011,\"name\":\"finalValueAfterOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"--X\",\"X++\",\"X++\"]],\"expected\":1},{\"inputs\":[[\"++X\",\"++X\",\"X++\"]],\"expected\":3},{\"inputs\":[[\"X++\",\"++X\",\"--X\",\"X--\"]],\"expected\":0}]}";
}
